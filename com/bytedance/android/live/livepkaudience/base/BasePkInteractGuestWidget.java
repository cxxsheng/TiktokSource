package com.bytedance.android.live.livepkaudience.base;

import X.AbstractC19783912Ly;
import X.AbstractC316530CMe;
import X.C0AZ7;
import X.C0AZ8;
import X.C0C58;
import X.C0C77;
import X.C0C7H;
import X.C0C8Q;
import X.C0CJY;
import X.C0CL8;
import X.C0CMN;
import X.C0CN7;
import X.C0COH;
import X.C0CP7;
import X.C0CP9;
import X.C0PAR;
import X.C0Q4F;
import X.C12M5;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C1GK3;
import X.C1GK9;
import X.C1GKM;
import X.C1I65;
import X.C1I66;
import X.C267220ASn;
import X.C270180Abd;
import X.C304610Bq4;
import X.C316580CMj;
import X.C316620CMn;
import X.C316640CMp;
import X.C316680CMt;
import X.C316850CNk;
import X.C641020OyP;
import X.C945080aal;
import X.InterfaceC1702506eq;
import X.InterfaceC315710CJa;
import X.InterfaceC316240CLb;
import X.InterfaceC316460CLx;
import X.InterfaceC316780CNd;
import X.InterfaceC316960CNv;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.utils.RxErrorConsumer;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.livepkaudience.PkGuestRtcLinkerContext;
import com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget;
import com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager;
import com.bytedance.android.live.livepkaudience.rtc.GuestRtcManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.ApplyResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.JoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.LeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.AudienceLinkReplyResult;
import com.bytedance.android.livesdk.config.LIST_USER_VERSION_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_LINKER_BEAUTY_DIALOG_ENABLE_AUDIO_APPLY;
import com.bytedance.android.livesdk.config.LIVE_SAFE_CREATE_LIVE_CORE_CLIENT;
import com.bytedance.android.livesdk.config.LIVE_TURN_ON_OPT_ENABLE;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerGame;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS4S1000100_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public abstract class BasePkInteractGuestWidget<T extends ILinkUserInfo> extends AbstractC316530CMe implements C0CMN, C0CL8, InterfaceC316460CLx, InterfaceC316960CNv {
    public Room a;
    public PkGuestLinkManager b;
    public InterfaceC316240CLb c;
    public GuestRtcManager e;
    public boolean f;
    public long i;
    public long j;
    public final InterfaceC316780CNd d = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder();
    public String g = "";
    public String h = "leave_normally";
    public String k = "";
    public final CompositeDisposable l = new CompositeDisposable();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5980m = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6((BasePkInteractGuestWidget) this, 145));

    public /* bridge */ /* synthetic */ void C7() {
    }

    public abstract int Dh();

    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // X.InterfaceC316460CLx
    public void Ea() {
    }

    @Override // X.C0CMN
    public void Ec(ApplyResult applyResult, int i, int i2) {
        Intrinsics.checkNotNullParameter(applyResult, "applyResult");
    }

    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    public abstract /* synthetic */ void Ie(LinkerMessage linkerMessage);

    public boolean Kh() {
        return false;
    }

    @Override // X.C0CL8
    public void LJIIIIZZ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CL8
    public void LJIILLIIL(long j) {
    }

    @Override // X.C0CL8
    public void LJJ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CL8
    public void LJJIFFI(String str, TextureView textureView, int i, int i2) {
    }

    @Override // X.C0CL8
    public void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) {
    }

    @Override // X.C0CL8
    public void LJJIZ(String str, int i, int i2) {
    }

    @Override // X.C0CL8
    public void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
    }

    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    public void LJJJJJ(Throwable th) {
    }

    public void LJJJJZ() {
    }

    @Override // X.InterfaceC316450CLw
    public abstract void LJL(C641020OyP c641020OyP);

    @Override // X.C0CMN
    public void LJLIIL(String reqFrom, Throwable th) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
    }

    @Override // X.C0CMN
    public void LJLIL(Throwable th) {
    }

    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // X.C0CMN
    public void LLJL(Throwable th) {
    }

    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // X.C0CL8
    public void LLLILZJ(String str) {
    }

    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // X.C0CMN
    public void b6(LinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.C0CMN
    public void ga(String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
    }

    public abstract LinkPkUserInfoCenter getLinkUserCenter();

    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo8if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CL8
    public void onPushStreamQuality(long j, long j2) {
    }

    @Override // X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0CL8
    public void onUserJoined(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.InterfaceC316460CLx
    public void t8() {
    }

    @Override // X.C0CMN
    public void tf(Text text) {
    }

    public abstract InterfaceC316240CLb uh(String str, boolean z);

    public abstract int wh();

    @Override // X.C0CMN
    public void zb(Throwable th) {
    }

    public final String Ah() {
        return this.h;
    }

    public final PkGuestLinkManager Bh() {
        return this.b;
    }

    public final InterfaceC316240CLb Ch() {
        return this.c;
    }

    public final boolean Jh() {
        return this.f;
    }

    public final GuestRtcManager LJLJLJ() {
        return this.e;
    }

    @Override // X.InterfaceC316960CNv
    public GuestRtcManager LLZ() {
        return this.e;
    }

    public final Room getRoom() {
        return this.a;
    }

    public final InterfaceC316780CNd xh() {
        return this.d;
    }

    public final String zh() {
        return this.g;
    }

    public final SurfaceView Fh() {
        return Eh();
    }

    private final SurfaceView Eh() {
        return (SurfaceView) this.f5980m.getValue();
    }

    public void Kg() {
        th(OperateType.PRE_APPLY, 1, new InterfaceC315710CJa<LinkCheckResult>(this) { // from class: X.0CMf
            public final /* synthetic */ BasePkInteractGuestWidget<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                C316620CMn.LJJIII(exception);
            }

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                PkGuestLinkManager pkGuestLinkManagerBh = this.LIZ.Bh();
                if (pkGuestLinkManagerBh != null) {
                    pkGuestLinkManagerBh.LIZLLL();
                }
                C316620CMn.LJJIJ("check_link_permission_success", new JSONObject());
            }
        });
    }

    public final String Hh() {
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    public final boolean Ih() {
        return C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 32);
    }

    public void Nh() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(4));
        }
        C0C7H.LJIIJ().LJIILL(0);
    }

    @Override // X.C0CL8
    public void LJJJJ() {
        PkGuestLinkManager pkGuestLinkManager;
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if ((C270180Abd.LIZ(linkMode, 2) || C270180Abd.LIZ(linkMode, 32)) && (pkGuestLinkManager = this.b) != null) {
            pkGuestLinkManager.LJI(this.h);
        }
        this.c = null;
    }

    public final void Mh() {
        C304610Bq4 c304610Bq4;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (c304610Bq4 = (C304610Bq4) dataCenter.get("cmd_interact_state_change", (String) new C304610Bq4(-1))) != null && c304610Bq4.LIZ == 3) {
            return;
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("cmd_what_audience_self_join", Boolean.TRUE);
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal == null) {
            return;
        }
        iLinkServiceExternal.notifyAudienceSelfJoin(true);
    }

    public final boolean Xh() {
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if ((C270180Abd.LIZ(linkMode, 2) || C270180Abd.LIZ(linkMode, 32)) && C0C7H.LJIIJ().LJIIL()) {
            return true;
        }
        return false;
    }

    @Override // X.C0CL8
    public void LJFF() {
        C0C7H.LJIIJ().LJIILL(2);
        PkGuestLinkManager pkGuestLinkManager = this.b;
        if (pkGuestLinkManager != null) {
            String token = this.g;
            Intrinsics.checkNotNullParameter(token, "token");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Single<AbstractC19783912Ly> singleNotifyJoinRtc = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).notifyJoinRtc(pkGuestLinkManager.LJ().getId(), token);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            pkGuestLinkManager.c.add(singleNotifyJoinRtc.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S1000100_6(token, jCurrentTimeMillis, 7), 224), new AConsumerS94S0100000_6((Function1) new ALambdaS4S1000100_6(jCurrentTimeMillis, token, 8), 224)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        getLinkUserCenter().LJII();
        if (!Xh()) {
            GuestRtcManager guestRtcManager = this.e;
            if (guestRtcManager != null) {
                guestRtcManager.LIZJ(false);
            }
            this.l.dispose();
        }
        PkGuestLinkManager pkGuestLinkManager = this.b;
        if (pkGuestLinkManager != null) {
            boolean zXh = Xh();
            C0Q4F.LJ("PkGuestLinkManager#detach", String.valueOf(pkGuestLinkManager.b));
            IMessageManager iMessageManager = pkGuestLinkManager.b;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(pkGuestLinkManager);
            }
            if (!pkGuestLinkManager.c.isDisposed()) {
                pkGuestLinkManager.c.dispose();
            }
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && 2 == num.intValue() && !zXh) {
                Single<C12M5<ILeaveChannelResponse>> singleLeave = ((LinkApi) LiveClient.get().getService(LinkApi.class)).leave(pkGuestLinkManager.LJ().getId(), "live_end");
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                pkGuestLinkManager.c.add(singleLeave.compose(new C945080aal()).subscribe(Functions.LIZLLL, new RxErrorConsumer()));
            }
            pkGuestLinkManager.d.clear();
        }
        super.onDestroy();
    }

    @Override // X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        GuestRtcManager guestRtcManagerLJLJLJ;
        Boolean boolValueOf;
        InterfaceC316240CLb interfaceC316240CLb;
        LiveCore liveCore;
        super.onCreate();
        this.a = (Room) this.dataCenter.get("data_room", (String) new Room());
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.b = new PkGuestLinkManager(dataCenter);
        C0CN7.LJJJJLI.getClass();
        C0CN7 c0cn7LIZ = C316580CMj.LIZ();
        InterfaceC316240CLb interfaceC316240CLb2 = null;
        if (c0cn7LIZ != null) {
            guestRtcManagerLJLJLJ = c0cn7LIZ.LJLJLJ();
        } else {
            guestRtcManagerLJLJLJ = null;
        }
        this.e = guestRtcManagerLJLJLJ;
        if (guestRtcManagerLJLJLJ != null) {
            boolValueOf = Boolean.valueOf(guestRtcManagerLJLJLJ.k);
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            GuestRtcManager guestRtcManager = this.e;
            if (guestRtcManager != null) {
                interfaceC316240CLb2 = guestRtcManager.r;
            }
            this.c = interfaceC316240CLb2;
            if (C267220ASn.LIZIZ() && (interfaceC316240CLb = this.c) != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null) {
                liveCore.setDisplay(Eh());
            }
            GuestRtcManager guestRtcManager2 = this.e;
            if (guestRtcManager2 != null) {
                guestRtcManager2.e = this;
            }
            C0C7H.LJIIJ().LJIILL(2);
        } else if (!C0C7H.LJIIJ().LJIILJJIL()) {
            C0C7H.LJIIJ().LJIILL(0);
        }
        getLinkUserCenter().LJFF();
        PkGuestLinkManager pkGuestLinkManager = this.b;
        if (pkGuestLinkManager != null) {
            IMessageManager iMessageManager = pkGuestLinkManager.b;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.LINK_MIC.getIntType(), pkGuestLinkManager);
            }
            IMessageManager iMessageManager2 = pkGuestLinkManager.b;
            if (iMessageManager2 != null) {
                iMessageManager2.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), pkGuestLinkManager);
            }
            IMessageManager iMessageManager3 = pkGuestLinkManager.b;
            if (iMessageManager3 != null) {
                iMessageManager3.addMessageListener(MessageType.LINKER.getIntType(), pkGuestLinkManager);
            }
            IMessageManager iMessageManager4 = pkGuestLinkManager.b;
            if (iMessageManager4 != null) {
                iMessageManager4.addMessageListener(MessageType.LINK_SETTING_NOTIFY_MESSAGE.getIntType(), pkGuestLinkManager);
            }
            IMessageManager iMessageManager5 = pkGuestLinkManager.b;
            if (iMessageManager5 != null) {
                iMessageManager5.addMessageListener(MessageType.CONTROL.getIntType(), pkGuestLinkManager);
            }
            C0Q4F.LJ("PkGuestLinkManager#attach", String.valueOf(pkGuestLinkManager.b));
        }
        PkGuestLinkManager pkGuestLinkManager2 = this.b;
        if (pkGuestLinkManager2 != null) {
            pkGuestLinkManager2.d.add(this);
        }
        Pair pairLIZ = C183P.LIZ(BasePkInteractGuestWidget$onCreate$pair$1.INSTANCE);
        PkGuestRtcLinkerContext pkGuestRtcLinkerContext = (PkGuestRtcLinkerContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) pkGuestRtcLinkerContext.b.LIZ(pkGuestRtcLinkerContext, PkGuestRtcLinkerContext.c[0])).LIZLLL(this);
        C183Q.LIZ("pk_guest_rtc_linker_service", (C1627510sLS) pairLIZ.getFirst());
        this.l.add((Disposable) pairLIZ.getSecond());
    }

    @Override // X.C0CMN
    public void LJLJI(Throwable th) {
        Nh();
    }

    @Override // X.C0CMN
    public void P7(LeaveChannelResponse leaveChannelResponse) {
        Nh();
    }

    public final void Sh(boolean z) {
        this.f = z;
    }

    public final void Th(PkGuestLinkManager pkGuestLinkManager) {
        this.b = pkGuestLinkManager;
    }

    public final void Uh(InterfaceC316240CLb interfaceC316240CLb) {
        this.c = interfaceC316240CLb;
    }

    public final void Vh(Room room) {
        this.a = room;
    }

    public final void Wh(GuestRtcManager guestRtcManager) {
        this.e = guestRtcManager;
    }

    public final void Qh(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    public final void Rh(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    @Override // X.C0CMN
    public void v3(LinkerMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0CMN
    public void I3(LinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.h = "kick_out";
        gd("kick_out");
    }

    @Override // X.C0CMN
    public void u9(LinkerMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.h = "sys_kick_out";
        gd("sys_kick_out");
    }

    @Override // X.C0CMN
    public void LJJJJJL(Throwable th) {
        if (!(th instanceof ApiServerException) && LIVE_TURN_ON_OPT_ENABLE.INSTANCE.getValue().booleanValue()) {
            this.h = "join_channel_fail";
            gd("join_channel_fail");
        }
    }

    @Override // X.C0CL8
    public void onFirstRemoteAudioFrame(String str) {
        String str2;
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null) {
            str2 = c316640CMpLIZ.d;
        } else {
            str2 = null;
        }
        if (TextUtils.equals(str, str2) && this.j > 0) {
            this.j = 0L;
        }
    }

    public void gd(String reqFrom) {
        C0C8Q c0c8q;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        GuestRtcManager guestRtcManager = this.e;
        if (guestRtcManager != null && guestRtcManager.k) {
            this.h = reqFrom;
            if (guestRtcManager != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("leaveChannel reqFrom = ");
                sb.append(reqFrom);
                guestRtcManager.LJFF(StringBuilderCache.release(sb));
            }
        } else {
            PkGuestLinkManager pkGuestLinkManager = this.b;
            if (pkGuestLinkManager != null) {
                pkGuestLinkManager.LJI(reqFrom);
            }
        }
        InterfaceC316240CLb interfaceC316240CLb = this.c;
        if ((interfaceC316240CLb instanceof C0C8Q) && (c0c8q = (C0C8Q) interfaceC316240CLb) != null) {
            c0c8q.release();
        }
    }

    @Override // X.C0CMN
    public void w6(LinkMicMessage message) {
        LinkerGame linkerGame;
        Intrinsics.checkNotNullParameter(message, "message");
        this.i = System.currentTimeMillis();
        this.j = System.currentTimeMillis();
        this.k = "apply";
        PkGuestLinkManager pkGuestLinkManager = this.b;
        if (pkGuestLinkManager != null) {
            pkGuestLinkManager.LJFF();
        }
        C0COH.s2.getClass();
        if (C316850CNk.LIZ() != null && (linkerGame = message.gameInfo) != null) {
            linkerGame.getGame_extra();
        }
    }

    @Override // X.C0CMN
    public void LJJLIL(C12M5<JoinChannelResult> response) throws JSONException {
        String str;
        List<AnchorLinkUser> list;
        String idString;
        String str2;
        String str3;
        MultiChannelInfo multiChannelInfo;
        InterfaceC316240CLb interfaceC316240CLb;
        LiveCore liveCore;
        String str4;
        Intrinsics.checkNotNullParameter(response, "response");
        if (LIVE_SAFE_CREATE_LIVE_CORE_CLIENT.INSTANCE.getValue().booleanValue()) {
            JoinChannelResult joinChannelResult = response.LIZJ;
            if (joinChannelResult != null) {
                str4 = joinChannelResult.liveCoreSettings;
            } else {
                str4 = null;
            }
            this.c = Oh(str4, true);
        } else {
            JoinChannelResult joinChannelResult2 = response.LIZJ;
            if (joinChannelResult2 != null) {
                str = joinChannelResult2.liveCoreSettings;
            } else {
                str = null;
            }
            this.c = uh(str, true);
        }
        if (C267220ASn.LIZIZ() && (interfaceC316240CLb = this.c) != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null) {
            liveCore.setDisplay(Eh());
        }
        GuestRtcManager guestRtcManager = this.e;
        String str5 = "";
        if (guestRtcManager != null) {
            InterfaceC316240CLb interfaceC316240CLb2 = this.c;
            PkGuestLinkManager pkGuestLinkManager = this.b;
            if (pkGuestLinkManager == null || (str3 = pkGuestLinkManager.e) == null) {
                str3 = "";
            }
            if (pkGuestLinkManager != null) {
                multiChannelInfo = pkGuestLinkManager.f;
            } else {
                multiChannelInfo = null;
            }
            guestRtcManager.LIZLLL(interfaceC316240CLb2, this, this, str3, new C316680CMt(multiChannelInfo, String.valueOf(this.d.getChannelId()), 3));
        }
        JoinChannelResult joinChannelResult3 = response.LIZJ;
        if (joinChannelResult3 != null && (str2 = joinChannelResult3.token) != null) {
            str5 = str2;
        }
        this.g = str5;
        if (joinChannelResult3 != null && (list = joinChannelResult3.mLinkedUsers) != null) {
            if (LIST_USER_VERSION_CONFIG.INSTANCE.getValue().LJI) {
                LinkPkUserInfoCenter linkUserCenter = getLinkUserCenter();
                if ((linkUserCenter instanceof LinkPkUserInfoCenter) && linkUserCenter != null) {
                    JoinChannelResult result = response.LIZJ;
                    Intrinsics.checkNotNullParameter(result, "result");
                    LinkerEnterContent linkerEnterContent = new LinkerEnterContent();
                    linkerEnterContent.mApplyType = result.getApplyType();
                    linkerEnterContent.mCityEffect = result.cityEffect;
                    linkerEnterContent.mMatchEffect = result.matchEffect;
                    linkerEnterContent.mLinkUsers = result.mLinkedUsers;
                    linkerEnterContent.setUserIdString(C267220ASn.LJ());
                    linkerEnterContent.mVersion = result.mVersion;
                    List<AnchorLinkUser> list2 = result.mLinkedUsers;
                    if (list2 != null && !list2.isEmpty()) {
                        LinkPkUserInfoCenter.LJJIL(linkerEnterContent, list2);
                        if (linkUserCenter.LJJIZ(list2, result.getVersion(), "joinChannel", linkerEnterContent.mLinkerContentMap, false)) {
                            linkUserCenter.f5982t = new C0AZ7(System.currentTimeMillis(), "joinChannel", "", null);
                            String str6 = linkUserCenter.b;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("refreshList from=joinChannel version=");
                            sb.append(result.getVersion());
                            sb.append(" onOnlineListChanged callback");
                            ALogger.w(str6, StringBuilderCache.release(sb));
                            Iterator it = ((ArrayList) linkUserCenter.o).iterator();
                            while (it.hasNext()) {
                                ((C0AZ8) it.next()).LJIIJ(linkUserCenter.d);
                            }
                        } else {
                            String str7 = linkUserCenter.b;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("list not updated, from=joinChannel version=");
                            sb2.append(result.getVersion());
                            sb2.append(" current=");
                            sb2.append(linkUserCenter.u);
                            ALogger.e(str7, StringBuilderCache.release(sb2));
                        }
                    } else {
                        String str8 = linkUserCenter.b;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onSelfJoinChannel user list is empty! ");
                        sb3.append(linkerEnterContent);
                        ALogger.e(str8, StringBuilderCache.release(sb3));
                    }
                }
            }
            for (AnchorLinkUser anchorLinkUser : list) {
                User user = anchorLinkUser.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, C267220ASn.LJ()) && anchorLinkUser.getSilenceStatus() == 1) {
                    C0C58.LJIIL().LJJIIJ = true;
                }
            }
        }
    }

    @Override // X.C0CL8
    public void LJJIL(String str, long j) {
        getLinkUserCenter().LJJIIZI(str);
    }

    public void Yh(int i, C0C77 c0c77) {
        if (c0c77 != null) {
            c0c77.onConfirm();
        }
    }

    private final InterfaceC316240CLb Oh(String str, boolean z) {
        if (this.c == null) {
            this.c = uh(str, z);
        }
        return this.c;
    }

    @Override // X.C0CL8
    public void LJII(long j, Exception exc) {
        PkGuestLinkManager pkGuestLinkManager = this.b;
        if (pkGuestLinkManager != null) {
            pkGuestLinkManager.LJI("leave_on_rtc_error");
        }
    }

    @Override // X.C0CL8
    public void LLILIL(long j, Exception exc) {
        PkGuestLinkManager pkGuestLinkManager = this.b;
        if (pkGuestLinkManager != null) {
            pkGuestLinkManager.LJI("leave_on_rtc_error");
        }
    }

    @Override // X.C0CMN
    public void Kf(AudienceLinkReplyResult result, int i) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (i == ReplyType.Agree.ordinal()) {
            this.j = System.currentTimeMillis();
            PkGuestLinkManager pkGuestLinkManager = this.b;
            if (pkGuestLinkManager != null) {
                pkGuestLinkManager.LJFF();
            }
        }
    }

    @Override // X.C0CL8
    public void LJJI(long j, Exception exc) {
        GuestRtcManager guestRtcManager = this.e;
        if (guestRtcManager != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError code = ");
            sb.append(j);
            guestRtcManager.LJFF(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0CL8
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
        LinkPlayerInfo guestInfo;
        C0C8Q c0c8q;
        if (strArr != null && zArr != null) {
            int length = strArr.length;
            C0COH.s2.getClass();
            C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
            String str = null;
            if (c316640CMpLIZ != null) {
                str = c316640CMpLIZ.c;
            }
            for (int i = 0; i < length; i++) {
                if (TextUtils.equals(strArr[i], str) && zArr[i]) {
                    LinkPkUserInfoCenter linkUserCenter = getLinkUserCenter();
                    if ((linkUserCenter instanceof LinkPkUserInfoCenter) && linkUserCenter != null && (guestInfo = linkUserCenter.getGuestInfo("0", str)) != null && guestInfo.silenceStatus == 0) {
                        InterfaceC316240CLb interfaceC316240CLb = this.c;
                        if ((interfaceC316240CLb instanceof C0C8Q) && (c0c8q = (C0C8Q) interfaceC316240CLb) != null) {
                            c0c8q.F();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void th(OperateType operateType, int i, InterfaceC315710CJa<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0CP9.LIZ(operateType, i));
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        arrayList.add(new C1GK9(context, operateType, i));
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        arrayList.add(new C1I66(context2, operateType, i));
        Context context3 = this.context;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        arrayList.add(new C1GKM(context3));
        Context context4 = this.context;
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        arrayList.add(new C1GK3(context4, operateType, i));
        Context context5 = this.context;
        Intrinsics.checkNotNullExpressionValue(context5, "context");
        arrayList.add(new C1I65(context5, operateType, i));
        Context context6 = this.context;
        Intrinsics.checkNotNullExpressionValue(context6, "context");
        arrayList.add(new C0CP7(context6, operateType));
        C0CJY.LIZ(arrayList).LIZIZ(consumer);
    }

    public void Lg(final long j, final String secToUserId, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        if (i == ReplyType.Reject.ordinal()) {
            PkGuestLinkManager pkGuestLinkManager = this.b;
            if (pkGuestLinkManager != null) {
                pkGuestLinkManager.LJII(i, i2, Dh(), j, secToUserId);
                return;
            }
            return;
        }
        th(OperateType.REPLY, i2, new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0CMa
            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) {
                final BasePkInteractGuestWidget<T> basePkInteractGuestWidget = this;
                final int i3 = i2;
                final long j2 = j;
                final String str = secToUserId;
                final int i4 = i;
                basePkInteractGuestWidget.Yh(i3, new C0C77() { // from class: X.0CMR
                    @Override // X.C0C77
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.C0C77
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.C0C77
                    public final void LIZJ() {
                    }

                    @Override // X.C0C77
                    public final String getCancelText() {
                        return "";
                    }

                    @Override // X.C0C77
                    public final String getConfirmText() {
                        return "";
                    }

                    @Override // X.C0C77
                    public final void onCancel() {
                        PkGuestLinkManager pkGuestLinkManagerBh = basePkInteractGuestWidget.Bh();
                        if (pkGuestLinkManagerBh != null) {
                            pkGuestLinkManagerBh.LJII(ReplyType.Reject.ordinal(), i3, basePkInteractGuestWidget.Dh(), j2, str);
                        }
                    }

                    @Override // X.C0C77
                    public final void onConfirm() throws JSONException {
                        basePkInteractGuestWidget.j = System.currentTimeMillis();
                        basePkInteractGuestWidget.i = System.currentTimeMillis();
                        BasePkInteractGuestWidget<ILinkUserInfo> basePkInteractGuestWidget2 = basePkInteractGuestWidget;
                        basePkInteractGuestWidget2.k = "invite";
                        PkGuestLinkManager pkGuestLinkManagerBh = basePkInteractGuestWidget2.Bh();
                        if (pkGuestLinkManagerBh != null) {
                            pkGuestLinkManagerBh.LJII(i4, i3, basePkInteractGuestWidget.Dh(), j2, str);
                        }
                        C316620CMn.LJJIJ("check_link_permission_success", new JSONObject());
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
                    @Override // X.C0C77
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C20993716yq getSurfaceView() {
                        /*
                            r11 = this;
                            com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget<com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo> r2 = r5
                            r1 = 3
                            r0 = 0
                            r4 = 0
                            X.0CLb r2 = com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget.vh(r2, r0, r4, r1, r0)
                            if (r2 == 0) goto L53
                            X.0Ovs r7 = r2.getLiveStream()
                            if (r7 == 0) goto L4e
                            r3 = 9200013(0x8c618d, float:1.2891964E-38)
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
                            java.lang.String r1 = "pk audience open beauty dialog"
                            if (r0 != 0) goto L54
                            r0 = 1
                            java.lang.Object[] r8 = new java.lang.Object[r0]
                            r8[r4] = r1
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
                            if (r0 != 0) goto L54
                            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                            r3.<init>()
                            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                            java.lang.String r0 = "(Ljava/lang/String;)V"
                            r10.<init>(r4, r0)
                            r0 = -1426269364(0xffffffffaafcdb4c, float:-4.491636E-13)
                            r10.setHashTokenValue(r0)
                            r10.psm = r4
                            r4 = 9200013(0x8c618d, float:1.2891964E-38)
                            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
                            java.lang.String r6 = "stopAudioCapture"
                            java.lang.String r9 = "void"
                            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                            boolean r0 = r0.isIntercept()
                            if (r0 == 0) goto L54
                        L4e:
                            X.16yq r0 = new X.16yq
                            r0.<init>(r2)
                        L53:
                            return r0
                        L54:
                            r7.LJJJJLI(r1)
                            goto L4e
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0CMR.getSurfaceView():X.16yq");
                    }
                });
            }

            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                PkGuestLinkManager pkGuestLinkManagerBh = this.Bh();
                if (pkGuestLinkManagerBh != null) {
                    pkGuestLinkManagerBh.LJII(ReplyType.Reject.ordinal(), i2, this.Dh(), j, secToUserId);
                }
                C316620CMn.LJJIII(exception);
            }
        });
    }

    @Override // X.C0CL8
    public void LJIJI(String str, TextureView textureView, int i, int i2) throws JSONException {
        String str2;
        Mh();
        long j = C0C7H.LJIIJ().LJ;
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null) {
            str2 = c316640CMpLIZ.d;
        } else {
            str2 = null;
        }
        if (TextUtils.equals(str, str2) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        if (TextUtils.equals(str, str2) && this.i > 0) {
            C316620CMn.LJJIIJ(getScene(), System.currentTimeMillis() - this.i, this.k, str);
            this.i = 0L;
            this.k = "";
        }
    }

    @Override // X.C0CL8
    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) throws JSONException {
        String str2;
        Mh();
        long j = C0C7H.LJIIJ().LJ;
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null) {
            str2 = c316640CMpLIZ.d;
        } else {
            str2 = null;
        }
        if (TextUtils.equals(str, str2) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        if (TextUtils.equals(str, str2) && this.i > 0) {
            C316620CMn.LJJIIJ(getScene(), System.currentTimeMillis() - this.i, this.k, str);
            this.i = 0L;
            this.k = "";
        }
    }

    @Override // X.C0CL8
    public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) throws JSONException {
        String str2;
        Mh();
        long j = C0C7H.LJIIJ().LJ;
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null) {
            str2 = c316640CMpLIZ.d;
        } else {
            str2 = null;
        }
        if (TextUtils.equals(str, str2) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        if (TextUtils.equals(str, str2) && this.i > 0) {
            C316620CMn.LJJIIJ(getScene(), System.currentTimeMillis() - this.i, this.k, str);
            this.i = 0L;
            this.k = "";
        }
    }

    public static /* synthetic */ InterfaceC316240CLb vh(BasePkInteractGuestWidget basePkInteractGuestWidget, String str, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "";
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return basePkInteractGuestWidget.uh(str, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLiveClient");
    }

    public void Ig(final int i, final int i2, final int i3, final LinkApplyType applyType, final String fromSource) {
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        th(OperateType.APPLY, i, new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0CMW
            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                C316620CMn.LJJIII(exception);
            }

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                final InterfaceC313390CAc interfaceC313390CAcPf;
                if (i == 1) {
                    InterfaceC316610CMm.t2.getClass();
                    InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
                    if (interfaceC316610CMmLIZ != null) {
                        interfaceC313390CAcPf = interfaceC316610CMmLIZ.Pf();
                    } else {
                        interfaceC313390CAcPf = null;
                    }
                    final BasePkInteractGuestWidget<T> basePkInteractGuestWidget = this;
                    final int i4 = i;
                    final int i5 = i2;
                    final int i6 = i3;
                    final LinkApplyType linkApplyType = applyType;
                    final String str = fromSource;
                    basePkInteractGuestWidget.Yh(i4, new C0C77() { // from class: X.0CMQ
                        @Override // X.C0C77
                        public final boolean LIZ() {
                            return false;
                        }

                        @Override // X.C0C77
                        public final boolean LIZIZ() {
                            return true;
                        }

                        @Override // X.C0C77
                        public final void LIZJ() {
                        }

                        @Override // X.C0C77
                        public final String getConfirmText() {
                            return "";
                        }

                        @Override // X.C0C77
                        public final String getCancelText() {
                            if (LIVE_LINKER_BEAUTY_DIALOG_ENABLE_AUDIO_APPLY.INSTANCE.getValue().booleanValue()) {
                                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119afb);
                                Intrinsics.checkNotNull(strLJJIII);
                                return strLJJIII;
                            }
                            return "";
                        }

                        @Override // X.C0C77
                        public final void onCancel() throws JSONException {
                            InterfaceC313390CAc interfaceC313390CAc = interfaceC313390CAcPf;
                            if (interfaceC313390CAc != null) {
                                interfaceC313390CAc.release();
                            }
                            if (LIVE_LINKER_BEAUTY_DIALOG_ENABLE_AUDIO_APPLY.INSTANCE.getValue().booleanValue()) {
                                C316620CMn.LJJIJ("check_link_permission_cancel", new JSONObject());
                                PkGuestLinkManager pkGuestLinkManagerBh = basePkInteractGuestWidget.Bh();
                                if (pkGuestLinkManagerBh != null) {
                                    pkGuestLinkManagerBh.LIZ(2, i5, i6, linkApplyType, false, str, null, null, null);
                                }
                            }
                        }

                        @Override // X.C0C77
                        public final void onConfirm() throws JSONException {
                            BasePkInteractGuestWidget<ILinkUserInfo> basePkInteractGuestWidget2 = basePkInteractGuestWidget;
                            basePkInteractGuestWidget2.k = "invite";
                            PkGuestLinkManager pkGuestLinkManagerBh = basePkInteractGuestWidget2.Bh();
                            if (pkGuestLinkManagerBh != null) {
                                pkGuestLinkManagerBh.LIZ(i4, i5, i6, linkApplyType, false, str, null, null, null);
                            }
                            C316620CMn.LJJIJ("check_link_permission_success", new JSONObject());
                            InterfaceC313390CAc interfaceC313390CAc = interfaceC313390CAcPf;
                            if (interfaceC313390CAc != null) {
                                interfaceC313390CAc.release();
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
                        @Override // X.C0C77
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final X.C20993716yq getSurfaceView() {
                            /*
                                r11 = this;
                                X.0CAc r0 = r7
                                if (r0 == 0) goto L48
                                X.0Ovs r7 = r0.getLiveStream()
                                if (r7 == 0) goto L48
                                r3 = 9200013(0x8c618d, float:1.2891964E-38)
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
                                java.lang.String r2 = "pk audience open beauty dialog"
                                if (r0 != 0) goto L52
                                r0 = 1
                                java.lang.Object[] r8 = new java.lang.Object[r0]
                                r1 = 0
                                r8[r1] = r2
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
                                if (r0 != 0) goto L52
                                com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                r3.<init>()
                                com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                                java.lang.String r0 = "(Ljava/lang/String;)V"
                                r10.<init>(r1, r0)
                                r0 = 345596232(0x14996148, float:1.5487423E-26)
                                r10.setHashTokenValue(r0)
                                r10.psm = r1
                                r4 = 9200013(0x8c618d, float:1.2891964E-38)
                                java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
                                java.lang.String r6 = "stopAudioCapture"
                                java.lang.String r9 = "void"
                                com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                                boolean r0 = r0.isIntercept()
                                if (r0 == 0) goto L52
                            L48:
                                X.0CAc r1 = r7
                                if (r1 == 0) goto L56
                                X.16yq r0 = new X.16yq
                                r0.<init>(r1)
                                return r0
                            L52:
                                r7.LJJJJLI(r2)
                                goto L48
                            L56:
                                r0 = 0
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C0CMQ.getSurfaceView():X.16yq");
                        }
                    });
                    return;
                }
                PkGuestLinkManager pkGuestLinkManagerBh = this.Bh();
                if (pkGuestLinkManagerBh != null) {
                    pkGuestLinkManagerBh.LIZ(i, i2, i3, applyType, false, fromSource, null, null, null);
                }
                C316620CMn.LJJIJ("check_link_permission_success", new JSONObject());
            }
        });
    }
}
