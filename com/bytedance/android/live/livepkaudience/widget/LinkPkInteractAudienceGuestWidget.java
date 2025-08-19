package com.bytedance.android.live.livepkaudience.widget;

import X.C04YG;
import X.C06OJ;
import X.C07E4;
import X.C07KC;
import X.C0AZ9;
import X.C0C07;
import X.C0C3E;
import X.C0C58;
import X.C0C77;
import X.C0C7H;
import X.C0CAC;
import X.C0CAE;
import X.C0CJR;
import X.C0CJX;
import X.C0CJY;
import X.C0CKO;
import X.C0CKP;
import X.C0CMS;
import X.C0CMU;
import X.C0CMZ;
import X.C0CN1;
import X.C0CN7;
import X.C0CN8;
import X.C0CO0;
import X.C0CO1;
import X.C0COH;
import X.C0COK;
import X.C0COR;
import X.C0COS;
import X.C0COU;
import X.C0PAR;
import X.C0PL2;
import X.C1295704vQ;
import X.C12M5;
import X.C1448910nhO;
import X.C1448920nhP;
import X.C1451820nm5;
import X.C1465640o8N;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1673506aA;
import X.C183P;
import X.C183Q;
import X.C1I68;
import X.C20888080d;
import X.C21042817Gd;
import X.C2269111Dkw;
import X.C2320511Fle;
import X.C2359291HGy;
import X.C265050AKe;
import X.C267220ASn;
import X.C270180Abd;
import X.C274780Aj3;
import X.C289910BHu;
import X.C292570BSa;
import X.C294070BXu;
import X.C294850BaK;
import X.C295110Bak;
import X.C297250BeC;
import X.C297780Bf3;
import X.C304610Bq4;
import X.C304860BqT;
import X.C310300BzF;
import X.C310310BzG;
import X.C310340BzJ;
import X.C312650C7g;
import X.C313780CBp;
import X.C316580CMj;
import X.C316620CMn;
import X.C316640CMp;
import X.C316760CNb;
import X.C316770CNc;
import X.C316850CNk;
import X.C316890CNo;
import X.C316990CNy;
import X.C640880OyB;
import X.C641020OyP;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1448940nhR;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702506eq;
import X.InterfaceC2269091Dku;
import X.InterfaceC2320531Flg;
import X.InterfaceC294550BZq;
import X.InterfaceC310400BzP;
import X.InterfaceC311670C3m;
import X.InterfaceC313390CAc;
import X.InterfaceC315710CJa;
import X.InterfaceC316240CLb;
import X.InterfaceC316780CNd;
import X.InterfaceC316810CNg;
import X.InterfaceC639450Ovs;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS146S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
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
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager;
import com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager;
import com.bytedance.android.live.livepkaudience.context.LinkPkInteractAdminContext;
import com.bytedance.android.live.livepkaudience.context.LinkPkInteractGuestContext;
import com.bytedance.android.live.livepkaudience.dialog.PkAudienceGuestInviteDialog;
import com.bytedance.android.live.livepkaudience.dialog.PkAudiencePreApplyDialog;
import com.bytedance.android.live.livepkaudience.dialog.PkGuestApplyDialog;
import com.bytedance.android.live.livepkaudience.dialog.RevLinkDialog;
import com.bytedance.android.live.livepkaudience.emoji.LinkPKAudienceInteractDynamicEmojiDialog;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityApi;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.livepkaudience.presenter.LinkPkAudioManagerPresenter;
import com.bytedance.android.live.livepkaudience.rtc.GuestRtcManager;
import com.bytedance.android.live.livepkaudience.vm.LinkPkSwitchCameraManager;
import com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utils.HostEnv;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.ApplyResult;
import com.bytedance.android.livesdk.chatroom.model.JoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.LeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.AudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.LIVE_LINK_CAMERA_BACKUP_SWITCH;
import com.bytedance.android.livesdk.config.LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE;
import com.bytedance.android.livesdk.config.LIVE_PK_KICK_OUT_RESET_AFTER_END_SUCCESS;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.VideoTalkRoomLinkTypeUtils;
import com.bytedance.android.livesdk.config.link.PkLinkABUtils;
import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.CircleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BlockTouchUpdateEvent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkPkInteractAudienceGuestWidget extends C0CAC<LinkPlayerInfo> implements InterfaceC294550BZq, C0COK, OnMessageListener, InterfaceC316810CNg, C0PL2, C0COS, Observer<KVData> {
    public InterfaceC316240CLb A;
    public InterfaceC313390CAc B;
    public final InterfaceC311670C3m C;
    public final AObjectS146S0100000_6 C1;
    public int D;
    public String E;
    public Runnable F;
    public final int G;
    public long H;
    public final C312650C7g H0;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f5997J;
    public Long K;
    public final long L;
    public C0CMS L0;
    public final String M;
    public Disposable N;

    /* renamed from: O, reason: collision with root package name */
    public long f5998O;
    public boolean P;
    public InteractBeautyPreviewDialog P0;
    public long Q;
    public boolean R;
    public boolean S;
    public PkGuestApplyDialog T;
    public PkAudiencePreApplyDialog U;
    public LinkPkSwitchCameraManager V;
    public LinkPkAudioManagerPresenter V0;
    public C310340BzJ W;

    /* renamed from: X, reason: collision with root package name */
    public IMessageManager f5999X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f6000Y;
    public boolean Z;
    public LinkerBattleConnectContent b1;
    public long g1;
    public final Lazy p1;
    public final C316640CMp q;
    public final C0CAE r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6001t;
    public boolean u;
    public final InterfaceC316780CNd u1;
    public LinkPkUserInfoCenter v;
    public final C316890CNo v1;
    public C0CN1 w;
    public Room x;
    public final C297780Bf3 x1;
    public PkAudienceGuestInviteDialog y;
    public final AObjectS146S0100000_6 y1;
    public final CompositeDisposable z;

    public static void si(LiveCore liveCore) {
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
        extraInfo.setHashTokenValue(-1966127563);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200019, "com/ss/avframework/livestreamv2/core/LiveCore", "stopVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stopVideoCapture();
    }

    public static void ti(LiveCore liveCore) {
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
        extraInfo.setHashTokenValue(807877868);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200018, "com/ss/avframework/livestreamv2/core/LiveCore", "startVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.startVideoCapture();
    }

    public static void ui(LiveCore liveCore) {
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
        extraInfo.setHashTokenValue(826733655);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200019, "com/ss/avframework/livestreamv2/core/LiveCore", "stopVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stopVideoCapture();
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public int Dh() {
        return 1;
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    public int Gi() {
        return 0;
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void Ie(LinkerMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    public void Ui(int i, int i2, C0COR c0cor) {
    }

    public void Vi() {
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // X.C0PL2
    public int a2(boolean z) {
        return z ? 1 : 0;
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d4287;
    }

    @Override // X.AbstractC316530CMe
    public int getScene() {
        return 1;
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo8if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C316640CMp Ci() {
        return this.q;
    }

    public final int Ii() {
        return this.G;
    }

    public final C0CAE zi() {
        return this.r;
    }

    public PkGuestLinkManager Ai() {
        return Bh();
    }

    @Override // X.C0COS
    public SurfaceView LLLLLL() {
        return Fh();
    }

    @Override // X.InterfaceC294550BZq
    public PkAdminLinkManager r1() {
        return ai();
    }

    private final C2269111Dkw Di() {
        return (C2269111Dkw) this.p1.getValue();
    }

    private final void oi() {
        InterfaceC313390CAc interfaceC313390CAc;
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        if ((interfaceC316240CLb instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb) != null) {
            interfaceC313390CAc.W3();
        }
    }

    public int LLILLIZIL() {
        return getLinkUserCenter().LIZJ();
    }

    @Override // X.InterfaceC316610CMm
    public InterfaceC313390CAc Pf() {
        vi();
        InterfaceC313390CAc interfaceC313390CAc = this.B;
        if (!(interfaceC313390CAc instanceof InterfaceC313390CAc)) {
            return null;
        }
        return interfaceC313390CAc;
    }

    @Override // X.InterfaceC316610CMm
    public InterfaceC313390CAc getGuestLinkViewNew() {
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        if (interfaceC316240CLb instanceof InterfaceC313390CAc) {
            return (InterfaceC313390CAc) interfaceC316240CLb;
        }
        return null;
    }

    @Override // X.InterfaceC316610CMm
    public boolean isEngineOn() {
        GuestRtcManager guestRtcManagerLJLJLJ = LJLJLJ();
        if (guestRtcManagerLJLJLJ != null) {
            return guestRtcManagerLJLJLJ.k;
        }
        return false;
    }

    private final void aj() {
        if (!LIVE_LINK_CAMERA_BACKUP_SWITCH.INSTANCE.getValue().supportAudienceCheckLinker()) {
            return;
        }
        LinkSecurityManager.LIZJ = new C0CJR() { // from class: X.0CMi
            @Override // X.C0CJR
            public final void LIZIZ() {
            }

            @Override // X.C0CJR
            public final String getRtcExtInfo() {
                String str;
                GuestRtcManager guestRtcManagerLJLJLJ = this.LIZ.LJLJLJ();
                if (guestRtcManagerLJLJLJ == null || (str = guestRtcManagerLJLJLJ.w) == null) {
                    return "";
                }
                return str;
            }

            @Override // X.C0CJR
            public final int LIZ() {
                LiveCore liveCore;
                LiveCore.Builder builder;
                GuestRtcManager guestRtcManagerLJLJLJ = this.LIZ.LJLJLJ();
                if (guestRtcManagerLJLJLJ == null || (liveCore = guestRtcManagerLJLJLJ.c) == null || (builder = liveCore.getBuilder()) == null) {
                    return 0;
                }
                return builder.getVideoCaptureDevice();
            }

            @Override // X.C0CJR
            public final boolean LIZJ() {
                LiveCore liveCore;
                GuestRtcManager guestRtcManagerLJLJLJ = this.LIZ.LJLJLJ();
                if (guestRtcManagerLJLJLJ == null || (liveCore = guestRtcManagerLJLJLJ.c) == null) {
                    return false;
                }
                return liveCore.audioMute();
            }
        };
        LinkSecurityManager.LJ();
    }

    private final void bj() {
        if (!LIVE_LINK_CAMERA_BACKUP_SWITCH.INSTANCE.getValue().supportAudienceCheckLinker()) {
            return;
        }
        LinkSecurityManager.LIZJ = null;
        LinkSecurityManager.LIZLLL = LinkSecurityApi.VideoCaptureType.VIDEO_CAPTURE_DEVICE_UNKNOWN;
        LinkSecurityManager.LIZIZ.clear();
    }

    private final void wi() {
        InteractBeautyPreviewDialog interactBeautyPreviewDialog = this.P0;
        if (interactBeautyPreviewDialog != null) {
            if (interactBeautyPreviewDialog.isShowing()) {
                interactBeautyPreviewDialog.dismiss();
            }
            this.P0 = null;
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.InterfaceC316460CLx
    public void Ea() {
        GuestRtcManager guestRtcManagerLJLJLJ;
        if (this.f6001t && (guestRtcManagerLJLJLJ = LJLJLJ()) != null) {
            guestRtcManagerLJLJLJ.LJII(false, "mIsInBackground beforeStartEngine");
        }
    }

    @Override // X.C0COK
    public boolean LLLLIILLL() {
        InterfaceC313390CAc interfaceC313390CAc;
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        if ((interfaceC316240CLb instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb) != null) {
            return interfaceC313390CAc.LJJJLL();
        }
        return false;
    }

    @Override // X.InterfaceC316610CMm
    public boolean LLZILL() {
        LiveCore liveCore;
        LiveCore.Builder builder;
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        if (interfaceC316240CLb == null || (liveCore = interfaceC316240CLb.getLiveCore()) == null || (builder = liveCore.getBuilder()) == null || builder.getVideoCaptureDevice() != 1) {
            return false;
        }
        return true;
    }

    public void Wi() {
        DataCenter dataCenter;
        Context context = getContext();
        if (context != null && (dataCenter = this.dataCenter) != null) {
            LinkPKAudienceInteractDynamicEmojiDialog.Companion.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0CN8.LIZ(context, dataCenter, true, "seat", true));
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.InterfaceC316610CMm
    public LinkPkUserInfoCenter getLinkUserCenter() {
        if (this.v == null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            this.v = new LinkPkUserInfoCenter(dataCenter);
        }
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.v;
        Intrinsics.checkNotNull(linkPkUserInfoCenter);
        return linkPkUserInfoCenter;
    }

    @Override // X.InterfaceC316610CMm
    public void onFirstRemoteVideoSend() throws JSONException {
        if (new SSettingKey<Boolean>() { // from class: X.0CNz
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            cj();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onStop() {
        super.onStop();
        if (C0CO1.LIZ.getValue().booleanValue()) {
            Di().LJII();
        }
    }

    public final InterfaceC316240CLb vi() {
        this.B = null;
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        Context context = this.context;
        String str = this.E;
        if (str == null) {
            str = "";
        }
        InterfaceC313390CAc interfaceC313390CAcCreateVideoTalkView = iBroadcastService.createVideoTalkView(context, str, true, false, false, this);
        this.B = interfaceC313390CAcCreateVideoTalkView;
        return interfaceC313390CAcCreateVideoTalkView;
    }

    private final boolean Hi() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.M);
        sb.append(currentUserIdStr);
        Boolean bool = LivePluginProperties.LIVE_LINK_PK_RED_DOT_SHOW.LIZ().get(StringBuilderCache.release(sb));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final void Ri() {
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Integer> ktvComponentStatusChangedObservable = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvComponentStatusChangedObservable();
        if (ktvComponentStatusChangedObservable != null && (observableOnValueChanged = ktvComponentStatusChangedObservable.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 506), 247))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.z);
        }
    }

    private final boolean ki() {
        PkGuestLinkManager pkGuestLinkManagerBh;
        if (C0C7H.LJIIJ().LJIILJJIL() || ((pkGuestLinkManagerBh = Bh()) != null && pkGuestLinkManagerBh.j)) {
            return false;
        }
        PkGuestLinkManager pkGuestLinkManagerBh2 = Bh();
        if (pkGuestLinkManagerBh2 != null && pkGuestLinkManagerBh2.k) {
            return false;
        }
        return true;
    }

    private final void xi() {
        PkAudiencePreApplyDialog pkAudiencePreApplyDialog;
        PkAudienceGuestInviteDialog pkAudienceGuestInviteDialog;
        PkGuestApplyDialog pkGuestApplyDialog;
        PkGuestApplyDialog pkGuestApplyDialog2 = this.T;
        if (pkGuestApplyDialog2 != null && pkGuestApplyDialog2.isShowing() && (pkGuestApplyDialog = this.T) != null) {
            pkGuestApplyDialog.dismiss();
        }
        PkAudienceGuestInviteDialog pkAudienceGuestInviteDialog2 = this.y;
        if (pkAudienceGuestInviteDialog2 != null && pkAudienceGuestInviteDialog2.isShowing() && (pkAudienceGuestInviteDialog = this.y) != null) {
            pkAudienceGuestInviteDialog.dismiss();
        }
        PkAudiencePreApplyDialog pkAudiencePreApplyDialog2 = this.U;
        if (pkAudiencePreApplyDialog2 != null && pkAudiencePreApplyDialog2.isShowing() && (pkAudiencePreApplyDialog = this.U) != null) {
            pkAudiencePreApplyDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void Nh() {
        super.Nh();
        C0CN1 c0cn1 = this.w;
        if (c0cn1 != null) {
            c0cn1.LJJIIJZLJL(true);
        }
        this.f6000Y = true;
        Runnable runnable = this.F;
        if (runnable != null) {
            runnable.run();
        }
        this.F = null;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_what_audience_self_join", Boolean.FALSE);
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.notifyAudienceSelfJoin(false);
        }
    }

    @Override // X.InterfaceC316610CMm
    public void cancelApply() {
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C07KC c07kc = new C07KC(context);
        c07kc.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119ad1);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119414);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        c07kc.LIZIZ(strLJJIII, new ACListenerS535S0100000_6(this, 58));
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        c07kc.LIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0COC
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        c07kc.LIZJ();
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public int wh() {
        String str;
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.v;
        if (linkPkUserInfoCenter != null) {
            String strLJ = C267220ASn.LJ();
            C0COH.s2.getClass();
            C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
            if (c316640CMpLIZ != null) {
                str = c316640CMpLIZ.c;
            } else {
                str = null;
            }
            LinkPlayerInfo linkPlayerInfoLJIILL = linkPkUserInfoCenter.LJIILL(strLJ, str);
            if (linkPlayerInfoLJIILL != null) {
                return linkPlayerInfoLJIILL.silenceStatus;
            }
            return 0;
        }
        return 0;
    }

    private final void Oi() {
        int iIntValue;
        Integer num;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (C270180Abd.LIZ(iIntValue, 2) || C270180Abd.LIZ(iIntValue, 32)) {
            this.f5998O = System.currentTimeMillis();
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            map.put("function_type", C310310BzG.LJ());
            map.put("function_type2", C310310BzG.LJ());
            map.put("request_page", C0C58.LJIIL().LJJIFFI);
            C310310BzG.LIZIZ(map);
            C2359291HGy.LIZLLL().sendLog("livesdk_audience_voice_room_show", map, Room.class, C274780Aj3.class, C1465640o8N.class);
            this.P = true;
        }
    }

    private final void ji() {
        DataCenter dataCenter = this.dataCenter;
        String str = null;
        if (dataCenter != null) {
            str = (String) dataCenter.get("is_auto_link_mic", (String) null);
        }
        if (TextUtils.equals(str, "true")) {
            if (PkLinkABUtils.INSTANCE.guestLinkLimitedByDevice()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119b51));
                return;
            }
            C310340BzJ c310340BzJ = this.W;
            c310340BzJ.LIZLLL = 107;
            c310340BzJ.getClass();
            c310340BzJ.LIZIZ = "invite_mutual";
            Ig(2, -1, 16, LinkApplyType.STRONG_REACH, "auto_apply_remind");
        }
    }

    private final boolean pi() {
        int linkMode;
        LiveMode streamType;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            linkMode = iInteractService.getLinkMode();
        } else {
            linkMode = 0;
        }
        if (C270180Abd.LIZ(linkMode, 2)) {
            return false;
        }
        VideoRoomPreApplyLinkUtils videoRoomPreApplyLinkUtils = VideoRoomPreApplyLinkUtils.INSTANCE;
        if (!videoRoomPreApplyLinkUtils.labGroupOne(this.x)) {
            return false;
        }
        Room room = this.x;
        if (room != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        if (streamType != LiveMode.VIDEO || C270180Abd.LIZ(linkMode, 32)) {
            return false;
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (!videoRoomPreApplyLinkUtils.videoRoomCanPreApplyEntrance(dataCenter, this.x, false)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public void LJJJJ() {
        InterfaceC313390CAc interfaceC313390CAc;
        super.LJJJJ();
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        if ((interfaceC316240CLb instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb) != null) {
            interfaceC313390CAc.lb();
        }
        this.A = null;
        this.D = 0;
        PkGuestLinkManager pkGuestLinkManagerAi = Ai();
        if (pkGuestLinkManagerAi != null) {
            pkGuestLinkManagerAi.f5983m = false;
        }
        bj();
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() && LIVE_PK_KICK_OUT_RESET_AFTER_END_SUCCESS.INSTANCE.getValue().booleanValue()) {
            Nh();
        }
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (!C270180Abd.LIZ(linkMode, 32) && !C270180Abd.LIZ(linkMode, 2)) {
            P7(null);
        }
    }

    public final void Ni() throws JSONException {
        InterfaceC639450Ovs liveStream;
        LiveCore liveCore;
        AudioDeviceModule adm;
        InterfaceC639450Ovs liveStream2;
        LiveCore liveCore2;
        AudioDeviceModule adm2;
        if (C316990CNy.LIZ.getValue().booleanValue() && wh() != 0) {
            InterfaceC316240CLb interfaceC316240CLb = this.A;
            if (interfaceC316240CLb != null && (liveStream2 = interfaceC316240CLb.getLiveStream()) != null && (liveCore2 = liveStream2.getLiveCore()) != null && (adm2 = liveCore2.getADM()) != null) {
                adm2.setMicMute(false);
            }
            InterfaceC316240CLb interfaceC316240CLb2 = this.A;
            if (interfaceC316240CLb2 != null && (liveStream = interfaceC316240CLb2.getLiveStream()) != null && (liveCore = liveStream.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
                adm.setMicMute(true);
            }
        }
    }

    public final void Qi() {
        String ownerUserIdString;
        MutableLiveData<String> mutableLiveData;
        InterfaceC316780CNd multiDataHolder;
        String strLJJJJZ;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Pair<List<LinkPlayerInfo>, List<LinkPlayerInfo>> pairLJIIIZ = getLinkUserCenter().LJIIIZ();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        String str = "";
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (multiDataHolder = iLinkServiceExternal.getMultiDataHolder()) != null && (strLJJJJZ = multiDataHolder.LJJJJZ()) != null) {
            str = strLJJJJZ;
        }
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null && (mutableLiveData = c316640CMpLIZ.q) != null) {
            mutableLiveData.setValue(C265050AKe.LIZ(ownerUserIdString, str, pairLJIIIZ.getFirst(), pairLJIIIZ.getSecond()));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        super.onResume();
        this.f6001t = false;
        Disposable disposable = this.N;
        if (disposable != null) {
            disposable.dispose();
        }
        GuestRtcManager guestRtcManagerLJLJLJ = LJLJLJ();
        if (guestRtcManagerLJLJLJ != null && guestRtcManagerLJLJLJ.k) {
            C0CO1 c0co1 = C0CO1.LIZ;
            if (c0co1.getValue().booleanValue()) {
                Di().LJI();
            }
            if (!c0co1.getValue().booleanValue() || (!Di().LJIILL && !Di().LJIIIIZZ)) {
                Mi("resume");
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
            }
        }
    }

    private final void qi() {
        String str;
        LinkerBattleConnectContent linkerBattleConnectContent;
        Map<Long, RoomLinkerContent> map;
        Long lValueOf;
        LinkerBattleConnectContent linkerBattleConnectContent2;
        Map<Long, RoomLinkerContent> map2;
        RoomLinkerContent roomLinkerContent;
        List<IAnchorLinkUserBridge> list;
        String idString;
        IBaseUser user;
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null) {
            str = c316640CMpLIZ.c;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) && (linkerBattleConnectContent = this.b1) != null && (map = linkerBattleConnectContent.linkerContentMap) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Room room = this.x;
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                } else {
                    lValueOf = null;
                }
                if (Intrinsics.areEqual(key, lValueOf) && (linkerBattleConnectContent2 = this.b1) != null && (map2 = linkerBattleConnectContent2.linkerContentMap) != null && (roomLinkerContent = map2.get(entry.getKey())) != null && (list = roomLinkerContent.linkedUsers) != null) {
                    for (IAnchorLinkUserBridge iAnchorLinkUserBridge : list) {
                        if (iAnchorLinkUserBridge != null && (user = iAnchorLinkUserBridge.getUser()) != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, C267220ASn.LJ())) {
                            if (TextUtils.isEmpty(iAnchorLinkUserBridge.getLinkMicIdStr())) {
                                C0COH.s2.getClass();
                                C316640CMp c316640CMpLIZ2 = C316850CNk.LIZ();
                                if (c316640CMpLIZ2 != null) {
                                    c316640CMpLIZ2.dl1(String.valueOf(iAnchorLinkUserBridge.getLinkMicIdStr()));
                                }
                            } else {
                                C0COH.s2.getClass();
                                C316640CMp c316640CMpLIZ3 = C316850CNk.LIZ();
                                if (c316640CMpLIZ3 != null) {
                                    c316640CMpLIZ3.dl1(iAnchorLinkUserBridge.getLinkMicIdStr());
                                }
                            }
                        }
                    }
                }
                linkedHashMap.put(Unit.INSTANCE, entry.getValue());
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        int iIntValue;
        boolean z;
        Integer num;
        super.onPause();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkService().LJFF() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (C270180Abd.LIZ(iIntValue, 4) && z) {
            this.f6001t = true;
            GuestRtcManager guestRtcManagerLJLJLJ = LJLJLJ();
            if (guestRtcManagerLJLJLJ != null && guestRtcManagerLJLJLJ.k) {
                C0CO1 c0co1 = C0CO1.LIZ;
                if (c0co1.getValue().booleanValue()) {
                    Di().LJFF();
                }
                if (!c0co1.getValue().booleanValue() || !Di().LJIILL) {
                    Ki("pause", false);
                }
                this.N = Observable.timer(this.L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 246));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void cj() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget.cj():void");
    }

    private final void dj() {
        C0COS c316760CNb;
        GuestRtcManager guestRtcManagerLJLJLJ;
        int linkMode;
        Map<String, Object> map;
        String str;
        LinkerBattleConnectContent linkerBattleConnectContent;
        List<AnchorLinkUser> list;
        String idString;
        String strLJIIZILJ;
        Long lValueOf;
        C0CN1 c0cn1 = this.w;
        if (c0cn1 != null) {
            c0cn1.LJIILL("update_window");
        }
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view;
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.v;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4y0_res_0x7f0ac897);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        if (C20888080d.LIZ.getValue().booleanValue()) {
            c316760CNb = new C316760CNb(new WeakReference(this));
        } else {
            c316760CNb = this;
        }
        C0CN1 c0cn12 = new C0CN1(frameLayout, linkPkUserInfoCenter, fragmentActivity, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c316760CNb, Bh(), this.q);
        this.w = c0cn12;
        if (this.C != null) {
            Intrinsics.checkNotNull(c0cn12, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.animation.BaseSeatInfoProvider");
            C0CKO.c.getClass();
            if (C0CKP.LIZ() != null) {
                C0CKP.LIZ().LJI(c0cn12);
            }
        }
        C0CN1 c0cn13 = this.w;
        if (c0cn13 != null) {
            c0cn13.r = new ACListenerS40S0100000_2(this, 446);
            c0cn13.LJJIII(this.dataCenter);
        }
        C0CN1 c0cn14 = this.w;
        if (c0cn14 != null) {
            c0cn14.H = LJLJLJ();
        }
        C0CN1 c0cn15 = this.w;
        boolean z = true;
        if (c0cn15 != null) {
            c0cn15.LJJIIJ(true);
        }
        GuestRtcManager guestRtcManagerLJLJLJ2 = LJLJLJ();
        if (guestRtcManagerLJLJLJ2 != null && guestRtcManagerLJLJLJ2.k) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                linkMode = iInteractService.getLinkMode();
            } else {
                linkMode = 0;
            }
            if (!C270180Abd.LIZ(linkMode, 2)) {
                C0COH.s2.getClass();
                C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
                if (c316640CMpLIZ != null && c316640CMpLIZ.c.length() == 0) {
                    c316640CMpLIZ.dl1(C0C58.LJIIL().LJFF);
                }
                String str2 = "";
                if (TextUtils.isEmpty(this.u1.LJJJLL()) && (linkerBattleConnectContent = this.b1) != null && (list = linkerBattleConnectContent.anchorUserList) != null) {
                    for (AnchorLinkUser anchorLinkUser : list) {
                        User user = anchorLinkUser.mUser;
                        Long lValueOf2 = null;
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        C0CN1 c0cn16 = this.w;
                        if (c0cn16 != null) {
                            strLJIIZILJ = c0cn16.LJIIZILJ();
                        } else {
                            strLJIIZILJ = null;
                        }
                        if (!Intrinsics.areEqual(idString, strLJIIZILJ)) {
                            Room room = this.x;
                            if (room != null) {
                                lValueOf = Long.valueOf(room.getId());
                            } else {
                                lValueOf = null;
                            }
                            User user2 = anchorLinkUser.mUser;
                            if (user2 != null) {
                                lValueOf2 = Long.valueOf(user2.getLiveRoomId());
                            }
                            if (Intrinsics.areEqual(lValueOf, lValueOf2) || !C0CO0.LIZ.getValue().booleanValue()) {
                            }
                        }
                        C0COH.s2.getClass();
                        C316640CMp c316640CMpLIZ2 = C316850CNk.LIZ();
                        if (c316640CMpLIZ2 != null) {
                            String mLinkmicIdStr = anchorLinkUser.mLinkmicIdStr;
                            Intrinsics.checkNotNullExpressionValue(mLinkmicIdStr, "mLinkmicIdStr");
                            c316640CMpLIZ2.el1(mLinkmicIdStr, "");
                        }
                    }
                }
                GuestRtcManager guestRtcManagerLJLJLJ3 = LJLJLJ();
                if (guestRtcManagerLJLJLJ3 != null && (map = guestRtcManagerLJLJLJ3.f5992t) != null) {
                    C0COH.s2.getClass();
                    C316640CMp c316640CMpLIZ3 = C316850CNk.LIZ();
                    if (c316640CMpLIZ3 != null && (str = c316640CMpLIZ3.c) != null) {
                        str2 = str;
                    }
                    InterfaceC316240CLb interfaceC316240CLb = this.A;
                    Intrinsics.checkNotNull(interfaceC316240CLb, "null cannot be cast to non-null type android.view.SurfaceView");
                    map.put(str2, interfaceC316240CLb);
                }
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_what_audience_self_join", Boolean.TRUE);
                }
                C0CN1 c0cn17 = this.w;
                if (c0cn17 != null) {
                    c0cn17.LJJIIZ();
                }
                this.f6000Y = false;
            }
        }
        C0CN1 c0cn18 = this.w;
        if (c0cn18 != null) {
            if (LJLJLJ() != null && ((guestRtcManagerLJLJLJ = LJLJLJ()) == null || guestRtcManagerLJLJLJ.k)) {
                z = false;
            }
            c0cn18.LJJIIJZLJL(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJFF() {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget.LJFF():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() throws JSONException {
        boolean z;
        Boolean boolValueOf;
        InterfaceC313390CAc interfaceC313390CAc;
        CircleInfo circleInfo;
        boolean z2;
        String str;
        InterfaceC313390CAc interfaceC313390CAc2;
        RoomContext roomContextLIZLLL;
        InterfaceC1162304Zu interfaceC1162304Zu;
        GuestRtcManager guestRtcManagerLJLJLJ;
        Client client;
        DataCenter dataCenter;
        DataCenter dataCenter2;
        InterfaceC316240CLb interfaceC316240CLb;
        InterfaceC639450Ovs liveStream;
        IPkAudienceLinkOutService iPkAudienceLinkOutService = (IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class);
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.onPKInteractBizEnd();
        }
        if (new SSettingKey<Boolean>() { // from class: X.0CO6
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && C0C7H.LJIIJ().LJIIL()) {
            PluginProperty<Integer> pluginProperty = C0C07.LLIILZL;
            Integer numValueOf = Integer.valueOf(C0C7H.LJIIJ().LJI);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
            DataCenter dataCenter3 = this.dataCenter;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("data_pk_to_video_talk_update_video_show_mode", Boolean.TRUE);
            }
        }
        if (LiveInfraSettingKeys.LIVE_PK_AUDIO_EFFECT_OPT.getValue().booleanValue() && (interfaceC316240CLb = this.A) != null && (liveStream = interfaceC316240CLb.getLiveStream()) != null) {
            liveStream.LJIIJ(true, new Pair<>(1, 0), Boolean.TRUE);
        }
        if (Hi() && (dataCenter = this.dataCenter) != null && Intrinsics.areEqual(dataCenter.get("data_link_pk_interact_show_red_dot", (String) Boolean.TRUE), Boolean.FALSE) && (dataCenter2 = this.dataCenter) != null) {
            dataCenter2.lambda$put$1("data_link_pk_interact_show_red_dot", Boolean.TRUE);
        }
        xi();
        bj();
        C0CMU pkServiceExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal();
        pkServiceExternal.LJIIIIZZ(this.y1);
        pkServiceExternal.LIZJ(this.C1);
        if (C0CO1.LIZ.getValue().booleanValue()) {
            Di().LJ();
        }
        if (this.C != null) {
            C0CKO.c.getClass();
            if (C0CKP.LIZ() != null) {
                C0CKP.LIZ().LJIIJJI();
            }
        }
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if ((C270180Abd.LIZ(linkMode, 2) || C270180Abd.LIZ(linkMode, 32)) && !Jh()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEngineOn = ");
        GuestRtcManager guestRtcManagerLJLJLJ2 = LJLJLJ();
        if (guestRtcManagerLJLJLJ2 != null) {
            boolValueOf = Boolean.valueOf(guestRtcManagerLJLJLJ2.k);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", isOnline = ");
        sb.append(C0C7H.LJIIJ().LJIIL());
        sb.append(", shouldSkip = ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        String str2 = this.s;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onDestroy ");
        sb2.append(strRelease);
        ALogger.i(str2, StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.s);
        sb3.append("_onDestroy");
        C316620CMn.LJJIJIIJIL(StringBuilderCache.release(sb3), strRelease);
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null) {
            c316640CMpLIZ.el1("", "onDestroy");
        }
        GuestRtcManager guestRtcManagerLJLJLJ3 = LJLJLJ();
        if ((guestRtcManagerLJLJLJ3 != null && guestRtcManagerLJLJLJ3.k) || C0C7H.LJIIJ().LJIIL()) {
            ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal != null && iLinkServiceExternal.isSpatialAudioEnable(4) && (guestRtcManagerLJLJLJ = LJLJLJ()) != null && (client = guestRtcManagerLJLJLJ.b) != null) {
                client.LIZJ(false);
            }
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null) {
                dataCenter4.lambda$put$1("data_link_mic_is_quick_invite", Boolean.FALSE);
            }
            this.W.LJIIIIZZ = this.H0.LIZIZ;
            PkGuestLinkManager pkGuestLinkManagerBh = Bh();
            if (pkGuestLinkManagerBh != null && pkGuestLinkManagerBh.l) {
                z2 = true;
            } else {
                z2 = false;
            }
            long cameraDuration = 0;
            if (z2 || ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.O5.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[164])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue())) {
                str = "live_end";
            } else {
                str = "leave_normally";
            }
            Room room = this.x;
            C310340BzJ c310340BzJ = this.W;
            long j = this.I;
            InterfaceC316240CLb interfaceC316240CLb2 = this.A;
            if ((interfaceC316240CLb2 instanceof InterfaceC313390CAc) && (interfaceC313390CAc2 = (InterfaceC313390CAc) interfaceC316240CLb2) != null) {
                cameraDuration = interfaceC313390CAc2.getCameraDuration();
            }
            C310310BzG.LJI(room, str, c310340BzJ, j, cameraDuration, LLLLIILLL(), Long.valueOf((this.I - this.H) / 1000));
            InterfaceC310400BzP interactLogUtils = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractLogUtils();
            C310340BzJ params = this.W;
            interactLogUtils.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            C310300BzF.LIZIZ = params;
        }
        GuestRtcManager guestRtcManagerLJLJLJ4 = LJLJLJ();
        if (guestRtcManagerLJLJLJ4 != null) {
            guestRtcManagerLJLJLJ4.LJI("onDestroy");
        }
        LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = this.V0;
        if (linkPkAudioManagerPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioManagerPresenter");
            linkPkAudioManagerPresenter = null;
        }
        linkPkAudioManagerPresenter.detachView();
        C0CMS c0cms = this.L0;
        if (c0cms != null && !c0cms.LIZLLL) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("release: linkCount=");
            sb4.append(c0cms.LIZJ);
            ALogger.i("LinkInfoReportHelper", StringBuilderCache.release(sb4));
            c0cms.LIZ.LJJIJL(c0cms.LIZIZ);
            c0cms.LIZLLL = true;
            if (c0cms.LIZJ > 0) {
                c0cms.LIZ();
            }
            c0cms.LIZJ = 0;
        }
        LinkPkSwitchCameraManager linkPkSwitchCameraManager = this.V;
        if (linkPkSwitchCameraManager != null) {
            linkPkSwitchCameraManager.e.dispose();
            IMessageManager iMessageManager = linkPkSwitchCameraManager.f;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(linkPkSwitchCameraManager);
            }
        }
        IMessageManager iMessageManager2 = this.f5999X;
        if (iMessageManager2 != null) {
            iMessageManager2.removeMessageListener(this);
        }
        wi();
        super.onDestroy();
        if (this.P) {
            long j2 = this.f5998O;
            Room room2 = this.x;
            if (room2 == null || (circleInfo = room2.circleInfo) == null) {
                circleInfo = null;
            }
            C310310BzG.LJFF(j2, circleInfo);
        }
        Sh(false);
        CompositeDisposable compositeDisposable = this.z;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        if (!z) {
            InterfaceC316240CLb interfaceC316240CLb3 = this.A;
            if (interfaceC316240CLb3 != null) {
                interfaceC316240CLb3.release();
            }
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num == null || num.intValue() != 0) {
                Nh();
            }
        }
        InterfaceC316240CLb interfaceC316240CLb4 = this.A;
        if ((interfaceC316240CLb4 instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb4) != null) {
            interfaceC313390CAc.lb();
        }
        this.D = 0;
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.lambda$put$1("data_interact_audience_video_translation", Boolean.FALSE);
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.lambda$put$1("data_pk_anchor_silence_status_change", Boolean.FALSE);
        }
        ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal2 != null) {
            iLinkServiceExternal2.notifyPkAnchorSilenceStatus(false);
        }
        C0C58.LJIIL().LJIILIIL(Boolean.FALSE);
        C0CN1 c0cn1 = this.w;
        if (c0cn1 != null) {
            c0cn1.LJIILL("default");
        }
        if (C20888080d.LIZ.getValue().booleanValue()) {
            this.w = null;
        }
        this.H0.LIZIZ();
        Disposable disposable = this.N;
        if (disposable != null) {
            disposable.dispose();
        }
        DataCenter dataCenter7 = this.dataCenter;
        if (dataCenter7 != null) {
            dataCenter7.removeObserver(this);
        }
    }

    @Override // X.C0CAC, com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() throws JSONException {
        Room room;
        C0COS c316760CNb;
        String ownerUserIdString;
        long id;
        IMessageManager iMessageManager;
        String currentUserIdStr;
        Disposable disposableSubscribe;
        int linkMode;
        Long lValueOf;
        InterfaceC316240CLb interfaceC316240CLb;
        InterfaceC639450Ovs liveStream;
        Map<String, Object> map;
        String str;
        LinkerBattleConnectContent linkerBattleConnectContent;
        List<AnchorLinkUser> list;
        Long lValueOf2;
        String idString;
        String strLJIIZILJ;
        Long lValueOf3;
        Long lValueOf4;
        LinkerBattleConnectContent linkerContentMap;
        Map<Long, String> channelMap;
        GuestRtcManager guestRtcManagerLJLJLJ;
        InterfaceC316240CLb interfaceC316240CLb2;
        boolean z;
        GuestRtcManager guestRtcManagerLJLJLJ2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        super.onCreate();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (room = (Room) dataCenter.get("data_room", (String) new Room())) == null) {
            room = new Room();
        }
        this.x = room;
        this.P = Ih();
        if (Ih()) {
            this.f5998O = System.currentTimeMillis();
        }
        getLinkUserCenter().LIZ(this.x1);
        Qi();
        InterfaceC311670C3m interfaceC311670C3m = this.C;
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        Disposable disposableLIZ = ((C313780CBp) interfaceC311670C3m).LIZ(dataCenter2);
        if (disposableLIZ != null) {
            this.z.add(disposableLIZ);
        }
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view;
        LinkPkUserInfoCenter linkPkUserInfoCenter = this.v;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4y0_res_0x7f0ac897);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        if (C20888080d.LIZ.getValue().booleanValue()) {
            c316760CNb = new C316760CNb(new WeakReference(this));
        } else {
            c316760CNb = this;
        }
        C0CN1 c0cn1 = new C0CN1(frameLayout, linkPkUserInfoCenter, fragmentActivity, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c316760CNb, Bh(), this.q);
        this.w = c0cn1;
        if (this.C != null) {
            Intrinsics.checkNotNull(c0cn1, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.animation.BaseSeatInfoProvider");
            C0CKO.c.getClass();
            if (C0CKP.LIZ() != null) {
                C0CKP.LIZ().LJI(c0cn1);
            }
        }
        C0CN1 c0cn12 = this.w;
        if (c0cn12 != null) {
            c0cn12.r = new ACListenerS40S0100000_2(this, 445);
            c0cn12.LJJIII(this.dataCenter);
        }
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractLogUtils().getClass();
        C310340BzJ c310340BzJ = C310300BzF.LIZIZ;
        if (c310340BzJ != null) {
            this.W = c310340BzJ;
        }
        C0CN1 c0cn13 = this.w;
        if (c0cn13 != null) {
            c0cn13.LJJIIJ(true);
        }
        C310340BzJ c310340BzJ2 = this.W;
        Room room2 = this.x;
        if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        c310340BzJ2.getClass();
        c310340BzJ2.LJFF = ownerUserIdString;
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        LinkPkSwitchCameraManager linkPkSwitchCameraManager = new LinkPkSwitchCameraManager(context2, dataCenter3, getLinkUserCenter(), this);
        this.V = linkPkSwitchCameraManager;
        linkPkSwitchCameraManager.LJIIIZ();
        C310340BzJ c310340BzJ3 = this.W;
        Room room3 = this.x;
        if (room3 != null) {
            id = room3.getId();
        } else {
            id = 0;
        }
        c310340BzJ3.LJ = id;
        C0CN1 c0cn14 = this.w;
        if (c0cn14 != null) {
            c0cn14.H = LJLJLJ();
        }
        Pair pairLIZ = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(181));
        C183Q.LIZ("linkpk_interact_guest_service", (C1627510sLS) pairLIZ.getFirst());
        LinkPkInteractGuestContext linkPkInteractGuestContext = (LinkPkInteractGuestContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) linkPkInteractGuestContext.b.LIZ(linkPkInteractGuestContext, LinkPkInteractGuestContext.c[0])).LIZLLL(this);
        this.z.add((Disposable) pairLIZ.getSecond());
        Pair pairLIZ2 = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(182));
        C183Q.LIZ("linkpk_interact_admin_service", (C1627510sLS) pairLIZ2.getFirst());
        LinkPkInteractAdminContext linkPkInteractAdminContext = (LinkPkInteractAdminContext) pairLIZ2.getFirst();
        ((InterfaceC1702506eq) linkPkInteractAdminContext.b.LIZ(linkPkInteractAdminContext, LinkPkInteractAdminContext.c[0])).LIZLLL(this);
        this.z.add((Disposable) pairLIZ2.getSecond());
        Pair pairLIZ3 = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(180));
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ3.getFirst();
        Disposable disposable = (Disposable) pairLIZ3.getSecond();
        C183Q.LIZ("PkGuestApplyViewModel", c1627510sLS);
        this.z.add(disposable);
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            iMessageManager = (IMessageManager) dataCenter4.get("data_message_manager");
        } else {
            iMessageManager = null;
        }
        this.f5999X = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.f5999X;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINK_MIC_SIGNAL.getIntType(), this);
        }
        IMessageManager iMessageManager3 = this.f5999X;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
        IMessageManager iMessageManager4 = this.f5999X;
        if (iMessageManager4 != null) {
            iMessageManager4.addMessageListener(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getIntType(), this);
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.observeForever("data_link_state", this);
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.observeForever("data_observe_pk_id_start", this);
        }
        LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = new LinkPkAudioManagerPresenter(false, this.dataCenter);
        this.V0 = linkPkAudioManagerPresenter;
        linkPkAudioManagerPresenter.attachView(this);
        IPkAudienceLinkOutService iPkAudienceLinkOutService = (IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class);
        if (iPkAudienceLinkOutService != null) {
            iPkAudienceLinkOutService.onPKInteractBizStart();
        }
        if (!C0C7H.LJIIJ().LJIILJJIL()) {
            C0C7H.LJIIJ().LJIILL(0);
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.INTERACT_AUDIENCE_TIPS_SHOW;
        if (!pluginProperty.LIZ().booleanValue() && !HostEnv.LIZ()) {
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.M);
        sb.append(currentUserIdStr);
        String strRelease = StringBuilderCache.release(sb);
        PluginProperty<Map<String, Boolean>> pluginProperty2 = LivePluginProperties.LIVE_LINK_PK_RED_DOT_SHOW;
        Boolean bool = pluginProperty2.LIZ().get(strRelease);
        if (bool == null || !bool.booleanValue()) {
            DataCenter dataCenter7 = this.dataCenter;
            if (dataCenter7 != null) {
                dataCenter7.lambda$put$1("data_link_pk_interact_show_red_dot", Boolean.FALSE);
            }
            Map<String, Boolean> mapLIZ = pluginProperty2.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
            mapLIZ.put(strRelease, Boolean.TRUE);
        }
        C0CN1 c0cn15 = this.w;
        if (c0cn15 != null) {
            if (LJLJLJ() == null || ((guestRtcManagerLJLJLJ2 = LJLJLJ()) != null && !guestRtcManagerLJLJLJ2.k)) {
                z = true;
            } else {
                z = false;
            }
            c0cn15.LJJIIJZLJL(z);
        }
        GuestRtcManager guestRtcManagerLJLJLJ3 = LJLJLJ();
        if (guestRtcManagerLJLJLJ3 != null && guestRtcManagerLJLJLJ3.k) {
            GuestRtcManager guestRtcManagerLJLJLJ4 = LJLJLJ();
            if (guestRtcManagerLJLJLJ4 != null) {
                interfaceC316240CLb2 = guestRtcManagerLJLJLJ4.r;
            } else {
                interfaceC316240CLb2 = null;
            }
            this.A = interfaceC316240CLb2;
            if (interfaceC316240CLb2 == null && new SSettingKey<Boolean>() { // from class: X.0CNw
                {
                    Boolean bool2 = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                ALogger.e(this.s, "onCreate mInteractVideoView = null");
                GuestRtcManager guestRtcManagerLJLJLJ5 = LJLJLJ();
                if (guestRtcManagerLJLJLJ5 != null) {
                    guestRtcManagerLJLJLJ5.k = false;
                }
            }
        }
        GuestRtcManager guestRtcManagerLJLJLJ6 = LJLJLJ();
        if (guestRtcManagerLJLJLJ6 != null && guestRtcManagerLJLJLJ6.k) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                linkMode = iInteractService.getLinkMode();
            } else {
                linkMode = 0;
            }
            if (C270180Abd.LIZ(linkMode, 2)) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1190c3));
                this.f6000Y = false;
                gd("leave_channel_old_version");
            } else {
                C0COH.s2.getClass();
                C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
                if (c316640CMpLIZ != null) {
                    c316640CMpLIZ.dl1(C0C58.LJIIL().LJFF);
                }
                C0CN7.LJJJJLI.getClass();
                C0CN7 c0cn7LIZ = C316580CMj.LIZ();
                if (c0cn7LIZ != null && (linkerContentMap = c0cn7LIZ.getLinkerContentMap()) != null) {
                    this.b1 = linkerContentMap;
                    MultiChannelInfo multiChannelInfo = linkerContentMap.multiChannelInfo;
                    if (multiChannelInfo != null && multiChannelInfo.getUseMultiChannel() && (channelMap = multiChannelInfo.getChannelMap()) != null && (guestRtcManagerLJLJLJ = LJLJLJ()) != null) {
                        guestRtcManagerLJLJLJ.LJ(channelMap, "onCreate", String.valueOf(this.u1.getChannelId()));
                    }
                    qi();
                }
                String str2 = this.s;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCreate isEngineon getGuestLinkMicId = ");
                sb2.append(this.u1.LJJJLL());
                sb2.append(", mRoom?.id = ");
                Room room4 = this.x;
                if (room4 != null) {
                    lValueOf = Long.valueOf(room4.getId());
                } else {
                    lValueOf = null;
                }
                sb2.append(lValueOf);
                ALogger.e(str2, StringBuilderCache.release(sb2));
                if (TextUtils.isEmpty(this.u1.LJJJLL()) && (linkerBattleConnectContent = this.b1) != null && (list = linkerBattleConnectContent.anchorUserList) != null) {
                    for (AnchorLinkUser anchorLinkUser : list) {
                        String str3 = this.s;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onCreate isEngineon liveRoomId = ");
                        User user = anchorLinkUser.mUser;
                        if (user != null) {
                            lValueOf2 = Long.valueOf(user.getLiveRoomId());
                        } else {
                            lValueOf2 = null;
                        }
                        sb3.append(lValueOf2);
                        sb3.append(", linkmicIdStr = ");
                        sb3.append(anchorLinkUser.mLinkmicIdStr);
                        ALogger.e(str3, StringBuilderCache.release(sb3));
                        User user2 = anchorLinkUser.mUser;
                        if (user2 != null) {
                            idString = user2.getIdString();
                        } else {
                            idString = null;
                        }
                        C0CN1 c0cn16 = this.w;
                        if (c0cn16 != null) {
                            strLJIIZILJ = c0cn16.LJIIZILJ();
                        } else {
                            strLJIIZILJ = null;
                        }
                        if (!Intrinsics.areEqual(idString, strLJIIZILJ)) {
                            Room room5 = this.x;
                            if (room5 != null) {
                                lValueOf3 = Long.valueOf(room5.getId());
                            } else {
                                lValueOf3 = null;
                            }
                            User user3 = anchorLinkUser.mUser;
                            if (user3 != null) {
                                lValueOf4 = Long.valueOf(user3.getLiveRoomId());
                            } else {
                                lValueOf4 = null;
                            }
                            if (Intrinsics.areEqual(lValueOf3, lValueOf4) || !C0CO0.LIZ.getValue().booleanValue()) {
                            }
                        }
                        C0COH.s2.getClass();
                        C316640CMp c316640CMpLIZ2 = C316850CNk.LIZ();
                        if (c316640CMpLIZ2 != null) {
                            String mLinkmicIdStr = anchorLinkUser.mLinkmicIdStr;
                            Intrinsics.checkNotNullExpressionValue(mLinkmicIdStr, "mLinkmicIdStr");
                            c316640CMpLIZ2.el1(mLinkmicIdStr, "onCreate");
                        }
                    }
                }
                GuestRtcManager guestRtcManagerLJLJLJ7 = LJLJLJ();
                if (guestRtcManagerLJLJLJ7 != null && (map = guestRtcManagerLJLJLJ7.f5992t) != null) {
                    C0COH.s2.getClass();
                    C316640CMp c316640CMpLIZ3 = C316850CNk.LIZ();
                    if (c316640CMpLIZ3 == null || (str = c316640CMpLIZ3.c) == null) {
                        str = "";
                    }
                    InterfaceC316240CLb interfaceC316240CLb3 = this.A;
                    Intrinsics.checkNotNull(interfaceC316240CLb3, "null cannot be cast to non-null type android.view.SurfaceView");
                    map.put(str, interfaceC316240CLb3);
                }
                DataCenter dataCenter8 = this.dataCenter;
                if (dataCenter8 != null) {
                    dataCenter8.lambda$put$1("cmd_what_audience_self_join", Boolean.TRUE);
                }
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null) {
                    iLinkServiceExternal.notifyAudienceSelfJoin(true);
                }
                C0C7H.LJIIJ().LJIILL(2);
                C0CN1 c0cn17 = this.w;
                if (c0cn17 != null) {
                    c0cn17.LJJIIZ();
                }
                this.f6000Y = false;
                this.I = System.currentTimeMillis();
                this.f5997J = System.currentTimeMillis();
                aj();
                if (!LLLLIILLL() && LiveInfraSettingKeys.LIVE_PK_AUDIO_EFFECT_OPT.getValue().booleanValue() && (interfaceC316240CLb = this.A) != null && (liveStream = interfaceC316240CLb.getLiveStream()) != null) {
                    liveStream.enableEffect(false);
                }
            }
        }
        LinkerBattleConnectContent linkerBattleConnectContent2 = this.b1;
        if (linkerBattleConnectContent2 != null && linkerBattleConnectContent2.linkerContentMap != null) {
            cj();
        }
        GuestRtcManager guestRtcManagerLJLJLJ8 = LJLJLJ();
        if (guestRtcManagerLJLJLJ8 == null || !guestRtcManagerLJLJLJ8.k) {
            ji();
        }
        this.L0 = new C0CMS(getLinkUserCenter());
        if (C0CO1.LIZ.getValue().booleanValue() && (getContext() instanceof FragmentActivity)) {
            C2269111Dkw c2269111DkwDi = Di();
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c2269111DkwDi.LJIIIIZZ((FragmentActivity) context3);
        }
        Ri();
        if (C06OJ.LIZ.getValue().booleanValue() && (disposableSubscribe = RxBus.LIZJ().LIZIZ(BlockTouchUpdateEvent.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 507), 247))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.z);
        }
    }

    public void He(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        ei(user);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void LJJJJJL(Throwable th) {
        super.LJJJJJL(th);
        ExceptionUtils.handleException(this.context, th);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public void onUserJoined(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        super.onUserJoined(interactId);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void zb(Throwable th) {
        C0C7H.LJIIJ().LJIILL(0);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void LJLIL(Throwable th) {
        super.LJLIL(th);
        if (isViewValid() && !(th instanceof ApiServerException)) {
            ExceptionUtils.handleException(this.context, th);
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void LJLJI(Throwable th) throws Resources.NotFoundException {
        super.LJLJI(th);
        if (Intrinsics.areEqual(Ah(), "live_end")) {
            C0CMZ.LJFF(C0CMZ.LIZJ);
        }
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a26d);
    }

    @Override // X.InterfaceC294550BZq
    public void nd(LinkPlayerInfo linkPlayerInfo) {
        User user;
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        IBaseUser user2 = linkPlayerInfo.getUser();
        if (user2 != null && (user = (User) ModelXCastToKt.toModel(user2)) != null) {
            ei(user);
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void tf(Text text) {
        super.tf(text);
        C0C58.LJIIL().LJJIJL = LinkApplyType.PREPARE_APPLY.getValue();
        C0C7H.LJIIJ().LJIILL(1);
        Yi(text);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void w6(LinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C0C7H.LJIIJ().LJI = message.linkType;
        super.w6(message);
    }

    private final void Xi(Text text) {
        PkGuestApplyDialog pkGuestApplyDialog;
        if (text != null && (pkGuestApplyDialog = this.T) != null) {
            pkGuestApplyDialog.updateTitleText(text);
        }
        PkGuestApplyDialog pkGuestApplyDialog2 = this.T;
        if (pkGuestApplyDialog2 != null && pkGuestApplyDialog2.isShowing()) {
            return;
        }
        C294850BaK c294850BaK = PkGuestApplyDialog.Companion;
        Room room = getRoom();
        c294850BaK.getClass();
        PkGuestApplyDialog pkGuestApplyDialog3 = new PkGuestApplyDialog();
        pkGuestApplyDialog3.setRoom(room);
        this.T = pkGuestApplyDialog3;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        pkGuestApplyDialog3.show(context, "bottom");
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void I3(LinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.I3(message);
        C0CMZ c0cmz = C0CMZ.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0cmz.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0cmz.LIZJ("sense_disconnect_by_other", linkedHashMap, callback, config);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.InterfaceC316450CLw
    public void LJL(C641020OyP c641020OyP) {
        C0C7H.LJIIJ().LJ = SystemClock.currentThreadTimeMillis();
        int i = this.G;
        C640880OyB c640880OyB = new C640880OyB(ReportExperiment.MASK_REPORT, ReportExperiment.MASK_REPORT, 15, 360);
        if (c641020OyP != null) {
            c641020OyP.LJIIJ(c640880OyB);
            c641020OyP.LJIILJJIL = Config.InteractMode.NORMAL;
            c641020OyP.LJIIJJI = Config.Character.GUEST;
            c641020OyP.LJJ = i;
            c641020OyP.LJIIJ = Config.Type.VIDEO;
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void ga(String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        C0C7H.LJIIJ().LJIILL(0);
        C0C58.LJIIL().LJJIIZI = "";
        if (!Intrinsics.areEqual(reqFrom, "paid_change") && !Intrinsics.areEqual(reqFrom, "low_balance_for_paid_link")) {
            ToastUtil.centerToast(R.string.__res_0x7f119d1d);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onConfigurationChanged(Configuration newConfig) {
        boolean z;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C0CN1 c0cn1 = this.w;
        if (c0cn1 != null) {
            int i = newConfig.orientation;
            if (i != -1 ? !OrientationUtils.LJIILIIL(i) : !OrientationUtils.LJIIL()) {
                z = true;
            } else {
                z = false;
            }
            c0cn1.y = z;
        }
    }

    @Override // X.InterfaceC316810CNg
    public void onSilenceSuccess(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (UserIdCompat.Companion.compareEqual(toUserId, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString())) {
            GuestRtcManager guestRtcManagerLJLJLJ = LJLJLJ();
            if (guestRtcManagerLJLJLJ != null) {
                guestRtcManagerLJLJLJ.LJII(false, "onSilenceSuccess");
            }
            if (!this.u) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b257));
            }
        }
    }

    @Override // X.InterfaceC316810CNg
    public void onUnSilenceSuccess(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (UserIdCompat.Companion.compareEqual(toUserId, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString())) {
            GuestRtcManager guestRtcManagerLJLJLJ = LJLJLJ();
            if (guestRtcManagerLJLJLJ != null) {
                guestRtcManagerLJLJLJ.LJII(true, "onUnSilenceSuccess");
            }
            if (!this.u) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b25e));
            }
            this.u = false;
        }
    }

    private final void Yi(Text text) {
        PkAudiencePreApplyDialog pkAudiencePreApplyDialog;
        if (text != null && (pkAudiencePreApplyDialog = this.U) != null) {
            pkAudiencePreApplyDialog.updateTitleText(text);
        }
        PkAudiencePreApplyDialog pkAudiencePreApplyDialog2 = this.U;
        if (pkAudiencePreApplyDialog2 != null && pkAudiencePreApplyDialog2.isShowing()) {
            return;
        }
        C295110Bak c295110Bak = PkAudiencePreApplyDialog.Companion;
        Room room = getRoom();
        DataCenter dataCenter = this.dataCenter;
        c295110Bak.getClass();
        PkAudiencePreApplyDialog pkAudiencePreApplyDialog3 = new PkAudiencePreApplyDialog();
        pkAudiencePreApplyDialog3.setRoom(room);
        pkAudiencePreApplyDialog3.setDataCenter(dataCenter);
        pkAudiencePreApplyDialog3.setRoomContext(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
        this.U = pkAudiencePreApplyDialog3;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        pkAudiencePreApplyDialog3.show(context);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void LJJLIL(C12M5<JoinChannelResult> response) throws JSONException {
        MultiRtcInfo multiRtcInfo;
        MultiAnchorLinkmicRtcInfo multiAnchorLinkmicRtcInfo;
        Map<Long, String> map;
        GuestRtcManager guestRtcManagerLJLJLJ;
        MultiLiveCoreInfo multiLiveCoreInfo;
        MultiAnchorLinkmicLiveCoreInfo multiAnchorLinkmicLiveCoreInfo;
        Map<Long, String> map2;
        GuestRtcManager guestRtcManagerLJLJLJ2;
        Intrinsics.checkNotNullParameter(response, "response");
        super.LJJLIL(response);
        LinkPkSwitchCameraManager linkPkSwitchCameraManager = this.V;
        if (linkPkSwitchCameraManager != null) {
            linkPkSwitchCameraManager.j = false;
        }
        PkGuestLinkManager pkGuestLinkManagerBh = Bh();
        if (pkGuestLinkManagerBh != null && (multiLiveCoreInfo = pkGuestLinkManagerBh.n) != null && (multiAnchorLinkmicLiveCoreInfo = multiLiveCoreInfo.multiAnchorLiveCoreInfo) != null && (map2 = multiAnchorLinkmicLiveCoreInfo.liveCoreExtInfoMap) != null && (guestRtcManagerLJLJLJ2 = LJLJLJ()) != null) {
            GuestRtcManager.LJIIIIZZ(guestRtcManagerLJLJLJ2, map2.get(3L));
        }
        PkGuestLinkManager pkGuestLinkManagerBh2 = Bh();
        if (pkGuestLinkManagerBh2 != null && (multiRtcInfo = pkGuestLinkManagerBh2.o) != null && (multiAnchorLinkmicRtcInfo = multiRtcInfo.mMultiAnchorLinkmicRtcInfo) != null && (map = multiAnchorLinkmicRtcInfo.rtcInfoMap) != null && (guestRtcManagerLJLJLJ = LJLJLJ()) != null) {
            GuestRtcManager.LJIIIZ(guestRtcManagerLJLJLJ, map.get(3L));
        }
    }

    public final void Mi(String str) {
        LiveCore liveCore;
        getLinkUserCenter().LJJIIJZLJL();
        if (wh() == 3) {
            GuestRtcManager guestRtcManagerLJLJLJ = LJLJLJ();
            if (guestRtcManagerLJLJLJ != null && guestRtcManagerLJLJLJ.k) {
                guestRtcManagerLJLJLJ.LJII(true, "GuestRtcManager onResume");
            }
            Activity activity = (Activity) this.context;
            if (activity != null && !activity.isFinishing()) {
                this.u = false;
                LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = this.V0;
                if (linkPkAudioManagerPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAudioManagerPresenter");
                    linkPkAudioManagerPresenter = null;
                }
                linkPkAudioManagerPresenter.LJJJJLL(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString());
            }
        }
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        if (interfaceC316240CLb != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null) {
            ti(liveCore);
        }
    }

    @Override // X.InterfaceC316610CMm
    public void disconnect(String reason) {
        User owner;
        String nickName;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(reason, "force")) {
            gd(reason);
            return;
        }
        Room room = this.x;
        if (room != null) {
            owner = room.getOwner();
        } else {
            owner = null;
        }
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C07KC c07kc = new C07KC(context);
        Object[] objArr = new Object[1];
        if (owner != null) {
            nickName = owner.getNickName();
        } else {
            nickName = "";
        }
        objArr[0] = nickName;
        c07kc.LIZIZ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119ad4, objArr);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11954a);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        c07kc.LIZIZ(strLJJIII, new ACListenerS535S0100000_6(this, 59));
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        c07kc.LIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0COD
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        c07kc.LIZJ();
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void gd(String reqFrom) {
        long cameraDuration;
        boolean z;
        InterfaceC313390CAc interfaceC313390CAc;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (this.f6000Y && !Intrinsics.areEqual(reqFrom, "force")) {
            return;
        }
        C0CMU pkServiceExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal();
        pkServiceExternal.LJIIIIZZ(this.y1);
        pkServiceExternal.LIZJ(this.C1);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_link_mic_is_quick_invite", Boolean.FALSE);
        }
        C310340BzJ c310340BzJ = this.W;
        c310340BzJ.LJIIIIZZ = this.H0.LIZIZ;
        Room room = this.x;
        long j = this.I;
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        if ((interfaceC316240CLb instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb) != null) {
            cameraDuration = interfaceC313390CAc.getCameraDuration();
        } else {
            cameraDuration = 0;
        }
        C310310BzG.LJI(room, reqFrom, c310340BzJ, j, cameraDuration, LLLLIILLL(), Long.valueOf((this.I - this.H) / 1000));
        if (pkServiceExternal.LJII() == RevPkState.PK) {
            z = true;
        } else {
            z = false;
        }
        Pi(z, true);
        super.gd(reqFrom);
        C0CN1 c0cn1 = this.w;
        if (c0cn1 != null) {
            c0cn1.LJJIIZI();
        }
    }

    private final void Zi(String str) {
        String currentUserIdStr;
        long jLongValue;
        int iIntValue;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.M);
        sb.append(currentUserIdStr);
        String strRelease = StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis();
        PluginProperty<Map<String, Long>> pluginProperty = LivePluginProperties.LIVE_LINK_PK_BUBBLE_SHOW_TIP_DATE;
        Long l = pluginProperty.LIZ().get(strRelease);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        PluginProperty<Map<String, Integer>> pluginProperty2 = LivePluginProperties.LIVE_LINK_PK_BUBBLE_SHOW_COUNT;
        Integer num = pluginProperty2.LIZ().get(strRelease);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        long j = 86400000;
        if ((jCurrentTimeMillis / j) - (jLongValue / j) >= 1 && iIntValue <= 2 && str != null) {
            IconBubbleCommand iconBubbleCommand = new IconBubbleCommand(str, null, null, 5, null, null, 0, 0, MapsKt__MapsKt.emptyMap(), 1, null, null, null);
            Map<String, Long> mapLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
            mapLIZ.put(strRelease, Long.valueOf(jCurrentTimeMillis));
            Map<String, Integer> mapLIZ2 = pluginProperty2.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ2, "getValue(...)");
            mapLIZ2.put(strRelease, Integer.valueOf(iIntValue + 1));
            C1673506aA.LJFF().LIZLLL(ToolbarButton.INTERACTION, iconBubbleCommand);
        }
    }

    @Override // X.InterfaceC316810CNg
    public void LJIL(int i) throws JSONException {
        String str;
        if (!isViewValid()) {
            return;
        }
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    GuestRtcManager guestRtcManagerLJLJLJ = LJLJLJ();
                    if (guestRtcManagerLJLJLJ != null) {
                        guestRtcManagerLJLJLJ.LJII(false, "onAudioStatusChange SILENCE_PASSIVE");
                    }
                    LinkPkUserInfoCenter linkPkUserInfoCenter = this.v;
                    if (linkPkUserInfoCenter != null) {
                        String idString = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
                        C0COH.s2.getClass();
                        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
                        if (c316640CMpLIZ != null) {
                            str = c316640CMpLIZ.c;
                        } else {
                            str = null;
                        }
                        linkPkUserInfoCenter.LJJJI(3, idString, str);
                        return;
                    }
                    return;
                }
                return;
            }
            GuestRtcManager guestRtcManagerLJLJLJ2 = LJLJLJ();
            if (guestRtcManagerLJLJLJ2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudioStatusChange silenceStatus = ");
                sb.append(i);
                guestRtcManagerLJLJLJ2.LJII(false, StringBuilderCache.release(sb));
            }
            ToastUtil.centerToast(R.string.__res_0x7f11a27d);
            if (!this.f6001t) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIIL(jSONObject, "silence_status", i);
            C316620CMn.LJJIJ("silence_by_anchor_on_background", jSONObject);
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter == null) {
                return;
            }
            dataCenter.lambda$put$1("data_talk_room_capture_audio_notification_show_state", Boolean.FALSE);
            return;
        }
        GuestRtcManager guestRtcManagerLJLJLJ3 = LJLJLJ();
        if (guestRtcManagerLJLJLJ3 != null) {
            guestRtcManagerLJLJLJ3.LJII(true, "onAudioStatusChange UNSILENCE");
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a2a2);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void LLJL(Throwable th) {
        String string;
        CircleInfo circleInfo;
        String str;
        String str2;
        IInteractService iInteractService;
        C0C3E c0c3eLIZ;
        super.LLJL(th);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_link_mic_is_quick_invite", Boolean.FALSE);
        }
        if (th instanceof ApiServerException) {
            ApiException apiException = (ApiException) th;
            if (apiException.getErrorCode() == 4004090 && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && iInteractService.getLinkMultiOutService() != null && (c0c3eLIZ = C292570BSa.LIZ()) != null) {
                c0c3eLIZ.Ug();
            }
            LinkPkUserInfoCenter linkUserCenter = getLinkUserCenter();
            if (linkUserCenter == null || (string = Integer.valueOf(C0AZ9.LIZ(linkUserCenter)).toString()) == null) {
                string = "0";
            }
            C310340BzJ logParams = this.W;
            Room room = getRoom();
            if (room != null) {
                circleInfo = room.circleInfo;
            } else {
                circleInfo = null;
            }
            Intrinsics.checkNotNullParameter(logParams, "logParams");
            HashMap map = new HashMap();
            C310310BzG.LIZ(map, logParams);
            if (C0C7H.LJIIJ().LJI == 1) {
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                str = "voice";
            }
            map.put("guest_connection_type", str);
            if (apiException.getErrorCode() == 31101) {
                map.put("is_full", ProfileManager.VERSION);
            } else {
                map.put("is_full", "0");
            }
            map.put("connect_type", logParams.LIZIZ);
            map.put("is_rechargeble", "0");
            String str3 = C0C58.LJIIL().LJJIIZI;
            if (str3 == null) {
                str3 = "";
            }
            map.put("apply_reason", str3);
            if (circleInfo != null && (str2 = circleInfo.circleName) != null) {
                map.put("circle_name", str2);
            }
            map.put("link_cnt", string);
            map.put("seat_fit_status", "off");
            map.put("is_pre_link", "0");
            C310310BzG.LIZIZ(map);
            C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_apply", map, Room.class, C274780Aj3.class, C1465640o8N.class);
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a1cb);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void P7(LeaveChannelResponse leaveChannelResponse) {
        InterfaceC313390CAc interfaceC313390CAc;
        super.P7(leaveChannelResponse);
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        if (c316640CMpLIZ != null) {
            c316640CMpLIZ.dl1("");
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("DATA_DISCONNECT_LINK", Boolean.TRUE);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("cmd_what_audience_self_leave", Unit.INSTANCE);
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.notifyAudienceSelfLeave();
        }
        if (Intrinsics.areEqual(Ah(), "kick_out")) {
            ToastUtil.centerToast(R.string.__res_0x7f11b247);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a205);
            if (Intrinsics.areEqual(Ah(), "live_end")) {
                C0CMZ.LJFF(C0CMZ.LIZJ);
            } else {
                C0CMZ c0cmz = C0CMZ.LIZJ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                InterfaceC1448940nhR.LIZ.getClass();
                C1448910nhO callback = C1448920nhP.LIZIZ;
                C1451820nm5 config = C1451820nm5.LIZLLL;
                c0cmz.getClass();
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(config, "config");
                c0cmz.LIZJ("sense_disconnect_by_self", linkedHashMap, callback, config);
            }
        }
        C0C58.LJIIL().LJJIIZI = "";
        this.H0.LIZIZ();
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        if ((interfaceC316240CLb instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb) != null) {
            interfaceC313390CAc.lb();
        }
        this.D = 0;
        InteractBeautyPreviewDialog interactBeautyPreviewDialog = this.P0;
        if (interactBeautyPreviewDialog != null) {
            interactBeautyPreviewDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void b6(LinkMicMessage message) {
        String str;
        FragmentManager supportFragmentManager;
        PkAudienceGuestInviteDialog pkAudienceGuestInviteDialog;
        Intrinsics.checkNotNullParameter(message, "message");
        super.b6(message);
        this.H = System.currentTimeMillis();
        InteractBeautyPreviewDialog interactBeautyPreviewDialog = this.P0;
        if (interactBeautyPreviewDialog != null && interactBeautyPreviewDialog.isShowing()) {
            return;
        }
        if (message.messageBoardInfo != null) {
            C310340BzJ c310340BzJ = this.W;
            c310340BzJ.getClass();
            c310340BzJ.LIZIZ = "gift_message_invite";
            this.W.LJIIJ = message.messageBoardInfo;
        } else {
            C310340BzJ c310340BzJ2 = this.W;
            c310340BzJ2.getClass();
            c310340BzJ2.LIZIZ = "invite";
        }
        C310340BzJ c310340BzJ3 = this.W;
        String fromUserIdStr = message.getFromUserIdStr();
        Intrinsics.checkNotNullExpressionValue(fromUserIdStr, "<get-fromUserIdStr>(...)");
        c310340BzJ3.getClass();
        c310340BzJ3.LIZJ = fromUserIdStr;
        PkAudienceGuestInviteDialog pkAudienceGuestInviteDialog2 = this.y;
        if (pkAudienceGuestInviteDialog2 != null && pkAudienceGuestInviteDialog2.isShowing()) {
            pkAudienceGuestInviteDialog2.dismiss();
        }
        MessageBoardInfo messageBoardInfo = message.messageBoardInfo;
        HashMap map = new HashMap();
        map.put("function_type", C310310BzG.LJ());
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
        C310310BzG.LIZIZ(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_invited", map, Room.class, C274780Aj3.class, C1465640o8N.class);
        C0COU c0cou = PkAudienceGuestInviteDialog.Companion;
        Room room = getRoom();
        c0cou.getClass();
        PkAudienceGuestInviteDialog pkAudienceGuestInviteDialog3 = new PkAudienceGuestInviteDialog();
        pkAudienceGuestInviteDialog3.setMRoom(room);
        pkAudienceGuestInviteDialog3.setMLinkMicMessage(message);
        this.y = pkAudienceGuestInviteDialog3;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getContext());
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (pkAudienceGuestInviteDialog = this.y) != null) {
            pkAudienceGuestInviteDialog.show(supportFragmentManager, "InteractAudienceInvitedDialog");
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        int iIntValue;
        CircleInfo circleInfo;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != 725404490) {
                if (iHashCode == 872172481 && key.equals("data_link_state")) {
                    Integer num = (Integer) kVData.getData();
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (!this.P) {
                        if (this.Q != 0) {
                            Oi();
                            this.L0 = new C0CMS(getLinkUserCenter());
                            return;
                        }
                        return;
                    }
                    if (C270180Abd.LIZ(iIntValue, 2) || C270180Abd.LIZ(iIntValue, 32)) {
                        return;
                    }
                    long j = this.f5998O;
                    Room room = this.x;
                    if (room == null || (circleInfo = room.circleInfo) == null) {
                        circleInfo = null;
                    }
                    C310310BzG.LJFF(j, circleInfo);
                    this.P = false;
                    C0CMS c0cms = this.L0;
                    if (c0cms == null) {
                        return;
                    }
                    if (c0cms.LIZJ > 0) {
                        c0cms.LIZ();
                    }
                    c0cms.LIZJ = 0;
                    return;
                }
                return;
            }
            if (!key.equals("data_observe_pk_id_start")) {
                return;
            }
            long jLJJJJLL = this.u1.LJJJJLL();
            this.Q = jLJJJJLL;
            C297250BeC.LIZ = jLJJJJLL;
            C310310BzG.LIZ = jLJJJJLL;
            if (!this.R && jLJJJJLL != 0) {
                Oi();
                this.R = true;
            }
            if (this.S || this.Q == 0 || !C0C7H.LJIIJ().LJIIL()) {
                return;
            }
            C310310BzG.LJII(this.x, this.W, true);
            this.S = true;
        }
    }

    public final void onSei(String sei) {
        C21042817Gd c21042817Gd;
        Intrinsics.checkNotNullParameter(sei, "sei");
        C0CN1 c0cn1 = this.w;
        if (c0cn1 != null && c0cn1.z && c0cn1.w && (c21042817Gd = c0cn1.v) != null && !TextUtils.isEmpty(sei) && sei.contains("app_data")) {
            try {
                JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei);
                if (rawSeiJsonObject.has("info") && rawSeiJsonObject.has("source") && TextUtils.equals(rawSeiJsonObject.optString("source"), "zego")) {
                    rawSeiJsonObject = (JSONObject) rawSeiJsonObject.get("info");
                }
                if (rawSeiJsonObject.has("app_data")) {
                    JSONObject jSONObject = new JSONObject(JSONObjectProtectorUtils.getString(rawSeiJsonObject, "app_data").replaceAll("\\\\", ""));
                    long jOptLong = jSONObject.optLong("timestamp");
                    if (jOptLong > c21042817Gd.LIZ && jSONObject.has(MicroConstants.Key.VERSION)) {
                        if (c21042817Gd.LIZIZ.LIZ(jSONObject.optInt(MicroConstants.Key.VERSION))) {
                            c21042817Gd.LIZ = jOptLong;
                            c21042817Gd.LIZIZ.onSeiUpdated(C21042817Gd.LIZ(jSONObject));
                        }
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv93.ba.rev10", "usei", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    private final void yi(String str) throws JSONException {
        String linkId;
        boolean zBooleanValue;
        GuestRtcManager guestRtcManagerLJLJLJ;
        LiveCore liveCore;
        GuestRtcManager guestRtcManagerLJLJLJ2;
        String str2;
        GuestRtcManager guestRtcManagerLJLJLJ3;
        String str3;
        Boolean bool;
        String idStr;
        User owner;
        C0COH.s2.getClass();
        C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
        String str4 = null;
        if (c316640CMpLIZ != null) {
            linkId = c316640CMpLIZ.d;
        } else {
            linkId = null;
        }
        String str5 = "";
        if (TextUtils.isEmpty(linkId)) {
            LinkPkUserInfoCenter linkUserCenter = getLinkUserCenter();
            if (!(linkUserCenter instanceof LinkPkUserInfoCenter) || linkUserCenter == null) {
                linkId = "";
            } else {
                Room room = this.x;
                if (room == null || (owner = room.getOwner()) == null || (idStr = owner.getIdStr()) == null) {
                    idStr = "0";
                }
                linkId = linkUserCenter.LJIILIIL(idStr);
            }
            C316640CMp c316640CMpLIZ2 = C316850CNk.LIZ();
            if (c316640CMpLIZ2 != null) {
                Intrinsics.checkNotNullParameter(linkId, "linkId");
                c316640CMpLIZ2.d = linkId;
            }
        }
        long j = C0C7H.LJIIJ().LJ;
        if (TextUtils.equals(str, linkId) && j > 0) {
            C0C7H.LJIIJ().LJ = 0L;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_pk_anchor_silence_status_change", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        LinkPkUserInfoCenter linkUserCenter2 = getLinkUserCenter();
        if (!(linkUserCenter2 instanceof LinkPkUserInfoCenter)) {
            linkUserCenter2 = null;
        }
        if (((linkUserCenter2 != null && linkUserCenter2.LJIL(str)) || TextUtils.equals(str, this.u1.LJJJLL())) && (guestRtcManagerLJLJLJ3 = LJLJLJ()) != null) {
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            guestRtcManagerLJLJLJ3.LIZIZ(str3, zBooleanValue);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doMuteOperation audienceLinkMicId = ");
        C316640CMp c316640CMpLIZ3 = C316850CNk.LIZ();
        if (c316640CMpLIZ3 != null) {
            str4 = c316640CMpLIZ3.c;
        }
        sb.append(str4);
        sb.append(", linkId = ");
        sb.append(str);
        sb.append(", anchorInteractId = ");
        sb.append(linkId);
        sb.append(", isMute = ");
        sb.append(zBooleanValue);
        sb.append(", guestLinkMicId = ");
        C316640CMp c316640CMpLIZ4 = C316850CNk.LIZ();
        if (c316640CMpLIZ4 != null && (str2 = c316640CMpLIZ4.e) != null) {
            str5 = str2;
        }
        sb.append(str5);
        String strRelease = StringBuilderCache.release(sb);
        ALogger.i(this.s, strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.s);
        sb2.append("_doMuteOperation");
        C316620CMn.LJJIJIIJIL(StringBuilderCache.release(sb2), strRelease);
        if (this.f6001t && (guestRtcManagerLJLJLJ = LJLJLJ()) != null && guestRtcManagerLJLJLJ.k) {
            if (wh() == 0 && (guestRtcManagerLJLJLJ2 = LJLJLJ()) != null && guestRtcManagerLJLJLJ2.k) {
                guestRtcManagerLJLJLJ2.LJII(false, "GuestRtcManager onPause");
            }
            if (!Jh()) {
                getLinkUserCenter().LJJIIJ();
            }
            InterfaceC316240CLb interfaceC316240CLb = this.A;
            if (interfaceC316240CLb != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null) {
                ui(liveCore);
            }
            this.N = Observable.timer(this.L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 245));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Ti(boolean z) {
        int linkMode;
        Room value;
        String ownerUserIdString;
        Room value2;
        String requestId;
        InterfaceC1162204Zt<Room> room;
        String string;
        InterfaceC1162204Zt<Room> room2;
        LiveMode streamType;
        ObservableSource observableSourceCompose;
        if (isViewValid() && this.context != null) {
            if (C304860BqT.LIZ()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119be2));
                return;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            boolean z2 = false;
            if (iInteractService != null) {
                linkMode = iInteractService.getLinkMode();
            } else {
                linkMode = 0;
            }
            if (C270180Abd.LIZ(linkMode, 2)) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11921a));
                return;
            }
            if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
                InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                Context context = this.context;
                MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11a237));
                builder.setSource("interact");
                builder.setFromType(0);
                Observable<IBaseUser> observableLogin = interfaceC1485280oe3User.login(context, builder.build());
                if (observableLogin != null && (observableSourceCompose = observableLogin.compose(getAutoUnbindTransformer())) != null) {
                    observableSourceCompose.subscribe(new LiveEmptyObserver());
                    return;
                }
                return;
            }
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (z) {
                Room room3 = this.x;
                if (room3 != null) {
                    streamType = room3.getStreamType();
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
                    c07e4.LIZLLL = new DialogInterface.OnClickListener() { // from class: X.0COF
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            if (dialogInterface != null) {
                                dialogInterface.dismiss();
                            }
                        }
                    };
                    c07e4.LJ = strLJJIII;
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119be7);
                    c07e4.LJFF = new ACListenerS535S0100000_6(this, 60);
                    c07e4.LJI = strLJJIII2;
                    c07e4.LIZ();
                    return;
                }
            }
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null) {
                value = room2.getValue();
            } else {
                value = null;
            }
            HashMap map = new HashMap();
            map.put("channel_id", String.valueOf(C294070BXu.LIZ().getChannelId()));
            C310310BzG.LIZIZ(map);
            String str = "0";
            if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
                ownerUserIdString = "0";
            }
            map.put("anchor_id", ownerUserIdString);
            if (value != null && (string = Long.valueOf(value.getId()).toString()) != null) {
                str = string;
            }
            map.put("room_id", str);
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null) {
                value2 = room.getValue();
            } else {
                value2 = null;
            }
            map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            if (value2 == null || (requestId = value2.getRequestId()) == null) {
                requestId = "";
            }
            map.put("request_id", requestId);
            C2359291HGy.LIZLLL().sendLog("livesdk_audience_interaction_icon_click", map, Room.class, C274780Aj3.class);
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_link_pk_interact_show_red_dot", Boolean.TRUE);
            }
            C0C58.LJIIL().LJJIJ = "bottom";
            int scene = getScene();
            if (HostEnv.LIZIZ() || HostEnv.LIZJ() || HostEnv.LIZ()) {
                z2 = true;
            }
            int linkMode2 = VideoTalkRoomLinkTypeUtils.getLinkMode(2, scene, z2);
            if (num != null) {
                if (num.intValue() == 0) {
                    C0C7H.LJIIJ().LJI = linkMode2;
                    if (pi()) {
                        Kg();
                        return;
                    } else {
                        LLLLZI(linkMode2, 102, "interact_icon_click", LinkApplyType.NORMAL);
                        return;
                    }
                }
                if (1 == num.intValue() && pi()) {
                    Yi(null);
                    return;
                } else if (1 == num.intValue()) {
                    Xi(null);
                    return;
                }
            }
            Wi();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016e A[PHI: r5
      0x016e: PHI (r5v23 java.lang.Long) = (r5v37 java.lang.Long), (r5v38 java.lang.Long), (r5v39 java.lang.Long), (r5v26 java.lang.Long), (r5v26 java.lang.Long) binds: [B:95:0x0158, B:97:0x015e, B:99:0x0164, B:39:0x0092, B:41:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x028a A[PHI: r5
      0x028a: PHI (r5v16 java.lang.Long) = (r5v34 java.lang.Long), (r5v35 java.lang.Long), (r5v36 java.lang.Long), (r5v19 java.lang.Long), (r5v19 java.lang.Long) binds: [B:166:0x0274, B:168:0x027a, B:170:0x0280, B:132:0x01f5, B:134:0x01fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0344 A[PHI: r5
      0x0344: PHI (r5v9 java.lang.Long) = (r5v31 java.lang.Long), (r5v32 java.lang.Long), (r5v33 java.lang.Long), (r5v12 java.lang.Long), (r5v12 java.lang.Long) binds: [B:215:0x032f, B:217:0x0335, B:219:0x033b, B:193:0x02de, B:195:0x02e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a4  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public void LJII(long j, Exception exc) {
        super.LJII(j, exc);
        ToastUtil.centerToast(R.string.__res_0x7f11a29e);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public void LJJI(long j, Exception exc) {
        gd("leave_on_rtc_error");
        ToastUtil.centerToast(R.string.__res_0x7f11a2a0);
    }

    @Override // X.InterfaceC316810CNg
    public void onSilenceFailed(String toUserId, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        ExceptionUtils.handleException(this.context, th, R.string.__res_0x7f11a233);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void Kf(AudienceLinkReplyResult result, int i) {
        Intrinsics.checkNotNullParameter(result, "result");
        C0C7H.LJIIJ().LJI = 2;
        super.Kf(result, i);
        if (i == ReplyType.Agree.ordinal()) {
            ToastUtil.centerToast(R.string.__res_0x7f119cbf);
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void LJLIIL(String reqFrom, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (Intrinsics.areEqual(reqFrom, "paid_change")) {
            return;
        }
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a268);
    }

    @Override // X.InterfaceC316810CNg
    public void onUnSilenceFailed(String toUserId, Throwable th) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
    }

    @Override // X.InterfaceC294550BZq
    public void s1(String toUserId, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = this.V0;
        if (linkPkAudioManagerPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioManagerPresenter");
            linkPkAudioManagerPresenter = null;
        }
        linkPkAudioManagerPresenter.LJJJJLL(toUserId);
    }

    @Override // X.InterfaceC294550BZq
    public void t1(String toUserId, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = this.V0;
        if (linkPkAudioManagerPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioManagerPresenter");
            linkPkAudioManagerPresenter = null;
        }
        linkPkAudioManagerPresenter.getClass();
        linkPkAudioManagerPresenter.LJJJJLI(0, toUserId);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public InterfaceC316240CLb uh(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            this.E = str;
        }
        if (this.A == null) {
            this.W.LJI = C0C7H.LJIIJ().LJI;
            boolean z2 = true;
            if (C0C7H.LJIIJ().LJI != 1) {
                z2 = false;
            }
            this.A = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createVideoTalkView(this.context, str, z2, z, true, this);
        }
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        Intrinsics.checkNotNull(interfaceC316240CLb, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory");
        return interfaceC316240CLb;
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public void LJJIL(String str, long j) {
        GuestRtcManager guestRtcManagerLJLJLJ;
        super.LJJIL(str, j);
        if ((TextUtils.equals(str, this.u1.LJJJLL()) || (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "1_", false, 2, null) && C0CO0.LIZ.getValue().booleanValue())) && (guestRtcManagerLJLJLJ = LJLJLJ()) != null) {
            guestRtcManagerLJLJLJ.LJI("onUserLeaved");
        }
        C0CN1 c0cn1 = this.w;
        if (c0cn1 != null) {
            if (str == null) {
                str = "";
            }
            c0cn1.LJIIIIZZ("0", str);
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget
    public void Yh(int i, final C0C77 c0c77) {
        if (this.context == null) {
            return;
        }
        if (i == 1 && ((VideoTalkRoomLinkTypeUtils.checkSetting() || !LivePluginProperties.LIVE_INTERACT_BEAUTY_PREVIEW_HAS_SHOWN.LIZ().booleanValue()) && ki())) {
            C0C7H.LJIIJ().LJI = i;
            InteractBeautyPreviewDialog interactBeautyPreviewDialog = this.P0;
            if (interactBeautyPreviewDialog != null && interactBeautyPreviewDialog.isShowing()) {
                return;
            }
            LivePluginSPIManager.LJFF.getClass();
            C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
            c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.0C35
                @Override // X.InterfaceC2320531Flg
                public final void onSuccess(String track) {
                    InteractBeautyPreviewDialog interactBeautyPreviewDialogNewInstance;
                    Intrinsics.checkNotNullParameter(track, "track");
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService != null && iInteractService.getInteractAudienceService() != null && (interactBeautyPreviewDialogNewInstance = InteractBeautyPreviewDialog.newInstance(c0c77, "")) != null) {
                        LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget = this;
                        linkPkInteractAudienceGuestWidget.P0 = interactBeautyPreviewDialogNewInstance;
                        Context context = linkPkInteractAudienceGuestWidget.context;
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        interactBeautyPreviewDialogNewInstance.show(supportFragmentManager, "InteractBeautyPreviewDialog");
                    }
                }
            });
            c2320511Fle.LIZ();
            c2320511Fle.LIZIZ();
            c2320511Fle.LIZJ();
            return;
        }
        if (c0c77 != null) {
            c0c77.onConfirm();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean interceptCloseRoom(Runnable runnable, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && 2 == num.intValue()) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("cmd_mic_room_jump", (String) Boolean.FALSE), Boolean.TRUE)) {
                Sh(true);
                return false;
            }
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 4);
            builder.LJFF(R.string.__res_0x7f11a26b);
            builder.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS242S0200000_6(runnable, this, 22));
            builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0COE
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.LJII();
            return true;
        }
        Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num2 != null && 1 == num2.intValue()) {
            Sh(true);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.0CNo] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0Bf3] */
    public LinkPkInteractAudienceGuestWidget(C316640CMp linkPkInteractDataContext, C0CAE c0cae) {
        Intrinsics.checkNotNullParameter(linkPkInteractDataContext, "linkPkInteractDataContext");
        this.q = linkPkInteractDataContext;
        this.r = c0cae;
        this.s = "LinkPkInteractAudienceGuestWidget";
        this.z = new CompositeDisposable();
        this.C = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAnimationController();
        this.G = 300;
        this.K = 0L;
        this.L = 180000L;
        this.M = "show_bubble_tag_guest";
        this.W = new C310340BzJ(null);
        this.f6000Y = true;
        this.H0 = new C312650C7g();
        this.p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 157));
        this.u1 = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder();
        this.v1 = new InterfaceC2269091Dku() { // from class: X.0CNo
            @Override // X.InterfaceC2269091Dku
            public final /* synthetic */ void LIZIZ(boolean z) {
            }

            @Override // X.InterfaceC2269091Dku
            public final void LIZ(boolean z) {
                if (z) {
                    this.LIZ.Ki("on particular page show", true);
                } else {
                    this.LIZ.Mi("on particular page close");
                }
            }
        };
        this.x1 = new C316770CNc() { // from class: X.0Bf3
            @Override // X.C316770CNc, X.C0AZ8
            public final void LJIIJ(List<? extends LinkPlayerInfo> list) {
                super.LJIIJ(list);
                Intrinsics.checkNotNull(list);
                ArrayList arrayList = new ArrayList(list);
                DataCenter dataCenter = this.a.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_online_changed_list", arrayList);
                }
                this.a.Qi();
            }

            @Override // X.C316770CNc, X.C0AZ8
            public final void LIZJ(List list, WaitingListUser waitingListUser) {
                String idString;
                IBaseUser userFlex;
                Integer num;
                DataCenter dataCenter = this.a.dataCenter;
                int iIntValue = 0;
                if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
                    iIntValue = num.intValue();
                }
                if (C270180Abd.LIZ(iIntValue, 2)) {
                    String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                    if (waitingListUser != null && (userFlex = waitingListUser.getUserFlex()) != null) {
                        idString = userFlex.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                        C0C7H.LJIIJ().LJIILL(1);
                    }
                }
            }
        };
        this.y1 = new AObjectS146S0100000_6(this, 52);
        this.C1 = new AObjectS146S0100000_6(this, 53);
    }

    public final void Ki(String str, boolean z) {
        LiveCore liveCore;
        GuestRtcManager guestRtcManagerLJLJLJ = LJLJLJ();
        if ((guestRtcManagerLJLJLJ != null && guestRtcManagerLJLJLJ.k) || !LiveInfraSettingKeys.LIVE_AUDIENCE_LINK_API_ERROR_FiX.getValue().booleanValue()) {
            if (wh() == 0) {
                GuestRtcManager guestRtcManagerLJLJLJ2 = LJLJLJ();
                if (guestRtcManagerLJLJLJ2 != null && guestRtcManagerLJLJLJ2.k) {
                    guestRtcManagerLJLJLJ2.LJII(false, "GuestRtcManager onPause");
                }
                Activity activity = (Activity) this.context;
                if (activity != null && !activity.isFinishing()) {
                    this.u = true;
                    LinkPkUserInfoCenter linkPkUserInfoCenter = this.v;
                    if (linkPkUserInfoCenter != null) {
                        linkPkUserInfoCenter.LJJJI(3, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString(), C0C58.LJIIL().LJFF);
                    }
                    LinkPkAudioManagerPresenter linkPkAudioManagerPresenter = this.V0;
                    if (linkPkAudioManagerPresenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAudioManagerPresenter");
                        linkPkAudioManagerPresenter = null;
                    }
                    linkPkAudioManagerPresenter.LJJJJLI(1, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString());
                }
            }
            if (!Jh()) {
                getLinkUserCenter().LJJIIJ();
            }
            InterfaceC316240CLb interfaceC316240CLb = this.A;
            if (interfaceC316240CLb != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null) {
                si(liveCore);
            }
        }
    }

    public final void Pi(boolean z, boolean z2) {
        InterfaceC313390CAc interfaceC313390CAc;
        long cameraDuration;
        long jLongValue;
        String str;
        this.W.LJIIIIZZ = this.H0.LIZIZ;
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        String str2 = null;
        if (interfaceC316240CLb instanceof InterfaceC313390CAc) {
            interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb;
        } else {
            interfaceC313390CAc = null;
        }
        if (interfaceC313390CAc != null) {
            cameraDuration = interfaceC313390CAc.getCameraDuration();
        } else {
            cameraDuration = 0;
        }
        Room room = this.x;
        C310340BzJ logParams = this.W;
        long j = this.f5997J;
        Long l = this.K;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long j2 = cameraDuration - jLongValue;
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap map = new HashMap();
        long j3 = 1000;
        map.put("audience_time", String.valueOf((System.currentTimeMillis() - j) / j3));
        map.put("audience_camera_on_duration", String.valueOf(j2 / j3));
        map.put("audience_talk_duration", String.valueOf(logParams.LJIIIIZZ / j3));
        String strValueOf = String.valueOf(C294070BXu.LIZ().getChannelId());
        if (strValueOf == null) {
            strValueOf = "0";
        }
        map.put("channel_id", strValueOf);
        C310310BzG.LIZ(map, logParams);
        C310310BzG.LIZIZ(map);
        if (z) {
            C2359291HGy.LIZLLL().sendLog("livesdk_audience_with_pk_end", map, room, C274780Aj3.class, C1465640o8N.class);
        } else {
            C2359291HGy.LIZLLL().sendLog("livesdk_audience_with_punish_end", map, room, C274780Aj3.class, C1465640o8N.class);
        }
        if (!z2) {
            this.H0.LIZIZ();
            C0COH.s2.getClass();
            C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
            if (c316640CMpLIZ != null) {
                str2 = c316640CMpLIZ.c;
            }
            if (!TextUtils.isEmpty(str2)) {
                C312650C7g c312650C7g = this.H0;
                C316640CMp c316640CMpLIZ2 = C316850CNk.LIZ();
                if (c316640CMpLIZ2 == null || (str = c316640CMpLIZ2.c) == null) {
                    str = "";
                }
                c312650C7g.LIZJ(str, false);
            }
            this.K = Long.valueOf(cameraDuration);
            this.f5997J = System.currentTimeMillis();
            return;
        }
        this.K = 0L;
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
        super.LJIIJJI(strArr, zArr, iArr);
        this.H0.LIZ(strArr, iArr);
    }

    @Override // X.C0CAC, X.InterfaceC294550BZq
    public void kickOut(String userId, String str, String reqFrom) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (reqFrom.length() == 0) {
            reqFrom = "admin_stop_normal";
        }
        super.kickOut(userId, str, reqFrom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Si(int i, int i2, String str) {
        int linkMode;
        PkLinkABUtils pkLinkABUtils = PkLinkABUtils.INSTANCE;
        if (!pkLinkABUtils.canOpenAudienceLinkInPk()) {
            ToastUtil.centerToast(pkLinkABUtils.getNotSupportPkWithAudienceTips());
            return;
        }
        if (C304860BqT.LIZ()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119be2));
            return;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            linkMode = iInteractService.getLinkMode();
        } else {
            linkMode = 0;
        }
        if (C270180Abd.LIZ(linkMode, 2)) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11921a));
            return;
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null) {
            if (num.intValue() == 0) {
                LLLLZI(i, i2, str, LinkApplyType.NORMAL);
                return;
            }
            if (num == null) {
                return;
            }
            if (num.intValue() == 1) {
                Xi(null);
            } else {
                if (num.intValue() != 2 || !((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isAdmin()) {
                    return;
                }
                LJJJLZIJ(0, "pk", -1, null);
            }
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CMN
    public void Ec(ApplyResult applyResult, int i, int i2) {
        boolean zBooleanValue;
        String string;
        boolean z;
        CircleInfo circleInfo;
        String str;
        String str2;
        String str3;
        Boolean bool;
        Intrinsics.checkNotNullParameter(applyResult, "applyResult");
        super.Ec(applyResult, i, i2);
        this.H = System.currentTimeMillis();
        C310340BzJ c310340BzJ = this.W;
        c310340BzJ.LIZ = applyResult.autoJoin;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_link_mic_is_quick_invite", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c310340BzJ.LJII = zBooleanValue;
        LinkPkUserInfoCenter linkUserCenter = getLinkUserCenter();
        if (linkUserCenter == null || (string = Integer.valueOf(C0AZ9.LIZ(linkUserCenter)).toString()) == null) {
            string = "0";
        }
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        if (applyResult.silenceStatus == 1) {
            z = true;
        } else {
            z = false;
        }
        c0c58LJIIL.LJJIIJ = z;
        C310340BzJ logParams = this.W;
        Room room = getRoom();
        if (room != null) {
            circleInfo = room.circleInfo;
        } else {
            circleInfo = null;
        }
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap map = new HashMap();
        C310310BzG.LIZ(map, logParams);
        if (applyResult.autoJoin) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_approve_needed", str);
        if (C0C7H.LJIIJ().LJI == 1) {
            str2 = UGCMonitor.TYPE_VIDEO;
        } else {
            str2 = "voice";
        }
        map.put("guest_connection_type", str2);
        map.put("is_full", "0");
        map.put("connect_type", logParams.LIZIZ);
        map.put("is_rechargeble", "0");
        String str4 = C0C58.LJIIL().LJJIIZI;
        if (str4 == null) {
            str4 = "";
        }
        map.put("apply_reason", str4);
        if (circleInfo != null && (str3 = circleInfo.circleName) != null) {
            map.put("circle_name", str3);
        }
        map.put("link_cnt", string);
        map.put("seat_fit_status", "off");
        map.put("is_pre_link", "0");
        C310310BzG.LIZIZ(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_apply", map, Room.class, C274780Aj3.class, C1465640o8N.class);
        boolean zIsTalkRoomAdmin = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin();
        if (!applyResult.autoJoin && !zIsTalkRoomAdmin) {
            IText iText = applyResult.displayText;
            Intrinsics.checkNotNull(iText, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.message.Text");
            Xi((Text) iText);
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public void LJIJI(String str, TextureView textureView, int i, int i2) throws JSONException {
        super.LJIJI(str, textureView, i, i2);
    }

    @Override // X.InterfaceC316610CMm
    public void X6(long j, String secToUserId, int i, int i2) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Lg(j, secToUserId, i, i2);
    }

    @Override // X.InterfaceC294550BZq
    public void u1(long j, String uid, String str, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        super.ci(j, uid, str, i, -1);
    }

    @Override // X.InterfaceC294550BZq
    public void LJJJLZIJ(int i, String requestPage, int i2, String str) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        RevLinkDialog revLinkDialogLIZ = RevLinkDialog.builder(this.dataCenter, this).LIZ(i, i2, getRoom(), requestPage, false);
        Context context = this.context;
        if (context instanceof FragmentActivity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            revLinkDialogLIZ.show(supportFragmentManager, "RevLinkDialog");
        }
    }

    @Override // X.InterfaceC316610CMm
    public void switchAudioByClient(boolean z, List<? extends AnchorLinkUser> linkedUsers, long j, Map<Long, ? extends RoomLinkerContent> map) {
        String str;
        Intrinsics.checkNotNullParameter(linkedUsers, "linkedUsers");
        GuestRtcManager guestRtcManagerLJLJLJ = LJLJLJ();
        if (guestRtcManagerLJLJLJ != null && guestRtcManagerLJLJLJ.k) {
            this.u = false;
            GuestRtcManager guestRtcManagerLJLJLJ2 = LJLJLJ();
            if (guestRtcManagerLJLJLJ2 != null) {
                guestRtcManagerLJLJLJ2.LJII(!z, "switchAudioByClient");
            }
            LinkPkUserInfoCenter linkUserCenter = getLinkUserCenter();
            if (z) {
                str = "silence";
            } else {
                str = "unSilence";
            }
            linkUserCenter.LJJIJIL(j, str, linkedUsers, map);
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a210);
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) throws JSONException {
        C0CN1 c0cn1;
        String str2;
        String str3;
        super.LJIJJ(str, surfaceView, i, i2);
        yi(str);
        C0CN1 c0cn12 = this.w;
        String str4 = "";
        if (c0cn12 != null) {
            if (str == null) {
                str = "";
            }
            C0CN1.LJJI(c0cn12, str, surfaceView, null, 4);
        }
        C0CN1 c0cn13 = this.w;
        if (c0cn13 != null) {
            C0COH.s2.getClass();
            C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
            if (c316640CMpLIZ != null) {
                str3 = c316640CMpLIZ.c;
            } else {
                str3 = null;
            }
            if (c0cn13.LJIILLIIL("0", str3) != null) {
                return;
            }
        }
        if (this.A != null && (c0cn1 = this.w) != null) {
            C0COH.s2.getClass();
            C316640CMp c316640CMpLIZ2 = C316850CNk.LIZ();
            if (c316640CMpLIZ2 != null && (str2 = c316640CMpLIZ2.c) != null) {
                str4 = str2;
            }
            Object obj = this.A;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.SurfaceView");
            C0CN1.LJJI(c0cn1, str4, (View) obj, null, 4);
        }
    }

    @Override // com.bytedance.android.live.livepkaudience.base.BasePkInteractGuestWidget, X.C0CL8
    public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) throws JSONException {
        ILayerControl.ILayer localOriginLayer;
        C0CN1 c0cn1;
        String str2;
        String str3;
        LiveCore liveCore;
        ILayerControl layerControl;
        super.LJZ(str, iLayer, i, i2);
        yi(str);
        InterfaceC316240CLb interfaceC316240CLb = this.A;
        if (interfaceC316240CLb != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null && (layerControl = liveCore.getLayerControl()) != null) {
            localOriginLayer = layerControl.getLocalOriginLayer();
        } else {
            localOriginLayer = null;
        }
        String str4 = this.s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstRemoteVideoFrame linkId = ");
        sb.append(str);
        ALogger.i(str4, StringBuilderCache.release(sb));
        C0CN1 c0cn12 = this.w;
        String str5 = "";
        if (c0cn12 != null) {
            if (str == null) {
                str = "";
            }
            C0CN1.LJJI(c0cn12, str, null, iLayer, 2);
        }
        C0CN1 c0cn13 = this.w;
        if (c0cn13 != null) {
            C0COH.s2.getClass();
            C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
            if (c316640CMpLIZ != null) {
                str3 = c316640CMpLIZ.c;
            } else {
                str3 = null;
            }
            if (c0cn13.LJIILLIIL("0", str3) != null) {
                return;
            }
        }
        if (localOriginLayer != null && (c0cn1 = this.w) != null) {
            C0COH.s2.getClass();
            C316640CMp c316640CMpLIZ2 = C316850CNk.LIZ();
            if (c316640CMpLIZ2 != null && (str2 = c316640CMpLIZ2.c) != null) {
                str5 = str2;
            }
            C0CN1.LJJI(c0cn1, str5, null, localOriginLayer, 2);
        }
    }

    public final void li(boolean z, boolean z2, boolean z3, boolean z4) {
        int i;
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
            Room room = getRoom();
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            arrayList.add(new C0CJX(contextLJI2, operateType, i, 1, room, currentUserIdStr, null, 448));
        }
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0C7w
            @Override // X.InterfaceC315710CJa
            public final /* bridge */ /* synthetic */ void onResult(LinkCheckResult linkCheckResult) {
            }

            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                if (exception.getCheckType() == BaseCheckException.CheckType.ServerPermission) {
                    PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.INTERACT_AUDIENCE_OPENED_CAMERA;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, 2);
                }
            }
        });
    }

    @Override // X.InterfaceC316610CMm
    public void LLLLZI(int i, int i2, String fromSource, LinkApplyType applyType) {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Integer> cleanMode;
        int iIntValue;
        String str;
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        C310340BzJ c310340BzJ = this.W;
        c310340BzJ.LIZLLL = i2;
        c310340BzJ.LIZIZ = "apply";
        Ig(i, -1, 1, applyType, fromSource);
        if (TextUtils.equals(fromSource, "video_apply_container_click") && LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE.INSTANCE.getValue().booleanValue() && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (cleanMode = roomContextLIZLLL.getCleanMode()) != null && (iIntValue = cleanMode.getValue().intValue()) > 0) {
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
            C2359291HGy.LIZLLL().sendLog("livesdk_connection_click_under_screen_clear", map, C274780Aj3.class, Room.class);
        }
    }

    @Override // X.C0COK
    public void x8(final boolean z, final boolean z2, boolean z3, final boolean z4, final boolean z5, boolean z6, final C0COR c0cor) {
        String str;
        String str2;
        LiveCore liveCore;
        LiveCore.Builder builder;
        InterfaceC313390CAc interfaceC313390CAc;
        LiveCore liveCore2;
        LiveCore.Builder builder2;
        int i = 1;
        if (z && z2) {
            InterfaceC316240CLb interfaceC316240CLb = this.A;
            if (interfaceC316240CLb != null && (liveCore2 = interfaceC316240CLb.getLiveCore()) != null && (builder2 = liveCore2.getBuilder()) != null && builder2.getVideoCaptureDevice() == 1) {
                this.D = 2;
            } else {
                InterfaceC316240CLb interfaceC316240CLb2 = this.A;
                if (interfaceC316240CLb2 != null && (liveCore = interfaceC316240CLb2.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null && builder.getVideoCaptureDevice() == 2) {
                    this.D = 1;
                }
            }
            if (c0cor != null) {
                c0cor.onSuccess();
            }
            InterfaceC316240CLb interfaceC316240CLb3 = this.A;
            if ((interfaceC316240CLb3 instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb3) != null) {
                interfaceC313390CAc.switchCamera(z2);
                return;
            }
            return;
        }
        if (!z4) {
            C310340BzJ logParams = this.W;
            boolean zLLLLIILLL = LLLLIILLL();
            Intrinsics.checkNotNullParameter(logParams, "logParams");
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            map.put("function_type", C310310BzG.LJ());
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
            C310310BzG.LIZ(map, logParams);
            C310310BzG.LIZIZ(map);
            C2359291HGy.LIZLLL().sendLog("livesdk_audience_connection_user_camera_open_click", map, C274780Aj3.class, Room.class);
        }
        if (!z) {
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
            Room room = getRoom();
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            arrayList.add(new C0CJX(contextLJI2, operateType, i, 1, room, currentUserIdStr, null, 448));
        }
        final int i2 = i;
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0CMO
            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                C0COR c0cor2 = c0cor;
                if (c0cor2 != null) {
                    c0cor2.onError(exception.getDetailMessage());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("switchCamera check onFailure detailMessage = ");
                sb.append(exception.getDetailMessage());
                sb.append(", linkType = ");
                sb.append(i2);
                String strRelease = StringBuilderCache.release(sb);
                ALogger.i(this.s, strRelease);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.s);
                sb2.append("_switchCamera");
                C316620CMn.LJJIJIIJIL(StringBuilderCache.release(sb2), strRelease);
                if (exception.getCheckType() == BaseCheckException.CheckType.ServerPermission) {
                    PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.INTERACT_AUDIENCE_OPENED_CAMERA;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, 2);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x00dd  */
            @Override // X.InterfaceC315710CJa
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult r8) throws org.json.JSONException {
                /*
                    r7 = this;
                    com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget r0 = r3
                    com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r2 = r0.v
                    r5 = 2
                    r6 = 0
                    if (r2 == 0) goto Ldd
                    java.lang.String r1 = X.C267220ASn.LJ()
                    X.0CNk r0 = X.C0COH.s2
                    r0.getClass()
                    X.0CMp r0 = X.C316850CNk.LIZ()
                    if (r0 == 0) goto Lda
                    java.lang.String r0 = r0.c
                L19:
                    com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo r0 = r2.LJIILL(r1, r0)
                    if (r0 == 0) goto Ldd
                    int r4 = r0.getLinkType()
                L23:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "switchCamera check onResult skipShowBeauty = "
                    r1.append(r0)
                    boolean r0 = r4
                    r1.append(r0)
                    java.lang.String r0 = ", openCamera = "
                    r1.append(r0)
                    boolean r0 = r5
                    r1.append(r0)
                    java.lang.String r0 = ", currentLinkType = "
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget r0 = r3
                    java.lang.String r0 = r0.s
                    com.bytedance.android.live.core.log.ALogger.i(r0, r2)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget r0 = r3
                    java.lang.String r0 = r0.s
                    r1.append(r0)
                    java.lang.String r3 = "_switchCamera"
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C316620CMn.LJJIJIIJIL(r0, r2)
                    if (r4 != r5) goto L81
                    boolean r0 = r4
                    if (r0 != 0) goto L81
                    boolean r0 = r5
                    if (r0 == 0) goto L81
                    com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget r4 = r3
                    X.0CMP r3 = new X.0CMP
                    X.0COR r2 = r1
                    boolean r1 = r6
                    boolean r0 = r7
                    r3.<init>()
                    r0 = 1
                    r4.Yh(r0, r3)
                L80:
                    return
                L81:
                    X.0COR r0 = r1
                    if (r0 == 0) goto L88
                    r0.onSuccess()
                L88:
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "switchCamera check onResult else call mInteractVideoView = "
                    r2.append(r0)
                    com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget r0 = r3
                    X.0CLb r0 = r0.A
                    r2.append(r0)
                    java.lang.String r0 = ", as = "
                    r2.append(r0)
                    com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget r0 = r3
                    X.0CLb r1 = r0.A
                    boolean r0 = r1 instanceof X.InterfaceC313390CAc
                    if (r0 != 0) goto La6
                    r1 = r6
                La6:
                    r2.append(r1)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget r0 = r3
                    java.lang.String r0 = r0.s
                    com.bytedance.android.live.core.log.ALogger.i(r0, r2)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget r0 = r3
                    java.lang.String r0 = r0.s
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C316620CMn.LJJIJIIJIL(r0, r2)
                    com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget r0 = r3
                    X.0CLb r1 = r0.A
                    boolean r0 = r1 instanceof X.InterfaceC313390CAc
                    if (r0 == 0) goto L80
                    X.0CAc r1 = (X.InterfaceC313390CAc) r1
                    if (r1 == 0) goto L80
                    r0 = 0
                    r1.switchCamera(r0)
                    return
                Lda:
                    r0 = r6
                    goto L19
                Ldd:
                    r4 = 2
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0CMO.onResult(java.lang.Object):void");
            }
        });
    }
}
