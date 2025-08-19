package X;

import O.O;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS102S0100000_15;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.media.AudioRecord;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.SubtitleUpdateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.radio.RadioStageContainerWidget$initDataContext$pair$1;
import com.bytedance.android.live.liveinteract.voicechat.radio.asr.AsrStateChangeEvent;
import com.bytedance.android.live.liveinteract.voicechat.radio.asr.MultiLinkAsrManager;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.chatroom.model.interact.SubtitleEventType;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Q97, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q97 extends MiddlewareRoomWidget implements C0C5R, Observer<KVData> {
    public final ViewGroup a;
    public final C0Q3O b;
    public C0Q96 c;
    public C317200COt d;
    public C0Q3K e;
    public MultiLinkAsrManager f;
    public final CompositeDisposable g;
    public int h;
    public int i;
    public IRoom j;
    public final JsonObject k;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0C5R
    public final void i1() {
        C317200COt c317200COt = this.d;
        if (c317200COt != null) {
            c317200COt.LIZIZ();
        }
    }

    @Override // X.C0C5R
    public final void v1() {
        C317200COt c317200COt = this.d;
        if (c317200COt != null) {
            c317200COt.LIZ();
        }
    }

    @Override // X.C0C5R
    public final boolean Wd() {
        C0Q3K c0q3k = this.e;
        if (c0q3k == null || !c0q3k.LJIIJ) {
            return false;
        }
        return true;
    }

    @Override // X.C0C5R
    public final boolean m4() {
        C0Q3K c0q3k = this.e;
        if (c0q3k == null || !c0q3k.LJIIIIZZ.get()) {
            return false;
        }
        return true;
    }

    public final boolean Ig() {
        Integer num = (Integer) this.dataCenter.get("data_link_state", (String) 0);
        Intrinsics.checkNotNull(num);
        return C270180Abd.LIZ(num.intValue(), 4);
    }

    @Override // X.AnonymousClass1752
    public final boolean isRtcEngineOn() {
        C317220COv c317220COv;
        InterfaceC313400CAd interfaceC313400CAd;
        ILinkMediaManager iLinkMediaManagerLIZ;
        C0CLQ c0clqLLIIIILZ;
        C317200COt c317200COt = this.d;
        if (c317200COt == null || (c317220COv = c317200COt.LIZLLL) == null || (interfaceC313400CAd = c317220COv.LIZLLL) == null || (iLinkMediaManagerLIZ = interfaceC313400CAd.LIZ()) == null || (c0clqLLIIIILZ = iLinkMediaManagerLIZ.LLIIIILZ()) == null || !c0clqLLIIIILZ.LJ) {
            return false;
        }
        return true;
    }

    public final void Jg() {
        IWRDSMessageManager iWRDSMessageManager;
        C0Q96 c0q96 = this.c;
        if (c0q96 != null) {
            ALogger.i("RadioStageContainerWidget", "[RadioMessageComponent] start--");
            IMessageManager iMessageManager = c0q96.c;
            if ((iMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) != null) {
                iWRDSMessageManager.addWRDSMessageListener(MessageType.GIFT_COMMENT_MESSAGE.getIntType(), c0q96, "MetaSubSyncKey");
            }
        }
        C317200COt c317200COt = this.d;
        if (c317200COt != null) {
            C317200COt.LJIIIZ(c317200COt);
        }
    }

    @Override // X.AnonymousClass1752
    public final void Q9() {
        boolean zIg = Ig();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interruptPkReset-- currentScene:");
        sb.append(C309430Bxq.LJ());
        sb.append(" isRtcEngineOn:");
        sb.append(isRtcEngineOn());
        sb.append(" isInPk:");
        sb.append(zIg);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        C317200COt c317200COt = this.d;
        if (c317200COt != null) {
            C317200COt.LJIIIZ(c317200COt);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        String string;
        super.onDestroy();
        ALogger.i("RadioStageContainerWidget", "onDestroy--");
        C0Q96 c0q96 = this.c;
        if (c0q96 != null) {
            ALogger.i("RadioStageContainerWidget", "[RadioMessageComponent] stop--");
            IMessageManager iMessageManager = c0q96.c;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(c0q96);
            }
            InterfaceC317250COy interfaceC317250COy = c0q96.b;
            if (interfaceC317250COy != null) {
                interfaceC317250COy.onStop();
            }
            if (C307660Buz.LIZLLL() && c0q96.f) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
                linkedHashMap.put("duration", String.valueOf((int) ((System.currentTimeMillis() - c0q96.d) / 1000)));
                Long l = c0q96.e;
                if (l == null || (string = l.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put("choose_gift_id", string);
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_leave_message_on_wall_function_close", linkedHashMap, IRoom.class);
            }
            c0q96.f = false;
        }
        C317200COt c317200COt = this.d;
        if (c317200COt != null) {
            c317200COt.LJIIJ();
        }
        C0Q3K c0q3k = this.e;
        if (c0q3k != null) {
            c0q3k.LJIIIZ = false;
            c0q3k.LJIIJ = false;
            c0q3k.LJII("destroy");
        }
        if (this.c != null) {
            ALogger.i("RadioStageContainerWidget", "[RadioMessageComponent] onDestroy--");
        }
        C317200COt c317200COt2 = this.d;
        if (c317200COt2 != null) {
            c317200COt2.LJIIJ();
            c317200COt2.LJFF = 0;
            c317200COt2.LJI = true;
            c317200COt2.LJII = null;
        }
        this.g.dispose();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0Q2G] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Integer numValueOf;
        IRoom iRoom;
        ILinkerDetail linkerDetail;
        ILinkerDetail linkerDetail2;
        ILinkerDetail linkerDetail3;
        ILinkInitResult linkInitResult;
        InterfaceC312270C5u value;
        IMessageManager iMessageManager;
        super.onCreate();
        ALogger.i("RadioStageContainerWidget", "onCreate--");
        Pair pairLIZ = C183P.LIZ(RadioStageContainerWidget$initDataContext$pair$1.INSTANCE);
        C0Q9K c0q9k = (C0Q9K) pairLIZ.getFirst();
        boolean z = false;
        ((InterfaceC1702506eq) c0q9k.b.LIZ(c0q9k, C0Q9K.d[0])).LIZLLL(this);
        C183Q.LIZ(InterfaceC670030Q9u.class, c0q9k);
        this.g.add((Disposable) pairLIZ.getSecond());
        enableSubWidgetManager();
        C0Q96 c0q96 = new C0Q96(this.dataCenter);
        c0q96.b = new InterfaceC317250COy() { // from class: X.0Q95
            @Override // X.InterfaceC317250COy
            public final void onStart() {
                ALogger.i("RadioStageContainerWidget", "RadioMessage onStart--");
                C0Q3K c0q3k = this.LIZ.e;
                if (c0q3k != null) {
                    c0q3k.LJIIJ = true;
                    c0q3k.LJI("message");
                }
            }

            @Override // X.InterfaceC317250COy
            public final void onStop() {
                ALogger.i("RadioStageContainerWidget", "RadioMessage onStop--");
                C0Q3K c0q3k = this.LIZ.e;
                if (c0q3k != null) {
                    c0q3k.LJIIJ = false;
                    c0q3k.LJII("message");
                }
            }
        };
        this.c = c0q96;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        WidgetManager subWidgetManager = this.subWidgetManager;
        Intrinsics.checkNotNullExpressionValue(subWidgetManager, "subWidgetManager");
        C317200COt c317200COt = new C317200COt(context, subWidgetManager);
        c317200COt.LIZJ = new InterfaceC317250COy() { // from class: X.0Q94
            @Override // X.InterfaceC317250COy
            public final void onStart() {
                ALogger.i("RadioStageContainerWidget", "RadioSubtitle onStart--");
                C0Q3K c0q3k = this.LIZ.e;
                if (c0q3k != null) {
                    c0q3k.LIZJ();
                }
            }

            @Override // X.InterfaceC317250COy
            public final void onStop() {
                ALogger.i("RadioStageContainerWidget", "RadioSubtitle onStop--");
                C0Q3K c0q3k = this.LIZ.e;
                if (c0q3k != null) {
                    c0q3k.LIZLLL();
                }
            }
        };
        this.d = c317200COt;
        C0Q96 c0q962 = this.c;
        Integer numValueOf2 = 0;
        numValueOf2 = 0;
        if (c0q962 != null) {
            ALogger.i("RadioStageContainerWidget", "[RadioMessageComponent] onCreate--");
            DataCenter dataCenter = c0q962.a;
            if (dataCenter != null) {
                iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
            } else {
                iMessageManager = null;
            }
            c0q962.c = iMessageManager;
        }
        C317200COt c317200COt2 = this.d;
        if (c317200COt2 != null) {
            c317200COt2.LJI = false;
        }
        this.j = (IRoom) this.dataCenter.get("data_room");
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        C0Q3K c0q3k = new C0Q3K(context2, this.j, this.dataCenter, this.a, z, numValueOf2, 96);
        this.e = c0q3k;
        c0q3k.LJI = new C0Q3O() { // from class: X.0Q3P
            @Override // X.C0Q3O
            public final void onStart() {
                this.LIZ.b.onStart();
                Integer numLJI = C309430Bxq.LJI();
                if (numLJI != null && numLJI.intValue() == 29) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("state", Boolean.TRUE);
                    InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
                    if (interfaceC314510CEkDynamicService != null) {
                        interfaceC314510CEkDynamicService.X3("root", jsonObject, "radio_stage_state", false);
                    }
                }
            }

            @Override // X.C0Q3O
            public final void onStop() {
                this.LIZ.b.onStop();
                Integer numLJI = C309430Bxq.LJI();
                if (numLJI != null && numLJI.intValue() == 29) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("state", Boolean.FALSE);
                    InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
                    if (interfaceC314510CEkDynamicService != null) {
                        interfaceC314510CEkDynamicService.X3("root", jsonObject, "radio_stage_state", false);
                    }
                }
            }
        };
        this.dataCenter.observeForever("cmd_pk_state_change", this);
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            this.g.add(value.LJJIIJ().subscribe(new AConsumerS102S0100000_15(this, 129)));
        }
        IRoom iRoom2 = this.j;
        if (iRoom2 != null && iRoom2.getLinkInitResult() != null) {
            IRoom iRoom3 = this.j;
            if (iRoom3 != null && (linkInitResult = iRoom3.getLinkInitResult()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreate-linkInitResult-scene：");
                sb.append(linkInitResult.getScene());
                sb.append(", uiLayout: ");
                sb.append(linkInitResult.getUiLayout());
                ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
                if ((linkInitResult.getScene() == 0 && linkInitResult.getUiLayout() == 0) || C669130Q6i.LIZIZ(Integer.valueOf(linkInitResult.getUiLayout()))) {
                    Jg();
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCreate-linkInitResult-null--linkerDetailLayout：");
        IRoom iRoom4 = this.j;
        if (iRoom4 != null && (linkerDetail3 = iRoom4.getLinkerDetail()) != null) {
            numValueOf = Integer.valueOf(linkerDetail3.getUiLayout());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb2));
        IRoom iRoom5 = this.j;
        if (iRoom5 == null || iRoom5.getLinkerDetail() == null || ((iRoom = this.j) != null && (linkerDetail2 = iRoom.getLinkerDetail()) != null && linkerDetail2.getUiLayout() == 0)) {
            ALogger.i("RadioStageContainerWidget", "onCreate-linkInitResult-linkInitResult&linkerDetail is null in radio");
            Jg();
            return;
        }
        IRoom iRoom6 = this.j;
        if (iRoom6 != null && (linkerDetail = iRoom6.getLinkerDetail()) != null) {
            numValueOf2 = Integer.valueOf(linkerDetail.getUiLayout());
        }
        if (!C669130Q6i.LIZIZ(numValueOf2)) {
            return;
        }
        Jg();
    }

    @Override // X.C0C5R
    public final void Yf(C312110C5e callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LiveDialog.Builder builder = new LiveDialog.Builder(this.context, 0);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LIZ = 4;
        c297850BfA.LIZLLL = "切换其他房间模式留言将会清空，是否确认切换";
        builder.LIZJ(0, "是", new ACListenerS535S0100000_6(callback, 53));
        builder.LIZJ(1, "否", new DialogInterface.OnClickListener() { // from class: X.0Q9b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
    }

    public final void onEvent(LiveEvent event) {
        C0Q3K c0q3k;
        C0Q3K c0q3k2;
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 30) {
            if (action == 31 && m4() && (c0q3k2 = this.e) != null) {
                c0q3k2.LJFF();
                return;
            }
            return;
        }
        if (!m4() || (c0q3k = this.e) == null) {
            return;
        }
        c0q3k.LIZIZ();
    }

    @Override // X.C0C5R
    public final void ze(JsonObject extraObject) {
        Intrinsics.checkNotNullParameter(extraObject, "extraObject");
        if (!C309430Bxq.LJIIL()) {
            int asInt = extraObject.get("type").getAsInt();
            C0Q3K c0q3k = this.e;
            if (c0q3k != null && !c0q3k.LJIIIZ && asInt == SubtitleEventType.CONTENT.ordinal()) {
                i1();
            }
        }
        C0Q3K c0q3k2 = this.e;
        if (c0q3k2 != null) {
            c0q3k2.LJ(extraObject);
        }
    }

    @Override // X.AnonymousClass1752
    public final void Cf(AnonymousClass1751 handleInteractCallback) {
        Intrinsics.checkNotNullParameter(handleInteractCallback, "handleInteractCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopEngineNotFinish-- currentScene:");
        sb.append(C309430Bxq.LJ());
        sb.append(" isRtcEngineOn:");
        sb.append(isRtcEngineOn());
        sb.append(" isInPk:");
        sb.append(Ig());
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        C317200COt c317200COt = this.d;
        if (c317200COt != null) {
            c317200COt.LJIIJ();
        }
        handleInteractCallback.onSuccess();
    }

    @Override // X.C0C5R
    public final JsonObject LJLZ(C668090Q2i getStatusData) {
        Intrinsics.checkNotNullParameter(getStatusData, "getStatusData");
        JsonObject jsonObject = getStatusData.LIZJ;
        if (jsonObject == null) {
            return null;
        }
        String str = getStatusData.LIZIZ;
        if (C0Q4K.LIZIZ[getStatusData.LIZ.ordinal()] != 1) {
            return null;
        }
        String asString = jsonObject.get("key").getAsString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(asString);
        JsonElement jsonElement = this.k.get(StringBuilderCache.release(sb));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("value", jsonElement);
        return jsonObject2;
    }

    @Override // X.C0C5R
    public final void le(ViewGroup viewGroup) {
        boolean z;
        AnnieXLynxView annieXLynxView;
        C0Q3K c0q3k = this.e;
        if (c0q3k != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeRootContainer rootContainer:");
            sb.append(viewGroup);
            sb.append(" isMainCardLoaded:");
            if (c0q3k.LJIIIIZZ.get()) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
            if (c0q3k.LJIIIIZZ.get()) {
                if (viewGroup == null) {
                    viewGroup = c0q3k.LIZLLL;
                }
                C1486630ogE c1486630ogE = c0q3k.LJII;
                AnnieXLynxView annieXLynxView2 = null;
                if (c1486630ogE != null && (annieXLynxView = c1486630ogE.a) != null && annieXLynxView.getParent() != null) {
                    ViewParent parent = annieXLynxView.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, annieXLynxView);
                }
                ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gqu);
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                if (viewGroup2 != null) {
                    C1486630ogE c1486630ogE2 = c0q3k.LJII;
                    if (c1486630ogE2 != null) {
                        annieXLynxView2 = c1486630ogE2.a;
                    }
                    viewGroup2.addView(annieXLynxView2, layoutParams);
                }
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C317200COt c317200COt;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null && Intrinsics.areEqual(kVData.getKey(), "cmd_pk_state_change")) {
            Object data = kVData.getData();
            Intrinsics.checkNotNull(data);
            int i = ((LinkCrossRoomEvent) data).LIZ;
            if (i == 0) {
                ALogger.i("RadioStageContainerWidget", "onPkStateChanged--to pk mode");
                return;
            }
            if (i != 1) {
                return;
            }
            boolean zIg = Ig();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPkStateChanged--to normal mode currentScene:");
            sb.append(C309430Bxq.LJ());
            sb.append(" isRtcEngineOn:");
            sb.append(isRtcEngineOn());
            sb.append(" isInPk:");
            sb.append(zIg);
            ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
            if (zIg || (c317200COt = this.d) == null) {
                return;
            }
            C317200COt.LJIIIZ(c317200COt);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        Integer numValueOf;
        super.onConfigurationChanged(configuration);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged isPadABon:");
        sb.append(PadConfigUtils.LIZJ());
        sb.append(", orientation:");
        if (configuration != null) {
            numValueOf = Integer.valueOf(configuration.orientation);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        if (PadConfigUtils.LIZJ() && m4()) {
            boolean z = false;
            if (configuration != null && configuration.orientation == 1) {
                z = true;
            }
            C0Q3K c0q3k = this.e;
            if (c0q3k != null) {
                c0q3k.LIZ(z);
            }
        }
    }

    public C0Q97(ViewGroup mLinkRootView, C669270Q6w stateChangeCallback) {
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        Intrinsics.checkNotNullParameter(stateChangeCallback, "stateChangeCallback");
        this.a = mLinkRootView;
        this.b = stateChangeCallback;
        this.g = new CompositeDisposable();
        this.k = new JsonObject();
    }

    @Override // X.C0C5R
    public final void ee(JsonObject data, String eventType) {
        JsonElement jsonElement;
        String asString;
        String userId;
        IRoom value;
        IBaseUser owner;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        C1486630ogE c1486630ogE;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(data, "data");
        if (m4()) {
            ALogger.i("RadioStageContainerWidget", O.C("sendJsEvent-- eventType:", eventType));
            if (Intrinsics.areEqual(eventType, "guest_list")) {
                try {
                    JsonObject jsonObject = (JsonObject) data.get("data");
                    JsonElement jsonElement3 = null;
                    if (jsonObject != null) {
                        jsonElement = jsonObject.get("guest_list");
                    } else {
                        jsonElement = null;
                    }
                    JsonArray jsonArray = (JsonArray) jsonElement;
                    if (jsonArray != null) {
                        Iterator<JsonElement> it = jsonArray.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            JsonElement next = it.next();
                            JsonElement jsonElement4 = next.getAsJsonObject().get("user");
                            if (jsonElement4 != null && (asJsonObject = jsonElement4.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get("id_str")) != null) {
                                asString = jsonElement2.getAsString();
                            } else {
                                asString = null;
                            }
                            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
                            if (room != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null) {
                                userId = owner.getUserId();
                            } else {
                                userId = null;
                            }
                            if (Intrinsics.areEqual(asString, userId)) {
                                jsonElement3 = next;
                                break;
                            }
                        }
                        JsonElement jsonElement5 = jsonElement3;
                        if (jsonElement5 != null) {
                            if (jsonElement5.getAsJsonObject().get("is_afk").getAsBoolean()) {
                                C0Q3K c0q3k = this.e;
                                if (c0q3k != null) {
                                    c0q3k.LIZIZ();
                                }
                            } else {
                                C0Q3K c0q3k2 = this.e;
                                if (c0q3k2 != null) {
                                    c0q3k2.LJFF();
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.rad.RadioStageContainerWidget", "senjse", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("RadioStageContainerWidget", "EventType_Guest_List parse error");
                }
            }
            C0Q3K c0q3k3 = this.e;
            if (c0q3k3 != null && (c1486630ogE = c0q3k3.LJII) != null) {
                c1486630ogE.sendJsEvent("onLinkmicStatusChange", data);
            }
        }
    }

    @Override // X.C0C5R
    public final void updateLinkMicStatus(C668030Q2c updateStatus, C0C3W updateCallback, final InterfaceC945780abt interfaceC945780abt) {
        int iOrdinal;
        JsonElement jsonElement;
        String asString;
        JsonElement jsonElement2;
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        JsonObject jsonObject2 = updateStatus.LIZLLL;
        String str = updateStatus.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLinkMicStatus-- updateStatus:");
        sb.append(updateStatus.LIZIZ);
        sb.append(" updateExtraInfo:");
        sb.append(jsonObject2);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        int i = C0Q4K.LIZ[updateStatus.LIZIZ.ordinal()];
        String str2 = "";
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (jsonObject = updateStatus.LIZLLL) != null) {
                    String asString2 = jsonObject.get("key").getAsString();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append('_');
                    sb2.append(asString2);
                    this.k.add(StringBuilderCache.release(sb2), jsonObject.get("data"));
                    return;
                }
                return;
            }
            if (this.f == null) {
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                this.f = new MultiLinkAsrManager(context, dataCenter);
            }
            final MultiLinkAsrManager multiLinkAsrManager = this.f;
            if (multiLinkAsrManager == null) {
                return;
            }
            if (jsonObject2 == null) {
                ALogger.e("RadioStageContainerWidget", "[MultiLinkAsrManager] handleStartAudioAsr--extraInfo is null");
                updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "error param", null);
                return;
            }
            int asInt = jsonObject2.get("type").getAsInt();
            if (asInt != 1) {
                if (asInt != 2) {
                    return;
                }
                ALogger.i("RadioStageContainerWidget", "[AsrRecord] stopAsr--");
                MainThreadPostUtils.LIZLLL((Runnable) multiLinkAsrManager.LIZLLL.getValue());
                C2279281E3f c2279281E3f = multiLinkAsrManager.LIZJ;
                if (c2279281E3f != null) {
                    c2279281E3f.g = true;
                    C0QFX c0qfx = c2279281E3f.b;
                    if (c0qfx != null) {
                        TokenCert cert = C2279281E3f.p;
                        Intrinsics.checkNotNullParameter(cert, "cert");
                        try {
                            AudioRecord audioRecord = c0qfx.LIZJ;
                            if (audioRecord != null) {
                                C671470QFi.LIZJ(audioRecord, cert);
                            }
                            c0qfx.LJFF = 1;
                        } catch (BPEAException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.rad.asr.aud6", "storec", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                            C944170aZI.LIZJ("Stop Record BPEAException: " + e.getMessage());
                        } catch (IllegalStateException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.voi1.rad.asr.aud6", "storec", "java/lang/IllegalStateException", ProfileManager.VERSION);
                            C944170aZI.LIZJ("Stop Record Exception: " + e2.getMessage());
                        }
                    }
                    TransmitHandler transmitHandler = c2279281E3f.e;
                    if (transmitHandler != null) {
                        transmitHandler.sendMessage(transmitHandler.obtainMessage(105));
                    }
                }
                C1487450ohY c1487450ohY = C1487450ohY.LIZ;
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(new Pair("type", "move_up"));
                InterfaceC1448940nhR.LIZ.getClass();
                C1448910nhO c1448910nhO = C1448920nhP.LIZIZ;
                C1451820nm5 c1451820nm5 = new C1451820nm5();
                c1451820nm5.LIZLLL();
                c1487450ohY.LJFF("community", "audio_comment", mapMapOf, c1448910nhO, c1451820nm5);
                updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "success", null);
                return;
            }
            C0Q9P c0q9p = new C0Q9P();
            c0q9p.LIZLLL(jsonObject2.get("appId").getAsString());
            c0q9p.LJ(jsonObject2.get("appToken").getAsString());
            c0q9p.LJFF(jsonObject2.get("cluster").getAsString());
            if (!NetworkUtils.LJ(multiLinkAsrManager.LIZ)) {
                updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "network unreachable", null);
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            InterfaceC2279441E3v interfaceC2279441E3v = new InterfaceC2279441E3v() { // from class: X.0QFc
                @Override // X.InterfaceC2279441E3v
                public final void LIZ(String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    multiLinkAsrManager.LIZ(AsrStateChangeEvent.Type.GetPartialResulted, result, interfaceC945780abt);
                }

                @Override // X.InterfaceC2279441E3v
                public final void LIZJ(String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    multiLinkAsrManager.LIZ(AsrStateChangeEvent.Type.GetResulted, result, interfaceC945780abt);
                }

                @Override // X.InterfaceC2279441E3v
                public final void onStop(String sessionId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    multiLinkAsrManager.LIZ(AsrStateChangeEvent.Type.Finished, sessionId, interfaceC945780abt);
                }

                @Override // X.InterfaceC2279441E3v
                public final void LIZIZ(C671420QFd err) {
                    Intrinsics.checkNotNullParameter(err, "err");
                    MultiLinkAsrManager multiLinkAsrManager2 = multiLinkAsrManager;
                    AsrStateChangeEvent.Type type = AsrStateChangeEvent.Type.Failed;
                    String strLIZ = err.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    multiLinkAsrManager2.LIZ(type, strLIZ, interfaceC945780abt);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC2279441E3v
                public final void onStart(String sessionId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    multiLinkAsrManager.LIZ(AsrStateChangeEvent.Type.Started, sessionId, interfaceC945780abt);
                    objectRef.element = sessionId;
                }
            };
            if (multiLinkAsrManager.LIZJ == null) {
                multiLinkAsrManager.LIZJ = new C2279281E3f(c0q9p);
            }
            C2279281E3f c2279281E3f2 = multiLinkAsrManager.LIZJ;
            if (c2279281E3f2 != null) {
                c2279281E3f2.h = interfaceC2279441E3v;
            }
            if (!C197309121o.LIZIZ(multiLinkAsrManager.LIZ, C2279281E3f.f4764m)) {
                Context context2 = multiLinkAsrManager.LIZ;
                if (context2 instanceof Activity) {
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    SettingKey<Boolean> settingKey = C0WW3.LIZ;
                    new C21244117y8((Activity) context2).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0Q9c
                        @Override // X.InterfaceC1774330wAG
                        public final void LIZ(String... permissions) {
                            Intrinsics.checkNotNullParameter(permissions, "permissions");
                        }

                        @Override // X.InterfaceC1774330wAG
                        public final void LIZJ(String... permissions) {
                            Intrinsics.checkNotNullParameter(permissions, "permissions");
                        }
                    }, null, C2279281E3f.n, "android.permission.RECORD_AUDIO");
                }
            } else {
                ALogger.i("RadioStageContainerWidget", "[AsrRecord] initAsrAndStart--");
                MainThreadPostUtils.LIZIZ((Runnable) multiLinkAsrManager.LIZLLL.getValue());
            }
            updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "success", null);
            return;
        }
        if (C309430Bxq.LJ() != 0) {
            return;
        }
        JsonObject jsonObject3 = updateStatus.LIZLLL;
        if (jsonObject3 != null && (jsonElement2 = jsonObject3.get("type")) != null) {
            iOrdinal = jsonElement2.getAsInt();
        } else {
            iOrdinal = SubtitleUpdateType.UNKNOWN.ordinal();
        }
        if (iOrdinal != SubtitleUpdateType.OPEN_SUBTITLE_SETTING_PANEL.ordinal() || !C309430Bxq.LJIIL()) {
            return;
        }
        JsonObject jsonObject4 = updateStatus.LIZLLL;
        if (jsonObject4 != null && (jsonElement = jsonObject4.get("request_page")) != null && (asString = jsonElement.getAsString()) != null) {
            str2 = asString;
        }
        IAudioSubtitleContent iAudioSubtitleContentLIZ = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ();
        if (iAudioSubtitleContentLIZ == null) {
            return;
        }
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).openLinkmicSubtitleSettingDialog(this.context, str2, iAudioSubtitleContentLIZ);
    }
}
