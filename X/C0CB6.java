package X;

import Y.AConsumerS94S0100000_6;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.BlackFrameManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.spatial.SpatialAudioStrategyManager;
import com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget;
import com.bytedance.android.live.liveinteract.utils.CheckLinkIdUtils;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0CB6, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0CB6 extends MultiLinkBaseAnchorLinkWidget<ILinkPlayerInfoBridge> implements C0CDP, InterfaceC645010PBo {
    public boolean A;
    public RtcHandler B;
    public final C0CC5 C;
    public final InterfaceC639450Ovs q;
    public C645020PBp r;
    public final Map<String, Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public C0C8Q f1440t;
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> u;
    public IRoom v;
    public BlackFrameManager w;
    public C0CF7 x;
    public C0C95 y;
    public InterfaceC313580CAv z;

    @Override // X.InterfaceC645010PBo
    public abstract /* synthetic */ List<Integer> A();

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313260C9p
    public void Da(C12M5<? extends IJoinChannelResult> response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // X.InterfaceC645010PBo
    public boolean G8() {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public int Hh() {
        return 8;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJFF() {
    }

    @Override // X.InterfaceC645010PBo
    public abstract /* synthetic */ int LJI();

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJII(long j, Exception exc) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public void Qh(List invitedList, List list) {
        Intrinsics.checkNotNullParameter(invitedList, "invitedList");
    }

    @Override // X.InterfaceC645010PBo
    public void R8(List<C641740OzZ> list) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // X.InterfaceC645010PBo
    public abstract /* synthetic */ int a3();

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.C0C8F
    public int getScene() {
        return 8;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    public final String ki(int i) {
        return i == 9 ? "multi_ktv" : i == 10 ? "share_video" : "fm";
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract C0CAV qi();

    @Override // X.InterfaceC645010PBo
    public abstract /* synthetic */ String y(String str);

    public final BlackFrameManager bi() {
        return this.w;
    }

    public final InterfaceC313580CAv ci() {
        return this.z;
    }

    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> ei() {
        return this.u;
    }

    public InterfaceC639450Ovs gi() {
        return this.q;
    }

    public final C0C95 hi() {
        return this.y;
    }

    public final RtcHandler ji() {
        return this.B;
    }

    public final C0CF7 oi() {
        return this.x;
    }

    public final boolean pi() {
        return this.A;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public LinkUserInfoCenterV2 Ah() {
        return Ch();
    }

    @Override // X.C0CDP
    public RtcHandler LLJJJIL() {
        return Bh().LJJIIJ;
    }

    private final InterfaceC313400CAd B1() {
        return Eh().mw();
    }

    public final C0CBI LJLJLJ() {
        return Eh().LJLJLJ();
    }

    public final C0C8Q ai() {
        C0C8Q c0c8q = this.f1440t;
        if (c0c8q != null) {
            return c0c8q;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAnchorVideoClient");
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public IRoom getMRoom() {
        IRoom iRoom = this.v;
        if (iRoom != null) {
            return iRoom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoom");
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onStart() {
        if (this.B != null) {
            Bh().LJJIIJ = this.B;
        }
        super.onStart();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public InterfaceC316240CLb th() {
        C0C8Q c0c8qAi = ai();
        Intrinsics.checkNotNull(c0c8qAi, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory");
        return (InterfaceC316240CLb) c0c8qAi;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void i4() {
        C0CBI anchorRtcManager;
        C0CL3 c0cl3LJJJJIZL;
        super.i4();
        if (C309430Bxq.LJJJJIZL() && (anchorRtcManager = getAnchorRtcManager()) != null && (c0cl3LJJJJIZL = anchorRtcManager.LJJJJIZL()) != null) {
            c0cl3LJJJJIZL.LJI(true);
        }
    }

    @Override // X.InterfaceC645010PBo
    public int LJLLILLLL() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa = C309360Bxj.LJI(this).Ka();
        if (interfaceC1162204ZtKa != null && interfaceC1162204ZtKa.getValue().booleanValue()) {
            return 9;
        }
        C0CAV c0cavQi = qi();
        if (c0cavQi == null) {
            return 0;
        }
        return c0cavQi.LJLLILLLL();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJJJJ() {
        C0CBI c0cbiLJLJLJ;
        CheckLinkIdUtils checkLinkIdUtils;
        super.LJJJJ();
        C645020PBp c645020PBp = this.r;
        if (c645020PBp != null && (checkLinkIdUtils = c645020PBp.LIZLLL) != null && !checkLinkIdUtils.LIZ.isDisposed()) {
            checkLinkIdUtils.LIZ.dispose();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(11));
        }
        C0CBI c0cbiLJLJLJ2 = LJLJLJ();
        if (c0cbiLJLJLJ2 != null) {
            c0cbiLJLJLJ2.LJJLJ(this);
        }
        this.A = false;
        if (gi() != null && (c0cbiLJLJLJ = LJLJLJ()) != null) {
            c0cbiLJLJLJ.LL("anchor_finish_link");
        }
        C0CAV c0cavQi = qi();
        if (c0cavQi != null) {
            c0cavQi.P();
        }
        LinkSecurityManager.LIZLLL = null;
        LinkSecurityManager.LIZJ = null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313270C9q
    public void LLLLLLLZIL() {
        C0CBI c0cbiLJLJLJ;
        Client client;
        BlackFrameManager blackFrameManager;
        LiveCore liveCore;
        C0CL3 c0cl3LJJJJIZL;
        super.LLLLLLLZIL();
        if (!isViewValid()) {
            return;
        }
        if (this.w != null && (c0cbiLJLJLJ = LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null && (blackFrameManager = this.w) != null) {
            WeakReference<Client> weakReference = new WeakReference<>(client);
            C0CBI c0cbiLJLJLJ2 = LJLJLJ();
            if (c0cbiLJLJLJ2 != null && (c0cl3LJJJJIZL = c0cbiLJLJLJ2.LJJJJIZL()) != null) {
                liveCore = c0cl3LJJJJIZL.LIZIZ;
            } else {
                liveCore = null;
            }
            blackFrameManager.LIZLLL(weakReference, new WeakReference<>(liveCore));
        }
        C0CF7 c0cf7 = this.x;
        if (c0cf7 != null) {
            c0cf7.LIZIZ();
        }
        C0CAV c0cavQi = qi();
        if (c0cavQi != null) {
            c0cavQi.q();
        }
        C292570BSa.LIZ().Pg(ki(C309430Bxq.LJ()), true);
        C304610Bq4 c304610Bq4 = new C304610Bq4(10);
        c304610Bq4.LIZIZ = ai();
        this.dataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq4);
        LinkSecurityManager.LIZJ = new C0CIV() { // from class: X.0CCf
            @Override // X.C0CIV
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C0CIV
            public final int LIZ() {
                C0CBI c0cbiLJLJLJ3 = this.LIZ.LJLJLJ();
                if (c0cbiLJLJLJ3 != null) {
                    return c0cbiLJLJLJ3.LJJIZ();
                }
                return 0;
            }

            @Override // X.C0CIV
            public final boolean LIZJ() {
                C0CBI c0cbiLJLJLJ3 = this.LIZ.LJLJLJ();
                if (c0cbiLJLJLJ3 != null) {
                    return c0cbiLJLJLJ3.LJZ();
                }
                return false;
            }
        };
        LinkSecurityManager.LIZLLL = new C0CIW() { // from class: X.0CBk
            @Override // X.C0CIW
            public final boolean LIZ() {
                if (this.LIZ.bi() != null) {
                    BlackFrameManager blackFrameManagerBi = this.LIZ.bi();
                    Intrinsics.checkNotNull(blackFrameManagerBi);
                    return blackFrameManagerBi.LJIIIZ.get();
                }
                return false;
            }

            @Override // X.C0CIW
            public final String getRtcExtInfo() {
                Client client2;
                C641020OyP config;
                String str;
                C0CBI c0cbiLJLJLJ3 = this.LIZ.LJLJLJ();
                if (c0cbiLJLJLJ3 == null || (client2 = c0cbiLJLJLJ3.getClient()) == null || (config = client2.getConfig()) == null || (str = config.LIZLLL) == null) {
                    return "";
                }
                return str;
            }

            @Override // X.C0CIW
            public final Config.MixStreamType getMixStreamType() {
                C0CBI c0cbiLJLJLJ3 = this.LIZ.LJLJLJ();
                Config.MixStreamType mixStreamType = null;
                if (c0cbiLJLJLJ3 != null && c0cbiLJLJLJ3.getMixStreamType() != null) {
                    C0CBI c0cbiLJLJLJ4 = this.LIZ.LJLJLJ();
                    if (c0cbiLJLJLJ4 != null) {
                        mixStreamType = c0cbiLJLJLJ4.getMixStreamType();
                    }
                    Intrinsics.checkNotNull(mixStreamType);
                    return mixStreamType;
                }
                return Config.MixStreamType.NONE;
            }
        };
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        C641020OyP config;
        Object obj;
        Client client;
        InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI;
        ILinkMediaManager iLinkMediaManagerLIZ;
        super.onCreate();
        InterfaceC314190CDe interfaceC314190CDeCreateLinkInRoomView = ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).createLinkInRoomView(gi(), this.context, 0);
        Intrinsics.checkNotNull(interfaceC314190CDeCreateLinkInRoomView);
        si(interfaceC314190CDeCreateLinkInRoomView);
        InterfaceC313400CAd interfaceC313400CAdB1 = B1();
        if (interfaceC313400CAdB1 != null && (iLinkMediaManagerLIZ = interfaceC313400CAdB1.LIZ()) != null) {
            C0C8Q c0c8qAi = ai();
            Intrinsics.checkNotNull(c0c8qAi, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0CB6.class.getSimpleName());
            sb.append(" create set");
            iLinkMediaManagerLIZ.LLJIJIL((InterfaceC316240CLb) c0c8qAi, StringBuilderCache.release(sb));
        }
        InterfaceC313400CAd interfaceC313400CAdB12 = B1();
        if (interfaceC313400CAdB12 != null) {
            interfaceC313400CAdB12.LJIILL(this.C, true);
        }
        C0CBI c0cbiLJLJLJ = LJLJLJ();
        if (c0cbiLJLJLJ != null) {
            c0cbiLJLJLJ.LJIILJJIL(this);
        }
        C0CBI c0cbiLJLJLJ2 = LJLJLJ();
        if (c0cbiLJLJLJ2 != null && (interfaceC313450CAiLJJIJIIJI = c0cbiLJLJLJ2.LJJIJIIJI()) != null) {
            interfaceC313450CAiLJJIJIIJI.LJIILJJIL(this);
        }
        C645020PBp c645020PBp = null;
        if (((Boolean) C0Q6W.F.getValue(null, C0Q6W.LIZ[263])).booleanValue()) {
            C0CBI c0cbiLJLJLJ3 = LJLJLJ();
            if (c0cbiLJLJLJ3 != null && (client = c0cbiLJLJLJ3.getClient()) != null) {
                config = client.getConfig();
            } else {
                config = null;
            }
            if ((config instanceof C641020OyP) && config != null) {
                obj = config.LJJJLL;
            } else {
                obj = null;
            }
            if ((obj instanceof C645020PBp) && (c645020PBp = (C645020PBp) obj) != null) {
                c645020PBp.LIZ = this;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("streamMixer=");
            sb2.append(c645020PBp);
            sb2.append(", mQuerier=");
            sb2.append(this);
            ALogger.i("MultiLinkVoiceAnchorBaseLinkWidget updateQuerier", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.C0CDP
    public void LLLZ(RtcHandler rtcHandler) {
        this.B = rtcHandler;
    }

    public final void ti(BlackFrameManager blackFrameManager) {
        this.w = blackFrameManager;
    }

    public final void ui(InterfaceC313580CAv interfaceC313580CAv) {
        this.z = interfaceC313580CAv;
    }

    public final void vi(ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter) {
        this.u = iLinkUserInfoCenter;
    }

    public final void wi(C0C95 c0c95) {
        this.y = c0c95;
    }

    public final void xi(RtcHandler rtcHandler) {
        this.B = rtcHandler;
    }

    public final void yi(C0CF7 c0cf7) {
        this.x = c0cf7;
    }

    public final void zi(boolean z) {
        this.A = z;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public void Yh(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<set-?>");
        this.v = iRoom;
    }

    public final void si(C0C8Q c0c8q) {
        Intrinsics.checkNotNullParameter(c0c8q, "<set-?>");
        this.f1440t = c0c8q;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313270C9q
    public void LLZLL(C0CLR error) {
        Intrinsics.checkNotNullParameter(error, "error");
        super.LLZLL(error);
        ToastUtil.centerToast(R.string.__res_0x7f11a29e);
    }

    public int li(String str) {
        C0CAV c0cavQi = qi();
        if (c0cavQi != null) {
            return c0cavQi.LJIJ(str);
        }
        return -1;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C9V
    public void onPermitSuccess(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        super.onPermitSuccess(uid);
        C0C95 c0c95 = this.y;
        if (c0c95 != null) {
            c0c95.onPermitSuccess(uid);
        }
    }

    public String Ef(String str) {
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ah = Ah();
        if ((linkUserInfoCenterV2Ah instanceof LinkUserInfoCenterV2) && linkUserInfoCenterV2Ah != null) {
            return linkUserInfoCenterV2Ah.LJIIJ(str);
        }
        return "";
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313260C9p
    public void LJJJJJL(Throwable th) {
        super.LJJJJJL(th);
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313290C9s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ia(com.bytedance.android.live.base.model.user.IBaseUser r5) {
        /*
            r4 = this;
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.Ia(r5)
            java.lang.String r3 = r5.getNickName()
            java.lang.String r0 = "<get-nickName>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            if (r0 == 0) goto L50
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService r1 = (com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService) r1
            X.0C8G r0 = r4.Eh()
            X.0C9k r0 = r0.r1()
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.LIZIZ()
            if (r0 != 0) goto L36
        L34:
            java.lang.String r0 = ""
        L36:
            boolean r0 = r1.isAnonymousUser(r0)
            if (r0 == 0) goto L50
            r0 = 2131861959(0x7f11a1c7, float:1.9357806E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L46:
            X.0CAV r0 = r4.qi()
            if (r0 == 0) goto L4f
            r0.M()
        L4f:
            return
        L50:
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge$Companion r0 = com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge.Companion
            java.lang.String r1 = r0.getUserNameWithCut(r3)
            r0 = 0
            r2[r0] = r1
            r0 = 2131862023(0x7f11a207, float:1.9357935E38)
            java.lang.String r0 = X.C1621630sBy.LJJIIJ(r0, r2)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CB6.Ia(com.bytedance.android.live.base.model.user.IBaseUser):void");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313260C9p
    public void LJJLIL(C12M5<? extends IJoinChannelResult> response) {
        String strLJIJ;
        Intrinsics.checkNotNullParameter(response, "response");
        super.LJJLIL(response);
        if (!isViewValid()) {
            return;
        }
        C0C8S.LIZ(5, this.context);
        C0C7H.LJIIJ().LJ = SystemClock.currentThreadTimeMillis();
        C0CBI c0cbiLJLJLJ = LJLJLJ();
        if (c0cbiLJLJLJ != null) {
            c0cbiLJLJLJ.LJIIZILJ();
        }
        C0CBI c0cbiLJLJLJ2 = LJLJLJ();
        if (c0cbiLJLJLJ2 != null) {
            strLJIJ = c0cbiLJLJLJ2.LJIJ();
        } else {
            strLJIJ = null;
        }
        C0CBI c0cbiLJLJLJ3 = LJLJLJ();
        if (c0cbiLJLJLJ3 != null) {
            c0cbiLJLJLJ3.LJJLIIIIJ(strLJIJ);
        }
        InterfaceC313400CAd interfaceC313400CAdB1 = B1();
        if (interfaceC313400CAdB1 != null) {
            interfaceC313400CAdB1.LJIJJ(new C0CLA() { // from class: X.0CBL
                @Override // X.C0CA4
                public final /* synthetic */ void A2() {
                }

                @Override // X.C0CLA
                public final void A3(ILinkerMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void B() {
                }

                @Override // X.InterfaceC316060CKj
                public final void C2(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC313320C9v
                public final void Fb(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C0CLA
                public final void K9(ILinkMicMessage msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC316280CLf
                public final void L2(Client client, int i, long j, Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void LJJJJ() {
                }

                @Override // X.InterfaceC316050CKi
                public final void LLFII(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C0CLA
                public final void LLIIII(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC299950BiY
                public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                    C299920BiV.LIZ(operateType, baseCheckException);
                }

                @Override // X.InterfaceC299950BiY
                public final void LLLLLLLLL(long j, OperateType operationType) {
                    Intrinsics.checkNotNullParameter(operationType, "operationType");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void LLLLLLLZIL() {
                }

                @Override // X.C0CLA
                public final void LLLZIL(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CLA
                public final void LLZLL(C0CLR error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                }

                @Override // X.InterfaceC316050CKi
                public final void LLZZ(long j, C12M5 response2) {
                    Intrinsics.checkNotNullParameter(response2, "response");
                }

                @Override // X.InterfaceC316350CLm
                public final void T8(int i, int i2, Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                }

                @Override // X.C0CLA
                public final void W2(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CA3
                public final /* synthetic */ void W4() {
                }

                @Override // X.InterfaceC313320C9v
                public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                    Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                    return null;
                }

                @Override // X.InterfaceC316070CKk
                public final void Z1(long j, C12M5 response2) {
                    Intrinsics.checkNotNullParameter(response2, "response");
                }

                @Override // X.InterfaceC316070CKk
                public final void Z6(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316080CKl
                public final void ab(long j, C12M5 response2) {
                    Intrinsics.checkNotNullParameter(response2, "response");
                }

                @Override // X.InterfaceC313320C9v
                public final void cb(long j, InterfaceC316240CLb client) {
                    Intrinsics.checkNotNullParameter(client, "client");
                }

                @Override // X.InterfaceC316060CKj
                public final void e5(long j, C12M5 response2) {
                    Intrinsics.checkNotNullParameter(response2, "response");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void g1(Client client, String str) {
                    C0C93.LIZIZ(client, str);
                }

                @Override // X.InterfaceC316350CLm
                public final /* synthetic */ void ha(int i, int i2, int i3) {
                }

                @Override // X.InterfaceC316040CKh
                public final void ja(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                    C0C93.LIZ(interfaceC316240CLb, str);
                }

                @Override // X.InterfaceC316040CKh
                public final void n7(long j, C12M5 response2) {
                    Intrinsics.checkNotNullParameter(response2, "response");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void o0() {
                }

                @Override // X.InterfaceC316080CKl
                public final void oe(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316290CLg
                public final void p3(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void q0() {
                }

                @Override // X.C0CLA
                public final /* synthetic */ void q9() {
                }

                @Override // X.C0CLA
                public final void u(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC316280CLf
                public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
                }

                @Override // X.InterfaceC316290CLg
                public final void q1(long j, Client client) {
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa;
                    Observable<Boolean> observableOnValueChanged;
                    Observable<Boolean> observableObserveOn;
                    InterfaceC918970Zue interfaceC918970Zue;
                    Intrinsics.checkNotNullParameter(client, "client");
                    C0CBI c0cbiLJLJLJ4 = this.a.LJLJLJ();
                    if (c0cbiLJLJLJ4 != null) {
                        c0cbiLJLJLJ4.LIZJ(C0PP1.LJ(this.a.LJLLILLLL()));
                    }
                    SpatialAudioStrategyManager.LIZIZ.LIZ();
                    C0CBY.c.getClass();
                    C0CBY c0cbyLIZ = C313910CCc.LIZ();
                    Intrinsics.checkNotNull(c0cbyLIZ);
                    this.a.getCompositeDisposable().add(c0cbyLIZ.al1().onValueChanged().subscribe(new AConsumerS94S0100000_6(this.a, 148)));
                    C0C62 c0c62LJI = C309360Bxj.LJI(this.a);
                    if (c0c62LJI != null && (interfaceC1162204ZtKa = c0c62LJI.Ka()) != null && (observableOnValueChanged = interfaceC1162204ZtKa.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(this.a.autoDispose())) != null) {
                        interfaceC918970Zue.LIZJ(new AConsumerS94S0100000_6(this.a, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), new Consumer() { // from class: X.04Yc
                            @Override // io.reactivex.functions.Consumer
                            public final /* bridge */ /* synthetic */ void accept(Object obj) {
                            }
                        });
                    }
                }
            }, false);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.InterfaceC316450CLw
    public void LJL(C641020OyP c641020OyP) {
        Config.InteractMode interactModeLIZ;
        String strLJIIZILJ;
        if (c641020OyP == null) {
            return;
        }
        ReadOnlyProperty readOnlyProperty = C0Q6W.E;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[262])).booleanValue()) {
            interactModeLIZ = C314730CFg.LIZ(0);
        } else {
            interactModeLIZ = Config.InteractMode.FM;
        }
        this.r = new C645020PBp(this, this.s);
        C0CBI c0cbiLJLJLJ = LJLJLJ();
        if (c0cbiLJLJLJ == null || (strLJIIZILJ = c0cbiLJLJLJ.LJIIZILJ()) == null) {
            strLJIIZILJ = "";
        }
        c641020OyP.LJJJLL = this.r;
        c641020OyP.LJJJLZIJ = "#322542";
        c641020OyP.LIZIZ = this.context;
        c641020OyP.LIZLLL = strLJIIZILJ;
        c641020OyP.LJJIIZI = 5;
        c641020OyP.LJIIJ(C640880OyB.LJII);
        c641020OyP.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
        c641020OyP.LJIILJJIL = interactModeLIZ;
        c641020OyP.LJJ = 300;
        c641020OyP.LJIIJJI = Config.Character.ANCHOR;
        c641020OyP.LJJJJZI = 3;
        c641020OyP.LJJIIZ = ((Boolean) C0Q6W.C.getValue(null, kPropertyArr[260])).booleanValue();
        c641020OyP.LJJIIJZLJL = (int) ((Number) C0Q6W.A.getValue(null, kPropertyArr[258])).longValue();
        C645020PBp c645020PBp = this.r;
        Intrinsics.checkNotNull(c645020PBp);
        c645020PBp.LIZIZ = c641020OyP;
        C0C8Q c0c8qAi = ai();
        Intrinsics.checkNotNull(c0c8qAi, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.widget.ILinkInRoomView");
        ((InterfaceC314190CDe) c0c8qAi).setOutputFormat(3553);
        IBaseStreamUrl streamUrl = getMRoom().getStreamUrl();
        Intrinsics.checkNotNull(streamUrl);
        c641020OyP.LJJJLIIL = streamUrl.getRtmpPushUrl();
        Config.MixStreamType mixStreamType = Config.MixStreamType.SERVER_MIX;
        c641020OyP.LJJIJIIJI = mixStreamType;
        c641020OyP.LJIIJ = Config.Type.VIDEO;
        if (C0Q6W.LJJIJIL()) {
            boolean zLJJIFFI = C0Q6W.LJJIFFI();
            c641020OyP.LJJIJIL = false;
            if (zLJJIFFI) {
                mixStreamType = Config.MixStreamType.CLIENT_MIX;
            }
            c641020OyP.LJJIJIIJI = mixStreamType;
        }
        if (C309450Bxs.LIZ()) {
            c641020OyP.LJJIZ = true;
            C0CB7.LJJJJL(true);
        } else {
            C0CB7.LJJJJL(false);
        }
        if (C0Q6W.LLFII()) {
            c641020OyP.LJJLIIIJJI = 1;
        }
        C645020PBp c645020PBp2 = this.r;
        Intrinsics.checkNotNull(c645020PBp2);
        c645020PBp2.LIZIZ = c641020OyP;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313240C9n
    public void N(IBaseUser user, List<? extends INoticeInfo> list) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.N(user, list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0CC5] */
    public C0CB6(InterfaceC639450Ovs mLiveStream, C0C9E dataHolder) {
        super(dataHolder);
        Intrinsics.checkNotNullParameter(mLiveStream, "mLiveStream");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.q = mLiveStream;
        this.s = new HashMap();
        this.C = new C0CLV() { // from class: X.0CC5
            @Override // X.C0CLV
            public final void LIZ(C641020OyP config) {
                Intrinsics.checkNotNullParameter(config, "config");
            }

            @Override // X.C0CLV
            public final String LIZIZ(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            @Override // X.C0CLV
            public final void LIZJ(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C0CLV
            public final String LJ(C0CAF params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            @Override // X.C0CLV
            public final String LJFF(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            @Override // X.C0CLV
            public final String LIZLLL(Map<String, String> params) {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                if (C309430Bxq.LJ() == 9) {
                    i = 64;
                } else {
                    i = 8;
                }
                params.put("layout", String.valueOf(i));
                return "inject finish api layout";
            }
        };
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313290C9s
    public void Je(IBaseUser user, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        super.Je(user, th);
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a231);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C9V
    public void LJIILIIL(String uid, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        super.LJIILIIL(uid, th);
        ExceptionUtils.handleException(this.context, th, R.string.__res_0x7f11a232);
        C0C95 c0c95 = this.y;
        if (c0c95 != null) {
            c0c95.LIZ();
        }
    }

    @Override // X.InterfaceC645010PBo
    public int LJJJJLI(List<C641740OzZ> list, Map<String, Integer> map) {
        C0CAV c0cavQi;
        if (list == null || list.size() == 0 || qi() == null || (c0cavQi = qi()) == null) {
            return 0;
        }
        return c0cavQi.LJJJJLI(list, map);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LLILIL(long j, Exception exc) {
        CheckLinkIdUtils checkLinkIdUtils;
        super.LLILIL(j, exc);
        C645020PBp c645020PBp = this.r;
        if (c645020PBp != null && (checkLinkIdUtils = c645020PBp.LIZLLL) != null && !checkLinkIdUtils.LIZ.isDisposed()) {
            checkLinkIdUtils.LIZ.dispose();
        }
    }
}
