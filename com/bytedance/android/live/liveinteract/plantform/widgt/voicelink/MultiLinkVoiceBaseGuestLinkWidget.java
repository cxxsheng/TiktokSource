package com.bytedance.android.live.liveinteract.plantform.widgt.voicelink;

import X.C07ED;
import X.C0BP0;
import X.C0BP1;
import X.C0C58;
import X.C0C5D;
import X.C0C62;
import X.C0C7H;
import X.C0C84;
import X.C0C8S;
import X.C0C95;
import X.C0C9E;
import X.C0CAV;
import X.C0CB7;
import X.C0CBI;
import X.C0CC8;
import X.C0CDJ;
import X.C0CKM;
import X.C0CL3;
import X.C0CLA;
import X.C0PAR;
import X.C0Q6W;
import X.C12M5;
import X.C1448910nhO;
import X.C1448920nhP;
import X.C1451820nm5;
import X.C1472005il;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C212616182h;
import X.C274780Aj3;
import X.C294890BaO;
import X.C294920BaR;
import X.C294960BaV;
import X.C297540Bef;
import X.C306940Btp;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309450Bxs;
import X.C310290BzE;
import X.C312820C7x;
import X.C312970C8m;
import X.C313040C8t;
import X.C313050C8u;
import X.C313100C8z;
import X.C313200C9j;
import X.C314730CFg;
import X.C640880OyB;
import X.C641020OyP;
import X.C918490Zts;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1448940nhR;
import X.InterfaceC270600AcJ;
import X.InterfaceC307540Bun;
import X.InterfaceC311570C3c;
import X.InterfaceC313180C9h;
import X.InterfaceC313400CAd;
import X.InterfaceC313450CAi;
import X.InterfaceC313580CAv;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragmentV2;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkPaidLinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler;
import com.bytedance.android.live.liveinteract.plantform.model.GameInviteInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.live.liveinteract.voicechat.dialog.AudioTalkBeInvitedDialogV2;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.liveinteract.widget.widget.LinkFollowGuideDialog;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPaidInfoResponse;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.alog.TTLiveALogTag;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes52.dex */
public abstract class MultiLinkVoiceBaseGuestLinkWidget extends MultiLinkBaseGuestLinkWidget<ILinkPlayerInfoBridge> implements C0CC8 {
    public C0CDJ A;
    public RtcHandler B;
    public InterfaceC307540Bun C;
    public final CompositeDisposable C1;
    public String D;
    public LinkApplyType E;
    public boolean F;
    public long G;
    public boolean H;
    public boolean H0;
    public LinkResultDialogFragmentV2 H1;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5949J;
    public String K;
    public String L;
    public boolean L0;
    public Disposable L1;
    public String M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public int f5950O;
    public LinkApplyType P;
    public GuestTalkBeInvitedDialog P0;
    public KtvMusic Q;
    public String R;
    public String S;
    public IMicPosTagInfo T;
    public IMessageBoardInfo U;
    public IAudienceActionSource V;
    public LinkFollowGuideDialog V0;
    public C310290BzE W;

    /* renamed from: X, reason: collision with root package name */
    public LiveDialog f5951X;

    /* renamed from: Y, reason: collision with root package name */
    public String f5952Y;
    public boolean Z;
    public ChatMatchWidget b1;
    public VoiceChatMuteManager g1;
    public C0C95 p1;
    public InterfaceC313580CAv u1;
    public boolean v1;
    public boolean x1;
    public InterfaceC311570C3c y1;
    public InterfaceC639450Ovs z;

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CA4
    public /* bridge */ /* synthetic */ void A2() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313320C9v
    public void Fb(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJII(long j, Exception exc) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJJ() {
    }

    @Override // X.C0CC8
    public abstract /* synthetic */ void LJLJJI(IRoom iRoom);

    @Override // X.C0CC8
    public abstract /* synthetic */ void LJLLJ(IRoom iRoom);

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313220C9l
    public void LLIIJLIL(ILinkerMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313220C9l
    public void LLJJJJLIIL(ILinkSettingNotifyMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    public final void Li() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget
    public int Oh() {
        return 8;
    }

    public abstract int Oi();

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CA3
    public /* bridge */ /* synthetic */ void W4() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.C0C8F
    public int getScene() {
        return 8;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget
    public void hi(List invitedList, List list) {
        Intrinsics.checkNotNullParameter(invitedList, "invitedList");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313240C9n
    public void ia(IBaseUser user, Throwable th) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract C0CAV tj();

    public final IAudienceActionSource Mi() {
        return this.V;
    }

    public final InterfaceC311570C3c Ni() {
        return this.y1;
    }

    public final String Pi() {
        return this.f5952Y;
    }

    public final LinkResultDialogFragmentV2 Qi() {
        return this.H1;
    }

    public final String Ri() {
        return this.L;
    }

    public final String Si() {
        return this.D;
    }

    public final ChatMatchWidget Ti() {
        return this.b1;
    }

    public final CompositeDisposable Ui() {
        return this.C1;
    }

    public final String Vi() {
        return this.S;
    }

    public final InterfaceC639450Ovs Wi() {
        return this.z;
    }

    @Override // X.C0CC8
    public C0CDJ X4() {
        return this.A;
    }

    public final boolean Xi() {
        return this.x1;
    }

    public final InterfaceC313580CAv Yi() {
        return this.u1;
    }

    public final GuestTalkBeInvitedDialog Zi() {
        return this.P0;
    }

    public final boolean aj() {
        return this.H;
    }

    @Override // X.C0CC8
    public InterfaceC639450Ovs bd() {
        return this.z;
    }

    public final boolean bj() {
        return this.I;
    }

    public final KtvMusic cj() {
        return this.Q;
    }

    public final String dj() {
        return this.R;
    }

    public final LinkApplyType ej() {
        return this.E;
    }

    public final C0CDJ fj() {
        return this.A;
    }

    public final InterfaceC307540Bun getMStore() {
        return this.C;
    }

    public final IMessageBoardInfo gj() {
        return this.U;
    }

    public final IMicPosTagInfo hj() {
        return this.T;
    }

    public final boolean jj() {
        return this.Z;
    }

    public final boolean lj() {
        return this.H0;
    }

    public final C0C95 mj() {
        return this.p1;
    }

    public final RtcHandler nj() {
        return this.B;
    }

    public final C310290BzE oj() {
        return this.W;
    }

    public final long pj() {
        return this.G;
    }

    public final boolean qj() {
        return this.N;
    }

    public final String rj() {
        return this.M;
    }

    public final boolean sj() {
        return this.L0;
    }

    public final boolean vj() {
        return this.F;
    }

    public final boolean wj() {
        return this.f5949J;
    }

    public final boolean yj() {
        return this.v1;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget
    public LinkUserInfoCenterV2 Hh() {
        return Lh();
    }

    @Override // X.C0CC8
    public RtcHandler LLJJJIL() {
        return Ih().LJJIIJ;
    }

    public final boolean xj() {
        if (this.g1 != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313270C9q
    public void LLLLLLLZIL() {
        super.LLLLLLLZIL();
        ChatMatchWidget chatMatchWidget = this.b1;
        if (chatMatchWidget != null) {
            chatMatchWidget.LLLLLLLZIL();
        }
    }

    public final VoiceChatMuteManager ij() {
        VoiceChatMuteManager voiceChatMuteManager = this.g1;
        if (voiceChatMuteManager != null) {
            return voiceChatMuteManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onStart() {
        if (this.B != null) {
            Ih().LJJIIJ = this.B;
        }
        super.onStart();
    }

    public final void Ki() {
        LinkFollowGuideDialog linkFollowGuideDialog = this.V0;
        if (linkFollowGuideDialog != null && linkFollowGuideDialog.isShowing()) {
            LinkFollowGuideDialog linkFollowGuideDialog2 = this.V0;
            Intrinsics.checkNotNull(linkFollowGuideDialog2);
            linkFollowGuideDialog2.dismiss();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI;
        super.onCreate();
        C0CBI c0cbiLLZ = LLZ();
        if (c0cbiLLZ != null && (interfaceC313450CAiLJJIJIIJI = c0cbiLLZ.LJJIJIIJI()) != null) {
            interfaceC313450CAiLJJIJIIJI.LJIILJJIL(this);
        }
        Ii();
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        this.S = TalkRoomLogUtils.LJIIJJI;
    }

    private final boolean isKtvOn() {
        if (C309430Bxq.LJ() == 9) {
            return true;
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa = C309360Bxj.LJI(this).Ka();
        if (interfaceC1162204ZtKa != null) {
            return interfaceC1162204ZtKa.getValue().booleanValue();
        }
        return false;
    }

    public final int LJLLILLLL() {
        if (isKtvOn()) {
            Integer numLJI = C309430Bxq.LJI();
            if (numLJI != null && numLJI.intValue() == 61) {
                return -1;
            }
            return 9;
        }
        C0CAV c0cavTj = tj();
        if (c0cavTj != null) {
            return c0cavTj.LJLLILLLL();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void i4() {
        C0CL3 c0cl3LJJJJIZL;
        super.i4();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPreStartRtc ");
        sb.append(C309450Bxs.LIZ());
        ALogger.i("initMultiRenderView", StringBuilderCache.release(sb));
        if (C309450Bxs.LIZ()) {
            ALogger.i("initMultiRenderView", "setDisplayPlanarRender");
            C0CBI c0cbiLLZ = LLZ();
            if (c0cbiLLZ != null && (c0cl3LJJJJIZL = c0cbiLLZ.LJJJJIZL()) != null) {
                c0cl3LJJJJIZL.LJI(true);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget
    public int xh() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2Hh = Hh();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS = linkUserInfoCenterV2Hh.S(currentUserIdStr, C0C58.LJIIL().LJFF);
        if (iLinkPlayerInfoBridgeS != null) {
            return iLinkPlayerInfoBridgeS.getSilenceStatus();
        }
        return -1;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        DialogFragment dialogFragment;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        String str = this.S;
        if (str == null) {
            str = "";
        }
        TalkRoomLogUtils.LJIIJJI = str;
        if (!this.C1.isDisposed()) {
            this.C1.dispose();
        }
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialog = this.P0;
        if (guestTalkBeInvitedDialog != null && guestTalkBeInvitedDialog.isShowing()) {
            GuestTalkBeInvitedDialog guestTalkBeInvitedDialog2 = this.P0;
            Intrinsics.checkNotNull(guestTalkBeInvitedDialog2);
            guestTalkBeInvitedDialog2.dismiss();
        }
        Fragment fragmentFindFragmentByTag = null;
        this.H1 = null;
        Context context = this.context;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            LinkResultDialogFragment.Companion.getClass();
            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(LinkResultDialogFragment.TAG);
        }
        if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        super.onDestroy();
    }

    private final void Ii() {
        String strValueOf;
        int value;
        int value2;
        C306940Btp.LIZIZ.LIZIZ = false;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter instanceof IMiddlewarePageFilter) {
            IMiddlewarePageFilter iMiddlewarePageFilter = (IMiddlewarePageFilter) filter;
            String applySource = iMiddlewarePageFilter.getApplySource();
            if (!TextUtils.isEmpty(applySource)) {
                this.D = applySource;
            }
            if (TextUtils.isEmpty(this.D)) {
                strValueOf = String.valueOf(105);
            } else {
                strValueOf = this.D;
                Intrinsics.checkNotNull(strValueOf);
            }
            String chatAutoJoin = iMiddlewarePageFilter.getChatAutoJoin();
            int applyType = iMiddlewarePageFilter.getApplyType();
            int value3 = applyType;
            C312970C8m c312970C8m = new C312970C8m(-1, C918490Zts.LIZLLL(strValueOf), applyType, 0, null, false, null, null, 0, 0, 0, false, false, 0, null, null, 0, 262136);
            if (chatAutoJoin != null && TextUtils.equals(chatAutoJoin, "true")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("voice_auto_apply from ");
                sb.append(this.D);
                sb.append(' ');
                sb.append(value3);
                ALogger.w("ttlive_link", StringBuilderCache.release(sb));
                c312970C8m.LJII = "voice_auto_apply";
                if (isKtvOn()) {
                    if (value3 > 0) {
                        value2 = value3;
                    } else {
                        value2 = LinkApplyType.CITYSONG.getValue();
                    }
                    c312970C8m.LIZJ = value2;
                } else {
                    if (value3 > 0) {
                        value = value3;
                    } else {
                        value = LinkApplyType.CITY.getValue();
                    }
                    c312970C8m.LIZJ = value;
                }
                x4(c312970C8m, null);
            }
            String autoLinkMic = iMiddlewarePageFilter.getAutoLinkMic();
            String autoLinkMicReplyAction = iMiddlewarePageFilter.getAutoLinkMicReplyAction();
            String str = "";
            if (autoLinkMicReplyAction == null) {
                autoLinkMicReplyAction = "";
            }
            String autoLinkMicFromSecUid = iMiddlewarePageFilter.getAutoLinkMicFromSecUid();
            String autoLinkMicFromUid = iMiddlewarePageFilter.getAutoLinkMicFromUid();
            if (autoLinkMicFromUid == null) {
                autoLinkMicFromUid = "";
            }
            if ((TextUtils.equals(autoLinkMicReplyAction, "") || TextUtils.equals(autoLinkMicReplyAction, "apply")) && TextUtils.equals(autoLinkMic, "true")) {
                DataCenter dataCenter = this.dataCenter;
                Boolean bool = Boolean.FALSE;
                if (!((Boolean) dataCenter.get("data_strong_reach_auto_apply_already", (String) bool)).booleanValue()) {
                    DataCenter dataCenter2 = this.dataCenter;
                    Boolean bool2 = Boolean.TRUE;
                    dataCenter2.lambda$put$1("data_strong_reach_auto_apply_already", bool2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("voice_auto_linkmic from ");
                    sb2.append(this.D);
                    sb2.append(' ');
                    sb2.append(value3);
                    ALogger.w("ttlive_link", StringBuilderCache.release(sb2));
                    this.F = true;
                    c312970C8m.LJII = "voice_auto_linkmic";
                    if (isKtvOn()) {
                        if (value3 <= 0) {
                            value3 = LinkApplyType.NORMAL.getValue();
                        }
                        c312970C8m.LIZJ = value3;
                    } else {
                        if (value3 <= 0) {
                            value3 = LinkApplyType.STRONG_REACH.getValue();
                        }
                        c312970C8m.LIZJ = value3;
                    }
                    DataCenter dataCenter3 = this.dataCenter;
                    if (dataCenter3 != null && Intrinsics.areEqual(dataCenter3.get("cmd_open_paid_link_setting_panel_after_fetch_audience_setting", (String) bool), bool2)) {
                        x4(c312970C8m, null);
                        return;
                    }
                    Disposable disposableSubscribe = Observable.timer(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, c312970C8m, 32), 145));
                    this.L1 = disposableSubscribe;
                    if (disposableSubscribe == null) {
                        return;
                    }
                    this.C1.add(disposableSubscribe);
                    return;
                }
            }
            if (!TextUtils.equals(autoLinkMicReplyAction, "reply") || !TextUtils.equals(autoLinkMic, "true") || ((Boolean) this.dataCenter.get("data_strong_reach_auto_apply_already", (String) Boolean.FALSE)).booleanValue()) {
                return;
            }
            this.dataCenter.lambda$put$1("data_strong_reach_auto_apply_already", Boolean.TRUE);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("voice_auto_linkmic from ");
            sb3.append(this.D);
            sb3.append(' ');
            sb3.append(value3);
            ALogger.w("ttlive_link", StringBuilderCache.release(sb3));
            this.F = true;
            InterfaceC313180C9h interfaceC313180C9hGh = Mh().Gh();
            Intrinsics.checkNotNull(interfaceC313180C9hGh);
            IRoom mRoom = getMRoom();
            Intrinsics.checkNotNull(mRoom);
            long roomId = mRoom.getRoomId();
            if (autoLinkMicFromSecUid != null) {
                str = autoLinkMicFromSecUid;
            }
            interfaceC313180C9hGh.LJIIIZ(new C313200C9j(ReplyType.Agree.ordinal(), 0, str, roomId, autoLinkMicFromUid, 48));
        }
    }

    public final void qk() throws JSONException {
        if (C0Q6W.LJJZ()) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String applySource = this.D;
            Intrinsics.checkNotNull(applySource);
            int i = C294890BaO.LIZ;
            Intrinsics.checkNotNullParameter(applySource, "applySource");
            String str = C0Q6W.LJIILIIL().applyLinkSchema;
            if (!TextUtils.isEmpty(str)) {
                HashMap map = new HashMap();
                String strLJIIIIZZ = C297540Bef.LJIIIIZZ(C309430Bxq.LJI());
                if (strLJIIIIZZ != null) {
                    map.put("layout_type", strLJIIIIZZ);
                }
                map.put("function_type2", TalkRoomLogUtils.LJIIIIZZ);
                map.put("live_type", "voice_live");
                if (Intrinsics.areEqual(applySource, String.valueOf(101))) {
                    map.put("request_page", "seat");
                } else if (Intrinsics.areEqual(applySource, String.valueOf(102))) {
                    map.put("request_page", "bottom");
                } else if (Intrinsics.areEqual(applySource, "113")) {
                    map.put("request_page", "card");
                } else if (Intrinsics.areEqual(applySource, "114") || C0C58.LJIIL().LJJIJIL == 114) {
                    map.put("request_page", "live_song");
                } else {
                    map.put("request_page", "");
                }
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
                String strLIZIZ = C1472005il.LIZIZ(str, map);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("applySchema = ");
                sb.append(strLIZIZ);
                ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, strLIZIZ);
            }
            sk(false);
            String str2 = this.D;
            Intrinsics.checkNotNull(str2);
            C294960BaV.LIZJ(str2);
            return;
        }
        LinkPaidLinkApi linkPaidLinkApi = (LinkPaidLinkApi) LiveClient.get().getService(LinkPaidLinkApi.class);
        IRoom mRoom = getMRoom();
        Intrinsics.checkNotNull(mRoom);
        Single<C12M5<IPaidInfoResponse>> paidInfoBeforeApply = linkPaidLinkApi.getPaidInfoBeforeApply(mRoom.getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = paidInfoBeforeApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 310), 145), new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 47), 145));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.C1.add(disposableSubscribe);
    }

    public final void Bj(IAudienceActionSource iAudienceActionSource) {
        this.V = iAudienceActionSource;
    }

    public final void Dj(boolean z) {
        this.F = z;
    }

    public final void Fj(InterfaceC311570C3c interfaceC311570C3c) {
        this.y1 = interfaceC311570C3c;
    }

    public final void Gj(boolean z) {
        this.f5949J = z;
    }

    public final void Ij(LinkResultDialogFragmentV2 linkResultDialogFragmentV2) {
        this.H1 = linkResultDialogFragmentV2;
    }

    public final void Kj(String str) {
        this.D = str;
    }

    @Override // X.C0CC8
    public void LLLZ(RtcHandler rtcHandler) {
        this.B = rtcHandler;
    }

    public final void Lj(ChatMatchWidget chatMatchWidget) {
        this.b1 = chatMatchWidget;
    }

    public final void Mj(String str) {
        this.S = str;
    }

    public final void Nj(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.z = interfaceC639450Ovs;
    }

    public final void Oj(boolean z) {
        this.x1 = z;
    }

    @Override // X.C0CC8
    public void Pe(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.z = interfaceC639450Ovs;
    }

    public final void Pj(InterfaceC313580CAv interfaceC313580CAv) {
        this.u1 = interfaceC313580CAv;
    }

    public final void Qj(GuestTalkBeInvitedDialog guestTalkBeInvitedDialog) {
        this.P0 = guestTalkBeInvitedDialog;
    }

    public final void Rj(boolean z) {
        this.H = z;
    }

    public final void Sj(boolean z) {
        this.I = z;
    }

    public final void Tj(KtvMusic ktvMusic) {
        this.Q = ktvMusic;
    }

    public final void Uj(String str) {
        this.R = str;
    }

    public final void Vj(LinkApplyType linkApplyType) {
        this.E = linkApplyType;
    }

    public final void Wj(C0CDJ c0cdj) {
        this.A = c0cdj;
    }

    public final void Xj(IMessageBoardInfo iMessageBoardInfo) {
        this.U = iMessageBoardInfo;
    }

    public final void Yj(IMicPosTagInfo iMicPosTagInfo) {
        this.T = iMicPosTagInfo;
    }

    public final void bk(boolean z) {
        this.Z = z;
    }

    public final void ck(boolean z) {
        this.H0 = z;
    }

    public final void dk(C0C95 c0c95) {
        this.p1 = c0c95;
    }

    public final void ek(RtcHandler rtcHandler) {
        this.B = rtcHandler;
    }

    public final void fk(InterfaceC307540Bun interfaceC307540Bun) {
        this.C = interfaceC307540Bun;
    }

    public final void gk(C310290BzE c310290BzE) {
        this.W = c310290BzE;
    }

    public final void hk(long j) {
        this.G = j;
    }

    public final void ik(boolean z) {
        this.N = z;
    }

    public final void kk(boolean z) {
        this.L0 = z;
    }

    public final void lk(boolean z) {
        this.v1 = z;
    }

    public void uj(boolean z) {
        this.x1 = z;
    }

    @Override // X.C0CC8
    public void w5(C0CDJ c0cdj) {
        this.A = c0cdj;
    }

    public final void Hj(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f5952Y = str;
    }

    public final void Jj(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.L = str;
    }

    public final void Zj(VoiceChatMuteManager voiceChatMuteManager) {
        Intrinsics.checkNotNullParameter(voiceChatMuteManager, "<set-?>");
        this.g1 = voiceChatMuteManager;
    }

    public final void jk(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.M = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C9V
    public void onPermitSuccess(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        super.onPermitSuccess(userId);
        C0C95 c0c95 = this.p1;
        if (c0c95 != null) {
            c0c95.onPermitSuccess(userId);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313260C9p
    public void Da(C12M5<? extends IJoinChannelResult> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!isViewValid()) {
            return;
        }
        C0C8S.LIZ(5, this.context);
        C0C7H.LJIIJ().LJ = SystemClock.currentThreadTimeMillis();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313260C9p
    public void LJJJJJL(Throwable th) {
        super.LJJJJJL(th);
        if (!isViewValid()) {
            return;
        }
        if (this.I) {
            ToastUtil.centerToast(R.string.__res_0x7f11a1d4);
        } else {
            ExceptionUtils.handleException(this.context, th);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313250C9o
    public void LLJJJ(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.LLJJJ(message);
        this.L = String.valueOf(message.getLinkDuration());
        this.M = String.valueOf(message.getPaidCount());
        nk(message);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313320C9v
    public InterfaceC316240CLb Xa(String liveCoreSetting) {
        Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
        C0CDJ c0cdjCreateVoiceRoomVideoView = ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).createVoiceRoomVideoView(this.context, liveCoreSetting);
        Intrinsics.checkNotNull(c0cdjCreateVoiceRoomVideoView, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory");
        return (InterfaceC316240CLb) c0cdjCreateVoiceRoomVideoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkVoiceBaseGuestLinkWidget(C0C9E dataHolder) {
        super(dataHolder);
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = true;
        this.f5950O = -1;
        this.f5952Y = "";
        this.H0 = true;
        this.C1 = new CompositeDisposable();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313290C9s
    public void Ia(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.Ia(user);
        String nickName = user.getNickName();
        Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a207, ILinkPlayerInfoBridge.Companion.getUserNameWithCut(nickName)));
        C0CAV c0cavTj = tj();
        if (c0cavTj != null) {
            c0cavTj.M();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313300C9t
    public void LJLJI(Throwable th) throws Resources.NotFoundException {
        super.LJLJI(th);
        if (!isViewValid()) {
            return;
        }
        this.H0 = true;
        this.Z = true;
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a26d);
        InterfaceC311570C3c interfaceC311570C3c = this.y1;
        if (interfaceC311570C3c != null) {
            interfaceC311570C3c.LIZ();
        }
    }

    private final void pk(final ILeaveChannelResponse iLeaveChannelResponse) {
        String str = String.format("showLinkResultDialog, showLinkResultDialog: %s", Arrays.copyOf(new Object[]{iLeaveChannelResponse}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.i("VoiceGuestLinkWidget", str);
        if (iLeaveChannelResponse == null) {
            return;
        }
        C0BP1 c0bp1 = new C0BP1() { // from class: X.0C8s
            @Override // X.C0BP1
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C0BP1
            public final void LIZ(Map map, boolean z) {
                ILeaveChannelResponse iLeaveChannelResponse2 = iLeaveChannelResponse;
                Intrinsics.checkNotNull(iLeaveChannelResponse2);
                IRoom mRoom = this.getMRoom();
                Intrinsics.checkNotNull(mRoom);
                TalkRoomLogUtils.LJJL(iLeaveChannelResponse2, mRoom, this.Vi(), C918490Zts.LIZLLL(this.Si()), this.aj(), this.Oi(), z, C309430Bxq.LJJJJLL(), this.ej(), null);
            }
        };
        if (C309430Bxq.LJIILJJIL(C309430Bxq.LJI())) {
            if (C309430Bxq.LJIJJLI()) {
                LinkResultDialogFragmentV2.Companion.getClass();
                Observable<Long> observableTimer = Observable.timer(LinkResultDialogFragmentV2.FETCH_DELAY_SEC, TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS229S0300000_6(this, iLeaveChannelResponse, c0bp1, 6), 145)), this.C1);
                return;
            }
            LinkResultDialogFragment.Companion.getClass();
            LinkResultDialogFragment linkResultDialogFragmentLIZ = C0BP0.LIZ(iLeaveChannelResponse, c0bp1);
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            linkResultDialogFragmentLIZ.show(supportFragmentManager, LinkResultDialogFragment.TAG);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0C8u] */
    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313250C9o
    public void C(ILinkerMessageBridge message) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(message, "message");
        super.C(message);
        if (message.getMKickOut() != null) {
            ILinkerKickOutContent mKickOut = message.getMKickOut();
            Integer numValueOf2 = null;
            if (mKickOut != null) {
                numValueOf = Integer.valueOf(mKickOut.getLink_duration());
            } else {
                numValueOf = null;
            }
            this.L = String.valueOf(numValueOf);
            ILinkerKickOutContent mKickOut2 = message.getMKickOut();
            if (mKickOut2 != null) {
                numValueOf2 = Integer.valueOf(mKickOut2.getPaid_count());
            }
            this.M = String.valueOf(numValueOf2);
        }
        if (C309430Bxq.LJIJJLI()) {
            ?? r4 = new C0BP1() { // from class: X.0C8u
                @Override // X.C0BP1
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.C0BP1
                public final void LIZ(Map map, boolean z) {
                    TalkRoomLogUtils.LJJL(null, this.LIZ.getMRoom(), this.LIZ.Vi(), C918490Zts.LIZLLL(this.LIZ.Si()), this.LIZ.aj(), this.LIZ.Oi(), z, C309430Bxq.LJJJJLL(), this.LIZ.ej(), map);
                }
            };
            if (C309430Bxq.LJIILJJIL(C309430Bxq.LJI())) {
                LinkResultDialogFragmentV2.Companion.getClass();
                Observable<Long> observableTimer = Observable.timer(LinkResultDialogFragmentV2.FETCH_DELAY_SEC, TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS229S0300000_6(this, message, (C313050C8u) r4, 5), 145)), this.C1);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0C8t] */
    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313250C9o
    public void LJLIIIL(ILinkerMessageBridge message) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(message, "message");
        super.LJLIIIL(message);
        if (message.getMKickOut() != null) {
            ILinkerKickOutContent mKickOut = message.getMKickOut();
            Integer numValueOf2 = null;
            if (mKickOut != null) {
                numValueOf = Integer.valueOf(mKickOut.getLink_duration());
            } else {
                numValueOf = null;
            }
            this.L = String.valueOf(numValueOf);
            ILinkerKickOutContent mKickOut2 = message.getMKickOut();
            if (mKickOut2 != null) {
                numValueOf2 = Integer.valueOf(mKickOut2.getPaid_count());
            }
            this.M = String.valueOf(numValueOf2);
            if (C309430Bxq.LJIJJLI()) {
                ?? r4 = new C0BP1() { // from class: X.0C8t
                    @Override // X.C0BP1
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.C0BP1
                    public final void LIZ(Map map, boolean z) {
                        TalkRoomLogUtils.LJJL(null, this.LIZ.getMRoom(), this.LIZ.Vi(), C918490Zts.LIZLLL(this.LIZ.Si()), this.LIZ.aj(), this.LIZ.Oi(), z, C309430Bxq.LJJJJLL(), this.LIZ.ej(), map);
                    }
                };
                if (C309430Bxq.LJIILJJIL(C309430Bxq.LJI())) {
                    LinkResultDialogFragmentV2.Companion.getClass();
                    Observable<Long> observableTimer = Observable.timer(LinkResultDialogFragmentV2.FETCH_DELAY_SEC, TimeUnit.MILLISECONDS);
                    Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                    RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS229S0300000_6(this, message, (C313040C8t) r4, 4), 145)), this.C1);
                }
            }
        }
    }

    public final void sk(boolean z) {
        if (z) {
            if (this.f5951X == null) {
                LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 2);
                builder.LJFF(R.string.__res_0x7f11a1cd);
                this.f5951X = builder.LIZ();
            }
            LiveDialog liveDialog = this.f5951X;
            Intrinsics.checkNotNull(liveDialog);
            if (!liveDialog.isShowing()) {
                LiveDialog liveDialog2 = this.f5951X;
                Intrinsics.checkNotNull(liveDialog2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialog2);
                return;
            }
            return;
        }
        LiveDialog liveDialog3 = this.f5951X;
        if (liveDialog3 == null) {
            return;
        }
        Intrinsics.checkNotNull(liveDialog3);
        if (!liveDialog3.isShowing()) {
            return;
        }
        LiveDialog liveDialog4 = this.f5951X;
        Intrinsics.checkNotNull(liveDialog4);
        liveDialog4.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313250C9o
    public void Hb(ILinkMicMessageBridge linkMicMessage) {
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialogLIZ;
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialog;
        Intrinsics.checkNotNullParameter(linkMicMessage, "linkMicMessage");
        super.Hb(linkMicMessage);
        this.G = System.currentTimeMillis();
        this.f5952Y = linkMicMessage.getFromUserIdStr();
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialog2 = this.P0;
        if (guestTalkBeInvitedDialog2 != null) {
            Intrinsics.checkNotNull(guestTalkBeInvitedDialog2);
            if (guestTalkBeInvitedDialog2.isShowing()) {
                return;
            }
        }
        GameInviteInfo gameInviteInfo = linkMicMessage.getGameInviteInfo();
        if (gameInviteInfo != null && gameInviteInfo.isGameInvite()) {
            this.S = "game_invite";
        } else if (linkMicMessage.getMessageBoardInfo() != null) {
            this.S = "gift_message_invite";
            this.U = linkMicMessage.getMessageBoardInfo();
        } else {
            this.S = "invite";
        }
        C306940Btp.LIZIZ.LIZIZ = false;
        if (((Boolean) C0Q6W.LLJJJ.getValue(null, C0Q6W.LIZ[142])).booleanValue()) {
            C0C84 c0c84 = AudioTalkBeInvitedDialogV2.Companion;
            IRoom room = getMRoom();
            Intrinsics.checkNotNull(room);
            c0c84.getClass();
            Intrinsics.checkNotNullParameter(room, "room");
            guestTalkBeInvitedDialogLIZ = new AudioTalkBeInvitedDialogV2();
            guestTalkBeInvitedDialogLIZ.setRoom(room);
            guestTalkBeInvitedDialogLIZ.setLinkMicMessage(linkMicMessage);
        } else {
            C312820C7x c312820C7x = GuestTalkBeInvitedDialog.Companion;
            IRoom mRoom = getMRoom();
            Intrinsics.checkNotNull(mRoom);
            c312820C7x.getClass();
            guestTalkBeInvitedDialogLIZ = C312820C7x.LIZ(mRoom, linkMicMessage);
        }
        this.P0 = guestTalkBeInvitedDialogLIZ;
        guestTalkBeInvitedDialogLIZ.setReplyCallback(new ALambdaS531S0200000_6(this, linkMicMessage, 11));
        FragmentActivity fragmentActivityLIZ = C0C5D.LIZ(this.context);
        if (fragmentActivityLIZ != null && (guestTalkBeInvitedDialog = this.P0) != null) {
            FragmentManager supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            guestTalkBeInvitedDialog.show(supportFragmentManager, "GuestTalkBeInvitedDialog");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.InterfaceC316450CLw
    public void LJL(C641020OyP c641020OyP) {
        Config.InteractMode interactModeLIZ;
        if (c641020OyP == null) {
            return;
        }
        if (((Boolean) C0Q6W.E.getValue(null, C0Q6W.LIZ[262])).booleanValue()) {
            interactModeLIZ = C314730CFg.LIZ(0);
        } else {
            interactModeLIZ = Config.InteractMode.FM;
        }
        String str = C0C58.LJIIL().LJIIJ;
        c641020OyP.LJJJLZIJ = "#322542";
        c641020OyP.LIZIZ = this.context;
        c641020OyP.LIZLLL = str;
        c641020OyP.LJJIIZI = 5;
        c641020OyP.LJIIJ(C640880OyB.LJII);
        c641020OyP.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
        c641020OyP.LJIILJJIL = interactModeLIZ;
        c641020OyP.LJJ = 300;
        c641020OyP.LJIIJJI = Config.Character.GUEST;
        c641020OyP.LJJJJZI = 3;
        c641020OyP.LJIIJ = Config.Type.VIDEO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateConfig ");
        sb.append(C309450Bxs.LIZ());
        ALogger.i("initMultiRenderView", StringBuilderCache.release(sb));
        if (C309450Bxs.LIZ()) {
            c641020OyP.LJJIZ = true;
            C0CB7.LJJJJL(true);
        } else {
            C0CB7.LJJJJL(false);
        }
        if (C0Q6W.LLFII()) {
            c641020OyP.LJJLIIIJJI = 1;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313300C9t
    public void LLLLLJIL(ILeaveChannelResponse iLeaveChannelResponse) {
        super.LLLLLJIL(iLeaveChannelResponse);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Boolean bool = Boolean.TRUE;
            dataCenter.lambda$put$1("DATA_DISCONNECT_LINK", bool);
            this.dataCenter.lambda$put$1("DATA_DISCONNECT_LINK_BYSELF", bool);
        }
        C0CKM c0ckm = C0CKM.LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0ckm.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0ckm.LIZJ("sense_disconnect_by_self", linkedHashMap, callback, config);
        if (!isViewValid()) {
            return;
        }
        Intrinsics.checkNotNull(iLeaveChannelResponse);
        this.M = String.valueOf(iLeaveChannelResponse.getPaid_count());
        this.L = String.valueOf(iLeaveChannelResponse.getLink_duration());
        if ((C309430Bxq.LJIJJLI() || !this.Z) && iLeaveChannelResponse.getControlType() == 1) {
            rk("leave");
        }
        this.L0 = false;
        ij().LJIJI(false);
        if (this.H0) {
            ToastUtil.centerToast(R.string.__res_0x7f11a205);
        }
        this.H0 = true;
        if (this.Z) {
            pk(iLeaveChannelResponse);
        }
        this.Z = true;
        C0CAV c0cavTj = tj();
        if (c0cavTj != null) {
            c0cavTj.s();
        }
        InterfaceC311570C3c interfaceC311570C3c = this.y1;
        if (interfaceC311570C3c != null) {
            Intrinsics.checkNotNull(interfaceC311570C3c);
            interfaceC311570C3c.LIZIZ();
            this.y1 = null;
        }
    }

    public void nk(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (ServiceManager.getService(IInteractService.class) != null && ServiceManager.getService(IMiddlewareUserService.class) != null && ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user() != null && ((IMiddlewareBaseInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAnonymousUser(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a1c8));
        } else if (!TextUtils.isEmpty(message.getPrompts())) {
            ToastUtil.centerToast(message.getPrompts());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a426);
        }
        this.H0 = false;
        this.Z = true;
        this.y1 = null;
        if (isViewValid() && !this.v1) {
            Aj(true, "kickout");
            this.dataCenter.lambda$put$1("data_talk_room_capture_audio_notification_show_state", Boolean.FALSE);
        }
        if (message.getControlType() == 1) {
            rk("kickout");
        }
    }

    private final void rk(String str) {
        String strValueOf;
        String strValueOf2;
        String str2 = C0Q6W.LJIILIIL().commentSchema;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String strValueOf3 = "";
        if (filter.getMap().get("enter_from_merge") == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(filter.getMap().get("enter_from_merge"));
        }
        if (filter.getMap().get("enter_method") == null) {
            strValueOf2 = "";
        } else {
            strValueOf2 = String.valueOf(filter.getMap().get("enter_method"));
        }
        if (filter.getMap().get("action_type") != null) {
            strValueOf3 = String.valueOf(filter.getMap().get("action_type"));
        }
        HashMap map = new HashMap();
        IRoom mRoom = getMRoom();
        Intrinsics.checkNotNull(mRoom);
        map.put("service_provider_id", mRoom.getOwnerUserIdString());
        map.put("service_order_id", this.K);
        IRoom mRoom2 = getMRoom();
        Intrinsics.checkNotNull(mRoom2);
        map.put("room_id", String.valueOf(mRoom2.getId()));
        IRoom mRoom3 = getMRoom();
        Intrinsics.checkNotNull(mRoom3);
        map.put("anchor_id", mRoom3.getOwnerUserIdString());
        map.put("live_type", "voice_live");
        map.put("enter_from_merge", strValueOf);
        map.put("enter_method", strValueOf2);
        map.put("action_type", strValueOf3);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        map.put("connection_time", this.L);
        map.put("connection_cost", this.M);
        map.put("limited_time", String.valueOf(C294920BaR.LIZ().LIZIZ));
        map.put("play_mode", "rechargeable_normal");
        String strLIZIZ = C1472005il.LIZIZ(str2, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPaidLinkCommentDialog from=");
        sb.append(str);
        sb.append(" commentSchema=");
        sb.append(strLIZIZ);
        ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.context, strLIZIZ);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313260C9p
    public void LJJLIL(C12M5<? extends IJoinChannelResult> response) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa;
        Intrinsics.checkNotNullParameter(response, "response");
        super.LJJLIL(response);
        if (!TextUtils.isEmpty(((IJoinChannelResult) response.LIZJ).getPrompt()) && getRoomContext() != null && (interfaceC1162204ZtKa = C309360Bxj.LJI(this).Ka()) != null && interfaceC1162204ZtKa.getValue().booleanValue()) {
            ToastUtil.centerToast(((IJoinChannelResult) response.LIZJ).getPrompt());
        } else if (this.f5949J) {
            ToastUtil.centerToast(R.string.__res_0x7f11a208);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a2b6);
        }
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance((FlexModel) response.LIZJ);
        Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge");
        IJoinChannelResultBridge iJoinChannelResultBridge = (IJoinChannelResultBridge) flexOriginInstance;
        C0CAV c0cavTj = tj();
        if (c0cavTj != null) {
            c0cavTj.x();
        }
        if (C0Q6W.LJIILJJIL().LJI) {
            LinkUserInfoCenterV2 linkUserInfoCenterV2Hh = Hh();
            if ((linkUserInfoCenterV2Hh instanceof LinkUserInfoCenterV2) && linkUserInfoCenterV2Hh != null) {
                linkUserInfoCenterV2Hh.LJIL(iJoinChannelResultBridge);
            }
        }
        JSONArray jSONArray = new JSONArray();
        this.K = String.valueOf(iJoinChannelResultBridge.getToken());
        Gi(iJoinChannelResultBridge.isPaidLinkmic());
        jSONArray.put(7);
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        String string = jSONArray.toString();
        IRoom mRoom = getMRoom();
        Intrinsics.checkNotNull(mRoom);
        Single<C12M5<ILinkmicAudienceSettingResponse>> audienceSettings = linkAudienceApi.getAudienceSettings(string, mRoom.getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC1419010mvA) audienceSettings.compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(107), 145), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(61), 145));
        LinkAudienceApi linkAudienceApi2 = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        IRoom mRoom2 = getMRoom();
        Intrinsics.checkNotNull(mRoom2);
        ((InterfaceC918970Zue) linkAudienceApi2.fetchInteractEntrances(mRoom2.getRoomId()).compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(19), 145), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(62), 145));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313240C9n
    public void N(IBaseUser user, List<? extends INoticeInfo> list) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.N(user, list);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313310C9u
    public void e(IAudienceLinkReplyResult iAudienceLinkReplyResult, int i) {
        super.e(iAudienceLinkReplyResult, i);
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialog = this.P0;
        if (guestTalkBeInvitedDialog != null) {
            guestTalkBeInvitedDialog.onReplySuccess();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313290C9s
    public void Je(IBaseUser user, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        super.Je(user, th);
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a231);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C9V
    public void LJIILIIL(String userId, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        super.LJIILIIL(userId, th);
        ExceptionUtils.handleException(this.context, th, R.string.__res_0x7f11a232);
        C0C95 c0c95 = this.p1;
        if (c0c95 != null) {
            c0c95.LIZ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget
    public InterfaceC316240CLb Lg(String str, boolean z) {
        C0CDJ c0cdjCreateVoiceRoomVideoView = ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).createVoiceRoomVideoView(this.context, str);
        if (c0cdjCreateVoiceRoomVideoView instanceof InterfaceC316240CLb) {
            return (InterfaceC316240CLb) c0cdjCreateVoiceRoomVideoView;
        }
        return null;
    }

    private final void Aj(boolean z, String str) {
        if (this.z != null) {
            if (z) {
                C0CBI c0cbiLLZ = LLZ();
                if (c0cbiLLZ != null) {
                    c0cbiLLZ.LJLZ(str);
                }
                this.dataCenter.lambda$put$1("data_self_is_silenced", Boolean.TRUE);
            } else {
                C0CBI c0cbiLLZ2 = LLZ();
                if (c0cbiLLZ2 != null) {
                    c0cbiLLZ2.LL(str);
                }
                this.dataCenter.lambda$put$1("data_self_is_silenced", Boolean.FALSE);
            }
            ij().o = System.currentTimeMillis();
        }
    }

    public void showFollowGuideDialog(boolean z, C07ED callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI == null) {
            return;
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtH5 = c0c62LJI.h5();
        if (interfaceC1162204ZtH5 != null) {
            interfaceC1162204ZtH5.setValue(Boolean.TRUE);
        }
        LinkFollowGuideDialog linkFollowGuideDialog = this.V0;
        if (linkFollowGuideDialog != null) {
            Intrinsics.checkNotNull(linkFollowGuideDialog);
            if (linkFollowGuideDialog.isShowing()) {
                return;
            }
        }
        LinkFollowGuideDialog linkFollowGuideDialog2 = new LinkFollowGuideDialog(this.context, C309360Bxj.LJIIJJI(this), this, z, callback);
        this.V0 = linkFollowGuideDialog2;
        Intrinsics.checkNotNull(linkFollowGuideDialog2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkFollowGuideDialog2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313320C9v
    public void cb(long j, InterfaceC316240CLb client) {
        C0CDJ c0cdj;
        Intrinsics.checkNotNullParameter(client, "client");
        if (client instanceof C0CDJ) {
            c0cdj = (C0CDJ) client;
        } else {
            c0cdj = null;
        }
        this.A = c0cdj;
        Intrinsics.checkNotNull(c0cdj);
        this.z = c0cdj.getLiveStream();
        String str = C0C58.LJIIL().LJIIJ;
        C0CBI c0cbiLLZ = LLZ();
        if (c0cbiLLZ != null) {
            c0cbiLLZ.LJJJIL(str);
        }
        if (AVLog.getLogIODevice() == null) {
            AVLog.setupLogIODevice(new C212616182h(LiveTraceLogger.inst(), TTLiveALogTag.PushStream.info));
        }
        InterfaceC313400CAd interfaceC313400CAdB1 = B1();
        if (interfaceC313400CAdB1 != null) {
            interfaceC313400CAdB1.LJIJJ(new C0CLA() { // from class: X.0C8n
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
                public final void C2(long j2, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC313320C9v
                public final void Fb(long j2, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C0CLA
                public final void K9(ILinkMicMessage msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC316280CLf
                public final void L2(Client client2, int i, long j2, Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void LJJJJ() {
                }

                @Override // X.InterfaceC316050CKi
                public final void LLFII(long j2, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C0CLA
                public final void LLIIII(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC299950BiY
                public final /* synthetic */ void LLLLL(long j2, OperateType operateType, BaseCheckException baseCheckException) {
                    C299920BiV.LIZ(operateType, baseCheckException);
                }

                @Override // X.InterfaceC299950BiY
                public final void LLLLLLLLL(long j2, OperateType operationType) {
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
                public final void LLZZ(long j2, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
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
                public final void Z1(long j2, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC316070CKk
                public final void Z6(long j2, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316080CKl
                public final void ab(long j2, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC313320C9v
                public final void cb(long j2, InterfaceC316240CLb client2) {
                    Intrinsics.checkNotNullParameter(client2, "client");
                }

                @Override // X.InterfaceC316060CKj
                public final void e5(long j2, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void g1(Client client2, String str2) {
                    C0C93.LIZIZ(client2, str2);
                }

                @Override // X.InterfaceC316350CLm
                public final /* synthetic */ void ha(int i, int i2, int i3) {
                }

                @Override // X.InterfaceC316040CKh
                public final void ja(long j2, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str2) {
                    C0C93.LIZ(interfaceC316240CLb, str2);
                }

                @Override // X.InterfaceC316040CKh
                public final void n7(long j2, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void o0() {
                }

                @Override // X.InterfaceC316080CKl
                public final void oe(long j2, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316290CLg
                public final void p3(long j2, Throwable throwable) {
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
                public final /* synthetic */ void ue(Client client2, int i, long j2, Exception exc) {
                }

                @Override // X.InterfaceC316290CLg
                public final void q1(long j2, Client client2) {
                    Intrinsics.checkNotNullParameter(client2, "client");
                    C0CBI c0cbiLLZ2 = this.a.LLZ();
                    if (c0cbiLLZ2 != null) {
                        c0cbiLLZ2.LIZJ(C0PP1.LJ(this.a.LJLLILLLL()));
                    }
                    C0CBI c0cbiLLZ3 = this.a.LLZ();
                    if (c0cbiLLZ3 != null) {
                        c0cbiLLZ3.LJIILJJIL(this.a);
                    }
                }
            }, false);
        }
        RxBus.LIZJ().LIZ(new C313100C8z("VoiceGuestLinkWidget onLiveClientInitSuccess"));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0134  */
    @Override // X.C0CC8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void x4(final X.C312970C8m r12, X.InterfaceC270600AcJ r13) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget.x4(X.0C8m, X.0AcJ):void");
    }

    public void mk(boolean z, String requestPage, int i) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        C0CAV c0cavTj = tj();
        if (c0cavTj != null) {
            c0cavTj.o(false, "bottom", -1);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313230C9m
    public void Zc(C312970C8m applyParams, long j, Throwable throwable) throws JSONException {
        Intrinsics.checkNotNullParameter(applyParams, "applyParams");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        super.Zc(applyParams, j, throwable);
        InterfaceC270600AcJ interfaceC270600AcJ = applyParams.LJIILJJIL;
        if (interfaceC270600AcJ != null) {
            Intrinsics.checkNotNull(interfaceC270600AcJ);
            interfaceC270600AcJ.LIZIZ();
        }
        if (!isViewValid()) {
            return;
        }
        sk(false);
        if (throwable instanceof ApiServerException) {
            ApiException apiException = (ApiException) throwable;
            if (apiException.getErrorCode() == 31101) {
                ChatMatchWidget chatMatchWidget = this.b1;
                if (chatMatchWidget != null) {
                    Intrinsics.checkNotNull(chatMatchWidget);
                    chatMatchWidget.Kg(null, false, "", Boolean.FALSE);
                }
            } else if (apiException.getErrorCode() == 4004091 && (C294890BaO.LJIIIZ(getMRoom()) || C294920BaR.LIZ().LIZJ)) {
                qk();
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a1cb);
        }
        this.f5949J = false;
        this.N = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x035a  */
    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313230C9m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void la(X.C312970C8m r31, long r32, X.C12M5<? extends com.bytedance.android.livesdk.chatroom.model.IApplyResult> r34) {
        /*
            Method dump skipped, instructions count: 1488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget.la(X.0C8m, long, X.12M5):void");
    }

    public void zj(KtvMusic ktvMusic, String requestType, LinkApplyType applyType, int i, InterfaceC270600AcJ interfaceC270600AcJ) {
        String title;
        int value;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        this.Q = ktvMusic;
        this.R = requestType;
        this.E = applyType;
        this.D = String.valueOf(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ktvApply:");
        if (ktvMusic != null) {
            title = ktvMusic.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        ALogger.i("ttlive_ktv", StringBuilderCache.release(sb));
        LinkApplyType linkApplyType = this.E;
        if (linkApplyType != null) {
            value = linkApplyType.getValue();
        } else {
            value = 0;
        }
        x4(new C312970C8m(-1, i, value, 0, LinkMatchType.NONE, false, "", "ktv_apply", 0, 0, 0, false, false, 0, interfaceC270600AcJ, null, 0, 245504), null);
    }
}
