package X;

import Y.ACListenerS17S0200000_3;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IAIBootMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AICloneConvItem;
import com.bytedance.android.livesdk.interactivity.service.richcontent.LiveRichContentEngine;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0r32, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577650r32 implements OnMessageListener, InterfaceC1577120r2B {
    public final C1627510sLS a;
    public final DataCenter b;
    public CompositeDisposable c;
    public boolean d;
    public boolean e;
    public C1438100nPx f;
    public List<AICloneConvItem> g;
    public C1577660r33 h;
    public Context i;
    public IRoom j;
    public View k;

    @Override // X.InterfaceC1577120r2B
    public final AICloneConvItem LIZ() {
        List<AICloneConvItem> list = this.g;
        if (list != null) {
            return (AICloneConvItem) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    @Override // X.InterfaceC1577120r2B
    public final void LIZIZ() {
        IMessageManager iMessageManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unload manager,timestamp = ");
        sb.append(System.currentTimeMillis());
        ALogger.i("AICloneTag", StringBuilderCache.release(sb));
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager")) != null) {
            iMessageManager.removeMessageListener(this);
        }
        C1577660r33 c1577660r33 = this.h;
        if (c1577660r33 != null) {
            C0C7H.LJIIJ().LJIIIZ(c1577660r33);
        }
        this.d = false;
        this.e = false;
        CompositeDisposable compositeDisposable = this.c;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        C1438100nPx c1438100nPx = this.f;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        this.f = null;
        this.c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("link state = ");
        sb.append(C0C7H.LJIIJ().LIZIZ);
        ALogger.i("AICloneTag", StringBuilderCache.release(sb));
        Boolean bool = C285220Azt.LIZ;
        if (C285220Azt.LIZ(this.j) && LIZ() != null) {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num == null || 1 != num.intValue()) {
                Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num2 == null || 2 != num2.intValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void LJ(int i) {
        C944880aaR.LIZ(InteractivityMonitor.Event.AIBootMessageShowFailed, this.j, Integer.valueOf(i));
    }

    public static String LJI(String str) throws JSONException {
        Map<String, String> map;
        String str2;
        String str3 = "";
        if (str == null) {
            return "";
        }
        String strDecode = Uri.decode(str);
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        JSONObject jsonObject = JsonUtilsKt.toJsonObject(strDecode);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null && (map = filter.getMap()) != null && (str2 = map.get("enter_method")) != null) {
            str3 = str2;
        }
        jsonObject.put("live_enter_method", str3);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IText displayText;
        IBaseUser user;
        IImageModel avatarThumb;
        if (iMessage != null && (iMessage instanceof IAIBootMessage)) {
            IAIBootMessage iAIBootMessage = (IAIBootMessage) iMessage;
            C944880aaR.LIZ(InteractivityMonitor.Event.AIBootMessageReceive, this.j, 0);
            if (!LIZLLL()) {
                ALogger.i("AICloneTag", "receive one boot message but can't show");
                LJ(1);
                return;
            }
            if (!this.d) {
                LJ(2);
                ALogger.i("AICloneTag", "comment ai icon invisiable, can't show");
                return;
            }
            C1438100nPx c1438100nPx = this.f;
            if (c1438100nPx != null && c1438100nPx.LJII()) {
                LJ(3);
                ALogger.i("AICloneTag", "a bubble is showing, can't show");
                return;
            }
            if (this.k == null) {
                LJ(4);
                ALogger.i("AICloneTag", "ai view is null can't show");
                return;
            }
            if (this.e) {
                LJ(5);
                ALogger.i("AICloneTag", "in clear screen, can't show");
                return;
            }
            final View viewInflate = LayoutInflater.from(this.i).inflate(R.layout.__res_0x7f0d38e4, (ViewGroup) null);
            HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cq4);
            ICommonMessageData common = iAIBootMessage.getCommon();
            if (common != null && (user = common.getUser()) != null && (avatarThumb = user.getAvatarThumb()) != null) {
                ImageLoader.LJFF(hSImageView, avatarThumb);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS17S0200000_3(iAIBootMessage, this, 44));
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1tf_res_0x7f0ab4d0);
            ICommonMessageData common2 = iAIBootMessage.getCommon();
            if (common2 == null || (displayText = common2.getDisplayText()) == null) {
                return;
            }
            LiveRichContentEngine.LIZ().LIZ().LIZJ(C1589310rLq.LIZ(displayText, null, 1.0f), new C1589490rM8(0.0f, false, 7), new InterfaceC1595970rWa() { // from class: X.0r3G
                @Override // X.InterfaceC1595970rWa
                public final void LIZIZ(C1592980rRl rendResult) {
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                }

                @Override // X.InterfaceC1595970rWa
                public final void LIZLLL(C1592980rRl rendResult) {
                    String currentUserIdStr;
                    IMiddlewareUserCenter iMiddlewareUserCenterUser;
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    textView.setText(rendResult.LIZ);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cq6);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.crm);
                    int[] iArr = new int[2];
                    View view = this.k;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    }
                    int iLJIIJ = iArr[0] + UtilityKotlinExtentionsKt.LJIIJ(10);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    LayoutParamExtensionsKt.LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iLJIIJ);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.measure(0, 0);
                    int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getMeasuredWidth();
                    if (measuredWidth > UtilityKotlinExtentionsKt.LJIIJ(20) + iLJIIJ + UtilityKotlinExtentionsKt.LJIIJ(10)) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                        LayoutParamExtensionsKt.LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, UtilityKotlinExtentionsKt.LJIIJ(12));
                    } else {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                        LayoutParamExtensionsKt.LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, ((iLJIIJ + UtilityKotlinExtentionsKt.LJIIJ(20)) + UtilityKotlinExtentionsKt.LJIIJ(10)) - measuredWidth);
                    }
                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("answer_type", "text"));
                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                        currentUserIdStr = "";
                    }
                    mapHashMapOf.put("user_id", currentUserIdStr);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_ai_qa_function_guidance_show", mapHashMapOf, IRoom.class, C274780Aj3.class);
                    C1577640r31.LIZIZ("live_format_guidance");
                    final C1577650r32 c1577650r32 = this;
                    View view2 = c1577650r32.k;
                    if (view2 != null) {
                        View view3 = viewInflate;
                        C1438100nPx c1438100nPx2 = new C1438100nPx(c1577650r32.i);
                        c1438100nPx2.d = view3;
                        c1438100nPx2.e = 0;
                        c1438100nPx2.f6901m = 5L;
                        c1438100nPx2.f = false;
                        c1438100nPx2.g = false;
                        c1438100nPx2.LIZ();
                        c1577650r32.f = c1438100nPx2;
                        c1438100nPx2.LJIIIIZZ(view2, 1, 1, 0, UtilityKotlinExtentionsKt.LJIIJ(2));
                        C1438100nPx c1438100nPx3 = c1577650r32.f;
                        if (c1438100nPx3 != null) {
                            c1438100nPx3.k = new PopupWindow.OnDismissListener() { // from class: X.0r3H
                                @Override // android.widget.PopupWindow.OnDismissListener
                                public final void onDismiss() {
                                    c1577650r32.f = null;
                                }
                            };
                        }
                    }
                }
            });
        }
    }

    public C1577650r32(DataCenter dataCenter, C1627510sLS dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataContext;
        this.b = dataCenter;
    }

    @Override // X.InterfaceC1577120r2B
    public final void LIZJ(String str, String actionType) {
        AICloneConvItem aICloneConvItem;
        String string;
        Context context;
        String str2;
        String queryParameter;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (str != null && LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open schema, origin schema is ");
            sb.append(str);
            ALogger.i("AICloneTag", StringBuilderCache.release(sb));
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            try {
                try {
                    ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                    if (filter == null || (map = filter.getMap()) == null || (str2 = map.get("enter_from_merge")) == null) {
                        str2 = "";
                    }
                    builderBuildUpon.appendQueryParameter("enter_from", str2).appendQueryParameter("enter_method", actionType);
                    Uri uriBuild = builderBuildUpon.build();
                    Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
                    Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
                    for (String str3 : queryParameterNames) {
                        if (Intrinsics.areEqual(str3, "log_extra")) {
                            queryParameter = LJI(uriBuild.getQueryParameter(str3));
                        } else {
                            queryParameter = uriBuild.getQueryParameter(str3);
                        }
                        builderClearQuery.appendQueryParameter(str3, queryParameter);
                    }
                    string = builderClearQuery.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("final schema is ");
                    sb2.append(string);
                    ALogger.i("AICloneTag", StringBuilderCache.release(sb2));
                    context = this.i;
                    if (context == null) {
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.ai.aie7", "opfor", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("origin schema is ");
                    sb3.append(str);
                    SafetyGuard.ensureNotReachHere(e, StringBuilderCache.release(sb3));
                    string = builderBuildUpon.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("final schema is ");
                    sb4.append(string);
                    ALogger.i("AICloneTag", StringBuilderCache.release(sb4));
                    context = this.i;
                    if (context == null) {
                        return;
                    }
                }
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, string);
                return;
            } catch (Throwable th) {
                String string2 = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("final schema is ");
                sb5.append(string2);
                ALogger.i("AICloneTag", StringBuilderCache.release(sb5));
                Context context2 = this.i;
                if (context2 != null) {
                    ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context2, string2);
                }
                throw th;
            }
        }
        List<AICloneConvItem> list = this.g;
        if (list != null && (aICloneConvItem = (AICloneConvItem) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            ToastUtil.centerToast(aICloneConvItem.getErrToast());
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0r33] */
    public final void LJFF(Context context, IRoom iRoom, HSImageView hSImageView) {
        IMessageManager iMessageManager;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGb1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGb12;
        this.i = context;
        this.j = iRoom;
        this.k = hSImageView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load manager,timestamp = ");
        sb.append(System.currentTimeMillis());
        ALogger.i("AICloneTag", StringBuilderCache.release(sb));
        C944880aaR.LIZ(InteractivityMonitor.Event.AICloneInit, iRoom, 0);
        this.c = new CompositeDisposable();
        boolean zLIZLLL = LIZLLL();
        C1577860r3N c1577860r3N = new C1577860r3N();
        c1577860r3N.LIZ(AbstractC1575670qzq.class, C1575870r0A.LIZIZ, zLIZLLL);
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_change_interactivity_component_visibility", c1577860r3N);
        }
        if (zLIZLLL && (interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.b, this.a)) != null && (interfaceC1162204ZtGb1 = interfaceC1583400rCJLIZ.Gb1()) != null && !interfaceC1162204ZtGb1.getValue().booleanValue()) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_ai_qa_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", "live_comment")), IRoom.class, C274780Aj3.class);
            C1577640r31.LIZIZ("live_comment");
            InterfaceC1583400rCJ interfaceC1583400rCJLIZ2 = C1674706aM.LIZ(this.b, this.a);
            if (interfaceC1583400rCJLIZ2 != null && (interfaceC1162204ZtGb12 = interfaceC1583400rCJLIZ2.Gb1()) != null) {
                interfaceC1162204ZtGb12.setValue(Boolean.TRUE);
            }
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.b, 0L)) != null && (interfaceC1162204ZtLJI = roomDataContext.LJI()) != null && (observableOnValueChanged = interfaceC1162204ZtLJI.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS887S0100000_3(this, 773), 301))) != null && (compositeDisposable = this.c) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS41S0100000_3(this, 185));
        }
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null && (iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager")) != null) {
            iMessageManager.addMessageListener("WebcastAIBootMessage", this);
        }
        this.h = new InterfaceC1698806eF() { // from class: X.0r33
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num;
                if (obj != null) {
                    Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
                    boolean z = true;
                    if ((num2 == null || 1 != num2.intValue()) && ((num = (Integer) C0C7H.LJIIJ().LIZIZ) == null || 2 != num.intValue())) {
                        z = false;
                    }
                    C1577860r3N c1577860r3N2 = new C1577860r3N();
                    c1577860r3N2.LIZ(AbstractC1575670qzq.class, C1575850r08.LIZIZ, z);
                    DataCenter dataCenter3 = this.a.b;
                    if (dataCenter3 != null) {
                        dataCenter3.lambda$put$1("cmd_change_interactivity_component_visibility", c1577860r3N2);
                    }
                }
            }
        };
        C0C7H.LJIIJ().LJI(this.h);
        LiveAccessibilityHelper.LIZ(hSImageView, C1621630sBy.LJJIII(R.string.__res_0x7f118db8));
    }
}
