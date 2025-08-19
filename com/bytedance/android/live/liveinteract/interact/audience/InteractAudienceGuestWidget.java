package com.bytedance.android.live.liveinteract.interact.audience;

import X.AbstractC312640C7f;
import X.C04YE;
import X.C07E4;
import X.C07KC;
import X.C07P4;
import X.C0BZ6;
import X.C0BZN;
import X.C0C07;
import X.C0C3E;
import X.C0C58;
import X.C0C5O;
import X.C0C61;
import X.C0C78;
import X.C0C7H;
import X.C0C8B;
import X.C0C8G;
import X.C0C8Q;
import X.C0CEH;
import X.C0CJX;
import X.C0CJY;
import X.C0CKN;
import X.C0CLP;
import X.C0CLT;
import X.C0CMF;
import X.C0PAR;
import X.C0Q6W;
import X.C1295704vQ;
import X.C12M5;
import X.C1448910nhO;
import X.C1448920nhP;
import X.C1451820nm5;
import X.C1465640o8N;
import X.C1472005il;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C1I68;
import X.C2269111Dkw;
import X.C270180Abd;
import X.C274780Aj3;
import X.C289910BHu;
import X.C292570BSa;
import X.C293250BUq;
import X.C294890BaO;
import X.C294920BaR;
import X.C294960BaV;
import X.C295830Bbu;
import X.C297020Bdp;
import X.C297540Bef;
import X.C297730Bey;
import X.C302690Bmy;
import X.C302890BnI;
import X.C304610Bq4;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C306940Btp;
import X.C306950Btq;
import X.C307240BuJ;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309570By4;
import X.C310000Byl;
import X.C310300BzF;
import X.C310340BzJ;
import X.C310440BzT;
import X.C310560Bzf;
import X.C311510C2w;
import X.C312620C7d;
import X.C312630C7e;
import X.C312650C7g;
import X.C312660C7h;
import X.C312680C7j;
import X.C312720C7n;
import X.C312740C7p;
import X.C640880OyB;
import X.C641020OyP;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1448940nhR;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1618680s7D;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC2269091Dku;
import X.InterfaceC270610AcK;
import X.InterfaceC292650BSi;
import X.InterfaceC310400BzP;
import X.InterfaceC312730C7o;
import X.InterfaceC314420CEb;
import X.InterfaceC315710CJa;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import Y.ACListenerS18S0210000_6;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS532S0100000_3;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.LinkDialog;
import com.bytedance.android.live.liveinteract.component.MultiComponentManager;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.interact.audience.context.InteractAdminContext;
import com.bytedance.android.live.liveinteract.interact.audience.context.InteractGuestContext;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestAppliedDialogV2;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestApplyDialog;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestInviteDialog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkPaidLinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.camera.SwitchCameraManager;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.core.RtcManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.voicechat.dialog.ChatRoomDistributeTipsDialog;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWave;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.DelegateSetting;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent;
import com.bytedance.android.livesdk.chatroom.model.interact.IPaidInfoResponse;
import com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.android.livesdk.message.model.IPaidOrTimeLimitChangeContent;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class InteractAudienceGuestWidget extends AbstractC312640C7f<ILinkPlayerInfoBridge> implements C0BZN, InterfaceC314420CEb, OnMessageListener, C0CMF {
    public boolean B;
    public LinkUserInfoCenterV2 C;
    public C309570By4 D;
    public boolean E;
    public IRoom F;
    public InteractAudienceGuestInviteDialog G;
    public final CompositeDisposable H;
    public C0CEH H0;
    public C0C78 I;

    /* renamed from: J, reason: collision with root package name */
    public Runnable f5873J;
    public IMessageManager K;
    public String L;
    public final Lazy L0;
    public String M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public long f5874O;
    public long P;
    public final C312680C7j P0;
    public long Q;
    public final long R;
    public Disposable S;
    public int T;
    public boolean U;
    public long V;
    public final C297020Bdp V0;
    public InteractAudienceGuestAppliedDialogV2 W;

    /* renamed from: X, reason: collision with root package name */
    public SwitchCameraManager f5875X;

    /* renamed from: Y, reason: collision with root package name */
    public C310340BzJ f5876Y;
    public final C312650C7g Z;
    public LinkApplyType b1;

    public static void Pi(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200019, liveCore)) {
            liveCore.stopVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200019, liveCore, objArr)) {
            liveCore.stopVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1069614540);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200019, "com/ss/avframework/livestreamv2/core/LiveCore", "stopVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stopVideoCapture();
    }

    public static void Qi(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200018, liveCore)) {
            liveCore.startVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200018, liveCore, objArr)) {
            liveCore.startVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1704390891);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200018, "com/ss/avframework/livestreamv2/core/LiveCore", "startVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.startVideoCapture();
    }

    public static void Ri(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200019, liveCore)) {
            liveCore.stopVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200019, liveCore, objArr)) {
            liveCore.stopVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1841739171);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200019, "com/ss/avframework/livestreamv2/core/LiveCore", "stopVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stopVideoCapture();
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // X.InterfaceC307050Bu0
    public void LLLIZZ() {
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public int Nh() {
        return 1;
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d4281;
    }

    @Override // X.C0C8F
    public int getScene() {
        return 4;
    }

    public void hj(boolean z) {
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo6if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    @Override // X.InterfaceC314420CEb
    public void l7(VideoShowMode newShowMode, VideoShowMode oldShowMode, InterfaceC312730C7o interfaceC312730C7o, String str) {
        Intrinsics.checkNotNullParameter(newShowMode, "newShowMode");
        Intrinsics.checkNotNullParameter(oldShowMode, "oldShowMode");
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC307050Bu0
    public C309570By4 LJJIJIIJI() {
        return this.D;
    }

    public final String Ti() {
        return this.L;
    }

    public final String Vi() {
        return this.M;
    }

    public final int Xi() {
        return this.N;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public int zh() {
        return this.T;
    }

    @Override // X.InterfaceC307050Bu0
    public GuestLinkManager Gh() {
        return Fh();
    }

    public int Wi() {
        return Hi();
    }

    @Override // X.InterfaceC307050Bu0
    public boolean isCurrentLinkPaid() {
        return Xh();
    }

    @Override // X.C0BZN
    public AdminLinkManager r1() {
        return Gi();
    }

    private final C2269111Dkw Ui() {
        return (C2269111Dkw) this.L0.getValue();
    }

    @Override // X.InterfaceC307050Bu0
    public int LLILLIZIL() {
        return getLinkUserCenter().LIZJ();
    }

    @Override // X.InterfaceC314420CEb
    public boolean LLLLIILLL() {
        C0C78 c0c78 = this.I;
        if (c0c78 != null) {
            return c0c78.LJJJLL();
        }
        return false;
    }

    @Override // X.InterfaceC307050Bu0
    public InterfaceC639450Ovs getLiveStream() {
        C0C78 c0c78 = this.I;
        if (c0c78 != null) {
            return c0c78.getLiveStream();
        }
        return null;
    }

    @Override // X.InterfaceC307050Bu0
    public boolean isEngineOn() {
        RtcManager rtcManagerMh = Mh();
        if (rtcManagerMh != null) {
            return rtcManagerMh.p;
        }
        return false;
    }

    public void jj() {
        Li(getLinkUserCenter().LIZ().size());
    }

    @Override // X.InterfaceC307050Bu0
    public SurfaceView t() {
        C309570By4 c309570By4 = this.D;
        if (c309570By4 != null) {
            return c309570By4.f1428m;
        }
        return null;
    }

    private final long Yi() {
        if (this.P < 0) {
            this.P = (this.f5874O - this.V) / 1000;
        }
        return this.P;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.InterfaceC316460CLx
    public void Ea() {
        RtcManager rtcManagerMh;
        if (this.B && (rtcManagerMh = Mh()) != null) {
            rtcManagerMh.LJJLIIIJ("audience background before start engine", false);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void bi() {
        super.bi();
        C309570By4 c309570By4 = this.D;
        if (c309570By4 != null) {
            c309570By4.LJJIII(true);
        }
        Runnable runnable = this.f5873J;
        if (runnable != null) {
            runnable.run();
        }
        this.f5873J = null;
    }

    public void nj() {
        if (getContext() != null && this.dataCenter != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InteractAudienceGuestApplyDialog(context, this.dataCenter));
        }
    }

    @Override // X.C0CMF
    public void onFirstRemoteVideoSend() {
        IMultiPkAudienceLinkOutService iMultiPkAudienceLinkOutService = (IMultiPkAudienceLinkOutService) ServiceManager.getService(IMultiPkAudienceLinkOutService.class);
        if (iMultiPkAudienceLinkOutService != null) {
            iMultiPkAudienceLinkOutService.onFirstRemoteVideoSend();
        }
        RtcManager rtcManagerMh = Mh();
        if (rtcManagerMh != null) {
            rtcManagerMh.j = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onStop() {
        super.onStop();
        if (C0Q6W.LJI()) {
            Ui().LJII();
        }
    }

    public final void pj() {
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            Context context = this.context;
            IRoom room = getRoom();
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            interfaceC292650BSiLIZ.ns(context, room, null, TalkRoomLogUtils.LJIL(this.f5876Y.LIZLLL, LinkApplyType.NORMAL), -1);
        }
    }

    private final boolean Si() {
        String str = null;
        boolean zBooleanValue = ((Boolean) C0Q6W.b.getValue(null, C0Q6W.LIZ[233])).booleanValue();
        Map<String, String> anchorABMap = getRoom().getAnchorABMap();
        if (anchorABMap != null) {
            str = anchorABMap.get("opt_audience_linkmic");
        }
        if (zBooleanValue) {
            if (Intrinsics.areEqual(str, ProfileManager.VERSION) || Intrinsics.areEqual(str, "3")) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void dj() {
        Lazy<MultiComponentManager> lazy = MultiComponentManager.e;
        MultiComponentManager multiComponentManagerLIZ = C312660C7h.LIZ();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        multiComponentManagerLIZ.LIZIZ(this, context, this.dataCenter, false);
        if (C668970Q5s.LJJJ()) {
            C0C8G c0c8g = (C0C8G) getScopeServiceInMultiLinkRoom(C0C8G.class);
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            c0c8g.init(context2);
        }
    }

    private final Integer ej() {
        boolean zRg;
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            zRg = c0c3eLIZ.Rg();
        } else {
            zRg = false;
        }
        HashMap<String, Integer> map = IInteractService.micRoomHostStateMap;
        if (map != null && map.containsKey("is_host_auto_apply") && zRg) {
            Integer num = map.get("is_host_auto_apply");
            map.remove("is_host_auto_apply");
            return num;
        }
        return 0;
    }

    private final void oj() {
        InteractAudienceGuestAppliedDialogV2 interactAudienceGuestAppliedDialogV2 = this.W;
        if (interactAudienceGuestAppliedDialogV2 != null && interactAudienceGuestAppliedDialogV2.isShowing()) {
            return;
        }
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        InteractAudienceGuestAppliedDialogV2 interactAudienceGuestAppliedDialogV22 = new InteractAudienceGuestAppliedDialogV2(context, dataCenter);
        this.W = interactAudienceGuestAppliedDialogV22;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(interactAudienceGuestAppliedDialogV22);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public void LJJJJ() throws JSONException {
        super.LJJJJ();
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.kh();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_interact_debug_info", new C312630C7e());
        }
        this.I = null;
        GuestLinkManager guestLinkManagerGh = Gh();
        if (guestLinkManagerGh != null) {
            guestLinkManagerGh.i = false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0C7j] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Bdp] */
    public InteractAudienceGuestWidget() {
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        Intrinsics.checkNotNullExpressionValue(c0c58LJIIL, "inst(...)");
        super(c0c58LJIIL);
        this.H = new CompositeDisposable();
        this.L = "";
        this.M = "";
        this.N = 300;
        this.P = -1L;
        this.R = 180000L;
        this.f5876Y = new C310340BzJ(null);
        this.Z = new C312650C7g();
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 79));
        this.P0 = new InterfaceC2269091Dku() { // from class: X.0C7j
            @Override // X.InterfaceC2269091Dku
            public final /* synthetic */ void LIZIZ(boolean z) {
            }

            @Override // X.InterfaceC2269091Dku
            public final void LIZ(boolean z) {
                if (z) {
                    this.LIZ.Zi("on particular page show", true);
                } else {
                    this.LIZ.bj("on particular page close");
                }
            }
        };
        this.V0 = new C310000Byl() { // from class: X.0Bdp
            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                ArrayList arrayList = new ArrayList(list);
                this.a.dataCenter.lambda$put$1("data_online_changed_list", arrayList);
                C312620C7d.LJ(arrayList.size());
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
                    Intrinsics.checkNotNull(iLinkPlayerInfoBridge);
                    if (C309430Bxq.LJJ(iLinkPlayerInfoBridge)) {
                        arrayList2.add(next);
                    }
                }
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
                if (iLinkPlayerInfoBridge2 != null) {
                    this.a.ij(iLinkPlayerInfoBridge2);
                }
            }

            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIZILJ(List<ILinkPlayerInfoBridge> list, long j, IWaitingListUser iWaitingListUser) {
                String idString;
                IBaseUser userFlex;
                Intrinsics.checkNotNullParameter(list, "list");
                Integer num = (Integer) this.a.dataCenter.get("data_link_state", (String) 0);
                Intrinsics.checkNotNull(num);
                if (C270180Abd.LIZ(num.intValue(), 2)) {
                    String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                    String idString2 = null;
                    if (C0Q6W.LJIIL()) {
                        if (iWaitingListUser != null && (userFlex = iWaitingListUser.getUserFlex()) != null) {
                            idString2 = userFlex.getIdString();
                        }
                        if (Intrinsics.areEqual(idString2, currentUserIdStr)) {
                            C0C7H.LJIIJ().LJIILL(1);
                            return;
                        }
                        return;
                    }
                    Iterator it = ((CopyOnWriteArrayList) list).iterator();
                    while (it.hasNext()) {
                        IBaseUser user = ((ILinkPlayerInfoBridge) it.next()).getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                            C0C7H.LJIIJ().LJIILL(1);
                            return;
                        }
                    }
                }
            }
        };
    }

    private final void Ni() throws JSONException {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && TextUtils.equals(((IMiddlewarePageFilter) filter).getAutoLinkMic(), "true") && !((Boolean) this.dataCenter.get("data_strong_reach_auto_apply_already", (String) Boolean.FALSE)).booleanValue()) {
            this.dataCenter.lambda$put$1("data_strong_reach_auto_apply_already", Boolean.TRUE);
            C310340BzJ c310340BzJ = this.f5876Y;
            c310340BzJ.LIZLLL = 107;
            c310340BzJ.getClass();
            c310340BzJ.LIZIZ = "invite_mutual";
            BaseGuestLinkWidget.Kg(this, 2, -1, 16, LinkApplyType.STRONG_REACH, "auto_apply_remind", null, null, null, false, false, 0, null, null, 8160, null);
        }
    }

    @Override // X.InterfaceC307050Bu0
    public void disconnect() {
        IBaseUser baseOwner;
        String nickName;
        IRoom iRoom = this.F;
        if (iRoom != null) {
            baseOwner = iRoom.getBaseOwner();
        } else {
            baseOwner = null;
        }
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C07KC c07kc = new C07KC(context);
        Object[] objArr = new Object[1];
        if (baseOwner != null) {
            nickName = baseOwner.getNickName();
        } else {
            nickName = "";
        }
        objArr[0] = nickName;
        c07kc.LIZIZ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119ad4, objArr);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11954a);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        c07kc.LIZIZ(strLJJIII, new ACListenerS535S0100000_6(this, 20));
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        c07kc.LIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0C7k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        c07kc.LIZJ();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.InterfaceC307050Bu0
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserCenter() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        if (this.C == null) {
            if (C0Q6W.LJLJJI().LJIIL()) {
                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
                if (!(linkUserInfoCenter instanceof LinkUserInfoCenterV2) || (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserInfoCenter) == null) {
                    IRoom room = getRoom();
                    DataCenter dataCenter = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                    linkUserInfoCenterV2 = new LinkUserInfoCenterV2(room, dataCenter);
                }
                this.C = linkUserInfoCenterV2;
            } else {
                IRoom room2 = getRoom();
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                this.C = new LinkUserInfoCenterV2(room2, dataCenter2);
            }
        }
        LinkUserInfoCenterV2 linkUserInfoCenterV22 = this.C;
        Intrinsics.checkNotNull(linkUserInfoCenterV22, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge>");
        return linkUserInfoCenterV22;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        boolean z;
        super.onPause();
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIJI() && !z) {
            this.B = true;
            RtcManager rtcManagerMh = Mh();
            if (rtcManagerMh != null && rtcManagerMh.p) {
                if (C0Q6W.LJI()) {
                    Ui().LJFF();
                }
                if (!C0Q6W.LJI() || !Ui().LJIILL) {
                    Zi("pause", false);
                }
                this.S = Observable.timer(this.R, TimeUnit.MILLISECONDS).subscribe(new AConsumerS94S0100000_6(this, 67));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        super.onResume();
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null) {
            c0c8g.onResume();
        }
        this.B = false;
        Disposable disposable = this.S;
        if (disposable != null) {
            disposable.dispose();
        }
        RtcManager rtcManagerMh = Mh();
        if (rtcManagerMh != null && rtcManagerMh.p) {
            if (C0Q6W.LJI()) {
                Ui().LJI();
            }
            if (!C0Q6W.LJI() || (!Ui().LJIILL && !Ui().LJIIIIZZ)) {
                bj("resume");
            }
            C312620C7d.LIZJ(4);
            C312620C7d.LIZIZ();
            this.dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0187  */
    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJFF() {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget.LJFF():void");
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() throws JSONException {
        String anchorId;
        long id;
        IMessageManager iMessageManager;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ALJIJI;
        PublishSubject publishSubjectOnEvent;
        List<? extends IAnchorLinkUserBridge> listCastToRealModelList;
        List<IAnchorLinkUserBridge> mLinkUsers;
        C0C78 c0c78;
        boolean z;
        RtcManager rtcManagerMh;
        super.onCreate();
        dj();
        this.V = System.currentTimeMillis();
        Ah().setScene(4);
        C0C58.LJIIL();
        this.F = (IRoom) this.dataCenter.get("data_room");
        C310300BzF.LJIIIIZZ();
        InterfaceC1618680s7D value = null;
        TalkRoomLogUtils.LJJJJI(null, null, null);
        getLinkUserCenter().K(this.V0);
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null) {
            c0c5oLJ.LJII(this, SceneType.SCENE_INTERACT_AUDIENCE);
        }
        IRoom iRoom = this.F;
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.C;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C309570By4 c309570By4 = new C309570By4(iRoom, false, (FrameLayout) view, linkUserInfoCenterV2, (FragmentActivity) context, this);
        this.D = c309570By4;
        c309570By4.LJJIFFI(this.dataCenter);
        C309570By4 c309570By42 = this.D;
        if (c309570By42 != null) {
            c309570By42.l = new ACListenerS40S0100000_2(this, 371);
        }
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractLogUtils().getClass();
        C310340BzJ c310340BzJ = C310300BzF.LIZIZ;
        if (c310340BzJ != null) {
            this.f5876Y = c310340BzJ;
        }
        C309570By4 c309570By43 = this.D;
        if (c309570By43 != null) {
            c309570By43.a = this.E;
            c309570By43.LIZLLL(true);
        }
        C309570By4 c309570By44 = this.D;
        if (c309570By44 != null) {
            c309570By44.LJJII(true);
        }
        C310340BzJ c310340BzJ2 = this.f5876Y;
        IRoom iRoom2 = this.F;
        if (iRoom2 == null || (anchorId = iRoom2.getAnchorId()) == null) {
            anchorId = "0";
        }
        c310340BzJ2.getClass();
        c310340BzJ2.LJFF = anchorId;
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        SwitchCameraManager switchCameraManager = new SwitchCameraManager(context2, dataCenter, getLinkUserCenter(), this, this);
        this.f5875X = switchCameraManager;
        switchCameraManager.LJIIIZ();
        C310340BzJ c310340BzJ3 = this.f5876Y;
        IRoom iRoom3 = this.F;
        if (iRoom3 != null) {
            id = iRoom3.getId();
        } else {
            id = 0;
        }
        c310340BzJ3.LJ = id;
        Pair pairLIZ = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(124));
        C183Q.LIZ("interact_guest_service", (C1627510sLS) pairLIZ.getFirst());
        InteractGuestContext interactGuestContext = (InteractGuestContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) interactGuestContext.b.LIZ(interactGuestContext, InteractGuestContext.c[0])).LIZLLL(this);
        this.H.add((Disposable) pairLIZ.getSecond());
        Pair pairLIZ2 = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(125));
        C183Q.LIZ("interact_admin_service", (C1627510sLS) pairLIZ2.getFirst());
        InteractAdminContext interactAdminContext = (InteractAdminContext) pairLIZ2.getFirst();
        ((InterfaceC1702506eq) interactAdminContext.b.LIZ(interactAdminContext, InteractAdminContext.c[0])).LIZLLL(this);
        this.H.add((Disposable) pairLIZ2.getSecond());
        Pair pairLIZ3 = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(123));
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ3.getFirst();
        Disposable disposable = (Disposable) pairLIZ3.getSecond();
        C183Q.LIZ("GuestApplyViewModel", c1627510sLS);
        this.H.add(disposable);
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager");
        } else {
            iMessageManager = null;
        }
        this.K = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.K;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        if (this.K != null) {
            this.H.add((Disposable) C183P.LIZ(new ALambdaS837S0100000_6(this, 80)).getSecond());
        }
        C309570By4 c309570By45 = this.D;
        if (c309570By45 != null) {
            if (Mh() == null || ((rtcManagerMh = Mh()) != null && !rtcManagerMh.p)) {
                z = true;
            } else {
                z = false;
            }
            c309570By45.LJJIII(z);
        }
        RtcManager rtcManagerMh2 = Mh();
        if (rtcManagerMh2 != null && rtcManagerMh2.p) {
            InterfaceC316240CLb interfaceC316240CLbLh = Lh();
            if (interfaceC316240CLbLh instanceof C0C78) {
                c0c78 = (C0C78) interfaceC316240CLbLh;
            } else {
                c0c78 = null;
            }
            this.I = c0c78;
            C0C7H.LJIIJ().LJIILL(2);
            RtcManager rtcManagerMh3 = Mh();
            if (rtcManagerMh3 != null) {
                rtcManagerMh3.LJJLIIIJ("interact audience create", true);
            }
            C310300BzF.LJIIIZ(getRoom(), this.f5876Y);
        } else {
            if (!C0C7H.LJIIJ().LJIILJJIL()) {
                C0C7H.LJIIJ().LJIILL(0);
            }
            bi();
        }
        RtcManager rtcManagerMh4 = Mh();
        if (rtcManagerMh4 != null && rtcManagerMh4.p && C0C58.LJIIL().LJJJ != null) {
            ILinkerResumeAudienceContent iLinkerResumeAudienceContent = C0C58.LJIIL().LJJJ;
            if (iLinkerResumeAudienceContent != null && (mLinkUsers = iLinkerResumeAudienceContent.getMLinkUsers()) != null) {
                listCastToRealModelList = ModelXCastToKt.castToRealModelList(mLinkUsers);
            } else {
                listCastToRealModelList = null;
            }
            uj(listCastToRealModelList);
        }
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.INTERACT_AUDIENCE_TIPS_SHOW;
        if (!pluginProperty.LIZ().booleanValue() && !LiveFlavorUtils.isDylite) {
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
        }
        if (C0Q6W.LJI() && (getContext() instanceof FragmentActivity)) {
            C2269111Dkw c2269111DkwUi = Ui();
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c2269111DkwUi.LJIIIIZZ((FragmentActivity) context3);
        }
        this.H.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS94S0100000_6(this, 65)));
        Integer numEj = ej();
        if (numEj != null) {
            int iIntValue = numEj.intValue();
            RtcManager rtcManagerMh5 = Mh();
            if (rtcManagerMh5 != null && rtcManagerMh5.p) {
                return;
            }
            C306940Btp.LIZIZ.LIZIZ = false;
            if (iIntValue > 0) {
                LLLLZI(iIntValue, 100, "host_auto_apply", null);
            } else {
                Ni();
            }
        }
        this.H0 = new C0CEH(this.F, getLinkUserCenter());
        cj(this.E);
        if (C0Q6W.LLIIL() && (interfaceC1616790s4ALJIJI = C309360Bxj.LJI(this).LJIJI()) != null && (publishSubjectOnEvent = interfaceC1616790s4ALJIJI.onEvent()) != null) {
            RxUtilKt.LJIIJ(publishSubjectOnEvent, "interact_admin_service", new ALambdaS890S0100000_6(this, 134));
        }
        C0CKN.LJFF.LJIIJ(this.dataCenter);
        TalkRoomLogUtils.LJIJJLI = null;
        if (C0Q6W.LJJIIJZLJL() && C0Q6W.LJJIIJ()) {
            DataCenter dataCenter3 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
            InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epOc = C309360Bxj.LJIIL(this, dataCenter3).oc();
            if (interfaceC1702406epOc != null) {
                value = interfaceC1702406epOc.getValue();
            }
            if ((value instanceof InterfaceC1618680s7D) && value != null) {
                value.H1(26);
            }
            ALogger.i("guest_video_talk", "[LinkmicIconDoubleCheck] interactAudienceGuestWidget load refresh icon");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        boolean z;
        ICircleInfo circleInfo;
        int iLJI;
        Object obj;
        Integer numValueOf;
        Object obj2;
        boolean z2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBb;
        C310440BzT value;
        InterfaceC1162304Zu interfaceC1162304Zu;
        String circleName;
        RtcManager rtcManagerMh;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIIJJI;
        String str;
        long paidAmount;
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.close();
        }
        if (C0Q6W.LJI()) {
            Ui().LJ();
        }
        boolean zLJIJI = ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIJI();
        C0C58.LJIIL().LJJJ = null;
        RtcManager rtcManagerMh2 = Mh();
        if (rtcManagerMh2 != null && rtcManagerMh2.p) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_link_mic_is_quick_invite", Boolean.FALSE);
            }
            this.f5876Y.LJIIIIZZ = this.Z.LIZIZ;
            GuestLinkManager guestLinkManagerFh = Fh();
            if ((guestLinkManagerFh != null && guestLinkManagerFh.h) || ((interfaceC1162204ZtLJIIJJI = C309360Bxj.LJI(this).LJIIJJI()) != null && interfaceC1162204ZtLJIIJJI.getValue().booleanValue())) {
                str = "live_end";
            } else {
                str = "leave_normally";
            }
            C306950Btq c306950Btq = C306940Btp.LIZIZ;
            if (c306950Btq.LIZIZ && C294890BaO.LJIIIIZZ()) {
                this.f5876Y.LJIIIZ.put("recharge_mode", LiveAudienceAvatarConfig.DEFAULT);
            }
            long cameraDuration = 0;
            if (C294890BaO.LJIIIIZZ()) {
                this.f5876Y.LJIIIZ.put("recharge_price", String.valueOf(C294920BaR.LIZLLL()));
                if (C294890BaO.LJI(getRoom())) {
                    IWaitingListUser iWaitingListUser = C0C58.LJIIL().LJJJI;
                    if (iWaitingListUser != null) {
                        paidAmount = iWaitingListUser.getPaidAmount();
                    } else {
                        paidAmount = 0;
                    }
                    long jLIZLLL = paidAmount - C294920BaR.LIZLLL();
                    Map<String, String> map = this.f5876Y.LJIIIZ;
                    if (jLIZLLL < 0) {
                        jLIZLLL = c306950Btq.LJFF;
                    }
                    map.put("add_price", String.valueOf(jLIZLLL));
                }
                this.f5876Y.LJIIIZ.put("time", String.valueOf(C306950Btq.LIZIZ()));
                INormalPaidLinkmicDescContent iNormalPaidLinkmicDescContentLIZ = C0C07.LLILZLL.LIZ();
                this.f5876Y.LJIIIZ.put("rechargeable_label", C306940Btp.LJIIIIZZ(iNormalPaidLinkmicDescContentLIZ.getSavedTagInfos()));
                this.f5876Y.LJIIIZ.put("rechargeable_intro", iNormalPaidLinkmicDescContentLIZ.getSavedDesc());
            }
            IRoom iRoom = this.F;
            C310340BzJ c310340BzJ = this.f5876Y;
            long j = this.Q;
            C0C78 c0c78 = this.I;
            if (c0c78 != null) {
                cameraDuration = c0c78.getCameraDuration();
            }
            C310300BzF.LJII(iRoom, str, c310340BzJ, j, cameraDuration, Long.valueOf((this.Q - this.f5874O) / 1000), Long.valueOf(Yi()));
            C294890BaO.LJIILIIL(false);
            c306950Btq.LIZIZ = false;
            InterfaceC310400BzP interactLogUtils = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractLogUtils();
            C310340BzJ params = this.f5876Y;
            interactLogUtils.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            C310300BzF.LIZIZ = params;
        }
        C0CEH c0ceh = this.H0;
        if (c0ceh != null) {
            c0ceh.LIZJ(0);
        }
        SwitchCameraManager switchCameraManager = this.f5875X;
        if (switchCameraManager != null) {
            switchCameraManager.f.dispose();
            IMessageManager iMessageManager = switchCameraManager.g;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(switchCameraManager);
            }
        }
        IMessageManager iMessageManager2 = this.K;
        if (iMessageManager2 != null) {
            iMessageManager2.removeMessageListener(this);
        }
        C0CKN c0ckn = C0CKN.LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0ckn.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0ckn.LIZJ("on_link_destroyed", linkedHashMap, callback, config);
        super.onDestroy();
        if (Ai() && (rtcManagerMh = Mh()) != null && rtcManagerMh.p) {
            RtcManager rtcManagerMh3 = Mh();
            if (rtcManagerMh3 != null) {
                C0CLP c0clpLJIILL = rtcManagerMh3.LJIILL();
                RtcManager rtcManagerMh4 = Mh();
                if (rtcManagerMh4 != null) {
                    rtcManagerMh4.j = this;
                }
                ((IMultiPkAudienceLinkOutService) ServiceManager.LJIIJ(IMultiPkAudienceLinkOutService.class)).setRevGuestManagerData(c0clpLJIILL, this.I);
            }
            ILinkerBattleConnectContent iLinkerBattleConnectContentKh = Kh();
            if (iLinkerBattleConnectContentKh != null) {
                ((IMultiPkAudienceLinkOutService) ServiceManager.LJIIJ(IMultiPkAudienceLinkOutService.class)).setLinkerContentMap(iLinkerBattleConnectContentKh);
            }
        }
        TalkRoomLogUtils.LJJJIL(null, null, null);
        long j2 = this.V;
        IRoom iRoom2 = this.F;
        if (iRoom2 == null || (circleInfo = iRoom2.getCircleInfo()) == null) {
            circleInfo = null;
        }
        HashMap map2 = new HashMap();
        map2.put("live_type", "video_live");
        map2.put("function_type", "audience");
        map2.put("function_type2", "audience");
        map2.put("duration", String.valueOf((System.currentTimeMillis() - j2) / 1000));
        if (circleInfo != null && (circleName = circleInfo.getCircleName()) != null) {
            map2.put("circle_name", circleName);
        }
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenterV2 != null) {
            iLJI = linkUserInfoCenterV2.LJI();
        } else {
            iLJI = 0;
        }
        if (iLJI <= 0) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map2.put("is_set_seat_name", obj);
        if (linkUserInfoCenterV2 != null) {
            numValueOf = Integer.valueOf(linkUserInfoCenterV2.LJI());
        } else {
            numValueOf = null;
        }
        map2.put("seat_num", String.valueOf(numValueOf));
        String str2 = "on";
        if (C310300BzF.LJI()) {
            obj2 = "on";
        } else {
            obj2 = "off";
        }
        map2.put("seat_fit_status", obj2);
        if (C0C7H.LJIIJ().LJI == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C307240BuJ.LIZ(false, z2)) {
            map2.put("is_pre_link", ProfileManager.VERSION);
        } else {
            map2.put("is_pre_link", "0");
        }
        TalkRoomLogUtils.LJLLLL(map2);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map2.put("function_type", "new_audience");
            map2.put("function_type2", "new_audience");
        } else {
            map2.put("function_type", "audience");
            map2.put("function_type2", "audience");
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa = C309360Bxj.LJIIJ().Ua();
        if ((interfaceC1162204ZtUa == null || !interfaceC1162204ZtUa.getValue().booleanValue()) && ((interfaceC1162204ZtBb = C309360Bxj.LJIIJ().bb()) == null || !interfaceC1162204ZtBb.getValue().booleanValue())) {
            str2 = "off";
        }
        map2.put("earphone_status", str2);
        map2.put("play_mode", C297540Bef.LIZIZ());
        MiddlewareLiveLogger.inst().sendLog("livesdk_voice_room_watch_duration", map2, IRoom.class, C274780Aj3.class, C1465640o8N.class);
        this.U = false;
        this.H.dispose();
        if (!zLJIJI) {
            C0C78 c0c782 = this.I;
            if (c0c782 != null) {
                c0c782.release();
            }
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num == null || num.intValue() != 0) {
                bi();
            }
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_interact_audience_video_translation", Boolean.FALSE);
        }
        C0C58.LJIIL().LJIILIIL(Boolean.FALSE);
        C309570By4 c309570By4 = this.D;
        if (c309570By4 != null) {
            c309570By4.LJII();
        }
        if (!zLJIJI) {
            RxBus.LIZJ().LIZ(new C304610Bq4(15));
        }
        this.Z.LIZIZ();
        Disposable disposable = this.S;
        if (disposable != null) {
            disposable.dispose();
        }
        C297730Bey.h.getClass();
        C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
        if (c297730BeyLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c297730BeyLIZ.e.LIZ(c297730BeyLIZ, C297730Bey.i[3])) != null) {
            interfaceC1162304Zu.setValue(null);
        }
        c0ckn.LJIIJJI();
        C312620C7d.LIZ();
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJI(this).LJIJ();
        if (interfaceC1702406epLJIJ != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
            value.al1();
        }
    }

    public final void lj(String str) {
        this.L = str;
    }

    public final void mj(String str) {
        this.M = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9F
    public void LJJJJJL(Throwable th) throws JSONException {
        super.LJJJJJL(th);
        ExceptionUtils.handleException(this.context, th);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9F
    public void LJLJI(Throwable th) throws Resources.NotFoundException {
        super.LJLJI(th);
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a26d);
    }

    public final void Mi(boolean z) {
        this.E = z;
        C309570By4 c309570By4 = this.D;
        if (c309570By4 != null) {
            c309570By4.a = z;
            c309570By4.LIZLLL(true);
        }
        cj(z);
    }

    @Override // X.C0BZN
    public void permit(ILinkPlayerInfoBridge linkPlayerInfo) {
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        IBaseUser user = linkPlayerInfo.getUser();
        if (user != null) {
            LJJIJLIJ(user);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void LJLIL(Throwable th) throws JSONException {
        super.LJLIL(th);
        if (isViewValid() && !(th instanceof ApiServerException)) {
            ExceptionUtils.handleException(this.context, th);
        }
    }

    public final void cj(boolean z) {
        DataCenter dataCenter;
        if (!z) {
            C297730Bey.h.getClass();
            if (C0BZ6.LIZIZ() != null && (dataCenter = this.dataCenter) != null) {
                dataCenter.lambda$put$1("data_paid_link_profile_show", Boolean.FALSE);
            }
        }
    }

    @Override // X.InterfaceC307050Bu0
    public void i(SurfaceView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C309570By4 c309570By4 = this.D;
        if (c309570By4 != null) {
            c309570By4.LJJ(view, C0C58.LJIIL().LJ, c309570By4.s, c309570By4.f1429t);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void q2(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C0C7H.LJIIJ().LJI = message.getLinkType();
        super.q2(message);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void C(ILinkerMessageBridge message) {
        String string;
        Intrinsics.checkNotNullParameter(message, "message");
        ILinkerKickOutContent mKickOut = message.getMKickOut();
        String string2 = null;
        if (mKickOut != null) {
            string = Integer.valueOf(mKickOut.getLink_duration()).toString();
        } else {
            string = null;
        }
        this.L = string;
        ILinkerKickOutContent mKickOut2 = message.getMKickOut();
        if (mKickOut2 != null) {
            string2 = Integer.valueOf(mKickOut2.getPaid_count()).toString();
        }
        this.M = string2;
        super.C(message);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.InterfaceC316450CLw
    public void LJL(C641020OyP c641020OyP) {
        C0C7H.LJIIJ().LJ = SystemClock.currentThreadTimeMillis();
        int i = this.N;
        C640880OyB c640880OyB = new C640880OyB(ReportExperiment.MASK_REPORT, ReportExperiment.MASK_REPORT, 15, 360);
        if (c641020OyP != null) {
            c641020OyP.LJIIJ(c640880OyB);
            c641020OyP.LJIILJJIL = Config.InteractMode.NORMAL;
            c641020OyP.LJIIJJI = Config.Character.GUEST;
            c641020OyP.LJJ = i;
            c641020OyP.LJIIJ = Config.Type.VIDEO;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void LJLIIIL(ILinkerMessageBridge message) {
        String string;
        Intrinsics.checkNotNullParameter(message, "message");
        ILinkerKickOutContent mKickOut = message.getMKickOut();
        String string2 = null;
        if (mKickOut != null) {
            string = Integer.valueOf(mKickOut.getLink_duration()).toString();
        } else {
            string = null;
        }
        this.L = string;
        ILinkerKickOutContent mKickOut2 = message.getMKickOut();
        if (mKickOut2 != null) {
            string2 = Integer.valueOf(mKickOut2.getPaid_count()).toString();
        }
        this.M = string2;
        super.LJLIIIL(message);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void LLJJJ(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C0CKN c0ckn = C0CKN.LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0ckn.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0ckn.LIZJ("sense_disconnect_by_other", linkedHashMap, callback, config);
        if (message.getControlType() == 1) {
            tj("kickout");
        }
        super.LLJJJ(message);
    }

    public final void bj(String str) {
        LiveCore liveCore;
        getLinkUserCenter().onEnterForeground();
        if (zh() == 3) {
            RtcManager rtcManagerMh = Mh();
            if (rtcManagerMh != null) {
                rtcManagerMh.onResume();
            }
            this.T = 0;
        }
        C0C78 c0c78 = this.I;
        if (c0c78 != null && (liveCore = c0c78.getLiveCore()) != null) {
            Qi(liveCore);
        }
    }

    private final void qj(int i) throws JSONException {
        if (C0Q6W.LJJZ()) {
            sj(i);
            C294960BaV.LIZJ(String.valueOf(i));
        } else {
            if (C294920BaR.LJ()) {
                Single<C12M5<IPaidInfoResponse>> paidInfoBeforeApply = ((LinkPaidLinkApi) LiveClient.get().getService(LinkPaidLinkApi.class)).getPaidInfoBeforeApply(getRoom().getId());
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.H.add(paidInfoBeforeApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 135), 68), new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(13), 68)));
                return;
            }
            rj(C294920BaR.LIZLLL(), C294920BaR.LIZJ(), null, null);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void B7(ILinkMicGuideMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getGuidelineType() == 1) {
            Integer num = (Integer) this.dataCenter.get("data_link_state", (String) 0);
            Intrinsics.checkNotNull(num);
            if (C270180Abd.LIZ(num.intValue(), 2)) {
                getLinkUserCenter().LIZJ();
            }
            System.currentTimeMillis();
            Long lLIZ = LiveInfraPluginProperties.LIVE_LAST_CLICK_APPLY_ICON.LIZ();
            Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
            lLIZ.longValue();
            ((Boolean) this.dataCenter.get("data_promotion_right_card_container_show", (String) Boolean.FALSE)).booleanValue();
        }
    }

    @Override // X.AbstractC312640C7f, com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void LLJJJJLIIL(ILinkSettingNotifyMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPaidLinkConfigChanged ");
        sb.append(message);
        ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
        IPaidOrTimeLimitChangeContent paidOrTimeLimitChangeContent = message.getPaidOrTimeLimitChangeContent();
        if (paidOrTimeLimitChangeContent != null && paidOrTimeLimitChangeContent.isNeedLeave() && C0C7H.LJIIJ().LJIILJJIL()) {
            GuestLinkManager guestLinkManagerFh = Fh();
            if (guestLinkManagerFh != null) {
                guestLinkManagerFh.LIZIZ(null, true, "paid_change");
            }
            String toast = paidOrTimeLimitChangeContent.getToast();
            if (toast != null && toast.length() != 0) {
                ToastUtil.centerToast(paidOrTimeLimitChangeContent.getToast());
            }
        }
    }

    private final void sj(int i) {
        String str = C0Q6W.LJIILIIL().applyLinkSchema;
        if (!TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            map.put("function_type2", "audience");
            if (i == 101) {
                map.put("request_page", "seat");
            } else if (i == 102) {
                map.put("request_page", "bottom");
            } else if (i == 113) {
                map.put("request_page", "card");
            } else if (i == 114 || C0C58.LJIIL().LJJIJIL == 114) {
                map.put("request_page", "live_song");
            } else {
                map.put("request_page", "");
            }
            String strLIZIZ = C1472005il.LIZIZ(str, map);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applySchema: ");
            sb.append(strLIZIZ);
            ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.context, strLIZIZ);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9F
    public void LJJLIL(C12M5<IJoinChannelResultBridge> response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        super.LJJLIL(response);
        C310560Bzf c310560Bzf = ChatRoomDistributeTipsDialog.Companion;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DelegateSetting delegateSetting = ((IJoinChannelResult) response.LIZJ.castTo(IJoinChannelResult.class)).getDelegateSetting();
        c310560Bzf.getClass();
        if (delegateSetting != null) {
            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.ENABLE_CHATROOM_DISTRIBUTE_TO_FRIEND;
            Boolean boolValueOf = Boolean.valueOf(delegateSetting.getEnableDelegate());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
            Integer status = delegateSetting.getStatus();
            if (status != null) {
                status.intValue();
                PluginProperty<ILinkmicAudienceSetting.LinkmicSettingStatus> pluginProperty2 = LiveInfraPluginProperties.CHATROOM_DISTRIBUTE_RANGE;
                ILinkmicAudienceSetting.LinkmicSettingStatus linkmicSettingStatus = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN;
                if (status.intValue() != linkmicSettingStatus.getValue()) {
                    linkmicSettingStatus = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE;
                    if (status.intValue() != linkmicSettingStatus.getValue()) {
                        linkmicSettingStatus = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF;
                        linkmicSettingStatus.getValue();
                        status.intValue();
                    }
                }
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, linkmicSettingStatus);
            }
            if (delegateSetting.getShowPanel()) {
                ChatRoomDistributeTipsDialog chatRoomDistributeTipsDialog = new ChatRoomDistributeTipsDialog();
                chatRoomDistributeTipsDialog.mDelegateSetting = delegateSetting;
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatRoomDistributeTipsDialog.show(supportFragmentManager, "ChatRoomDistributeTipsDialog");
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9F
    public void LLLLLJIL(ILeaveChannelResponse iLeaveChannelResponse) {
        Object objValueOf;
        Object objValueOf2;
        super.LLLLLJIL(iLeaveChannelResponse);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        if (iLeaveChannelResponse == null) {
            objValueOf = "";
        } else {
            objValueOf = Long.valueOf(iLeaveChannelResponse.getLink_duration());
        }
        sb.append(objValueOf);
        this.L = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        if (iLeaveChannelResponse == null) {
            objValueOf2 = "";
        } else {
            objValueOf2 = Long.valueOf(iLeaveChannelResponse.getPaid_count());
        }
        sb2.append(objValueOf2);
        this.M = StringBuilderCache.release(sb2);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("DATA_DISCONNECT_LINK", Boolean.TRUE);
        }
        if (!Intrinsics.areEqual(Dh(), "kick_out")) {
            C0CKN c0ckn = C0CKN.LJFF;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC1448940nhR.LIZ.getClass();
            C1448910nhO callback = C1448920nhP.LIZIZ;
            C1451820nm5 config = C1451820nm5.LIZLLL;
            c0ckn.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(config, "config");
            c0ckn.LIZJ("sense_disconnect_by_self", linkedHashMap, callback, config);
        }
        if (Intrinsics.areEqual(Dh(), "limit_time_up")) {
            ToastUtil.centerToast(R.string.__res_0x7f11a206);
        } else if (Intrinsics.areEqual(Dh(), "kick_out")) {
            if (C294890BaO.LIZLLL()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a1c8));
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11b247);
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a205);
        }
        if (iLeaveChannelResponse != null && iLeaveChannelResponse.getControlType() == 1) {
            tj("leave");
        }
        C0C58.LJIIL().LJJIIZI = "";
        this.Z.LIZIZ();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.InterfaceC307050Bu0
    public void gd(String reqFrom) {
        long paidAmount;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_link_mic_is_quick_invite", Boolean.FALSE);
        }
        this.f5876Y.LJIIIIZZ = this.Z.LIZIZ;
        C306950Btq c306950Btq = C306940Btp.LIZIZ;
        if (c306950Btq.LIZIZ && C294890BaO.LJIIIIZZ()) {
            this.f5876Y.LJIIIZ.put("recharge_mode", LiveAudienceAvatarConfig.DEFAULT);
        }
        long cameraDuration = 0;
        if (C294890BaO.LJIIIIZZ()) {
            this.f5876Y.LJIIIZ.put("recharge_price", String.valueOf(C294920BaR.LIZLLL()));
            if (C294890BaO.LJI(getRoom())) {
                IWaitingListUser iWaitingListUser = C0C58.LJIIL().LJJJI;
                if (iWaitingListUser != null) {
                    paidAmount = iWaitingListUser.getPaidAmount();
                } else {
                    paidAmount = 0;
                }
                long jLIZLLL = paidAmount - C294920BaR.LIZLLL();
                Map<String, String> map = this.f5876Y.LJIIIZ;
                if (jLIZLLL < 0) {
                    jLIZLLL = c306950Btq.LJFF;
                }
                map.put("add_price", String.valueOf(jLIZLLL));
                c306950Btq.LJFF = 0L;
            }
            this.f5876Y.LJIIIZ.put("time", String.valueOf(C306950Btq.LIZIZ()));
            INormalPaidLinkmicDescContent iNormalPaidLinkmicDescContentLIZ = C0C07.LLILZLL.LIZ();
            this.f5876Y.LJIIIZ.put("rechargeable_label", C306940Btp.LJIIIIZZ(iNormalPaidLinkmicDescContentLIZ.getSavedTagInfos()));
            this.f5876Y.LJIIIZ.put("rechargeable_intro", iNormalPaidLinkmicDescContentLIZ.getSavedDesc());
        }
        IRoom iRoom = this.F;
        C310340BzJ c310340BzJ = this.f5876Y;
        long j = this.Q;
        C0C78 c0c78 = this.I;
        if (c0c78 != null) {
            cameraDuration = c0c78.getCameraDuration();
        }
        C310300BzF.LJII(iRoom, reqFrom, c310340BzJ, j, cameraDuration, Long.valueOf((this.Q - this.f5874O) / 1000), Long.valueOf(Yi()));
        super.gd(reqFrom);
    }

    public final void ij(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        C0C8Q c0c8q;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ;
        C0C8Q c0c8q2;
        String str;
        IVoiceWave voiceWave;
        IVoiceWave voiceWave2;
        IImageModel mediumImg;
        List<String> urls;
        if (iLinkPlayerInfoBridge != null) {
            String interactId = Ah().getInteractId();
            if (interactId == null) {
                interactId = "0";
            }
            if (Intrinsics.areEqual(iLinkPlayerInfoBridge.getInteractId(), interactId)) {
                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter = getLinkUserCenter();
                String dressId = null;
                if ((linkUserCenter instanceof LinkUserInfoCenterV2) && (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserCenter) != null && (iLinkPlayerInfoBridgeZ = linkUserInfoCenterV2.z("", interactId)) != null && ILinkPlayerInfoBridgeKt.hasSpecialRadioEffect(iLinkPlayerInfoBridgeZ)) {
                    InterfaceC316240CLb interfaceC316240CLbLh = Lh();
                    if ((interfaceC316240CLbLh instanceof C0C8Q) && (c0c8q2 = (C0C8Q) interfaceC316240CLbLh) != null) {
                        IMicDress micDress = iLinkPlayerInfoBridgeZ.getMicDress();
                        if (micDress != null && (voiceWave2 = micDress.getVoiceWave()) != null && (mediumImg = voiceWave2.getMediumImg()) != null && (urls = mediumImg.getUrls()) != null) {
                            str = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0);
                        } else {
                            str = null;
                        }
                        IMicDress micDress2 = iLinkPlayerInfoBridgeZ.getMicDress();
                        if (micDress2 != null && (voiceWave = micDress2.getVoiceWave()) != null) {
                            dressId = voiceWave.getDressId();
                        }
                        c0c8q2.F8(str, dressId);
                        return;
                    }
                    return;
                }
                InterfaceC316240CLb interfaceC316240CLbLh2 = Lh();
                if (!(interfaceC316240CLbLh2 instanceof C0C8Q) || (c0c8q = (C0C8Q) interfaceC316240CLbLh2) == null) {
                    return;
                }
                c0c8q.F8(null, null);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) throws JSONException {
        String liveCoreExtInfo;
        String rtcExtInfo;
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            if (iLinkerMessageBridge.getMType() == 47) {
                ILinkerBattleConnectContent linkerBattleConnectContent = iLinkerMessageBridge.getLinkerBattleConnectContent();
                if (linkerBattleConnectContent != null) {
                    ui(linkerBattleConnectContent);
                    IMultiChannelInfoBridge multiChannelInfo = linkerBattleConnectContent.getMultiChannelInfo();
                    if (multiChannelInfo != null && multiChannelInfo.getUseMultiChannel()) {
                        RtcManager rtcManagerMh = Mh();
                        if (rtcManagerMh != null) {
                            rtcManagerMh.LJIIIIZZ(linkerBattleConnectContent.getRtcExtInfo());
                        }
                        RtcManager rtcManagerMh2 = Mh();
                        if (rtcManagerMh2 != null) {
                            rtcManagerMh2.LJJLIIIIJ(linkerBattleConnectContent.getLiveCoreExtInfo());
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (iLinkerMessageBridge.getMType() != 46) {
                return;
            }
            C0C58.LJIIL().LJJJ = iLinkerMessageBridge.getLinkerResumeAudienceContent();
            RtcManager rtcManagerMh3 = Mh();
            if (rtcManagerMh3 == null || !rtcManagerMh3.p) {
                return;
            }
            RtcManager rtcManagerMh4 = Mh();
            List<IAnchorLinkUserBridge> mLinkUsers = null;
            if (rtcManagerMh4 != null) {
                ILinkerResumeAudienceContent linkerResumeAudienceContent = iLinkerMessageBridge.getLinkerResumeAudienceContent();
                if (linkerResumeAudienceContent != null) {
                    rtcExtInfo = linkerResumeAudienceContent.getRtcExtInfo();
                } else {
                    rtcExtInfo = null;
                }
                rtcManagerMh4.LJIIIIZZ(rtcExtInfo);
            }
            RtcManager rtcManagerMh5 = Mh();
            if (rtcManagerMh5 != null) {
                ILinkerResumeAudienceContent linkerResumeAudienceContent2 = iLinkerMessageBridge.getLinkerResumeAudienceContent();
                if (linkerResumeAudienceContent2 != null) {
                    liveCoreExtInfo = linkerResumeAudienceContent2.getLiveCoreExtInfo();
                } else {
                    liveCoreExtInfo = null;
                }
                rtcManagerMh5.LJJLIIIIJ(liveCoreExtInfo);
            }
            ILinkerResumeAudienceContent linkerResumeAudienceContent3 = iLinkerMessageBridge.getLinkerResumeAudienceContent();
            if (linkerResumeAudienceContent3 != null) {
                mLinkUsers = linkerResumeAudienceContent3.getMLinkUsers();
            }
            uj(mLinkUsers);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void q3(ILinkMicMessageBridge message) {
        String str;
        FragmentManager supportFragmentManager;
        InteractAudienceGuestInviteDialog interactAudienceGuestInviteDialog;
        Intrinsics.checkNotNullParameter(message, "message");
        super.q3(message);
        this.f5874O = System.currentTimeMillis();
        if (message.getMessageBoardInfo() != null) {
            C310340BzJ c310340BzJ = this.f5876Y;
            c310340BzJ.getClass();
            c310340BzJ.LIZIZ = "gift_message_invite";
            this.f5876Y.LJIIJ = message.getMessageBoardInfo();
        } else {
            C310340BzJ c310340BzJ2 = this.f5876Y;
            c310340BzJ2.getClass();
            c310340BzJ2.LIZIZ = "invite";
        }
        C310340BzJ c310340BzJ3 = this.f5876Y;
        String getFromUserId = message.getGetFromUserId();
        c310340BzJ3.getClass();
        Intrinsics.checkNotNullParameter(getFromUserId, "<set-?>");
        c310340BzJ3.LIZJ = getFromUserId;
        InteractAudienceGuestInviteDialog interactAudienceGuestInviteDialog2 = this.G;
        if (interactAudienceGuestInviteDialog2 != null && interactAudienceGuestInviteDialog2.isShowing()) {
            interactAudienceGuestInviteDialog2.dismiss();
        }
        C306940Btp.LIZIZ.LIZIZ = false;
        IMessageBoardInfo messageBoardInfo = message.getMessageBoardInfo();
        HashMap map = new HashMap();
        map.put("function_type", "audience");
        if (C0C7H.LJIIJ().LJI == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "audio";
        }
        map.put("guest_connection_type", str);
        if (messageBoardInfo != null) {
            map.put("request_page", "gift_message_panel");
            map.put("message_text", messageBoardInfo.getMsgBoardContent());
        }
        TalkRoomLogUtils.LJLLLL(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_invited", map, IRoom.class, C274780Aj3.class, C1465640o8N.class);
        C312740C7p c312740C7p = InteractAudienceGuestInviteDialog.Companion;
        IRoom room = getRoom();
        c312740C7p.getClass();
        Intrinsics.checkNotNullParameter(room, "room");
        InteractAudienceGuestInviteDialog interactAudienceGuestInviteDialog3 = new InteractAudienceGuestInviteDialog();
        interactAudienceGuestInviteDialog3.setMRoom(room);
        interactAudienceGuestInviteDialog3.setMLinkMicMessage(message);
        this.G = interactAudienceGuestInviteDialog3;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getContext());
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (interactAudienceGuestInviteDialog = this.G) != null) {
            interactAudienceGuestInviteDialog.show(supportFragmentManager, "InteractAudienceInvitedDialog");
        }
    }

    public final void uj(List<? extends IAnchorLinkUserBridge> list) throws JSONException {
        Map<String, C0CLT> mapEmptyMap;
        Integer numValueOf;
        String str = "";
        if (list != null) {
            Iterator<? extends IAnchorLinkUserBridge> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                IAnchorLinkUserBridge next = it.next();
                if (!TextUtils.equals(next.getLinkMicIdStr(), C0C58.LJIIL().LJFF)) {
                    String linkMicIdStr = next.getLinkMicIdStr();
                    if (linkMicIdStr != null) {
                        str = linkMicIdStr;
                    }
                }
            }
        }
        RtcManager rtcManagerMh = Mh();
        if (rtcManagerMh == null || (mapEmptyMap = rtcManagerMh.D) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractAudienceGuest updateFirstvideoFrame anchorLinkid = ");
        sb.append(str);
        sb.append(", remoteViews = ");
        sb.append(mapEmptyMap);
        sb.append(", size = ");
        sb.append(mapEmptyMap.size());
        sb.append(",linkUsers = ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("ttlive_pk", StringBuilderCache.release(sb));
        for (Map.Entry<String, C0CLT> entry : mapEmptyMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.equals(key, C0C58.LJIIL().LJFF) && Oi(key, list)) {
                if (value instanceof SurfaceView) {
                    LJIJJ(key, (SurfaceView) value, 0, 0);
                } else if (value instanceof TextureView) {
                    LJIJI(key, (TextureView) value, 0, 0);
                } else if (value instanceof ILayerControl.ILayer) {
                    LJZ(key, (ILayerControl.ILayer) value, 0, 0);
                }
            }
        }
    }

    private final void tj(String str) {
        String str2 = C0Q6W.LJIILIIL().commentSchema;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String str3 = filter.getMap().get("enter_from_merge");
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        String str5 = filter.getMap().get("enter_method");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = filter.getMap().get("action_type");
        if (str6 != null) {
            str4 = str6;
        }
        String strLIZIZ = C1472005il.LIZIZ(str2, MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(TuplesKt.to("service_provider_id", getRoom().getOwnerUserIdString()), TuplesKt.to("service_order_id", Bh()), TuplesKt.to("room_id", String.valueOf(getRoom().getId())), TuplesKt.to("anchor_id", getRoom().getOwnerUserIdString()), TuplesKt.to("live_type", "video_live"), TuplesKt.to("enter_from_merge", str3), TuplesKt.to("enter_method", str5), TuplesKt.to("action_type", str4), TuplesKt.to("function_type", "audience"), TuplesKt.to("limited_time", String.valueOf(C294920BaR.LJIIJ().LIZIZ))), TuplesKt.to("connection_time", String.valueOf(this.L))), TuplesKt.to("connection_cost", String.valueOf(this.M))));
        boolean zHandle = ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.context, strLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPaidLinkCommentDialog from=");
        sb.append(str);
        sb.append(" handle=");
        sb.append(zHandle);
        sb.append(' ');
        sb.append(strLIZIZ);
        ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void LLJL(Throwable th) throws JSONException {
        String string;
        boolean z;
        String str;
        Object obj;
        String circleName;
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        C0C3E c0c3eLIZ;
        super.LLJL(th);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_link_mic_is_quick_invite", Boolean.FALSE);
        }
        if (th instanceof ApiServerException) {
            ApiException apiException = (ApiException) th;
            if (apiException.getErrorCode() == 4004091 && (C294890BaO.LJIIIZ(getRoom()) || C294890BaO.LJIIIIZZ())) {
                qj(0);
                return;
            }
            if (apiException.getErrorCode() == 4004090 && (c0c3eLIZ = C292570BSa.LIZ()) != null) {
                c0c3eLIZ.Ug();
            }
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter = getLinkUserCenter();
            if (linkUserCenter == null || (string = Integer.valueOf(C309430Bxq.LJIIIIZZ(linkUserCenter)).toString()) == null) {
                string = "0";
            }
            C310340BzJ logParams = this.f5876Y;
            ICircleInfo circleInfo = getRoom().getCircleInfo();
            Intrinsics.checkNotNullParameter(logParams, "logParams");
            HashMap map = new HashMap();
            C310300BzF.LIZ(map, logParams);
            if (C0C7H.LJIIJ().LJI == 1) {
                z = true;
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                z = false;
                str = "voice";
            }
            map.put("guest_connection_type", str);
            if (apiException.getErrorCode() == 31101) {
                map.put("is_full", ProfileManager.VERSION);
            } else {
                map.put("is_full", "0");
            }
            map.put("connect_type", logParams.LIZIZ);
            map.put("previous_page", C302890BnI.LIZJ());
            if (!C294890BaO.LJIIIIZZ() || !C306940Btp.LIZIZ.LIZIZ) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_rechargeble", obj);
            String str2 = C0C58.LJIIL().LJJIIZI;
            if (str2 == null) {
                str2 = "";
            }
            map.put("apply_reason", str2);
            String str3 = "on";
            if (C294890BaO.LJIIIIZZ()) {
                map.put("time", String.valueOf(C294920BaR.LIZJ()));
                int iLIZLLL = C294920BaR.LIZLLL();
                map.put("money", String.valueOf(iLIZLLL));
                if (C294890BaO.LIZLLL()) {
                    map.put("anonymous_switch", "on");
                } else {
                    map.put("anonymous_switch", "off");
                }
                INormalPaidLinkmicDescContent iNormalPaidLinkmicDescContentLIZ = C0C07.LLILZLL.LIZ();
                map.put("rechargeable_label", C306940Btp.LJIIIIZZ(iNormalPaidLinkmicDescContentLIZ.getSavedTagInfos()));
                map.put("rechargeable_intro", iNormalPaidLinkmicDescContentLIZ.getSavedDesc());
                C297730Bey.h.getClass();
                C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
                if (c297730BeyLIZ != null && (interfaceC1162204ZtZk1 = c297730BeyLIZ.Zk1()) != null) {
                    iIntValue = interfaceC1162204ZtZk1.getValue().intValue();
                } else {
                    iIntValue = 0;
                }
                C310300BzF.LJIIJJI(iLIZLLL, iIntValue, map);
                if (C306940Btp.LIZIZ.LJI) {
                    map.put("is_vip_recharge_privilege", ProfileManager.VERSION);
                }
            }
            TalkRoomLogUtils.LJLLILLLL(map);
            if (circleInfo != null && (circleName = circleInfo.getCircleName()) != null) {
                map.put("circle_name", circleName);
            }
            map.put("link_cnt", string);
            if (!C310300BzF.LJI()) {
                str3 = "off";
            }
            map.put("seat_fit_status", str3);
            if (C307240BuJ.LIZ(false, z)) {
                map.put("is_pre_link", ProfileManager.VERSION);
            } else {
                map.put("is_pre_link", "0");
            }
            TalkRoomLogUtils.LJLLLL(map);
            C311510C2w.LIZIZ(map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_apply", map, IRoom.class, C274780Aj3.class, C1465640o8N.class);
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a1cb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gj(boolean z) {
        int iIntValue;
        LiveMode streamType;
        if (!((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin()) {
            IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
            Context context = this.context;
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11a237));
            builder.setSource("interact");
            builder.setFromType(0);
            iMiddlewareUserCenterUser.login(context, builder.build()).compose(getAutoUnbindTransformer()).subscribe(new LiveEmptyObserver());
            return;
        }
        if (C0Q6W.LJLILLLLZI() && ci() && C07P4.LJ(getRoom(), null) && !C07P4.LIZIZ(getRoom())) {
            ToastUtil.centerToast(R.string.__res_0x7f11a98b);
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            boolean zLJ = C07P4.LJ(getRoom(), null);
            boolean zLIZIZ = C07P4.LIZIZ(getRoom());
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJL(zLJ, zLIZIZ);
            return;
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (z) {
            IRoom iRoom = this.F;
            if (iRoom != null) {
                streamType = iRoom.getStreamType();
            } else {
                streamType = null;
            }
            if (streamType == LiveMode.THIRD_PARTY && num != null && num.intValue() == 0) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C07E4 c07e4 = new C07E4(context2);
                c07e4.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119be8);
                c07e4.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f119be5);
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119be6);
                c07e4.LIZLLL = new DialogInterface.OnClickListener() { // from class: X.0C7m
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        if (dialogInterface != null) {
                            dialogInterface.dismiss();
                        }
                    }
                };
                c07e4.LJ = strLJJIII;
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119be7);
                c07e4.LJFF = new ACListenerS535S0100000_6(this, 21);
                c07e4.LJI = strLJJIII2;
                c07e4.LIZ();
                return;
            }
        }
        C310300BzF.LJ("livesdk_audience_interaction_icon_click");
        C0C58.LJIIL().LJJIJ = "bottom";
        if (num != null && num.intValue() == 0) {
            if (C294890BaO.LJIIIIZZ()) {
                C310340BzJ c310340BzJ = this.f5876Y;
                c310340BzJ.LIZLLL = 102;
                c310340BzJ.LIZIZ = "apply";
                qj(102);
                return;
            }
            Integer numLIZ = LiveInfraPluginProperties.INTERACT_FIRST_APPLY.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 0) {
                nj();
                return;
            }
            int i = C295830Bbu.LIZ;
            PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.INTERACT_AUDIENCE_OPENED_CAMERA;
            if (pluginProperty.LIZ().intValue() > 0 && ((Boolean) C0Q6W.LLLLLZ.getValue(null, C0Q6W.LIZ[201])).booleanValue()) {
                Integer numLIZ2 = pluginProperty.LIZ();
                Intrinsics.checkNotNullExpressionValue(numLIZ2, "getValue(...)");
                iIntValue = numLIZ2.intValue();
            } else {
                iIntValue = 2;
            }
            LLLLZI(iIntValue, 102, "interact_icon_click", null);
            return;
        }
        int i2 = C295830Bbu.LIZ;
        if ((C295830Bbu.LIZIZ(getRoom()) || Si()) && num != null && 1 == num.intValue()) {
            if (C302690Bmy.LIZ(getRoom())) {
                pj();
                return;
            } else {
                oj();
                return;
            }
        }
        nj();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public void LJII(long j, Exception exc) throws JSONException {
        super.LJII(j, exc);
        ToastUtil.centerToast(R.string.__res_0x7f11a29e);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public void LJJI(long j, Exception exc) {
        gd("leave_on_rtc_error");
        ToastUtil.centerToast(R.string.__res_0x7f11a2a0);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public void LJJIL(String str, long j) {
        super.LJJIL(str, j);
        C309570By4 c309570By4 = this.D;
        if (c309570By4 != null) {
            c309570By4.LJIIIIZZ("", str);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void LJLIIL(String reqFrom, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (Intrinsics.areEqual(reqFrom, "paid_change")) {
            return;
        }
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a268);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void e(IAudienceLinkReplyResult result, int i) {
        Intrinsics.checkNotNullParameter(result, "result");
        C0C7H.LJIIJ().LJI = 2;
        super.e(result, i);
        if (i == ReplyType.Agree.ordinal()) {
            ToastUtil.centerToast(R.string.__res_0x7f119cbf);
        }
    }

    public final void onSei(String sei, C0C61 info) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(info, "info");
        C309570By4 c309570By4 = this.D;
        if (c309570By4 != null && c309570By4.D && c309570By4.A) {
            c309570By4.y.LIZ(sei, info);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void LLLIIIIL(String reqFrom, boolean z) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        C0C7H.LJIIJ().LJIILL(0);
        C0C58.LJIIL().LJJIIZI = "";
        if (!Intrinsics.areEqual(reqFrom, "paid_change") && !Intrinsics.areEqual(reqFrom, "low_balance_for_paid_link") && z) {
            ToastUtil.centerToast(R.string.__res_0x7f119d1d);
        }
    }

    public final boolean Oi(String linkId, List<? extends IAnchorLinkUserBridge> list) {
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        if (list != null) {
            Iterator<? extends IAnchorLinkUserBridge> it = list.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(linkId, it.next().getLinkMicIdStr())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void Zi(String str, boolean z) {
        LiveCore liveCore;
        if (zh() == 0) {
            RtcManager rtcManagerMh = Mh();
            if (rtcManagerMh != null) {
                rtcManagerMh.onPause();
            }
            this.T = 3;
        }
        if (!this.U) {
            getLinkUserCenter().onEnterBackground();
        }
        C0C78 c0c78 = this.I;
        if (c0c78 != null && (liveCore = c0c78.getLiveCore()) != null) {
            Pi(liveCore);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public InterfaceC316240CLb vh(String str, boolean z) {
        if (this.I == null) {
            this.f5876Y.LJI = C0C7H.LJIIJ().LJI;
            C312720C7n c312720C7n = new C312720C7n();
            boolean z2 = true;
            if (C0C7H.LJIIJ().LJI != 1) {
                z2 = false;
            }
            c312720C7n.LIZ = z2;
            this.I = ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).createLinkVideoView(this.context, c312720C7n, str, z);
        }
        C0C78 c0c78 = this.I;
        Intrinsics.checkNotNull(c0c78, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory");
        return c0c78;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean interceptCloseRoom(Runnable runnable, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num == null || 2 != num.intValue()) {
            return false;
        }
        if (C292570BSa.LIZ() != null && C292570BSa.LIZ().Rg()) {
            this.U = true;
            return false;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && ((Boolean) dataCenter.get("cmd_mic_room_jump", (String) Boolean.FALSE)).booleanValue()) {
            this.U = true;
            return false;
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 4);
        builder.LJFF(R.string.__res_0x7f11a26b);
        builder.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS242S0200000_6(runnable, this, 16));
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0C7l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LJII();
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
        super.LJIIJJI(strArr, zArr, iArr);
        this.Z.LIZ(strArr, iArr);
    }

    @Override // X.AbstractC312640C7f, X.C0BZN
    public void kickOut(String userId, String secUid, String reqFrom) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (reqFrom.length() == 0) {
            reqFrom = "admin_stop_normal";
        }
        super.kickOut(userId, secUid, reqFrom);
    }

    @Override // X.InterfaceC307050Bu0
    public void T4(C04YE<Boolean> c04ye, boolean z, boolean z2) {
        if (z) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C07KC c07kc = new C07KC(context);
            c07kc.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119ad1);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119414);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            c07kc.LIZIZ(strLJJIII, new ACListenerS18S0210000_6(this, z2, c04ye, 2));
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            c07kc.LIZ(strLJJIII2, new ACListenerS532S0100000_3(c04ye, 2));
            c07kc.LIZJ();
            return;
        }
        GuestLinkManager guestLinkManagerFh = Fh();
        if (guestLinkManagerFh == null) {
            return;
        }
        guestLinkManagerFh.LIZIZ(c04ye, z2, "cancel_application");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC307050Bu0
    public void j2(int i, int i2, String fromSource) throws JSONException {
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null) {
            if (num.intValue() == 0) {
                LLLLZI(i, i2, fromSource, null);
                return;
            }
            if (num.intValue() == 1) {
                int i3 = C295830Bbu.LIZ;
                if (!C295830Bbu.LIZIZ(getRoom()) && !Si()) {
                    return;
                }
                if (C302690Bmy.LIZ(getRoom())) {
                    pj();
                    return;
                } else {
                    oj();
                    return;
                }
            }
            if (num.intValue() != 2) {
                return;
            }
            ToastUtil.centerToast(R.string.__res_0x7f119aea);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void fj(int i, int i2, String str) {
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null) {
            if (num.intValue() == 0) {
                if (C0Q6W.LJLILLLLZI() && C07P4.LJ(getRoom(), null) && !C07P4.LIZIZ(getRoom())) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a98b);
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    boolean zLJ = C07P4.LJ(getRoom(), null);
                    boolean zLIZIZ = C07P4.LIZIZ(getRoom());
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJLIIIJL(zLJ, zLIZIZ);
                    return;
                }
                LLLLZI(i, i2, str, null);
                return;
            }
            if (num.intValue() == 1) {
                int i3 = C295830Bbu.LIZ;
                if (C295830Bbu.LIZIZ(getRoom()) || Si()) {
                    if (C302690Bmy.LIZ(getRoom())) {
                        pj();
                        return;
                    } else {
                        oj();
                        return;
                    }
                }
                return;
            }
            if (num.intValue() == 2) {
                if (!((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                    ToastUtil.centerToast(R.string.__res_0x7f119aea);
                    return;
                }
                LinkDialog linkDialogLIZ = LinkDialog.builder(this.dataCenter, this).LIZ();
                Intrinsics.checkNotNull(linkDialogLIZ);
                linkDialogLIZ.setInitFragment(C293250BUq.LIZ(linkDialogLIZ, this.dataCenter));
                Context context = this.context;
                if (context instanceof FragmentActivity) {
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    linkDialogLIZ.show(supportFragmentManager, "LinkDialog");
                }
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0C9D
    public void B0(IApplyResult applyResult, int i, int i2) {
        String string;
        Object obj;
        boolean z;
        String str;
        Object obj2;
        String circleName;
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(applyResult, "applyResult");
        super.B0(applyResult, i, i2);
        this.f5874O = System.currentTimeMillis();
        String str2 = "";
        if (!C294890BaO.LJIIIIZZ()) {
            C0C58.LJIIL().LJJIIZI = "";
        }
        this.f5876Y.LIZ = applyResult.getAutoJoin();
        C310340BzJ c310340BzJ = this.f5876Y;
        Object obj3 = this.dataCenter.get("data_link_mic_is_quick_invite", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
        c310340BzJ.LJII = ((Boolean) obj3).booleanValue();
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter = getLinkUserCenter();
        if (linkUserCenter == null || (string = Integer.valueOf(C309430Bxq.LJIIIIZZ(linkUserCenter)).toString()) == null) {
            string = "0";
        }
        C306950Btq c306950Btq = C306940Btp.LIZIZ;
        if (c306950Btq.LIZIZ && C294890BaO.LJIIIIZZ()) {
            this.f5876Y.LJIIIZ.put("recharge_mode", LiveAudienceAvatarConfig.DEFAULT);
        }
        if (C294890BaO.LJIIIIZZ()) {
            this.f5876Y.LJIIIZ.put("recharge_price", String.valueOf(C294920BaR.LIZLLL()));
        }
        C310340BzJ logParams = this.f5876Y;
        ICircleInfo circleInfo = getRoom().getCircleInfo();
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap map = new HashMap();
        C310300BzF.LIZ(map, logParams);
        if (applyResult.getAutoJoin()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_approve_needed", obj);
        if (C0C7H.LJIIJ().LJI == 1) {
            z = true;
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            z = false;
            str = "voice";
        }
        map.put("guest_connection_type", str);
        map.put("is_full", "0");
        map.put("connect_type", logParams.LIZIZ);
        map.put("previous_page", C302890BnI.LIZJ());
        if (!C294890BaO.LJIIIIZZ() || !c306950Btq.LIZIZ) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_rechargeble", obj2);
        String str3 = C0C58.LJIIL().LJJIIZI;
        if (str3 == null) {
            str3 = "";
        }
        map.put("apply_reason", str3);
        String str4 = "on";
        if (C294890BaO.LJIIIIZZ()) {
            map.put("time", String.valueOf(C294920BaR.LIZJ()));
            int iLIZLLL = C294920BaR.LIZLLL();
            map.put("money", String.valueOf(iLIZLLL));
            if (C294890BaO.LIZLLL()) {
                map.put("anonymous_switch", "on");
            } else {
                map.put("anonymous_switch", "off");
            }
            C297730Bey.h.getClass();
            C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
            if (c297730BeyLIZ != null && (interfaceC1162204ZtZk1 = c297730BeyLIZ.Zk1()) != null) {
                iIntValue = interfaceC1162204ZtZk1.getValue().intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue == 3) {
                            str2 = "strategy";
                        }
                    } else {
                        str2 = "activity";
                    }
                } else {
                    str2 = "vip";
                }
            } else {
                iIntValue = 0;
            }
            map.put("discount_type", str2);
            C310300BzF.LJIIJJI(iLIZLLL, iIntValue, map);
            if (c306950Btq.LJI) {
                map.put("is_vip_recharge_privilege", ProfileManager.VERSION);
            }
            INormalPaidLinkmicDescContent iNormalPaidLinkmicDescContentLIZ = C0C07.LLILZLL.LIZ();
            map.put("rechargeable_label", C306940Btp.LJIIIIZZ(iNormalPaidLinkmicDescContentLIZ.getSavedTagInfos()));
            map.put("rechargeable_intro", iNormalPaidLinkmicDescContentLIZ.getSavedDesc());
        }
        TalkRoomLogUtils.LJLLILLLL(map);
        if (circleInfo != null && (circleName = circleInfo.getCircleName()) != null) {
            map.put("circle_name", circleName);
        }
        map.put("link_cnt", string);
        if (!C310300BzF.LJI()) {
            str4 = "off";
        }
        map.put("seat_fit_status", str4);
        if (C307240BuJ.LIZ(false, z)) {
            map.put("is_pre_link", ProfileManager.VERSION);
        } else {
            map.put("is_pre_link", "0");
        }
        TalkRoomLogUtils.LJLLLL(map);
        C311510C2w.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_apply", map, IRoom.class, C274780Aj3.class, C1465640o8N.class);
        int i3 = C295830Bbu.LIZ;
        if ((C295830Bbu.LIZIZ(getRoom()) || Si()) && !applyResult.getAutoJoin()) {
            if (C302690Bmy.LIZ(getRoom())) {
                pj();
            } else {
                oj();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public void LJIJI(String str, TextureView textureView, int i, int i2) throws JSONException {
        super.LJIJI(str, textureView, i, i2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) throws JSONException {
        super.LJZ(str, iLayer, i, i2);
    }

    @Override // X.InterfaceC307050Bu0
    public void LL(Context context, IRoom room, int i, final InterfaceC270610AcK listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(listener, "listener");
        th(OperateType.APPLY, i, new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0Acv
            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) {
                listener.onSuccess();
            }

            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                listener.onFailed(exception);
            }
        });
    }

    @Override // X.C0BZN
    public void u1(long j, String uid, String secUid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        super.Ii(j, uid, secUid, i, -1);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget, X.C0CL8
    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) throws JSONException {
        InteractAudienceGuestWindow interactAudienceGuestWindowLJIIIZ;
        RtcManager rtcManagerMh;
        LiveCore liveCore;
        Object obj;
        C309570By4 c309570By4;
        super.LJIJJ(str, surfaceView, i, i2);
        String str2 = C0C58.LJIIL().LJFF;
        long j = C0C7H.LJIIJ().LJ;
        if (TextUtils.equals(str, C0C58.LJIIL().LJ) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        C309570By4 c309570By42 = this.D;
        if (c309570By42 != null) {
            c309570By42.LJJ(surfaceView, str, i, i2);
        }
        C309570By4 c309570By43 = this.D;
        if (c309570By43 != null) {
            interactAudienceGuestWindowLJIIIZ = c309570By43.LJIIIZ("", str2);
        } else {
            interactAudienceGuestWindowLJIIIZ = null;
        }
        if (interactAudienceGuestWindowLJIIIZ == null && (obj = this.I) != null && (c309570By4 = this.D) != null) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.SurfaceView");
            c309570By4.LJJ((View) obj, str2, 0, 0);
        }
        if (this.B && (rtcManagerMh = Mh()) != null && rtcManagerMh.p) {
            if (zh() == 0) {
                RtcManager rtcManagerMh2 = Mh();
                if (rtcManagerMh2 != null) {
                    rtcManagerMh2.onPause();
                }
                this.T = 3;
            }
            if (!this.U) {
                getLinkUserCenter().onEnterBackground();
            }
            C0C78 c0c78 = this.I;
            if (c0c78 != null && (liveCore = c0c78.getLiveCore()) != null) {
                Ri(liveCore);
            }
            this.S = Observable.timer(this.R, TimeUnit.MILLISECONDS).subscribe(new AConsumerS94S0100000_6(this, 66));
        }
    }

    @Override // X.InterfaceC307050Bu0
    public void LLLLZI(int i, int i2, String fromSource, LinkApplyType linkApplyType) throws JSONException {
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI;
        InterfaceC1162204Zt<Integer> cleanMode;
        int iIntValue;
        String str;
        LinkApplyType linkApplyType2 = linkApplyType;
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        if (C0Q6W.LJLILLLLZI() && ci() && C07P4.LJ(getRoom(), null) && !C07P4.LIZIZ(getRoom())) {
            ToastUtil.centerToast(R.string.__res_0x7f11a98b);
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            boolean zLJ = C07P4.LJ(getRoom(), null);
            boolean zLIZIZ = C07P4.LIZIZ(getRoom());
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJL(zLJ, zLIZIZ);
            return;
        }
        C310340BzJ c310340BzJ = this.f5876Y;
        c310340BzJ.LIZLLL = i2;
        c310340BzJ.LIZIZ = "apply";
        if (C294890BaO.LJIIIIZZ()) {
            qj(i2);
            return;
        }
        if (linkApplyType2 == null) {
            linkApplyType2 = LinkApplyType.NORMAL;
        }
        this.b1 = linkApplyType2;
        BaseGuestLinkWidget.Kg(this, i, -1, 1, linkApplyType2, fromSource, null, null, null, false, false, 0, null, null, 8160, null);
        if (TextUtils.equals(fromSource, "video_apply_container_click") && C0Q6W.LJJLIIIJLLLLLLLZ() && (interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this)) != null && (cleanMode = interfaceC1591810rPsLJIIJJI.getCleanMode()) != null && (iIntValue = cleanMode.getValue().intValue()) > 0) {
            HashMap map = new HashMap();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        str = "unknown_mode";
                    } else {
                        str = "simple_mode";
                    }
                } else {
                    str = "pure_mode";
                }
            } else {
                str = "origin_mode";
            }
            map.put("mode_type", str);
            map.put("action_type", "click");
            map.put("connection_type", UGCMonitor.TYPE_VIDEO);
            MiddlewareLiveLogger.inst().sendLog("livesdk_connection_click_under_screen_clear", map, new C274780Aj3(), IRoom.class);
        }
    }

    public final void rj(int i, int i2, List<String> list, String str) {
        String strJoinToString$default;
        String str2 = C0Q6W.LJIILIIL().applyLinkSchema;
        if (!TextUtils.isEmpty(str2)) {
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            map.put("paid_count", String.valueOf(i));
            map.put("limit_time", String.valueOf(i2));
            map.put("reason_required", C0C07.LJIJJLI.LIZ().toString());
            map.put("reason_template_manual", C0C07.LJIL.LIZ());
            map.put("reason_template_default", C0C07.LJJ.LIZ());
            if (list != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "|", null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            if (String.valueOf(strJoinToString$default).length() > 0) {
                map.put("linkmic_tag", String.valueOf(strJoinToString$default));
            }
            if (str != null && str.length() > 0) {
                map.put("paid_desc", str);
            }
            if (C294890BaO.LJ()) {
                map.put("live_anonymous_paid_link_mic", ProfileManager.VERSION);
            }
            String strLIZIZ = C1472005il.LIZIZ(str2, map);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applySchema: ");
            sb.append(strLIZIZ);
            ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.context, strLIZIZ);
        }
    }

    @Override // X.InterfaceC307050Bu0
    public void LLLLLLJ(long j, String secToUserId, String toUserIdString, int i, int i2) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        Lg(j, secToUserId, toUserIdString, i, i2);
    }

    @Override // X.InterfaceC314420CEb
    public void td(final boolean z, boolean z2, boolean z3, boolean z4, final InterfaceC312730C7o interfaceC312730C7o) {
        int i;
        String str;
        String str2;
        if (z && z2) {
            if (interfaceC312730C7o != null) {
                interfaceC312730C7o.onSuccess();
            }
            C0C78 c0c78 = this.I;
            if (c0c78 != null) {
                c0c78.switchCamera(z, z2);
                return;
            }
            return;
        }
        if (!z4) {
            C310340BzJ logParams = this.f5876Y;
            boolean zLLLLIILLL = LLLLIILLL();
            Intrinsics.checkNotNullParameter(logParams, "logParams");
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            map.put("function_type", "audience");
            map.put("user_type", "guest");
            if (zLLLLIILLL) {
                str = "off";
            } else {
                str = "on";
            }
            map.put("button_type", str);
            if (logParams.LJI == 1) {
                str2 = UGCMonitor.TYPE_VIDEO;
            } else {
                str2 = "voice";
            }
            map.put("guest_connection_type", str2);
            C310300BzF.LIZ(map, logParams);
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_connection_user_camera_open_click", map, C274780Aj3.class, IRoom.class);
        }
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        ArrayList arrayList = new ArrayList();
        Context contextLJI = this.context;
        if (contextLJI == null) {
            contextLJI = C1621630sBy.LJI();
        }
        Intrinsics.checkNotNull(contextLJI);
        OperateType operateType = OperateType.APPLY;
        arrayList.add(new C1I68(contextLJI, operateType, i, false));
        if (!z3) {
            Context contextLJI2 = this.context;
            if (contextLJI2 == null) {
                contextLJI2 = C1621630sBy.LJI();
            }
            Intrinsics.checkNotNull(contextLJI2);
            IRoom room = getRoom();
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            arrayList.add(new C0CJX(contextLJI2, operateType, i, 1, room, currentUserIdStr, null, 448));
        }
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0C7i
            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                InterfaceC312730C7o interfaceC312730C7o2 = interfaceC312730C7o;
                if (interfaceC312730C7o2 != null) {
                    interfaceC312730C7o2.onError(exception);
                }
                if (exception.getCheckType() == BaseCheckException.CheckType.ServerPermission) {
                    PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.INTERACT_AUDIENCE_OPENED_CAMERA;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, 2);
                }
            }

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) {
                if (!z) {
                    C0CKN c0ckn = C0CKN.LJFF;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    InterfaceC1448940nhR.LIZ.getClass();
                    C1448910nhO callback = C1448920nhP.LIZIZ;
                    C1451820nm5 config = C1451820nm5.LIZLLL;
                    c0ckn.getClass();
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    Intrinsics.checkNotNullParameter(config, "config");
                    c0ckn.LJ("close_camera_by_self", linkedHashMap, callback, config);
                }
                InterfaceC312730C7o interfaceC312730C7o2 = interfaceC312730C7o;
                if (interfaceC312730C7o2 != null) {
                    interfaceC312730C7o2.onSuccess();
                }
                C0C78 c0c782 = this.I;
                if (c0c782 != null) {
                    c0c782.switchCamera(z, false);
                }
            }
        });
    }

    @Override // X.InterfaceC307050Bu0
    public void O(int i, int i2, boolean z, boolean z2, int i3, PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo) throws JSONException {
        boolean z3;
        Integer discount_amount;
        C306950Btq c306950Btq = C306940Btp.LIZIZ;
        int iIntValue = 0;
        if (i > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        c306950Btq.LIZIZ = z3;
        c306950Btq.LJI = z2;
        c306950Btq.LJII = i3;
        if (paidLinkMicApplyPaidLinkmicDiscountInfo != null && (discount_amount = paidLinkMicApplyPaidLinkmicDiscountInfo.getDiscount_amount()) != null) {
            iIntValue = discount_amount.intValue();
        }
        c306950Btq.LJIIIIZZ = iIntValue;
        LinkApplyType linkApplyType = this.b1;
        if (linkApplyType == null) {
            linkApplyType = LinkApplyType.NORMAL;
        }
        BaseGuestLinkWidget.Kg(this, 2, -1, 1, linkApplyType, "paid_link", Integer.valueOf(i), Integer.valueOf(i2), null, z, z2, i3, null, paidLinkMicApplyPaidLinkmicDiscountInfo, 2176, null);
    }
}
