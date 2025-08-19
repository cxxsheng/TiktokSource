package com.bytedance.android.live.liveinteract.floatwindow.onlinewindow;

import X.AbstractC19783912Ly;
import X.C04OI;
import X.C0BST;
import X.C0C58;
import X.C0C7H;
import X.C0C8Z;
import X.C0C9E;
import X.C0CAY;
import X.C0CBI;
import X.C0CBJ;
import X.C0CBT;
import X.C0CBW;
import X.C0CCU;
import X.C0CDJ;
import X.C0CI3;
import X.C0CIJ;
import X.C0CIL;
import X.C0CIM;
import X.C0CIN;
import X.C0CIP;
import X.C0CIQ;
import X.C0CIR;
import X.C0CIT;
import X.C0CIY;
import X.C0CKT;
import X.C0CLP;
import X.C0CLT;
import X.C0PAR;
import X.C0PNU;
import X.C0Q63;
import X.C0Q6W;
import X.C0Q6Z;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C21080117Um;
import X.C279740Ar3;
import X.C289910BHu;
import X.C304610Bq4;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C315290CHk;
import X.C442650HHg;
import X.C641020OyP;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1657506Ug;
import X.InterfaceC1702406ep;
import X.InterfaceC313390CAc;
import X.InterfaceC315430CHy;
import X.InterfaceC315490CIe;
import X.InterfaceC316240CLb;
import X.InterfaceC316300CLh;
import X.InterfaceC316460CLx;
import X.InterfaceC639450Ovs;
import Y.ACListenerS535S0100000_6;
import Y.AComparatorS57S0000000_3;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.app.NotificationManagerCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IXplayInitContent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.floatwindow.common.LinkmicFloatPaidLinkManager;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.RTSVideoWidget;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.RTSVoiceWidget;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatView;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.message.model.ILinkMicAudienceKtvMessageBridge;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IMessageManagerProviderService;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor;
import com.bytedance.android.livesdkapi.floatview.InnerFloatViewTAG;
import com.bytedance.android.livesdkapi.floatview.InnerFloatWindowHelper;
import com.bytedance.android.livesdkapi.service.IMiddlewareInnerLiveFloatWindowService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS14S1101000_6;
import kotlin.jvm.internal.ALambdaS2S1102000_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS3S1000100_5;
import kotlin.jvm.internal.ALambdaS4S1000100_6;
import kotlin.jvm.internal.ALambdaS60S0201000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS9S1100100_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkmicOnlineFloatWindowManager extends C0CIM implements OnMessageListener, InterfaceC1657506Ug, IInnerFloatWindowManager, IInnerFloatWindowSceneInterceptor, InterfaceC315490CIe, InterfaceC316460CLx, InterfaceC316300CLh, C0CCU, InterfaceC315430CHy {
    public static final String W = InnerFloatViewTAG.TAG_LINKMIC_ONLINE_FLOAT.getTag();

    /* renamed from: X, reason: collision with root package name */
    public static final C0CIY f5862X = new C0CIR() { // from class: X.0CIY
    };

    /* renamed from: Y, reason: collision with root package name */
    public static final Lazy<LinkmicOnlineFloatWindowManager> f5863Y = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(BuildConfig.VERSION_CODE));
    public RTSVoiceWidget A;
    public List<C0CI3> B;
    public C315290CHk C;
    public IXplayInitContent D;
    public C0PNU E;
    public final List<IVideoFloatManager.VideoFloatManagerListener> F;
    public long G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f5864J;
    public String K;
    public String L;
    public HashMap<String, String> M;
    public Disposable N;

    /* renamed from: O, reason: collision with root package name */
    public Disposable f5865O;
    public Disposable P;
    public Disposable Q;
    public CompositeDisposable R;
    public boolean S;
    public final long T;
    public long U;
    public final CompositeDisposable V;
    public IMessageManager a;
    public LinkmicFloatPaidLinkManager b;
    public C0CBJ c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public DataCenter l;

    /* renamed from: m, reason: collision with root package name */
    public IRoom f5866m;
    public C0C58 n;
    public ILinkPlayerInfoBridge p;
    public InterfaceC316240CLb q;
    public C0CLP r;
    public C0CBI s;
    public final TransmitHandler u;
    public C0CBI v;
    public C0CDJ w;
    public InterfaceC639450Ovs x;
    public ConcurrentHashMap<String, C0CLT> y;
    public RTSVideoWidget z;
    public final HashMap<String, Boolean> k = new HashMap<>(9);
    public List<ILinkPlayerInfoBridge> o = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public C0CBT f5867t = new C0CAY().LIZ();

    public static final LinkmicOnlineFloatWindowManager LJZL() {
        return C04OI.LIZ();
    }

    @Override // X.C0CIM, X.C0CL2
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // X.C0CIM, X.C0CL2
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // X.InterfaceC316460CLx
    public void Ea() {
    }

    @Override // X.C0CIM, X.C0CL2
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public boolean LJJJJLI() {
        return false;
    }

    @Override // X.C0CIM, X.C0CL2
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public boolean LLJJI() {
        return false;
    }

    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // X.C0CIM, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.C0CIM, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    @Override // X.C0CIM, X.C0CL2
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // X.C0CIM, X.C0CL2
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // X.C0CIM, X.C0CL2
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // X.C0CIM, X.C0CL2
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.C0CIM, X.C0CL2
    public /* bridge */ /* synthetic */ void i4() {
        C0C8Z.LJIJI(this);
    }

    @Override // X.C0CIM, X.C0CL2
    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    @Override // X.C0CIM, X.C0CL2
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.InterfaceC316460CLx
    public void t8() {
    }

    private final boolean LLJLLL() {
        boolean z = C0BST.LIZ;
        return true;
    }

    @Override // X.InterfaceC1657506Ug
    public void LIZIZ() {
        LLLIIIIL();
    }

    public final C0C9E LJLLILLLL() {
        return this.n;
    }

    public final C0PNU LJLLLLLL() {
        return this.E;
    }

    public final C0CBT LLFII() {
        return this.f5867t;
    }

    public final InterfaceC316240CLb LLI() {
        return this.q;
    }

    public final C0CBI LLIFFJFJJ() {
        return this.s;
    }

    public final boolean LLIIII() {
        return this.e;
    }

    public final InterfaceC639450Ovs LLIIIILZ() {
        return this.x;
    }

    public final List<ILinkPlayerInfoBridge> LLIIJLIL() {
        return this.o;
    }

    public final RTSVideoWidget LLILLIZIL() {
        return this.z;
    }

    public final RTSVoiceWidget LLILLL() {
        return this.A;
    }

    public final List<C0CI3> LLILZ() {
        return this.B;
    }

    public final ConcurrentHashMap<String, C0CLT> LLILZLL() {
        return this.y;
    }

    public final C315290CHk LLIZ() {
        return this.C;
    }

    public final C0CDJ LLJILJIL() {
        return this.w;
    }

    public final C0CBI LLJILJILJ() {
        return this.v;
    }

    public final C0CLP LLJJIII() {
        return this.r;
    }

    public final IXplayInitContent LLJJIJIL() {
        return this.D;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor
    public String tag() {
        return W;
    }

    private final void LLZZJLIL() {
        this.V.clear();
    }

    @Override // X.C0CCU
    public void I0() {
        C0CBI c0cbi = this.s;
        if (c0cbi != null) {
            c0cbi.LJJLIIIJ("live end", false);
        }
    }

    public final LiveFloatWindow LLF() {
        return (LiveFloatWindow) LiveFloatWindowManager.get(W);
    }

    public final long LLJILLL() {
        IRoom iRoom = this.f5866m;
        if (iRoom != null) {
            return iRoom.getRoomId();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public boolean LLLLIIL() {
        if (LLF() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public boolean floatWindowIsShowing() {
        LiveFloatWindow liveFloatWindowLLF = LLF();
        if (liveFloatWindowLLF == null || !liveFloatWindowLLF.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1657506Ug
    public void onClick() throws JSONException {
        if (this.f) {
            return;
        }
        this.i = true;
        LLZLLIL();
        LJLJL();
    }

    private final void LJLJJLL() {
        if (!C0Q6W.LJJLIIIJL()) {
            return;
        }
        ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).stopMultiLinkNotification();
    }

    private final void LLJJLIIIJLLLLLLLZ() {
        C0CBI c0cbi = this.s;
        if (c0cbi == null) {
            return;
        }
        if (this.z == null) {
            this.z = new RTSVideoWidget(c0cbi, null, this);
        }
        RTSVideoWidget rTSVideoWidget = this.z;
        if (rTSVideoWidget != null) {
            rTSVideoWidget.onCreate();
        }
    }

    private final void LLJL() {
        if (this.A == null) {
            this.A = new RTSVoiceWidget(this.v, null, this);
        }
        RTSVoiceWidget rTSVoiceWidget = this.A;
        if (rTSVoiceWidget != null) {
            rTSVoiceWidget.onCreate();
        }
    }

    public final void LJJIJ() {
        QmiHandler.removeCallbacksAndMessages2(this.u, null);
        this.s = null;
        this.q = null;
        this.r = null;
        this.v = null;
        this.w = null;
        this.x = null;
    }

    public final void LLLJIL() throws JSONException {
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJLIIL(13, "onRealDismissFromViewStateListener");
        LLLLIILLL("call onRealDismissFromViewStateListener");
        LLZZJLIL();
        this.S = false;
    }

    public final void LLLLII() throws JSONException {
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJLIIL(12, "onRealHideFromViewStateListener");
        LLLLIILLL("call onRealHideFromViewStateListener");
    }

    public final void LLLLIIIILLL() throws JSONException {
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJLIIL(11, "onRealShowFromViewStateListener");
        LLLLIILLL("call onRealShowFromViewStateListener");
        if (!this.S) {
            this.S = true;
            LLZZ();
        }
    }

    public void reset() {
        this.d = false;
        this.f = false;
        this.g = false;
        this.h = false;
        if (!f5862X.a) {
            this.i = false;
        }
        this.G = 0L;
        this.K = "popup";
        this.L = "auto";
    }

    public final void LIZJ() {
        LiveFloatView floatView;
        LiveFloatWindow liveFloatWindowLLF = LLF();
        if (liveFloatWindowLLF != null && (floatView = liveFloatWindowLLF.getFloatView()) != null) {
            floatView.updatePos(C1621630sBy.LJJIFFI() - C1621630sBy.LIZJ(108.0f), C1621630sBy.LIZJ(C1621630sBy.LJJII() + 44 + 12));
        }
    }

    @Override // X.InterfaceC315430CHy
    public void LJIIL() throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        boolean zLIZ = C0Q63.LIZ();
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJZI(1, zLIZ, null, "kick_out_self_by_rts");
        LLLLIILLL("call onKickOutSelfByRTS");
        if (C0Q63.LIZ()) {
            LJLJI(0, Boolean.FALSE);
        }
    }

    public final void LLLLIILL() {
        String str;
        String str2;
        C0CIT c0cit = new C0CIT(true);
        HashMap<String, String> map = this.M;
        String str3 = "";
        if (map == null || (str = map.get("enter_from_merge")) == null) {
            str = "";
        }
        c0cit.LIZIZ = str;
        HashMap<String, String> map2 = this.M;
        if (map2 != null && (str2 = map2.get("enter_method")) != null) {
            str3 = str2;
        }
        c0cit.LIZJ = str3;
        IMiddlewareInnerLiveFloatWindowService iMiddlewareInnerLiveFloatWindowService = (IMiddlewareInnerLiveFloatWindowService) ServiceManager.getService(IMiddlewareInnerLiveFloatWindowService.class);
        if (iMiddlewareInnerLiveFloatWindowService != null) {
            iMiddlewareInnerLiveFloatWindowService.showLiveSteamFloatWindow(this.f5866m, c0cit);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor
    public boolean canShow() {
        Integer num;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && room.getValue() != null && C0CBW.LIZJ() && (num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1657506Ug
    public void close() {
        Activity currentActivity = ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).getCurrentActivity();
        if (currentActivity != null) {
            LiveDialog.Builder builder = new LiveDialog.Builder(currentActivity, 4);
            builder.LJFF(R.string.__res_0x7f119bc2);
            builder.LIZIZ(0, R.string.__res_0x7f119b0a, new ACListenerS535S0100000_6(this, 19));
            builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0CIa
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.LJII();
        }
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public void hideFloatWindow() throws JSONException {
        LiveFloatWindow liveFloatWindowLLF = LLF();
        if (liveFloatWindowLLF != null && liveFloatWindowLLF.isShowing()) {
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJJLIIL(3, "hideFloatWindow");
            LLLLIILLL("call hideFloatWindow");
            LiveFloatWindow liveFloatWindowLLF2 = LLF();
            if (liveFloatWindowLLF2 != null) {
                liveFloatWindowLLF2.hide();
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public void showFloatWindow() throws JSONException {
        LiveFloatWindow liveFloatWindowLLF = LLF();
        if (liveFloatWindowLLF != null && !liveFloatWindowLLF.isShowing()) {
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJJLIIL(2, "showFloatWindow");
            LLLLIILLL("call showFloatWindow");
            LiveFloatWindow liveFloatWindowLLF2 = LLF();
            if (liveFloatWindowLLF2 != null) {
                liveFloatWindowLLF2.show();
            }
            this.f5867t = new C0CAY().LIZ();
        }
    }

    public LinkmicOnlineFloatWindowManager() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LinkmicOnlineFloatWindowManager_<init>_mRtcHandler");
        this.u = transmitHandler;
        this.y = new ConcurrentHashMap<>();
        this.B = new ArrayList();
        this.F = new ArrayList();
        this.f5864J = "live";
        this.K = "popup";
        this.L = "auto";
        this.T = 5L;
        this.U = 20L;
        this.V = new CompositeDisposable();
    }

    private final void LJLILLLLZI() throws JSONException {
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJLIIL(1, "createFloatWindow");
        LLLLIILLL("call createFloatWindow");
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        C0CIJ c0cij = new C0CIJ(applicationLIZ, this);
        LiveFloatWindowManager.Builder builderWith = LiveFloatWindowManager.with(C442650HHg.LIZ());
        builderWith.setView(c0cij);
        builderWith.setWidth(C1621630sBy.LIZJ(100.0f));
        builderWith.setHeight(C1621630sBy.LIZJ(100.0f));
        builderWith.setTag(W);
        builderWith.setMoveType(3);
        builderWith.setMargin(C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(12.0f));
        builderWith.setMoveStyle(300L, new AccelerateDecelerateInterpolator());
        builderWith.setDesktopShow(true);
        builderWith.setInsideWindow(true);
        builderWith.setViewStateListener(new DummyViewStateListener() { // from class: X.0CIX
            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onDismiss() throws JSONException {
                this.LIZ.LLLJIL();
                super.onDismiss();
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onHide() throws JSONException {
                this.LIZ.LLLLII();
                super.onHide();
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onShow() throws JSONException {
                this.LIZ.LLLLIIIILLL();
                InnerFloatWindowHelper.LIZ(this.LIZ.F, InnerFloatWindowHelper.ActionType.SHOW, false);
            }
        });
        builderWith.build();
    }

    private final void LLLII() {
        Long lValueOf;
        HashMap map = new HashMap();
        map.put("is_link_reserve", ProfileManager.VERSION);
        map.put("is_auto_play", C279740Ar3.LIZIZ(this.j));
        boolean z = C0CIL.LIZ;
        C0CIL.LIZJ(this.H, this.I, System.currentTimeMillis() - this.G, this.f5864J, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call logLiveDuration, roomId = ");
        IRoom iRoom = this.f5866m;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LLLLIILLL(StringBuilderCache.release(sb));
    }

    private final void LLLIIIIL() {
        String str;
        Long lValueOf;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.p;
        boolean z = false;
        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getSilenceStatus() > 0) {
            z = true;
        }
        HashMap map = new HashMap();
        map.put("is_link_reserve", ProfileManager.VERSION);
        if (z) {
            str = "off";
        } else {
            str = "on";
        }
        map.put("mic_status", str);
        map.put("is_auto_play", C279740Ar3.LIZIZ(this.j));
        boolean z2 = C0CIL.LIZ;
        C0CIL.LIZIZ(this.H, this.I, this.f5864J, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call logOnFinishShow, roomId = ");
        IRoom iRoom = this.f5866m;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LLLLIILLL(StringBuilderCache.release(sb));
    }

    private final void LLLIIL() throws JSONException {
        long roomId;
        Long lValueOf;
        HashMap map = new HashMap();
        map.put("is_link_reserve", ProfileManager.VERSION);
        map.put("open_source", this.K);
        map.put("is_auto_play", C279740Ar3.LIZIZ(this.j));
        boolean z = C0CIL.LIZ;
        C0CIL.LIZLLL(this.H, this.I, this.f5864J, map);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        IRoom iRoom = this.f5866m;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLILLLL(roomId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call logOnShow, roomId = ");
        IRoom iRoom2 = this.f5866m;
        if (iRoom2 != null) {
            lValueOf = Long.valueOf(iRoom2.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LLLLIILLL(StringBuilderCache.release(sb));
    }

    public void LJ() {
        LLLLLIL(3, "LinkMicOnlineFloatWindow, afterFloatWindowClose");
        RTSVideoWidget rTSVideoWidget = this.z;
        if (rTSVideoWidget != null) {
            rTSVideoWidget.onDestroy();
        }
        this.z = null;
        RTSVoiceWidget rTSVoiceWidget = this.A;
        if (rTSVoiceWidget != null) {
            rTSVoiceWidget.onDestroy();
        }
        this.A = null;
        QmiHandler.removeCallbacksAndMessages2(this.u, null);
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.release();
        }
        C0CBJ c0cbj = this.c;
        if (c0cbj != null) {
            c0cbj.f.clear();
        }
        LinkmicFloatPaidLinkManager linkmicFloatPaidLinkManager = this.b;
        if (linkmicFloatPaidLinkManager != null) {
            linkmicFloatPaidLinkManager.LIZLLL.remove(this);
        }
        LinkmicFloatPaidLinkManager linkmicFloatPaidLinkManager2 = this.b;
        if (linkmicFloatPaidLinkManager2 != null) {
            Disposable disposable = linkmicFloatPaidLinkManager2.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            linkmicFloatPaidLinkManager2.LIZLLL.clear();
        }
        CompositeDisposable compositeDisposable = this.R;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        Disposable disposable2 = this.f5865O;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.N;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        Disposable disposable4 = this.P;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        reset();
    }

    public final void LLLLJI() {
        DataCenter dataCenter = this.l;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(4));
        }
        C0CBI c0cbi = this.s;
        if (c0cbi != null) {
            c0cbi.LLD();
        }
        C0CBI c0cbi2 = this.s;
        if (c0cbi2 != null) {
            c0cbi2.onDestroy();
        }
        InterfaceC316240CLb interfaceC316240CLb = this.q;
        if (interfaceC316240CLb != null) {
            interfaceC316240CLb.release();
        }
        C0CBI c0cbi3 = this.v;
        if (c0cbi3 != null) {
            c0cbi3.LLD();
        }
        C0CBI c0cbi4 = this.v;
        if (c0cbi4 != null) {
            c0cbi4.onDestroy();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.x;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.release();
        }
        this.y.clear();
        C0CDJ c0cdj = this.w;
        if (c0cdj != null) {
            c0cdj.K1();
        }
        LJJIJ();
        C0C58.LJIIL().LJIILJJIL();
        C0C7H.LJIIJ().LJIILLIIL();
    }

    public final void LLZZ() {
        if (!C0Q6Z.LIZJ().supportAudienceCheckLinker()) {
            return;
        }
        LLLLL("small_window");
        Observable<Long> observableTimer = Observable.timer(Math.max(this.U, this.T), TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.V.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 129), 62)));
    }

    private final void LLLLJ() {
        long roomId;
        WRDSManager value;
        InterfaceC1702406ep<WRDSManager> interfaceC1702406epGa;
        IMessageManagerProviderService iMessageManagerProviderService = (IMessageManagerProviderService) ServiceManager.LJIIJ(IMessageManagerProviderService.class);
        Application applicationLIZ = C442650HHg.LIZ();
        IRoom iRoom = this.f5866m;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epGa = c0cipLIZIZ.Ga()) != null) {
            value = interfaceC1702406epGa.getValue();
        } else {
            value = null;
        }
        IMessageManager iMessageManagerConfigFloatWindow = iMessageManagerProviderService.configFloatWindow(applicationLIZ, roomId, linkedHashMap, value);
        this.a = iMessageManagerConfigFloatWindow;
        if (iMessageManagerConfigFloatWindow != null) {
            iMessageManagerConfigFloatWindow.startMessage();
        }
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.a;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        IMessageManager iMessageManager3 = this.a;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.LINK_MIC_PROFIT.getKey(), this);
        }
        IMessageManager iMessageManager4 = this.a;
        if (iMessageManager4 != null) {
            iMessageManager4.addMessageListener(MessageType.MEMBER.getKey(), this);
        }
        IMessageManager iMessageManager5 = this.a;
        if (iMessageManager5 != null) {
            iMessageManager5.addMessageListener(MessageType.CONTROL.getKey(), this);
        }
        IMessageManager iMessageManager6 = this.a;
        if (iMessageManager6 != null) {
            iMessageManager6.addMessageListener(MessageType.LINK_GUEST_BATTLE_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager7 = this.a;
        if (iMessageManager7 != null) {
            iMessageManager7.addMessageListener(MessageType.KTV_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager8 = this.a;
        if (iMessageManager8 != null) {
            iMessageManager8.addMessageListener(MessageType.LINK_TEAM_FIGHT_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager9 = this.a;
        if (iMessageManager9 != null) {
            iMessageManager9.addMessageListener(MessageType.LINK_MIC_AUDIENCE_KTV_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager10 = this.a;
        if (iMessageManager10 != null) {
            iMessageManager10.addMessageListener(MessageType.LINK_MIC_ORDER_SING_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager11 = this.a;
        if (iMessageManager11 != null) {
            iMessageManager11.addMessageListener(MessageType.THEMED_COMPETITION_MESSAGE.getKey(), this);
        }
    }

    private final void LLZLLIL() {
        IRoom iRoom;
        if (((Boolean) C0Q6W.e3.getValue(null, C0Q6W.LIZ[443])).booleanValue() && (iRoom = this.f5866m) != null) {
            long id = iRoom.getId();
            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LJIIJJI;
            if (Intrinsics.areEqual(pluginProperty.LIZ(), Boolean.FALSE)) {
                PluginProperty<Long> pluginProperty2 = LiveInfraPluginProperties.LIVE_LINK_MIC_FLOAT_WINDOW_ENTER_ROOM_ID;
                Long lLIZ = pluginProperty2.LIZ();
                if (lLIZ != null && lLIZ.longValue() == id) {
                    PluginProperty<Integer> pluginProperty3 = LiveInfraPluginProperties.LIVE_LINK_MIC_FLOAT_WINDOW_ENTER_ROOM_COUNT;
                    Integer numLIZ = pluginProperty3.LIZ();
                    if (numLIZ != null && numLIZ.intValue() == 1) {
                        this.d = true;
                        C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                    }
                    if (pluginProperty3.LIZ().intValue() < 2) {
                        C289910BHu.LJ(pluginProperty3, Integer.valueOf(pluginProperty3.LIZ().intValue() + 1));
                        return;
                    }
                    return;
                }
                PluginProperty<Integer> pluginProperty4 = LiveInfraPluginProperties.LIVE_LINK_MIC_FLOAT_WINDOW_ENTER_ROOM_COUNT;
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, 1);
                C289910BHu.LJ(pluginProperty2, Long.valueOf(id));
            }
        }
    }

    public void LJIJJLI() {
        C0CIJ c0cij;
        LiveFloatView floatView;
        if (this.f5866m != null && this.n != null) {
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
            if (iMiddlewareHostBusiness != null) {
                iMiddlewareHostBusiness.setLinkMicFloatWindowState(true);
            }
            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LIVE_LINK_MIC_FLOAT_WINDOW_OPEN;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            this.e = true;
            this.f = false;
            this.R = new CompositeDisposable();
            this.G = System.currentTimeMillis();
            LiveFloatWindow liveFloatWindowLLF = LLF();
            View contentView = null;
            if (liveFloatWindowLLF != null && (floatView = liveFloatWindowLLF.getFloatView()) != null) {
                contentView = floatView.getContentView();
            }
            if ((contentView instanceof C0CIJ) && (c0cij = (C0CIJ) contentView) != null) {
                c0cij.setInitState(this.f5866m);
            }
            LLLLJ();
            C0CBJ c0cbj = new C0CBJ(this.f5866m, this, this.a);
            this.c = c0cbj;
            IMessageManager iMessageManager = c0cbj.a;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.LINK_MIC.getKey(), c0cbj);
            }
            IMessageManager iMessageManager2 = c0cbj.a;
            if (iMessageManager2 != null) {
                iMessageManager2.addMessageListener(MessageType.CONTROL.getKey(), c0cbj);
            }
            IMessageManager iMessageManager3 = c0cbj.a;
            if (iMessageManager3 != null) {
                iMessageManager3.addMessageListener(MessageType.LINKER.getKey(), c0cbj);
            }
            LinkmicFloatPaidLinkManager linkmicFloatPaidLinkManager = new LinkmicFloatPaidLinkManager();
            this.b = linkmicFloatPaidLinkManager;
            linkmicFloatPaidLinkManager.LIZ();
            LinkmicFloatPaidLinkManager linkmicFloatPaidLinkManager2 = this.b;
            if (linkmicFloatPaidLinkManager2 != null) {
                linkmicFloatPaidLinkManager2.LIZLLL.add(this);
            }
        }
    }

    public final void LLLIILIL() throws JSONException {
        long id;
        c(true);
        C0CIQ c0ciq = new C0CIQ();
        c0ciq.LJIIIIZZ = 100101;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        c0ciq.LJ = currentUserIdStr;
        c0ciq.LJI = C0C58.LJIIL().LJFF;
        c0ciq.LIZIZ = "0";
        c0ciq.LIZJ = "0";
        c0ciq.LIZLLL = "0";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSignalV1 onEnterBackground ");
        sb.append("");
        ALogger.w("LinkmicOnlineFloatWindowManager", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJJIL(100101);
        CompositeDisposable compositeDisposable = this.R;
        if (compositeDisposable != null) {
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            IRoom iRoom = this.f5866m;
            if (iRoom != null) {
                id = iRoom.getId();
            } else {
                id = 0;
            }
            compositeDisposable.add(linkApi.sendSignalV1(id, GsonProtectorUtils.toJson(GsonHelper.get(), c0ciq), null, null, "").subscribeOn(Schedulers.io()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, c0ciq, 12), 62), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, c0ciq, 13), 62)));
        }
    }

    public final void LLLIL() throws JSONException {
        long id;
        c(false);
        if ((LLJJIII() != null || this.v != null) && this.i) {
            this.i = false;
            LJLJL();
        }
        C0CIQ c0ciq = new C0CIQ();
        c0ciq.LJIIIIZZ = 100102;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        c0ciq.LJ = currentUserIdStr;
        c0ciq.LJI = C0C58.LJIIL().LJFF;
        c0ciq.LIZIZ = "0";
        c0ciq.LIZJ = "0";
        c0ciq.LIZLLL = "0";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSignalV1 onEnterForeground ");
        sb.append("");
        ALogger.w("LinkmicOnlineFloatWindowManager", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJJIL(100102);
        CompositeDisposable compositeDisposable = this.R;
        if (compositeDisposable != null) {
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            IRoom iRoom = this.f5866m;
            if (iRoom != null) {
                id = iRoom.getId();
            } else {
                id = 0;
            }
            Observable<AbstractC19783912Ly> observable = linkApi.sendSignalV1(id, GsonProtectorUtils.toJson(GsonHelper.get(), c0ciq), null, null, "").toObservable();
            Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
            compositeDisposable.add(RxCompatKt.LIZJ(observable, new C21080117Um(5, PageSessionHandleDelay.DEFAULT)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, c0ciq, 14), 62), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, c0ciq, 15), 62)));
        }
    }

    public final void LJLJL() throws JSONException {
        IRoom iRoom;
        String str;
        String str2;
        String str3;
        if (f5862X.a) {
            return;
        }
        Activity topActivity = ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).getTopActivity();
        if (topActivity != null && (iRoom = this.f5866m) != null) {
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
            jSONObject.put("is_link_reserve", ProfileManager.VERSION);
            jSONObject.put("trigger_scene", "connection");
            jSONObject.put("initial_page", MiPushMessage.KEY_CONTENT);
            jSONObject.put("return_windows_type", "in");
            jSONObject.put("is_mini_auto_play", C279740Ar3.LIZIZ(this.j));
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
            HashMap<String, String> map = this.M;
            String str5 = null;
            if (map != null) {
                str = map.get("enter_from_merge");
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("&enter_method=");
            HashMap<String, String> map2 = this.M;
            if (map2 != null) {
                str2 = map2.get("enter_method");
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append("&action_type=");
            HashMap<String, String> map3 = this.M;
            if (map3 != null) {
                str5 = map3.get("action_type");
            }
            sb.append(str5);
            sb.append("&link_mic_float_hint=");
            if (this.d) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            sb.append(str3);
            sb.append("&is_mini_window=1&extra_params=");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            String strRelease = StringBuilderCache.release(sb);
            IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
            if (liveService != null) {
                liveService.handleSchema(topActivity, Uri.parse(strRelease));
            }
        }
        HashMap map4 = new HashMap();
        map4.put("is_link_reserve", ProfileManager.VERSION);
        map4.put("is_auto_play", C279740Ar3.LIZIZ(this.j));
        boolean z = C0CIL.LIZ;
        C0CIL.LJFF(this.H, this.I, this.f5864J, "click", map4);
    }

    public final void LLLLLJIL(DataCenter dataCenter) {
        this.l = dataCenter;
    }

    public final void LLLLLL(C0PNU c0pnu) {
        this.E = c0pnu;
    }

    public final void LLLLLLZZ(boolean z) {
        this.e = z;
    }

    public final void LLLLLZIL(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.x = interfaceC639450Ovs;
    }

    public final void LLLLZI(RTSVideoWidget rTSVideoWidget) {
        this.z = rTSVideoWidget;
    }

    public final void LLLLZIL(RTSVoiceWidget rTSVoiceWidget) {
        this.A = rTSVoiceWidget;
    }

    public final void LLLZI(C315290CHk c315290CHk) {
        this.C = c315290CHk;
    }

    public final void LLLZIIL(C0CDJ c0cdj) {
        this.w = c0cdj;
    }

    public final void LLLZIL(C0CBI c0cbi) {
        this.v = c0cbi;
    }

    public final void LLZLL(IXplayInitContent iXplayInitContent) {
        this.D = iXplayInitContent;
    }

    public final void LLLLLLLLL(C0CBT params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f5867t = params;
    }

    public final void LLLLZ(List<ILinkPlayerInfoBridge> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.o = list;
    }

    public final void LLLLZLL(List<C0CI3> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.B = list;
    }

    public final void LLLZ(ConcurrentHashMap<String, C0CLT> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        this.y = concurrentHashMap;
    }

    public final void LLZ(C0CBI c0cbi) {
        this.s = c0cbi;
        LLJJLIIIJLLLLLLLZ();
    }

    public final void LLLLLLLLLL(InterfaceC316240CLb interfaceC316240CLb) {
        InterfaceC313390CAc interfaceC313390CAc;
        this.q = interfaceC316240CLb;
        if ((interfaceC316240CLb instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb) != null) {
            interfaceC313390CAc.switchCamera(false);
        }
    }

    public final void LLLZLZ(Map<String, C0CLT> remoteViewMap) {
        Intrinsics.checkNotNullParameter(remoteViewMap, "remoteViewMap");
        this.y.putAll(remoteViewMap);
    }

    private final boolean LJJIII(boolean z) {
        if (((Boolean) C0Q6W.w3.getValue(null, C0Q6W.LIZ[461])).booleanValue() && z) {
            return true;
        }
        return false;
    }

    private final void LLLLIILLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("link_online_float_window, content = ");
        sb.append(str);
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
    }

    private final void LLLLLJLJLL(List<ILinkPlayerInfoBridge> list) {
        C0CIJ c0cij;
        LiveFloatView floatView;
        LiveFloatWindow liveFloatWindowLLF = LLF();
        View contentView = null;
        if (liveFloatWindowLLF != null && (floatView = liveFloatWindowLLF.getFloatView()) != null) {
            contentView = floatView.getContentView();
        }
        if ((contentView instanceof C0CIJ) && (c0cij = (C0CIJ) contentView) != null) {
            c0cij.setGuestListWithDiffUpdate(list);
        }
    }

    private final void a(List<? extends ILinkPlayerInfoBridge> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (C309430Bxq.LJJ((ILinkPlayerInfoBridge) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
        if (iLinkPlayerInfoBridge != null) {
            this.p = iLinkPlayerInfoBridge;
        }
    }

    public final boolean LLJLILLLLZIIL(long j) {
        IRoom iRoom = this.f5866m;
        if (iRoom != null && j == iRoom.getRoomId()) {
            return true;
        }
        if (floatWindowIsShowing()) {
            ToastUtil.centerToast(R.string.__res_0x7f119bbb);
        }
        return false;
    }

    public final void LLZL(C0CBI c0cbi) {
        this.v = c0cbi;
        LLJL();
        if (c0cbi != null) {
            c0cbi.LJJIFFI(this);
        }
        LLLLLIL(2, "LinkMicOnlineFloatWindow, setVoiceRtc");
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public void addVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        if (videoFloatManagerListener != null && !((ArrayList) this.F).contains(videoFloatManagerListener)) {
            ((ArrayList) this.F).add(videoFloatManagerListener);
        }
    }

    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public void onUserJoined(String linkId) {
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        super.onUserJoined(linkId);
        this.B.add(new C0CI3(linkId, false, false, 1));
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public void removeVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        if (videoFloatManagerListener != null && ((ArrayList) this.F).contains(videoFloatManagerListener)) {
            ((ArrayList) this.F).remove(videoFloatManagerListener);
        }
    }

    private final LinkSecurityApi.AudioCaptureType LJLJLLL(boolean z) {
        if (z) {
            C0CBI c0cbi = this.v;
            if (c0cbi != null) {
                if (c0cbi.LJZ()) {
                    return LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_NONE;
                }
                return LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_ING;
            }
        } else {
            C0CBI c0cbi2 = this.s;
            if (c0cbi2 != null) {
                if (c0cbi2.LJZ()) {
                    return LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_NONE;
                }
                return LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_ING;
            }
        }
        return LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_UNKNOWN;
    }

    private final String LLJJIJI(boolean z) {
        Client client;
        C641020OyP config;
        String str;
        Client client2;
        C641020OyP config2;
        String str2;
        if (z) {
            C0CBI c0cbi = this.v;
            if (c0cbi == null || (client2 = c0cbi.getClient()) == null || (config2 = client2.getConfig()) == null || (str2 = config2.LIZLLL) == null) {
                return "";
            }
            return str2;
        }
        C0CBI c0cbi2 = this.s;
        if (c0cbi2 != null && (client = c0cbi2.getClient()) != null && (config = client.getConfig()) != null && (str = config.LIZLLL) != null) {
            return str;
        }
        return "";
    }

    private final void LLJJL(ILinkMicAudienceKtvMessageBridge iLinkMicAudienceKtvMessageBridge) {
        LinkMicAudienceKtvMessage.ListInfo listInfo;
        KtvMusic ktvMusic;
        List<LinkMicAudienceKtvMessage.ListInfo> musicInfoList = iLinkMicAudienceKtvMessageBridge.getMusicInfoList();
        if (musicInfoList != null && (listInfo = (LinkMicAudienceKtvMessage.ListInfo) CollectionsKt___CollectionsKt.getOrNull(musicInfoList, 0)) != null && (ktvMusic = listInfo.mMusic) != null && ktvMusic.LJJIJ(C309430Bxq.LJJJJZI())) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119bbf);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            LJI(strLJJIII);
        }
    }

    private final void b(int i) {
        Object next;
        Iterator<T> it = this.o.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (C309430Bxq.LJJ((ILinkPlayerInfoBridge) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
        if (iLinkPlayerInfoBridge != null) {
            iLinkPlayerInfoBridge.setSilenceStatus(i);
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.p;
        if (iLinkPlayerInfoBridge2 != null) {
            iLinkPlayerInfoBridge2.setSilenceStatus(i);
        }
    }

    private final void updateMultiLinkNotificationStatus(boolean z) {
        if (C0Q6W.LJJLIIIJL() && LLJLLL() && NotificationManagerCompat.from(C442650HHg.LIZ()).areNotificationsEnabled()) {
            ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).updateMultiLinkNotificationStatus(z);
        }
    }

    public final void LJI(String displayContent) {
        Intrinsics.checkNotNullParameter(displayContent, "displayContent");
        this.i = true;
        this.f5865O = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(5 + 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS14S1101000_6(this, 5, displayContent, 0), 62));
    }

    public final void LLLZZ(C0CLP c0clp) {
        this.r = c0clp;
        if (c0clp != null) {
            c0clp.LJFF = this.q;
            C0CBI c0cbi = this.s;
            if (c0cbi != null) {
                c0cbi.LJJI(c0clp, null);
            }
            C0CBI c0cbi2 = this.s;
            if (c0cbi2 != null) {
                c0cbi2.LJJIFFI(this);
            }
            C0CBI c0cbi3 = this.s;
            if (c0cbi3 != null) {
                c0cbi3.LJJL(true);
            }
            C0CBI c0cbi4 = this.s;
            if (c0cbi4 != null) {
                c0cbi4.LIZJ(false);
            }
            LLLLLIL(2, "LinkMicOnlineFloatWindow, setRtcData");
        }
    }

    @Override // X.C0CCU
    public void onSilenceSuccess(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (Intrinsics.areEqual(toUserId, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            LLZZLLIL(false, "silence success");
        }
    }

    @Override // X.C0CCU
    public void onUnSilenceSuccess(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (Intrinsics.areEqual(toUserId, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            LLZZLLIL(true, "unSilence success");
        }
    }

    private final void LLLIIII(boolean z) {
        String str;
        Long lValueOf;
        if (this.i) {
            return;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.p;
        boolean z2 = false;
        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getSilenceStatus() > 0) {
            z2 = true;
        }
        HashMap map = new HashMap();
        String str2 = ProfileManager.VERSION;
        map.put("is_link_reserve", ProfileManager.VERSION);
        if (!z) {
            str2 = "0";
        }
        map.put("is_auto_close", str2);
        map.put("is_auto_play", C279740Ar3.LIZIZ(this.j));
        if (z2) {
            str = "off";
        } else {
            str = "on";
        }
        map.put("mic_status", str);
        boolean z3 = C0CIL.LIZ;
        C0CIL.LIZIZ(this.H, this.I, this.f5864J, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call logOnClose, roomId = ");
        IRoom iRoom = this.f5866m;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LLLLIILLL(StringBuilderCache.release(sb));
    }

    @Override // X.C0CCU
    public void LJIL(int i) {
        C0CIJ c0cij;
        LiveFloatView floatView;
        C0CIJ c0cij2;
        LiveFloatView floatView2;
        View contentView = null;
        if (i != 0) {
            if (i != 1 && i != 2 && i != 4) {
                return;
            }
            LiveFloatWindow liveFloatWindowLLF = LLF();
            if (liveFloatWindowLLF != null && (floatView2 = liveFloatWindowLLF.getFloatView()) != null) {
                contentView = floatView2.getContentView();
            }
            if ((contentView instanceof C0CIJ) && (c0cij2 = (C0CIJ) contentView) != null) {
                c0cij2.LIZ(true);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("silence message ");
            sb.append(i);
            LLZZLLIL(false, StringBuilderCache.release(sb));
            ToastUtil.centerToast(R.string.__res_0x7f11a27d);
            updateMultiLinkNotificationStatus(false);
            return;
        }
        LiveFloatWindow liveFloatWindowLLF2 = LLF();
        if (liveFloatWindowLLF2 != null && (floatView = liveFloatWindowLLF2.getFloatView()) != null) {
            contentView = floatView.getContentView();
        }
        if ((contentView instanceof C0CIJ) && (c0cij = (C0CIJ) contentView) != null) {
            c0cij.LIZ(false);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("silence message ");
        sb2.append(i);
        LLZZLLIL(true, StringBuilderCache.release(sb2));
        ToastUtil.centerToast(R.string.__res_0x7f11a2a2);
    }

    @Override // X.InterfaceC315490CIe
    public void LJJLI(long j) {
        C0CIJ c0cij;
        LiveFloatView floatView;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.p;
        if (iLinkPlayerInfoBridge != null) {
            LiveFloatWindow liveFloatWindowLLF = LLF();
            View contentView = null;
            if (liveFloatWindowLLF != null && (floatView = liveFloatWindowLLF.getFloatView()) != null) {
                contentView = floatView.getContentView();
            }
            if ((contentView instanceof C0CIJ) && (c0cij = (C0CIJ) contentView) != null) {
                long expectLeaveTime = iLinkPlayerInfoBridge.getExpectLeaveTime();
                long joinChannelTime = iLinkPlayerInfoBridge.getJoinChannelTime();
                if (expectLeaveTime == 0) {
                    View view = c0cij.l;
                    if (view != null) {
                        view.setVisibility(8);
                        return;
                    }
                    return;
                }
                long j2 = (expectLeaveTime - joinChannelTime) * 1000;
                if (j <= 0) {
                    View view2 = c0cij.l;
                    if (view2 == null) {
                        return;
                    }
                    view2.setVisibility(8);
                    return;
                }
                UIUtils.updateLayout(c0cij.l, (int) ((c0cij.getRootView().getWidth() * j) / j2), -3);
                View view3 = c0cij.l;
                if (view3 == null) {
                    return;
                }
                view3.setVisibility(0);
            }
        }
    }

    public final void LLJJJIL(int i) {
        C0CIJ c0cij;
        LiveFloatView floatView;
        View contentView = null;
        if (i == LinkSecurityApi.CheckAudienceLinkersAction.CheckAudienceLinkersAction_Silence.ordinal()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call handleCheckAudienceLinkersAction, action = ");
            sb.append(i);
            LLLLIILLL(StringBuilderCache.release(sb));
            b(2);
            LiveFloatWindow liveFloatWindowLLF = LLF();
            if (liveFloatWindowLLF != null && (floatView = liveFloatWindowLLF.getFloatView()) != null) {
                contentView = floatView.getContentView();
            }
            if ((contentView instanceof C0CIJ) && (c0cij = (C0CIJ) contentView) != null) {
                c0cij.LIZ(true);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("linkFloatWindow check_audience_linkers action=");
            sb2.append(i);
            LLZZLLIL(false, StringBuilderCache.release(sb2));
            return;
        }
        if (i == LinkSecurityApi.CheckAudienceLinkersAction.CheckAudienceLinkersAction_UnSilence.ordinal()) {
            return;
        }
        LinkSecurityApi.CheckAudienceLinkersAction checkAudienceLinkersAction = LinkSecurityApi.CheckAudienceLinkersAction.CheckAudienceLinkersAction_Leave;
        if (i != checkAudienceLinkersAction.ordinal()) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("call handleCheckAudienceLinkersAction, action = ");
        sb3.append(i);
        LLLLIILLL(StringBuilderCache.release(sb3));
        LJLJI(Integer.valueOf(checkAudienceLinkersAction.ordinal()), Boolean.FALSE);
    }

    public final void LLJZIJLIL(String requestSource) {
        long id;
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJIJJ(requestSource);
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        IRoom iRoom = this.f5866m;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        Single<C12M5<ILeaveChannelResponse>> singleLeave = linkApi.leave(id, requestSource);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.Q = singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(requestSource, jCurrentTimeMillis, this, 6), 62), new AConsumerS94S0100000_6((Function1) new ALambdaS4S1000100_6(requestSource, jCurrentTimeMillis, 2), 62));
    }

    private final void LLLLL(String requestSource) throws JSONException {
        boolean zIsLiveTypeAudio;
        long roomId;
        int silenceStatus;
        IRoom iRoom = this.f5866m;
        int linkType = 0;
        if (iRoom != null) {
            zIsLiveTypeAudio = iRoom.isLiveTypeAudio();
        } else {
            zIsLiveTypeAudio = false;
        }
        IRoom iRoom2 = this.f5866m;
        if (iRoom2 != null) {
            roomId = iRoom2.getRoomId();
        } else {
            roomId = 0;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.p;
        if (iLinkPlayerInfoBridge != null) {
            linkType = iLinkPlayerInfoBridge.getLinkType();
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.p;
        if (iLinkPlayerInfoBridge2 != null) {
            silenceStatus = iLinkPlayerInfoBridge2.getSilenceStatus();
        } else {
            silenceStatus = -1;
        }
        LinkSecurityApi.VideoCaptureType videoCaptureType = LinkSecurityApi.VideoCaptureType.VIDEO_CAPTURE_DEVICE_NONE;
        LinkSecurityApi.AudioCaptureType audioCaptureTypeLJLJLLL = LJLJLLL(zIsLiveTypeAudio);
        LinkSecurityApi.FilterReasonID filterReasonID = LinkSecurityApi.FilterReasonID.FilterNone;
        String rtcExtInfo = LLJJIJI(zIsLiveTypeAudio);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int iOrdinal = videoCaptureType.ordinal();
        int iOrdinal2 = audioCaptureTypeLJLJLLL.ordinal();
        int iOrdinal3 = filterReasonID.ordinal();
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id_params", roomId);
        jSONObject.put("link_type_params", linkType);
        jSONObject.put("silence_status_params", silenceStatus);
        jSONObject.put("video_capture_type_params", iOrdinal);
        jSONObject.put("audio_capture_type_params", iOrdinal2);
        jSONObject.put("filter_reason_id_params", iOrdinal3);
        jSONObject.put("rtc_ext_info_params", rtcExtInfo);
        jSONObject.put("request_source_params", requestSource);
        C0CKT.LJIJJ(LinkMonitorData.LinkOnlineFloatWindowStartCheckAudienceLinkers, jSONObject, 0, null, false, 28);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<CheckAudienceLinkersResponse>> singleCheckAudienceLinkers = ((LinkSecurityApi) LiveClient.get().getService(LinkSecurityApi.class)).checkAudienceLinkers(roomId, linkType, silenceStatus, videoCaptureType.ordinal(), audioCaptureTypeLJLJLLL.ordinal(), filterReasonID.ordinal(), rtcExtInfo, requestSource);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.V.add(singleCheckAudienceLinkers.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS9S1100100_5(requestSource, jCurrentTimeMillis, this, 0), 62), new AConsumerS94S0100000_6((Function1) new ALambdaS3S1000100_5(requestSource, jCurrentTimeMillis, 0), 62)));
    }

    private final void c(boolean z) {
        int silenceStatus;
        if (!C0Q6W.LJJLIIIJL() || !this.e) {
            return;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.p;
        if (iLinkPlayerInfoBridge != null) {
            silenceStatus = iLinkPlayerInfoBridge.getSilenceStatus();
        } else {
            silenceStatus = -1;
        }
        if (LLJLLL() && NotificationManagerCompat.from(C442650HHg.LIZ()).areNotificationsEnabled()) {
            if (z) {
                if (silenceStatus == 0) {
                    updateMultiLinkNotificationStatus(true);
                    return;
                }
                return;
            }
            updateMultiLinkNotificationStatus(false);
            return;
        }
        if (silenceStatus == 0) {
            if (!z) {
                return;
            }
            LLZZLLIL(false, "linkFloatWindow onEnterBackground");
            b(3);
            C0CBJ c0cbj = this.c;
            if (c0cbj == null) {
                return;
            }
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            c0cbj.LIZ(1, currentUserIdStr);
            return;
        }
        if (silenceStatus != 3 || z) {
            return;
        }
        LLZZLLIL(true, "linkFloatWindow onEnterForeground");
        b(0);
        C0CBJ c0cbj2 = this.c;
        if (c0cbj2 == null) {
            return;
        }
        String currentUserIdStr2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr2, "getCurrentUserIdStr(...)");
        C0CBJ.LIZIZ(c0cbj2, currentUserIdStr2);
    }

    public final void LLLIZZ(List<? extends ILinkPlayerInfoBridge> newList) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        Intrinsics.checkNotNullParameter(newList, "newList");
        a(newList);
        List<ILinkPlayerInfoBridge> list = this.o;
        list.clear();
        list.addAll(newList);
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS57S0000000_3(12));
        }
        LLLLLJLJLL(this.o);
        LinkmicFloatPaidLinkManager linkmicFloatPaidLinkManager = this.b;
        if (linkmicFloatPaidLinkManager != null && (iLinkPlayerInfoBridge = this.p) != null && C309430Bxq.LJJ(iLinkPlayerInfoBridge)) {
            long expectLeaveTime = iLinkPlayerInfoBridge.getExpectLeaveTime();
            linkmicFloatPaidLinkManager.LIZ = expectLeaveTime;
            if (expectLeaveTime != 0) {
                long j = 1000;
                long jLIZJ = TimeUtil.LIZJ() / j;
                long j2 = (expectLeaveTime - jLIZJ) * j;
                linkmicFloatPaidLinkManager.LIZIZ = j2;
                if (j2 <= 0) {
                    linkmicFloatPaidLinkManager.LIZIZ = 0L;
                }
                Iterator<InterfaceC315490CIe> it = linkmicFloatPaidLinkManager.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LJJLI(linkmicFloatPaidLinkManager.LIZIZ);
                }
                linkmicFloatPaidLinkManager.LIZIZ(Long.valueOf(jLIZJ), false);
            }
        }
        RTSVideoWidget rTSVideoWidget = this.z;
        if (rTSVideoWidget != null) {
            rTSVideoWidget.Ig(this.o);
        }
        RTSVoiceWidget rTSVoiceWidget = this.A;
        if (rTSVoiceWidget != null) {
            rTSVoiceWidget.Ig(this.o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fb A[PHI: r1
      0x01fb: PHI (r1v16 com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge) = 
      (r1v11 com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge)
      (r1v17 com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge)
     binds: [B:154:0x026c, B:123:0x01f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0268 A[PHI: r1 r2
      0x0268: PHI (r1v11 com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge) = 
      (r1v17 com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge)
      (r1v20 com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge)
     binds: [B:123:0x01f9, B:152:0x0262] A[DONT_GENERATE, DONT_INLINE]
      0x0268: PHI (r2v2 java.lang.Integer) = (r2v6 java.lang.Integer), (r2v8 java.lang.Integer) binds: [B:123:0x01f9, B:152:0x0262] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r13) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    private final void LLLLLIL(int i, String str) {
        C0CBI c0cbi = this.s;
        if (c0cbi != null) {
            c0cbi.LJJIJL(i, str);
        }
        C0CBI c0cbi2 = this.v;
        if (c0cbi2 != null) {
            c0cbi2.LJJIJL(i, str);
        }
    }

    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public void LJJI(long j, Exception exc) throws JSONException {
        if (j == RoomStateChangeReason.KICKED_OUT.value()) {
            LLJJJJ(j, exc);
        }
    }

    @Override // X.C0CCU
    public void onUnSilenceFailed(String toUserId, Throwable th) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
    }

    private final void LJJZZIII(String str, int i) {
        this.H = 0;
        this.f = true;
        this.N = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(5 + 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS2S1102000_6(this, 5, str, i, 1), 62));
    }

    private final void LLJJJJ(long j, Exception exc) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        boolean zLIZ = C0Q63.LIZ();
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJJZI((int) j, zLIZ, exc, "kick_out_by_open_api");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("link_online_float_window, handleRTCOpenApiKickOutEvent, code = ");
        sb.append(j);
        sb.append(", exception = ");
        sb.append(exc);
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        if (C0Q63.LIZ()) {
            dismissFloatWindow(0L, "kick_out_by_open_api", true);
        }
    }

    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public void LJIIIIZZ(String interactId, Boolean bool) {
        Object obj;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        super.LJIIIIZZ(interactId, bool);
        Iterator<T> it = this.B.iterator();
        while (true) {
            obj = null;
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C0CI3 c0ci3 = (C0CI3) next;
            if (c0ci3 != null) {
                str = c0ci3.LIZ;
            }
            if (TextUtils.equals(str, interactId)) {
                obj = next;
                break;
            }
        }
        C0CI3 c0ci32 = (C0CI3) obj;
        if (c0ci32 != null && bool != null) {
            c0ci32.LIZJ = bool.booleanValue();
        }
    }

    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public void LJJ(String interactId, Boolean bool) {
        Object obj;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        super.LJJ(interactId, bool);
        Iterator<T> it = this.B.iterator();
        while (true) {
            obj = null;
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C0CI3 c0ci3 = (C0CI3) next;
            if (c0ci3 != null) {
                str = c0ci3.LIZ;
            }
            if (TextUtils.equals(str, interactId)) {
                obj = next;
                break;
            }
        }
        C0CI3 c0ci32 = (C0CI3) obj;
        if (c0ci32 != null && bool != null) {
            c0ci32.LIZLLL = bool.booleanValue();
        }
    }

    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public void LJJIL(String str, long j) {
        String str2;
        super.LJJIL(str, j);
        Iterator<C0CI3> it = this.B.iterator();
        while (it.hasNext()) {
            C0CI3 next = it.next();
            if (next != null) {
                str2 = next.LIZ;
            } else {
                str2 = null;
            }
            if (TextUtils.equals(str2, str)) {
                it.remove();
            }
        }
    }

    @Override // X.C0CCU
    public void onSilenceFailed(String toUserId, Throwable th) throws Resources.NotFoundException {
        View contentView;
        LiveFloatView floatView;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LiveFloatWindow liveFloatWindowLLF = LLF();
        Context context = null;
        if (liveFloatWindowLLF != null && (floatView = liveFloatWindowLLF.getFloatView()) != null) {
            contentView = floatView.getContentView();
        } else {
            contentView = null;
        }
        if ((contentView instanceof C0CIJ) && contentView != null) {
            context = contentView.getContext();
        }
        ExceptionUtils.handleException(context, th, R.string.__res_0x7f11a233);
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor
    public void showFloat(IRoom iRoom, C0CIT floatWindowConfig) {
        String str;
        Intrinsics.checkNotNullParameter(floatWindowConfig, "floatWindowConfig");
        HashMap<String, String> map = floatWindowConfig.LIZLLL;
        if (map != null && (str = map.get("open_source")) != null) {
            this.K = str;
        }
        DataCenter dataCenter = this.l;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_close_room_from_small_window_play", Boolean.TRUE);
        }
        RxBus.LIZJ().LIZ(new LiveEvent(6));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void LLZZLLIL(boolean r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "switchRtcAudio: enable = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", extra = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.LLLLIILLL(r0)
            java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.ktvapi.IKtvService r0 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r0
            boolean r0 = r0.isCurrentUserIsSinger()
            if (r0 == 0) goto L49
            if (r4 != 0) goto L49
            X.0CBI r0 = r3.s
            if (r0 == 0) goto L32
            r0.LJZL(r4, r5)
        L32:
            X.0CBI r0 = r3.v
            if (r0 == 0) goto L39
            r0.LJLZ(r5)
        L39:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r3.l
            if (r2 == 0) goto L48
            r0 = r4 ^ 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "data_self_is_silenced"
            r2.lambda$put$1(r0, r1)
        L48:
            return
        L49:
            X.0CBI r0 = r3.s
            if (r0 == 0) goto L50
            r0.LJJLIIIJ(r5, r4)
        L50:
            if (r4 == 0) goto L32
            X.0CBI r0 = r3.v
            if (r0 == 0) goto L39
            r0.LL(r5)
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager.LLZZLLIL(boolean, java.lang.String):void");
    }

    public final void LJLJI(Integer num, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LLJZIJLIL("small_window_close");
        }
        if (this.g) {
            return;
        }
        this.g = true;
        LLLLJI();
        this.P = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(5 + 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS60S0201000_6(this, 5, num, 0), 62));
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Object next;
        View contentView;
        C0CIJ c0cij;
        LiveFloatView floatView;
        if (strArr != null && zArr != null) {
            int length = strArr.length;
            boolean z = false;
            for (int i = 0; i < length; i++) {
                this.k.put(strArr[i], Boolean.valueOf(zArr[i]));
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.p;
            if (iLinkPlayerInfoBridge != null) {
                ?? AreEqual = Intrinsics.areEqual(this.k.get(String.valueOf(iLinkPlayerInfoBridge.getInteractId())), Boolean.TRUE);
                Iterator<T> it = this.o.iterator();
                while (true) {
                    viewHolderFindViewHolderForAdapterPosition = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (C309430Bxq.LJJ((ILinkPlayerInfoBridge) next)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) next;
                if (iLinkPlayerInfoBridge2 != null && iLinkPlayerInfoBridge2.getTalkState() != AreEqual) {
                    iLinkPlayerInfoBridge2.setTalkState(AreEqual == true ? 1 : 0);
                    LiveFloatWindow liveFloatWindowLLF = LLF();
                    if (liveFloatWindowLLF != null && (floatView = liveFloatWindowLLF.getFloatView()) != null) {
                        contentView = floatView.getContentView();
                    } else {
                        contentView = null;
                    }
                    if ((contentView instanceof C0CIJ) && (c0cij = (C0CIJ) contentView) != null) {
                        if (AreEqual > 0) {
                            z = true;
                        }
                        for (Object obj : c0cij.o) {
                            if (C309430Bxq.LJJ((ILinkPlayerInfoBridge) obj)) {
                                if (obj != null) {
                                    if (c0cij.o.size() >= 4) {
                                        RecyclerView recyclerView = c0cij.d;
                                        if (recyclerView != null) {
                                            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(3);
                                        }
                                    } else {
                                        RecyclerView recyclerView2 = c0cij.d;
                                        if (recyclerView2 != null) {
                                            viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(c0cij.o.size() - 1);
                                        }
                                    }
                                    if (viewHolderFindViewHolderForAdapterPosition instanceof C0CIN) {
                                        ((C0CIN) viewHolderFindViewHolderForAdapterPosition).i2(z);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public void dismissFloatWindow(long j, String str, boolean z) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissFloatWindow, reason: ");
        sb.append(str);
        sb.append(", needResetLinkerState: ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJJLIIL(4, strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("call dismissFloatWindow, reason: ");
        sb2.append(str);
        sb2.append(", needResetLinkerState: ");
        sb2.append(z);
        LLLLIILLL(StringBuilderCache.release(sb2));
        LJLJJLL();
        LLZZJLIL();
        if (TextUtils.equals(str, "call") || TextUtils.equals(str, "teen mode on") || TextUtils.equals(str, "user logout or switch account") || LJJIII(z)) {
            LLJZIJLIL("small_window_close");
            LLLLJI();
        }
        if (TextUtils.equals(str, "enter room")) {
            this.i = true;
        }
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null) {
            iMiddlewareHostBusiness.setLinkMicFloatWindowState(false);
        }
        this.e = false;
        if (TextUtils.equals(this.L, "auto")) {
            LLLIIII(true);
        } else {
            LLLIIII(false);
        }
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LIVE_LINK_MIC_FLOAT_WINDOW_OPEN;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        LLLII();
        LiveFloatWindow liveFloatWindowLLF = LLF();
        if (liveFloatWindowLLF != null) {
            liveFloatWindowLLF.dismiss();
        }
        LJ();
    }

    @Override // X.InterfaceC316300CLh
    public void LJJLJLI(Client client, final int i, long j, final Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.u.post(new Runnable() { // from class: X.0CI0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String[] strArr;
                boolean[] zArr;
                int i2 = i;
                if (i2 != 9) {
                    if (i2 != 202) {
                        if (i2 == 204) {
                            Object obj = params[0];
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
                            Object[] objArr = (Object[]) obj;
                            RTSVideoWidget rTSVideoWidgetLLILLIZIL = this.LLILLIZIL();
                            if (rTSVideoWidgetLLILLIZIL != null) {
                                Object obj2 = objArr[0];
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                String from = (String) obj2;
                                Object obj3 = objArr[1];
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                String message = (String) obj3;
                                Intrinsics.checkNotNullParameter(from, "from");
                                Intrinsics.checkNotNullParameter(message, "message");
                                rTSVideoWidgetLLILLIZIL.d.LLLI(from, message);
                            }
                            RTSVoiceWidget rTSVoiceWidgetLLILLL = this.LLILLL();
                            if (rTSVoiceWidgetLLILLL != null) {
                                Object obj4 = objArr[0];
                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                                String from2 = (String) obj4;
                                Object obj5 = objArr[1];
                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                                String message2 = (String) obj5;
                                Intrinsics.checkNotNullParameter(from2, "from");
                                Intrinsics.checkNotNullParameter(message2, "message");
                                rTSVoiceWidgetLLILLL.d.LLLI(from2, message2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Object obj6 = params[0];
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
                    Object[] objArr2 = (Object[]) obj6;
                    RTSVideoWidget rTSVideoWidgetLLILLIZIL2 = this.LLILLIZIL();
                    if (rTSVideoWidgetLLILLIZIL2 != null) {
                        Object obj7 = objArr2[0];
                        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                        String from3 = (String) obj7;
                        Object obj8 = objArr2[1];
                        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
                        String message3 = (String) obj8;
                        Intrinsics.checkNotNullParameter(from3, "from");
                        Intrinsics.checkNotNullParameter(message3, "message");
                        rTSVideoWidgetLLILLIZIL2.d.LIZ(from3, message3);
                    }
                    RTSVoiceWidget rTSVoiceWidgetLLILLL2 = this.LLILLL();
                    if (rTSVoiceWidgetLLILLL2 == null) {
                        return;
                    }
                    Object obj9 = objArr2[0];
                    Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.String");
                    String from4 = (String) obj9;
                    Object obj10 = objArr2[1];
                    Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.String");
                    String message4 = (String) obj10;
                    Intrinsics.checkNotNullParameter(from4, "from");
                    Intrinsics.checkNotNullParameter(message4, "message");
                    rTSVoiceWidgetLLILLL2.d.LIZ(from4, message4);
                    return;
                }
                Object obj11 = params[0];
                Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Array<kotlin.Any>");
                Object[] objArr3 = (Object[]) obj11;
                LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManager = this;
                Object obj12 = objArr3[0];
                int[] iArr = null;
                if (obj12 instanceof String[]) {
                    strArr = (String[]) obj12;
                } else {
                    strArr = null;
                }
                Object obj13 = objArr3[1];
                if (obj13 instanceof boolean[]) {
                    zArr = (boolean[]) obj13;
                } else {
                    zArr = null;
                }
                Object obj14 = objArr3[2];
                if (obj14 instanceof int[]) {
                    iArr = (int[]) obj14;
                }
                linkmicOnlineFloatWindowManager.LJIIJJI(strArr, zArr, iArr);
            }
        });
    }

    @Override // X.InterfaceC316300CLh
    public void LJJZ(Client client, final int i, final long j, final Exception exc) {
        this.u.post(new Runnable() { // from class: X.0CIU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (i == -3) {
                    this.LJJI(j, exc);
                }
            }
        });
    }

    @Override // X.C0CIM, X.C0CL2, X.C0CL8
    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
        Object obj;
        super.LJIJJ(str, surfaceView, i, i2);
        Iterator<T> it = this.B.iterator();
        while (true) {
            obj = null;
            String str2 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C0CI3 c0ci3 = (C0CI3) next;
            if (c0ci3 != null) {
                str2 = c0ci3.LIZ;
            }
            if (TextUtils.equals(str2, str)) {
                obj = next;
                break;
            }
        }
        C0CI3 c0ci32 = (C0CI3) obj;
        if (c0ci32 != null && surfaceView != null) {
            c0ci32.LIZIZ = surfaceView;
        }
    }

    public final void LLZLLLL(IRoom room, C0C58 dataHolder, List<? extends ILinkPlayerInfoBridge> onlineUserList, int i, int i2, String functionType, HashMap<String, String> enterParams, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(onlineUserList, "onlineUserList");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        this.f5866m = room;
        this.n = dataHolder;
        this.H = i;
        this.I = i2;
        this.f5864J = functionType;
        this.i = false;
        this.M = enterParams;
        this.j = z;
        LJLILLLLZI();
        LJIJJLI();
        a(onlineUserList);
        LiveFloatWindow liveFloatWindowLLF = LLF();
        if (liveFloatWindowLLF != null) {
            liveFloatWindowLLF.show();
        }
        LIZJ();
        LLLIZZ(onlineUserList);
        LLLIIL();
        this.f5867t = new C0CAY().LIZ();
    }
}
