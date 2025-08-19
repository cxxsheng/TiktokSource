package com.bytedance.android.live.liveinteract.floatwindow.applywindow;

import X.C0C7H;
import X.C0C9G;
import X.C0CBT;
import X.C0CBW;
import X.C0CIL;
import X.C0CIP;
import X.C0CIT;
import X.C0CKT;
import X.C0Q6W;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1762306oU;
import X.C1762506oW;
import X.C274780Aj3;
import X.C279740Ar3;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C315470CIc;
import X.C315480CId;
import X.C442650HHg;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1657506Ug;
import X.InterfaceC1702406ep;
import Y.ACListenerS535S0100000_6;
import Y.AComparatorS57S0000000_3;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.app.Application;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IControlMessageBridge;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdk.floatwindow.LiveFloatView;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IMessageManagerProviderService;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor;
import com.bytedance.android.livesdkapi.floatview.InnerFloatViewTAG;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS111S0101000_6;
import kotlin.jvm.internal.ALambdaS2S1102000_6;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS4S1000100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkmicApplyFloatWindowManager implements OnMessageListener, InterfaceC1657506Ug, IInnerFloatWindowManager, IInnerFloatWindowSceneInterceptor {
    public static final C315470CIc y = new C315480CId() { // from class: X.0CIc
    };
    public static final Lazy<LinkmicApplyFloatWindowManager> z = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(120));
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public long e;
    public boolean f;
    public boolean i;
    public HashMap<String, String> j;
    public DataCenter k;
    public IRoom l;
    public int n;
    public int o;
    public boolean q;
    public IMessageManager r;
    public C0CBT s;

    /* renamed from: t, reason: collision with root package name */
    public CompositeDisposable f5861t;
    public Disposable u;
    public Disposable v;
    public Disposable w;
    public String g = "popup";
    public String h = "auto";

    /* renamed from: m, reason: collision with root package name */
    public final List<ILinkPlayerInfoBridge> f5860m = new ArrayList();
    public String p = "live";
    public final String x = InnerFloatViewTAG.TAG_LINKMIC_APPLY_FLOAT.getTag();

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final boolean LJJJJLI() {
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final boolean LLJJI() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final void addVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final void hideFloatWindow() {
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final void removeVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final void showFloatWindow() {
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor
    public final String tag() {
        return this.x;
    }

    public final LiveFloatWindow LJI() {
        return (LiveFloatWindow) LiveFloatWindowManager.get(this.x);
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final boolean LLLLIIL() {
        if (LJI() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final boolean floatWindowIsShowing() {
        LiveFloatWindow liveFloatWindowLJI = LJI();
        if (liveFloatWindowLJI == null || !liveFloatWindowLJI.isShowing()) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        this.a = true;
        this.w = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(5 + 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS111S0101000_6(this, 5, 2), 57));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor
    public final boolean canShow() {
        Integer num;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && room.getValue() != null && C0CBW.LIZ() && (num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1657506Ug
    public final void onClick() {
        if (this.d) {
            return;
        }
        if (this.i) {
            ToastUtil.centerToast("被拉黑无法进入直播间");
            return;
        }
        if (this.c) {
            this.c = false;
            Disposable disposable = this.v;
            if (disposable != null) {
                disposable.dispose();
            }
            LJFF(true);
            return;
        }
        LJFF(false);
    }

    @Override // X.InterfaceC1657506Ug
    public final void LIZIZ() {
        HashMap map = new HashMap();
        String str = ProfileManager.VERSION;
        map.put("is_apply_reserve", ProfileManager.VERSION);
        map.put("is_auto_play", C279740Ar3.LIZIZ(this.q));
        boolean z2 = C0CIL.LIZ;
        int i = this.n;
        int i2 = this.o;
        String functionType = this.p;
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        HashMap map2 = new HashMap();
        if (!C0CIL.LIZ) {
            str = "0";
        }
        map2.put("is_song_order", str);
        map2.put("trigger_scene", "connection");
        map2.put("windows_type", "in");
        map2.put("initial_page", MiPushMessage.KEY_CONTENT);
        if (C0Q6W.LJLJLLL()) {
            map2.put("function_type", functionType);
            map2.put("function_type2", functionType);
        } else {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(i), Integer.valueOf(i2), map2);
        }
        map2.putAll(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_mini_window_finish_show", map2, IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1657506Ug
    public final void close() {
        this.h = "manual";
        if (this.f) {
            Activity currentActivity = ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).getCurrentActivity();
            if (currentActivity != null) {
                LiveDialog.Builder builder = new LiveDialog.Builder(currentActivity, 4);
                builder.LJFF(R.string.__res_0x7f119bb7);
                builder.LIZIZ(0, R.string.__res_0x7f119b0a, new ACListenerS535S0100000_6(this, 18));
                builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0CIZ
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.LJII();
                return;
            }
            return;
        }
        IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default(this, 0L, null, false, 6, null);
    }

    public final C0CBT LJII(long j) {
        IRoom iRoom = this.l;
        if (iRoom == null || j != iRoom.getRoomId()) {
            this.s = null;
        }
        return this.s;
    }

    public final void LJIIL(boolean z2) {
        HashMap map = new HashMap();
        String str = ProfileManager.VERSION;
        map.put("is_apply_reserve", ProfileManager.VERSION);
        if (!z2) {
            str = "0";
        }
        map.put("is_auto_close", str);
        map.put("is_auto_play", C279740Ar3.LIZIZ(this.q));
        boolean z3 = C0CIL.LIZ;
        C0CIL.LIZIZ(this.n, this.o, this.p, map);
    }

    public final void LJIIJJI(String str) {
        long id;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJIJJ(str);
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        IRoom iRoom = this.l;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        Single<C12M5<ILeaveChannelResponse>> singleLeave = linkApi.leave(id, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.u = singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S1000100_6(str, jCurrentTimeMillis, 0), 57), new AConsumerS94S0100000_6((Function1) new ALambdaS4S1000100_6(str, jCurrentTimeMillis, 1), 57));
    }

    public final void LJFF(boolean z2) {
        String str;
        IRoom iRoom;
        String str2;
        String str3;
        Activity currentActivity = ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).getCurrentActivity();
        if (currentActivity != null && (iRoom = this.l) != null) {
            String requestId = iRoom.getRequestId();
            String str4 = "";
            if (requestId == null) {
                requestId = "";
            }
            String log_pb = iRoom.getLog_pb();
            if (log_pb != null) {
                str4 = log_pb;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger_scene", "connection");
            jSONObject.put("initial_page", MiPushMessage.KEY_CONTENT);
            jSONObject.put("return_windows_type", "in");
            jSONObject.put("is_mini_auto_play", C279740Ar3.LIZIZ(this.q));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_room?room_id=");
            sb.append(iRoom.getRoomId());
            sb.append("&user_id=");
            sb.append(iRoom.getOwnerUserIdString());
            sb.append("&request_id=");
            sb.append(requestId);
            sb.append("&log_pb=");
            sb.append(str4);
            sb.append("&enter_from_merge=");
            HashMap<String, String> map = this.j;
            String str5 = null;
            if (map != null) {
                str2 = map.get("enter_from_merge");
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append("&enter_method=");
            HashMap<String, String> map2 = this.j;
            if (map2 != null) {
                str3 = map2.get("enter_method");
            } else {
                str3 = null;
            }
            sb.append(str3);
            sb.append("&action_type=");
            HashMap<String, String> map3 = this.j;
            if (map3 != null) {
                str5 = map3.get("action_type");
            }
            sb.append(str5);
            sb.append("&is_mini_window=1&extra_params=");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            String strRelease = StringBuilderCache.release(sb);
            IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
            if (liveService != null) {
                liveService.handleSchema(currentActivity, Uri.parse(strRelease));
            }
        }
        if (z2) {
            str = "auto";
        } else {
            str = "click";
        }
        HashMap map4 = new HashMap();
        map4.put("is_apply_reserve", ProfileManager.VERSION);
        map4.put("is_auto_play", C279740Ar3.LIZIZ(this.q));
        boolean z3 = C0CIL.LIZ;
        C0CIL.LJFF(this.n, this.o, this.p, str, map4);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        List arrayList;
        C1762306oU c1762306oU;
        LiveFloatView floatView;
        List<IAnchorLinkUserBridge> linkUsers;
        List arrayList2;
        C1762306oU c1762306oU2;
        LiveFloatView floatView2;
        List<IAnchorLinkUserBridge> linkUsers2;
        List arrayList3;
        C1762306oU c1762306oU3;
        LiveFloatView floatView3;
        List<IAnchorLinkUserBridge> linkUsers3;
        if (!this.d && iMessage != null) {
            View contentView = null;
            if (iMessage instanceof ILinkMicMessageBridge) {
                int type = (int) ((C0C9G) iMessage).getType();
                if (type != 2) {
                    if (type == 17) {
                        int i = this.n;
                        ILinkMicMessageBridge iLinkMicMessageBridge = (ILinkMicMessageBridge) iMessage;
                        int scene = (int) iLinkMicMessageBridge.getScene();
                        if (i != 5 ? !(i != 9 || scene != 5) : scene == 9) {
                            this.f = false;
                            this.s = null;
                            LJ();
                        }
                        this.n = (int) iLinkMicMessageBridge.getScene();
                        this.o = iLinkMicMessageBridge.getUiLayout();
                        String functionType2 = iLinkMicMessageBridge.getFunctionType2();
                        if (functionType2 != null) {
                            this.p = functionType2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                C0CBT c0cbt = this.s;
                if (c0cbt != null) {
                    c0cbt.LJJIII = (ILinkMicMessageBridge) iMessage;
                    c0cbt.LJJIIJ = Long.valueOf(System.currentTimeMillis());
                }
                this.c = true;
                this.v = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(3 + 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS111S0101000_6(this, 3, 3), 57));
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) ((ILinkMicMessageBridge) iMessage).castToOrNull(ILinkMicMessage.class);
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJL(iLinkMicMessage);
                return;
            }
            if (iMessage instanceof ILinkerMessageBridge) {
                ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
                int mType = iLinkerMessageBridge.getMType();
                if (mType != 2) {
                    if (mType != 11) {
                        if (mType != 52) {
                            if (mType != 6) {
                                if (mType != 7) {
                                    return;
                                }
                                ILinkerLeaveContentBridge leave = iLinkerMessageBridge.getLeave();
                                if (leave == null || (linkUsers3 = leave.getLinkUsers()) == null || (arrayList3 = CollectionsKt___CollectionsKt.toList(C309430Bxq.LJJL(linkUsers3, false))) == null) {
                                    arrayList3 = new ArrayList();
                                }
                                ArrayList arrayList4 = (ArrayList) this.f5860m;
                                arrayList4.clear();
                                arrayList4.addAll(arrayList3);
                                if (arrayList4.size() > 1) {
                                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList4, new AComparatorS57S0000000_3(10));
                                }
                                LiveFloatWindow liveFloatWindowLJI = LJI();
                                if (liveFloatWindowLJI != null && (floatView3 = liveFloatWindowLJI.getFloatView()) != null) {
                                    contentView = floatView3.getContentView();
                                }
                                if (!(contentView instanceof C1762306oU) || (c1762306oU3 = (C1762306oU) contentView) == null) {
                                    return;
                                }
                                c1762306oU3.LIZIZ(this.f5860m);
                                return;
                            }
                            ILinkerEnterContentBridge enter = iLinkerMessageBridge.getEnter();
                            if (enter == null || (linkUsers2 = enter.getLinkUsers()) == null || (arrayList2 = CollectionsKt___CollectionsKt.toList(C309430Bxq.LJJL(linkUsers2, false))) == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList5 = (ArrayList) this.f5860m;
                            arrayList5.clear();
                            arrayList5.addAll(arrayList2);
                            if (arrayList5.size() > 1) {
                                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList5, new AComparatorS57S0000000_3(9));
                            }
                            LiveFloatWindow liveFloatWindowLJI2 = LJI();
                            if (liveFloatWindowLJI2 != null && (floatView2 = liveFloatWindowLJI2.getFloatView()) != null) {
                                contentView = floatView2.getContentView();
                            }
                            if (!(contentView instanceof C1762306oU) || (c1762306oU2 = (C1762306oU) contentView) == null) {
                                return;
                            }
                            c1762306oU2.LIZIZ(this.f5860m);
                            return;
                        }
                        IRoom iRoom = this.l;
                        if (iRoom == null) {
                            return;
                        }
                        LJIIIIZZ(iRoom, this.n, new ALambdaS890S0100000_6(this, 124), AFLambdaS358S0000000_6.get$arr$(50));
                        return;
                    }
                    ILinkerLinkedListChangeContent mLinkedListChange = iLinkerMessageBridge.getMLinkedListChange();
                    if (mLinkedListChange == null || (linkUsers = mLinkedListChange.getLinkUsers()) == null || (arrayList = CollectionsKt___CollectionsKt.toList(C309430Bxq.LJJL(linkUsers, false))) == null) {
                        arrayList = new ArrayList();
                    }
                    ArrayList arrayList6 = (ArrayList) this.f5860m;
                    arrayList6.clear();
                    arrayList6.addAll(arrayList);
                    if (arrayList6.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList6, new AComparatorS57S0000000_3(8));
                    }
                    LiveFloatWindow liveFloatWindowLJI3 = LJI();
                    if (liveFloatWindowLJI3 != null && (floatView = liveFloatWindowLJI3.getFloatView()) != null) {
                        contentView = floatView.getContentView();
                    }
                    if (!(contentView instanceof C1762306oU) || (c1762306oU = (C1762306oU) contentView) == null) {
                        return;
                    }
                    c1762306oU.LIZIZ(this.f5860m);
                    return;
                }
                if (!this.b) {
                    this.b = true;
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cb8);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    LIZJ(13, strLJJIII);
                    return;
                }
                if (this.a) {
                    return;
                }
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119cb7);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                LIZJ(15, strLJJIII2);
                return;
            }
            if (iMessage instanceof ILinkmicProfitMessage) {
                int msgType = ((ILinkmicProfitMessage) iMessage).getMsgType();
                if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_NormalPaidLinkmicOpen.getValue()) {
                    this.f = false;
                    this.s = null;
                    LJ();
                    LJIIJJI("paid_change");
                    return;
                }
                if (msgType != ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_NormalPaidLinkmicClose.getValue()) {
                    return;
                }
                this.f = false;
                this.s = null;
                LJ();
                LJIIJJI("paid_change");
                return;
            }
            if (iMessage instanceof IControlMessageBridge) {
                if (((IControlMessageBridge) iMessage).getAction() != 3) {
                    return;
                }
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119cb7);
                Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                LIZJ(15, strLJJIII3);
                return;
            }
            if (!(iMessage instanceof IMemberMessage)) {
                return;
            }
            int action = (int) ((IMemberMessage) iMessage).getAction();
            if (action != 7 && action != 11) {
                return;
            }
            this.i = true;
            this.s = null;
            this.w = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(5 + 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS111S0101000_6(this, 5, 4), 57));
        }
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor
    public final void showFloat(IRoom iRoom, C0CIT floatWindowConfig) {
        String str;
        Intrinsics.checkNotNullParameter(floatWindowConfig, "floatWindowConfig");
        HashMap<String, String> map = floatWindowConfig.LIZLLL;
        if (map != null && (str = map.get("open_source")) != null) {
            this.g = str;
        }
        DataCenter dataCenter = this.k;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_close_room_from_small_window_play", Boolean.TRUE);
        }
        RxBus.LIZJ().LIZ(new LiveEvent(6));
    }

    public final void LIZJ(int i, String str) {
        this.n = 0;
        this.d = true;
        this.f = false;
        this.s = null;
        this.a = true;
        this.w = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(5 + 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS2S1102000_6(this, 5, str, i, 0), 57));
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final void dismissFloatWindow(long j, String str, boolean z2) throws JSONException {
        boolean z3;
        long roomId;
        if (LJI() != null) {
            IRoom iRoom = this.l;
            if (iRoom != null && j == iRoom.getRoomId()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                if (this.c) {
                    this.c = false;
                    Disposable disposable = this.v;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
            } else {
                if (j != 0) {
                    ToastUtil.centerToast(R.string.__res_0x7f119bb0);
                }
                if (this.c) {
                    this.c = false;
                    Disposable disposable2 = this.v;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                }
                this.s = null;
                if (this.f) {
                    LJIIJJI("small_window_close");
                }
            }
            if (TextUtils.equals(this.h, "auto")) {
                LJIIL(true);
            } else {
                LJIIL(false);
            }
            if (str != null && str.equals("VideoRecordNewActivity")) {
                ToastUtil.centerToast(R.string.__res_0x7f119bb0);
            }
            LiveFloatWindow liveFloatWindowLJI = LJI();
            if (liveFloatWindowLJI != null) {
                liveFloatWindowLJI.dismiss();
            }
            HashMap map = new HashMap();
            map.put("is_link_reserve", "0");
            map.put("is_auto_play", C279740Ar3.LIZIZ(this.q));
            boolean z4 = C0CIL.LIZ;
            C0CIL.LIZJ(this.n, this.o, System.currentTimeMillis() - this.e, this.p, map);
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            IRoom iRoom2 = this.l;
            if (iRoom2 != null) {
                roomId = iRoom2.getRoomId();
            } else {
                roomId = 0;
            }
            talkRoomBusinessFullLinkMonitor.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", "close");
            jSONObject.put("source_room_id", roomId);
            jSONObject.put("target_room_id", j);
            C0CKT.LJIJJ(LinkMonitorData.LinkmicApplyFloatWindowData, jSONObject, 0, null, false, 28);
            CompositeDisposable compositeDisposable = this.f5861t;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            Disposable disposable3 = this.v;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            Disposable disposable4 = this.w;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            IMessageManager iMessageManager = this.r;
            if (iMessageManager != null) {
                iMessageManager.release();
            }
            this.a = false;
            this.b = false;
            this.d = false;
            this.i = false;
            this.e = 0L;
            this.j = null;
            this.g = "popup";
            this.h = "auto";
        }
    }

    public final void LJIIIIZZ(IRoom iRoom, int i, Function1<? super C12M5<IGetUserWaitingRankResult>, Unit> function1, Function1<? super Throwable, Unit> function12) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CompositeDisposable compositeDisposable = this.f5861t;
        if (compositeDisposable != null) {
            Single<C12M5<IGetUserWaitingRankResult>> userWaitingRankPosition = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).getUserWaitingRankPosition(iRoom.getRoomId(), iRoom.getRoomId(), i, 2);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(userWaitingRankPosition.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS34S0100100_5(function1, (Function1<? super C12M5<IGetUserWaitingRankResult>, Unit>) jCurrentTimeMillis, 26), 57), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(function12, (Function1<? super Throwable, Unit>) jCurrentTimeMillis, 7), 57)), compositeDisposable);
        }
    }

    public final void LJIILLIIL(IRoom room, List onlineUserList, int i, int i2, String functionType, C0CBT linkmicParams, HashMap enterParams, boolean z2) throws JSONException {
        WRDSManager value;
        View contentView;
        long roomId;
        C1762306oU c1762306oU;
        IImageModel cover;
        LiveFloatView floatView;
        InterfaceC1702406ep<WRDSManager> interfaceC1702406epGa;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(onlineUserList, "onlineUserList");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        Intrinsics.checkNotNullParameter(linkmicParams, "linkmicParams");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        if (y.a) {
            LJIIJJI("show_float_window_when_app_in_bg");
            return;
        }
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        C1762306oU c1762306oU2 = new C1762306oU(applicationLIZ, this);
        LiveFloatWindowManager.Builder builderWith = LiveFloatWindowManager.with(C442650HHg.LIZ());
        builderWith.setView(c1762306oU2);
        builderWith.setWidth(C1621630sBy.LIZJ(100.0f));
        builderWith.setHeight(C1621630sBy.LIZJ(100.0f));
        builderWith.setTag(this.x);
        builderWith.setMoveType(3);
        builderWith.setMargin(C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(12.0f));
        builderWith.setMoveStyle(300L, new AccelerateDecelerateInterpolator());
        builderWith.setDesktopShow(true);
        builderWith.setInsideWindow(true);
        builderWith.build();
        this.l = room;
        ArrayList arrayList = (ArrayList) this.f5860m;
        arrayList.clear();
        arrayList.addAll(onlineUserList);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS57S0000000_3(11));
        }
        this.n = i;
        this.o = i2;
        this.p = functionType;
        this.s = linkmicParams;
        this.j = enterParams;
        this.q = z2;
        IMessageManagerProviderService iMessageManagerProviderService = (IMessageManagerProviderService) ServiceManager.LJIIJ(IMessageManagerProviderService.class);
        Application applicationLIZ2 = C442650HHg.LIZ();
        long roomId2 = room.getRoomId();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epGa = c0cipLIZIZ.Ga()) != null) {
            value = interfaceC1702406epGa.getValue();
        } else {
            value = null;
        }
        IMessageManager iMessageManagerConfigFloatWindow = iMessageManagerProviderService.configFloatWindow(applicationLIZ2, roomId2, linkedHashMap, value);
        this.r = iMessageManagerConfigFloatWindow;
        if (iMessageManagerConfigFloatWindow != null) {
            iMessageManagerConfigFloatWindow.startMessage();
        }
        IMessageManager iMessageManager = this.r;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.CONTROL.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.r;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINK_MIC.getKey(), this);
        }
        IMessageManager iMessageManager3 = this.r;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        IMessageManager iMessageManager4 = this.r;
        if (iMessageManager4 != null) {
            iMessageManager4.addMessageListener(MessageType.LINK_MIC_PROFIT.getKey(), this);
        }
        IMessageManager iMessageManager5 = this.r;
        if (iMessageManager5 != null) {
            iMessageManager5.addMessageListener(MessageType.MEMBER.getKey(), this);
        }
        this.f5861t = new CompositeDisposable();
        LiveFloatWindow liveFloatWindowLJI = LJI();
        if (liveFloatWindowLJI != null && (floatView = liveFloatWindowLJI.getFloatView()) != null) {
            contentView = floatView.getContentView();
        } else {
            contentView = null;
        }
        if ((contentView instanceof C1762306oU) && (c1762306oU = (C1762306oU) contentView) != null) {
            List<ILinkPlayerInfoBridge> newOnlineUserList = this.f5860m;
            Intrinsics.checkNotNullParameter(newOnlineUserList, "newOnlineUserList");
            c1762306oU.l = room;
            ArrayList arrayList2 = (ArrayList) c1762306oU.f1223m;
            arrayList2.clear();
            arrayList2.addAll(newOnlineUserList);
            RecyclerView recyclerView = c1762306oU.d;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            ViewGroup viewGroup = c1762306oU.h;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            ViewGroup viewGroup2 = c1762306oU.j;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            ViewGroup viewGroup3 = c1762306oU.e;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            float fLJJI = C1621630sBy.LJJI() / C1621630sBy.LJIL();
            IRoom iRoom = c1762306oU.l;
            if (iRoom != null && (cover = iRoom.getCover()) != null) {
                ImageLoader.LJIIIZ(c1762306oU.b, cover, new LiveBlurProcessor(5, fLJJI, null));
            }
            C1762506oW c1762506oW = c1762306oU.o;
            if (c1762506oW != null) {
                c1762506oW.notifyDataSetChanged();
            }
        }
        if (liveFloatWindowLJI != null) {
            liveFloatWindowLJI.show();
            LiveFloatView floatView2 = liveFloatWindowLJI.getFloatView();
            if (floatView2 != null) {
                floatView2.updatePos(C1621630sBy.LJJI() - C1621630sBy.LIZJ(108.0f), C1621630sBy.LIZJ(C1621630sBy.LJJII() + 44 + 12));
            }
        }
        this.f = true;
        this.e = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("is_apply_reserve", ProfileManager.VERSION);
        map.put("open_source", this.g);
        map.put("is_auto_play", C279740Ar3.LIZIZ(this.q));
        boolean z3 = C0CIL.LIZ;
        C0CIL.LIZLLL(this.n, this.o, this.p, map);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        IRoom iRoom2 = this.l;
        if (iRoom2 != null) {
            roomId = iRoom2.getRoomId();
        } else {
            roomId = 0;
        }
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLILLLL(roomId);
        LJIIIIZZ(room, i, new ALambdaS890S0100000_6(liveFloatWindowLJI, 125), AFLambdaS358S0000000_6.get$arr$(51));
    }
}
