package com.bytedance.android.live.liveinteract.plantform.widgt.videolink;

import X.C04OI;
import X.C04QC;
import X.C04YE;
import X.C05H1;
import X.C07ED;
import X.C07P4;
import X.C0BP0;
import X.C0BP1;
import X.C0BP5;
import X.C0BTP;
import X.C0C07;
import X.C0C3E;
import X.C0C58;
import X.C0C5M;
import X.C0C77;
import X.C0C7H;
import X.C0C8A;
import X.C0C8B;
import X.C0C8G;
import X.C0C8O;
import X.C0C8P;
import X.C0C95;
import X.C0C9E;
import X.C0CAV;
import X.C0CB7;
import X.C0CBI;
import X.C0CCE;
import X.C0CHZ;
import X.C0CI3;
import X.C0CI6;
import X.C0CKL;
import X.C0CLA;
import X.C0CLC;
import X.C0CLP;
import X.C0CLV;
import X.C0PAR;
import X.C0PL2;
import X.C0Q6W;
import X.C12M5;
import X.C1448910nhO;
import X.C1448920nhP;
import X.C1451820nm5;
import X.C1472005il;
import X.C1566205xx;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1EPS;
import X.C21248617yr;
import X.C2320471Fla;
import X.C2320511Fle;
import X.C274780Aj3;
import X.C286760B5r;
import X.C292570BSa;
import X.C294890BaO;
import X.C294920BaR;
import X.C294960BaV;
import X.C297540Bef;
import X.C302690Bmy;
import X.C304550Bpy;
import X.C306630BtK;
import X.C306940Btp;
import X.C306950Btq;
import X.C308380Bw9;
import X.C308770Bwm;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310360BzL;
import X.C310600Bzj;
import X.C310650Bzo;
import X.C311220C1t;
import X.C311320C2d;
import X.C311330C2e;
import X.C311630C3i;
import X.C312660C7h;
import X.C312970C8m;
import X.C313060C8v;
import X.C313070C8w;
import X.C313080C8x;
import X.C313120C9b;
import X.C313200C9j;
import X.C315220CHd;
import X.C315290CHk;
import X.C639550Ow2;
import X.C641020OyP;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1448940nhR;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC2320531Flg;
import X.InterfaceC292650BSi;
import X.InterfaceC307540Bun;
import X.InterfaceC311570C3c;
import X.InterfaceC313180C9h;
import X.InterfaceC313210C9k;
import X.InterfaceC313390CAc;
import X.InterfaceC313400CAd;
import X.InterfaceC313450CAi;
import X.InterfaceC313580CAv;
import X.InterfaceC316240CLb;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragmentV2;
import com.bytedance.android.live.liveinteract.component.MultiComponentManager;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkPaidLinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget;
import com.bytedance.android.live.liveinteract.plantform.widgt.videolink.MultiLinkVideoBaseGuestLinkWidget;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.liveinteract.widget.widget.ChatRoomGuestAppliedDialog;
import com.bytedance.android.live.liveinteract.widget.widget.LinkFollowGuideDialog;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPaidInfoResponse;
import com.bytedance.android.livesdk.config.VideoTalkRoomLinkTypeUtils;
import com.bytedance.android.livesdk.config.link.VideoCameraABUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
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
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS14S0000100_6;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes52.dex */
public abstract class MultiLinkVideoBaseGuestLinkWidget extends MultiLinkBaseGuestLinkWidget<ILinkPlayerInfoBridge> implements C0PL2 {
    public ChatMatchWidget A;
    public ChatRoomGuestAppliedDialog B;
    public LinkFollowGuideDialog C;
    public InteractBeautyPreviewDialog D;
    public final C310360BzL E;
    public boolean F;
    public int G;
    public IAudienceActionSource H;
    public boolean H0;
    public LinkApplyType I;

    /* renamed from: J, reason: collision with root package name */
    public int f5945J;
    public int K;
    public LinkApplyType L;
    public boolean L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public String f5946O;
    public boolean P;
    public Runnable P0;
    public LinkMatchType Q;
    public String R;
    public LiveDialogFragment S;
    public GuestTalkBeInvitedDialog T;
    public final CompositeDisposable U;
    public InterfaceC307540Bun V;
    public InterfaceC311570C3c V0;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public String f5947X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f5948Y;
    public boolean Z;
    public C0C95 b1;
    public InterfaceC313580CAv g1;
    public boolean p1;
    public Pair<Boolean, String> u1;
    public boolean v1;
    public int x1;
    public LinkResultDialogFragmentV2 y1;
    public long z;

    public static void Li(LiveCore liveCore) {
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
        extraInfo.setHashTokenValue(1932132210);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200019, "com/ss/avframework/livestreamv2/core/LiveCore", "stopVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stopVideoCapture();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CA4
    public /* bridge */ /* synthetic */ void A2() {
    }

    public abstract C0CAV Aj();

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313260C9p
    public void Da(C12M5<? extends IJoinChannelResult> response) {
        Intrinsics.checkNotNullParameter(response, "response");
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

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313360C9z
    public void LLLIIIIL(String reqFrom, boolean z) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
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

    public void Lj(InterfaceC313390CAc linkView) {
        Intrinsics.checkNotNullParameter(linkView, "linkView");
    }

    public int Mi() {
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget
    public int Oh() {
        return 16;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // X.C0PL2
    public int a2(boolean z) {
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.C0C8F
    public int getScene() {
        return 16;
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

    public final boolean Dj() {
        return this.P;
    }

    public final boolean Fj() {
        return this.F;
    }

    public final boolean Gj() {
        return this.N;
    }

    public final IAudienceActionSource Qi() {
        return this.H;
    }

    public final boolean Ri() {
        return this.M;
    }

    public final InterfaceC311570C3c Si() {
        return this.V0;
    }

    public final int Ti() {
        return this.K;
    }

    public final LinkApplyType Ui() {
        return this.L;
    }

    public final LinkResultDialogFragmentV2 Vi() {
        return this.y1;
    }

    public final String Wi() {
        return this.W;
    }

    public final C310360BzL Yi() {
        return this.E;
    }

    public final int Zi() {
        return this.f5945J;
    }

    public final int aj() {
        return this.G;
    }

    public final LinkApplyType bj() {
        return this.I;
    }

    public final InteractBeautyPreviewDialog cj() {
        return this.D;
    }

    public final ChatMatchWidget dj() {
        return this.A;
    }

    public final CompositeDisposable ej() {
        return this.U;
    }

    public final boolean fj() {
        return this.H0;
    }

    public final InterfaceC307540Bun getMStore() {
        return this.V;
    }

    public final int gj() {
        return this.x1;
    }

    public final LinkFollowGuideDialog hj() {
        return this.C;
    }

    public final String ij() {
        return this.f5946O;
    }

    public final ChatRoomGuestAppliedDialog jj() {
        return this.B;
    }

    public final Runnable lj() {
        return this.P0;
    }

    public final InterfaceC313580CAv mj() {
        return this.g1;
    }

    public final GuestTalkBeInvitedDialog nj() {
        return this.T;
    }

    public final boolean oj() {
        return this.f5948Y;
    }

    public final LinkMatchType pj() {
        return this.Q;
    }

    public final boolean qj() {
        return this.L0;
    }

    public final boolean rj() {
        return this.Z;
    }

    public final C0C95 sj() {
        return this.b1;
    }

    public final String tj() {
        return this.R;
    }

    public final long uj() {
        return this.z;
    }

    public final LiveDialogFragment vj() {
        return this.S;
    }

    public final String wj() {
        return this.f5947X;
    }

    public final Pair<Boolean, String> xj() {
        return this.u1;
    }

    public final boolean zj() {
        return this.v1;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget
    public LinkUserInfoCenterV2 Hh() {
        return Lh();
    }

    private final void Q2() {
        Runnable runnable = this.P0;
        if (runnable != null) {
            runnable.run();
        }
        this.P0 = null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313270C9q
    public void LLLLLLLZIL() {
        super.LLLLLLLZIL();
        ChatMatchWidget chatMatchWidget = this.A;
        if (chatMatchWidget != null) {
            chatMatchWidget.LLLLLLLZIL();
        }
    }

    public final int Oi() {
        IAudienceActionSource iAudienceActionSource;
        Integer inviteSource;
        if (this.G == 100 && (iAudienceActionSource = this.H) != null && (inviteSource = iAudienceActionSource.getInviteSource()) != null && inviteSource.intValue() == 3) {
            return 116;
        }
        return this.G;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI;
        Bj();
        super.onCreate();
        C0CBI c0cbiLLZ = LLZ();
        if (c0cbiLLZ != null && (interfaceC313450CAiLJJIJIIJI = c0cbiLLZ.LJJIJIIJI()) != null) {
            interfaceC313450CAiLJJIJIIJI.LJIILJJIL(this);
        }
    }

    private final void Bj() {
        Lazy<MultiComponentManager> lazy = MultiComponentManager.e;
        MultiComponentManager multiComponentManagerLIZ = C312660C7h.LIZ();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        multiComponentManagerLIZ.LIZIZ(this, context, this.dataCenter, true);
        if (C668970Q5s.LJJJ()) {
            C0C8G c0c8g = (C0C8G) getScopeServiceInMultiLinkRoom(C0C8G.class);
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            c0c8g.init(context2);
        }
    }

    private final boolean Ii() {
        InterfaceC313180C9h interfaceC313180C9hGh;
        if (C0C7H.LJIIJ().LJIILJJIL() || ((interfaceC313180C9hGh = Mh().Gh()) != null && interfaceC313180C9hGh.LIZJ())) {
            return false;
        }
        InterfaceC313180C9h interfaceC313180C9hGh2 = Mh().Gh();
        if (interfaceC313180C9hGh2 != null && interfaceC313180C9hGh2.LIZ()) {
            return false;
        }
        return true;
    }

    public final void Bk() {
        ChatRoomGuestAppliedDialog chatRoomGuestAppliedDialog = this.B;
        if (chatRoomGuestAppliedDialog != null && chatRoomGuestAppliedDialog.isShowing()) {
            return;
        }
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        ChatRoomGuestAppliedDialog chatRoomGuestAppliedDialog2 = new ChatRoomGuestAppliedDialog(context, dataCenter, new C05H1() { // from class: X.0C90
            @Override // X.C05H1
            public final void show() {
                ChatMatchWidget chatMatchWidgetDj = this.LIZ.dj();
                if (chatMatchWidgetDj != null) {
                    chatMatchWidgetDj.Kg(null, true, "", Boolean.FALSE);
                }
            }
        });
        this.B = chatRoomGuestAppliedDialog2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(chatRoomGuestAppliedDialog2);
    }

    public final boolean Ki() {
        boolean zIsTalkRoomAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
        if (!zIsTalkRoomAdmin) {
            if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                ToastUtil.centerToast(R.string.__res_0x7f118dff);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                return zIsTalkRoomAdmin;
            }
        }
        return zIsTalkRoomAdmin;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget
    public int xh() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2Lh = Lh();
        if (linkUserInfoCenterV2Lh != null) {
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS = linkUserInfoCenterV2Lh.S(currentUserIdStr, C0C58.LJIIL().LJFF);
            if (iLinkPlayerInfoBridgeS != null) {
                return iLinkPlayerInfoBridgeS.getSilenceStatus();
            }
            return -1;
        }
        return -1;
    }

    private final void Ij() {
        String str;
        HashMap map = new HashMap();
        if (getMRoom().getStreamType() == LiveMode.AUDIO) {
            str = "radio";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        map.put("room_type", str);
        map.put("audience_connection_type", "voice");
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        middlewareLiveLoggerInst.sendLog("audience_connection_apply", map, c274780Aj3, C274780Aj3.class, IRoom.class);
    }

    private final void Jj() {
        int iIntValue;
        String str;
        InterfaceC1162204Zt<Integer> cleanMode = C309360Bxj.LJIIJJI(this).getCleanMode();
        if (cleanMode != null && (iIntValue = cleanMode.getValue().intValue()) > 0) {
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

    private final Integer yj() {
        CopyOnWriteArrayList<ILinkPlayerInfoBridge> copyOnWriteArrayList;
        ILinkPlayerInfoBridge next;
        String idString;
        LinkUserInfoCenterV2 linkUserInfoCenterV2Lh = Lh();
        if (linkUserInfoCenterV2Lh == null || (copyOnWriteArrayList = linkUserInfoCenterV2Lh.e) == null) {
            return null;
        }
        Iterator<ILinkPlayerInfoBridge> it = copyOnWriteArrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                IBaseUser user = next.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = next;
        if (iLinkPlayerInfoBridge == null) {
            return null;
        }
        return Integer.valueOf(iLinkPlayerInfoBridge.getUserPosition());
    }

    public final void Dk() throws JSONException {
        LiveDialogFragment liveDialogFragment = this.S;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            return;
        }
        if (C0Q6W.LJJZ()) {
            Fk();
            C294960BaV.LIZJ(String.valueOf(this.G));
        } else {
            if (C294920BaR.LJ()) {
                Single<C12M5<IPaidInfoResponse>> paidInfoBeforeApply = ((LinkPaidLinkApi) LiveClient.get().getService(LinkPaidLinkApi.class)).getPaidInfoBeforeApply(getMRoom().getId());
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = paidInfoBeforeApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 308), 142), new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(18), 142));
                RxUtilKt.LIZIZ(disposableSubscribe, this.U);
                Intrinsics.checkNotNull(disposableSubscribe);
                return;
            }
            Ek(C294920BaR.LJI(), C294920BaR.LJFF(), null, null);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CA3
    public void W4() {
        VideoShowMode videoShowModeBl1;
        C311320C2d c311320C2dLIZ;
        super.W4();
        if (C0Q6W.LJJII()) {
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
            if (c311320C2dLIZ2 != null) {
                videoShowModeBl1 = c311320C2dLIZ2.bl1();
            } else {
                videoShowModeBl1 = null;
            }
            if (videoShowModeBl1 == VideoShowMode.DIGIT_AVATAR) {
                C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
                if ((c311320C2dLIZ3 != null && c311320C2dLIZ3.dl1()) || (((Boolean) C0Q6W.D4.getValue(null, C0Q6W.LIZ[520])).booleanValue() && (c311320C2dLIZ = C310650Bzo.LIZ()) != null && !((Boolean) ((InterfaceC1162304Zu) c311320C2dLIZ.d.LIZ(c311320C2dLIZ, C311320C2d.r[2])).getValue()).booleanValue())) {
                    C0CBI c0cbiLLZ = LLZ();
                    if (c0cbiLLZ != null) {
                        c0cbiLLZ.LJJL(true);
                    }
                    ALogger.i("VideoDigitAvatar", "waiting digit avatar loading, source == onPreLinkSuccess");
                }
            }
        }
    }

    private final void Fk() {
        LiveDialogFragment liveDialogFragment = this.S;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            return;
        }
        String str = C0Q6W.LJIILIIL().applyLinkSchema;
        if (!TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            String strLJIIIIZZ = C297540Bef.LJIIIIZZ(C309430Bxq.LJI());
            if (strLJIIIIZZ != null) {
                map.put("layout_type", strLJIIIIZZ);
            }
            map.put("function_type2", TalkRoomLogUtils.LJIIIIZZ);
            map.put("live_type", "video_live");
            int i = this.G;
            if (i == 101) {
                map.put("request_page", "seat");
            } else if (i == 102) {
                map.put("request_page", "bottom");
            } else if (i == 113) {
                map.put("request_page", "card");
            } else {
                String str2 = "live_chorus";
                if (i == 114) {
                    if (this.I != LinkApplyType.KTV_MULTI_CHORUS) {
                        str2 = "live_song";
                    }
                    map.put("request_page", str2);
                } else if (C0C58.LJIIL().LJJIJIL == 114) {
                    if (this.I != LinkApplyType.KTV_MULTI_CHORUS) {
                        str2 = "live_song";
                    }
                    map.put("request_page", str2);
                } else {
                    map.put("request_page", "");
                }
            }
            String strLIZIZ = C1472005il.LIZIZ(str, map);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applySchema = ");
            sb.append(strLIZIZ);
            ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.context, strLIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fe  */
    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i4() {
        /*
            r5 = this;
            super.i4()
            X.0CAV r0 = X.C309840ByV.LJ()
            r2 = 0
            if (r0 == 0) goto L103
            int r0 = r0.LJLLILLLL()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L12:
            r4 = 1
            if (r0 == 0) goto L55
            X.0CAV r0 = X.C309840ByV.LJ()
            if (r0 == 0) goto L100
            int r0 = r0.LJLLILLLL()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L23:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            boolean r0 = X.C0PP1.LJ(r0)
            if (r0 == 0) goto L55
            java.lang.String r1 = "VideoGuestLinkWidget"
            java.lang.String r0 = "init enableSpatialAudioRender true"
            X.C314710CFe.LIZ(r1, r0)
            X.0CBI r0 = r5.LLZ()
            if (r0 == 0) goto L46
            com.bytedance.android.livelinksdk.Client r0 = r0.getClient()
            if (r0 == 0) goto L46
            r0.LIZJ(r4)
        L46:
            X.0CBI r0 = r5.LLZ()
            if (r0 == 0) goto L55
            com.bytedance.android.livelinksdk.Client r0 = r0.getClient()
            if (r0 == 0) goto L55
            r0.disableRemoteOrientation()
        L55:
            boolean r0 = X.C309430Bxq.LJJJJIZL()
            if (r0 == 0) goto L6a
            X.0CBI r0 = r5.LLZ()
            if (r0 == 0) goto L6a
            X.0CL3 r0 = r0.LJJJJIZL()
            if (r0 == 0) goto L6a
            r0.LJI(r4)
        L6a:
            boolean r0 = X.C0Q6W.LJJII()
            if (r0 == 0) goto Ldc
            X.0Bzo r0 = X.C311320C2d.q
            r0.getClass()
            X.0C2d r0 = X.C310650Bzo.LIZ()
            if (r0 == 0) goto L7f
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r2 = r0.bl1()
        L7f:
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r0 = com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode.DIGIT_AVATAR
            if (r2 != r0) goto Ldc
            X.0C2d r0 = X.C310650Bzo.LIZ()
            if (r0 == 0) goto L8c
            r0.ml1(r4)
        L8c:
            X.0C2d r3 = X.C310650Bzo.LIZ()
            if (r3 == 0) goto La4
            X.0alE r2 = r3.d
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C311320C2d.r
            r0 = 2
            r0 = r1[r0]
            java.lang.Object r1 = r2.LIZ(r3, r0)
            X.04Zu r1 = (X.InterfaceC1162304Zu) r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
        La4:
            X.0CBI r0 = r5.LLZ()
            if (r0 == 0) goto Lad
            r0.LJJL(r4)
        Lad:
            java.lang.String r1 = "VideoDigitAvatar"
            java.lang.String r0 = "waiting digit avatar loading, source == onVideoPreStartRtc"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
        Lb4:
            boolean r0 = r5.Zh()
            if (r0 == 0) goto Ldb
            X.0CLb r1 = r5.Kh()
            boolean r0 = r1 instanceof X.InterfaceC313390CAc
            if (r0 == 0) goto Lcd
            if (r1 == 0) goto Lcd
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r1.getLiveCore()
            if (r0 == 0) goto Lcd
            Li(r0)
        Lcd:
            X.0C58 r1 = X.C0C58.LJIIL()
            java.lang.String r0 = "inst(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "background_start"
            X.C0CB7.LJJIIZI(r1, r0)
        Ldb:
            return
        Ldc:
            X.0CBI r2 = r5.LLZ()
            if (r2 == 0) goto Lb4
            boolean r0 = X.C309430Bxq.LJJII()
            if (r0 != 0) goto Lfe
            X.0CLb r1 = r5.Kh()
            boolean r0 = r1 instanceof X.InterfaceC313390CAc
            if (r0 == 0) goto Lfe
            X.0CAc r1 = (X.InterfaceC313390CAc) r1
            if (r1 == 0) goto Lfe
            boolean r0 = r1.LJJJLL()
            if (r0 != 0) goto Lfe
        Lfa:
            r2.LJJL(r4)
            goto Lb4
        Lfe:
            r4 = 0
            goto Lfa
        L100:
            r0 = r2
            goto L23
        L103:
            r0 = r2
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.widgt.videolink.MultiLinkVideoBaseGuestLinkWidget.i4():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        InterfaceC313400CAd interfaceC313400CAdMw;
        long id;
        C0CBI c0cbiLLZ;
        C315290CHk c315290CHkLIZ;
        C0CI3 c0ci3LIZ;
        BehaviorSubject<C315220CHd> behaviorSubject;
        C315220CHd value;
        C315290CHk c315290CHk;
        C0CLP c0clpLJIILL;
        C0CBI c0cbiLLZ2;
        IPkAudienceLinkOutService iPkAudienceLinkOutService;
        C0CLP c0clpLJIILL2;
        IPkAudienceLinkOutService iPkAudienceLinkOutService2;
        if (bi() && (c0cbiLLZ2 = LLZ()) != null && c0cbiLLZ2.LJJ()) {
            C0CBI c0cbiLLZ3 = LLZ();
            if (c0cbiLLZ3 != null && (c0clpLJIILL2 = c0cbiLLZ3.LJIILL()) != null && (iPkAudienceLinkOutService2 = (IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class)) != null) {
                iPkAudienceLinkOutService2.setRevGuestManagerData(c0clpLJIILL2, Kh());
            }
            ILinkerBattleConnectContent iLinkerBattleConnectContentJh = Jh();
            if (iLinkerBattleConnectContentJh != null && (iPkAudienceLinkOutService = (IPkAudienceLinkOutService) ServiceManager.getService(IPkAudienceLinkOutService.class)) != null) {
                iPkAudienceLinkOutService.setLinkerContentMap(iLinkerBattleConnectContentJh);
            }
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter instanceof IMiddlewarePageFilter) {
            ((IMiddlewarePageFilter) filter).putCommonParams("is_link_reserve", "0");
        }
        if (Yh() && (c0cbiLLZ = LLZ()) != null && c0cbiLLZ.LJJ()) {
            String str = LinkmicOnlineFloatWindowManager.W;
            C04OI.LIZ().LLZ(LLZ());
            C0CBI c0cbiLLZ4 = LLZ();
            if (c0cbiLLZ4 != null && (c0clpLJIILL = c0cbiLLZ4.LJIILL()) != null) {
                C04OI.LIZ().LLLZZ(c0clpLJIILL);
            }
            C04OI.LIZ().LLLLLLLLLL(Kh());
            LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManagerLIZ = C04OI.LIZ();
            C0C8O.e.getClass();
            C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
            if (c0chzLIZIZ != null && (behaviorSubject = c0chzLIZIZ.LJIIJ) != null && (value = behaviorSubject.getValue()) != null && (c315290CHk = value.LIZLLL) != null) {
                c315290CHkLIZ = C315290CHk.LIZ(c315290CHk);
            } else {
                c315290CHkLIZ = null;
            }
            linkmicOnlineFloatWindowManagerLIZ.LLLZI(c315290CHkLIZ);
            C04OI.LIZ().LLILZ().clear();
            C0CHZ c0chzLIZIZ2 = C0C8P.LIZIZ();
            if (c0chzLIZIZ2 != null) {
                List<C0CI6> listLJJLJ = c0chzLIZIZ2.LJJLJ();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLJ, 10));
                Iterator<T> it = listLJJLJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C0CI6) it.next()).LIZIZ);
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C0CI3 c0ci3 = (C0CI3) it2.next();
                    String str2 = LinkmicOnlineFloatWindowManager.W;
                    List<C0CI3> listLLILZ = C04OI.LIZ().LLILZ();
                    if (c0ci3 != null) {
                        c0ci3LIZ = C0CI3.LIZ(c0ci3, null, false, false, false, 0, NitaOptAB.OPEN_ALL);
                    } else {
                        c0ci3LIZ = null;
                    }
                    listLLILZ.add(c0ci3LIZ);
                }
            }
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && 2 == num.intValue() && !bi() && !Yh()) {
            InteractLinkFullLinkMonitor.LJIJJ("video_guest_widget_destroy");
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
            if (iRoomLIZLLL != null) {
                id = iRoomLIZLLL.getId();
            } else {
                id = 0;
            }
            Single<C12M5<ILeaveChannelResponse>> singleLeave = linkApi.leave(id, "video_guest_widget_destroy");
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jCurrentTimeMillis, 6), 142), new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jCurrentTimeMillis, 7), 142));
            C0CBI c0cbiLLZ5 = LLZ();
            if (c0cbiLLZ5 != null) {
                c0cbiLLZ5.onDestroy();
            }
        }
        C0C8G c0c8gNh = Nh();
        if (c0c8gNh != null && (interfaceC313400CAdMw = c0c8gNh.mw()) != null) {
            interfaceC313400CAdMw.LJ(new C0CLC() { // from class: X.0C8o
                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZ() {
                    return C313020C8r.LJIIJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZIZ() {
                    return C313020C8r.LIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJFF(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
                    return C313020C8r.LIZLLL(iLinkMicMessage);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJII(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJFF(ILinkerMessageBridge iLinkerMessageBridge) {
                    return C313020C8r.LJIIL(iLinkerMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJI() {
                    return C313020C8r.LIZIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJII() {
                    return C313020C8r.LJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j, String str3, String str4) {
                    return C313020C8r.LJIIIZ(str3, str4);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIZ() {
                    return C313020C8r.LJIIJJI();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIJJI() {
                    return C313020C8r.LJIIIIZZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIL() {
                    return C313020C8r.LIZJ();
                }

                @Override // X.C0CLC
                public final Pair<Boolean, String> LJIIJ() {
                    C0CBI c0cbiLLZ6;
                    if (this.LIZ.bi() && (c0cbiLLZ6 = this.LIZ.LLZ()) != null && c0cbiLLZ6.LJJ()) {
                        return new Pair<>(Boolean.TRUE, "is pk mode");
                    }
                    if (this.LIZ.Yh()) {
                        return new Pair<>(Boolean.TRUE, "linkmic online float window");
                    }
                    return new Pair<>(Boolean.FALSE, "check whether in float window");
                }
            });
        }
        if (!bi() && !Yh()) {
            InterfaceC316240CLb interfaceC316240CLbKh = Kh();
            if (interfaceC316240CLbKh != null) {
                interfaceC316240CLbKh.release();
            }
            ji();
        }
        super.onDestroy();
    }

    public final void Nj(IAudienceActionSource iAudienceActionSource) {
        this.H = iAudienceActionSource;
    }

    public final void Oj(boolean z) {
        this.P = z;
    }

    public final void Pj(boolean z) {
        this.F = z;
    }

    public final void Qj(boolean z) {
        this.M = z;
    }

    public final void Rj(InterfaceC311570C3c interfaceC311570C3c) {
        this.V0 = interfaceC311570C3c;
    }

    public final void Sj(boolean z) {
        this.N = z;
    }

    public final void Tj(int i) {
        this.K = i;
    }

    public final void Uj(LinkApplyType linkApplyType) {
        this.L = linkApplyType;
    }

    public final void Vj(LinkResultDialogFragmentV2 linkResultDialogFragmentV2) {
        this.y1 = linkResultDialogFragmentV2;
    }

    public final void Wj(String str) {
        this.W = str;
    }

    public final void Xj(int i) {
        this.f5945J = i;
    }

    public final void Yj(int i) {
        this.G = i;
    }

    public final void bk(InteractBeautyPreviewDialog interactBeautyPreviewDialog) {
        this.D = interactBeautyPreviewDialog;
    }

    public final void ck(ChatMatchWidget chatMatchWidget) {
        this.A = chatMatchWidget;
    }

    public final void dk(boolean z) {
        this.H0 = z;
    }

    public final void ek(int i) {
        this.x1 = i;
    }

    public final void fk(LinkFollowGuideDialog linkFollowGuideDialog) {
        this.C = linkFollowGuideDialog;
    }

    public final void hk(ChatRoomGuestAppliedDialog chatRoomGuestAppliedDialog) {
        this.B = chatRoomGuestAppliedDialog;
    }

    public final void ik(Runnable runnable) {
        this.P0 = runnable;
    }

    public final void jk(InterfaceC313580CAv interfaceC313580CAv) {
        this.g1 = interfaceC313580CAv;
    }

    public final void kk(GuestTalkBeInvitedDialog guestTalkBeInvitedDialog) {
        this.T = guestTalkBeInvitedDialog;
    }

    public final void lk(boolean z) {
        this.f5948Y = z;
    }

    public final void nk(boolean z) {
        this.L0 = z;
    }

    public final void pk(boolean z) {
        this.Z = z;
    }

    public final void qk(C0C95 c0c95) {
        this.b1 = c0c95;
    }

    public final void rk(InterfaceC307540Bun interfaceC307540Bun) {
        this.V = interfaceC307540Bun;
    }

    public final void tk(long j) {
        this.z = j;
    }

    public final void uk(LiveDialogFragment liveDialogFragment) {
        this.S = liveDialogFragment;
    }

    public final void wk(String str) {
        this.f5947X = str;
    }

    public final void xk(Pair<Boolean, String> pair) {
        this.u1 = pair;
    }

    public final void yk(boolean z) {
        this.v1 = z;
    }

    public final LinkApplyType Pi(int i) {
        return C0C8A.LIZ(i);
    }

    public final void Zj(LinkApplyType linkApplyType) {
        Intrinsics.checkNotNullParameter(linkApplyType, "<set-?>");
        this.I = linkApplyType;
    }

    public final void gk(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f5946O = str;
    }

    public final void mk(LinkMatchType linkMatchType) {
        Intrinsics.checkNotNullParameter(linkMatchType, "<set-?>");
        this.Q = linkMatchType;
    }

    public final void sk(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.R = str;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C9V
    public void onPermitSuccess(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        super.onPermitSuccess(userId);
        C0C95 c0c95 = this.b1;
        if (c0c95 != null) {
            c0c95.onPermitSuccess(userId);
        }
    }

    public final boolean Hj(String str) {
        if (!((Boolean) C0Q6W.D.getValue(null, C0Q6W.LIZ[261])).booleanValue()) {
            return true;
        }
        return true ^ Intrinsics.areEqual(str, "room_action_apply_video");
    }

    public void Qk(IBaseUser targetUser) {
        C0C8G c0c8gNh;
        InterfaceC313210C9k interfaceC313210C9kR1;
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        if (Ki() && (c0c8gNh = Nh()) != null && (interfaceC313210C9kR1 = c0c8gNh.r1()) != null) {
            interfaceC313210C9kR1.LJJIJLIJ(targetUser);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkVideoBaseGuestLinkWidget(C0C9E dataHolder) {
        super(dataHolder);
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.E = new C310360BzL();
        this.G = 100;
        this.I = LinkApplyType.NORMAL;
        this.K = -1;
        this.f5946O = "";
        this.Q = LinkMatchType.NONE;
        this.R = "";
        this.U = new CompositeDisposable();
        this.W = "";
        this.f5947X = "";
        this.Z = true;
        this.x1 = CameraPositionSearchWaitTime.DEFAULT;
    }

    public final void Hk(LinkApplyType applyType) {
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.close();
        }
        InterfaceC307540Bun interfaceC307540Bun = this.V;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        int i = this.f5945J;
        String strValueOf = String.valueOf(this.G);
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        if (interfaceC307540Bun != null) {
            interfaceC307540Bun.LJLLL(C308380Bw9.LIZIZ, new C304550Bpy(i, applyType, strValueOf));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313300C9t
    public void LJLJI(Throwable th) throws Resources.NotFoundException {
        super.LJLJI(th);
        this.Z = true;
        this.L0 = true;
        this.f5948Y = false;
        InterfaceC311570C3c interfaceC311570C3c = this.V0;
        if (interfaceC311570C3c != null) {
            interfaceC311570C3c.LIZ();
            this.V0 = null;
        }
        if (!isViewValid()) {
            return;
        }
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a268);
    }

    public void Ok(C313120C9b params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJIIIIZZ && !Ki()) {
            return;
        }
        if (C308770Bwm.LJ() && params.LIZLLL <= 0 && params.LJ == 0) {
            InterfaceC307540Bun interfaceC307540Bun = this.V;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C308770Bwm.LJFF(interfaceC307540Bun, context, params);
            return;
        }
        InterfaceC313210C9k interfaceC313210C9kR1 = Mh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.invite(params);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313320C9v
    public InterfaceC316240CLb Xa(final String liveCoreSetting) {
        Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
        LivePluginSPIManager.LJFF.getClass();
        C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
        c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.0C8b
            @Override // X.InterfaceC2320531Flg
            public final void onSuccess(String track) {
                Intrinsics.checkNotNullParameter(track, "track");
                this.LIZ.Uh(liveCoreSetting, true);
            }
        });
        c2320511Fle.LIZ();
        c2320511Fle.LIZIZ();
        c2320511Fle.LIZJ();
        return Kh();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int Xi(int r4) {
        /*
            r3 = this;
            X.0C62 r0 = X.C309360Bxj.LJI(r3)
            X.06ep r0 = r0.LLIIZ()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r0.getValue()
            X.0CCE r0 = (X.C0CCE) r0
            if (r0 == 0) goto L3a
            X.0C5M r2 = r0.LJJIII()
            if (r2 == 0) goto L3a
            int r1 = r2.LIZ
            r0 = 12
            if (r1 != r0) goto L3a
            java.util.List<java.lang.Integer> r2 = r2.LIZIZ
            r4 = 2
            if (r2 == 0) goto L3b
            r1 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L3b
        L2e:
            com.bytedance.android.livesdk.config.LinkTypeUtils r0 = com.bytedance.android.livesdk.config.LinkTypeUtils.INSTANCE
            java.lang.Integer r0 = r0.getLinkMode(r4, r1)
            if (r0 == 0) goto L3a
            int r4 = r0.intValue()
        L3a:
            return r4
        L3b:
            r1 = 2
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.widgt.videolink.MultiLinkVideoBaseGuestLinkWidget.Xi(int):int");
    }

    public final void zk(final Integer num) {
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
        if (interfaceC1591810rPsLJIIJJI == null) {
            return;
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtH5 = interfaceC1591810rPsLJIIJJI.h5();
        if (interfaceC1162204ZtH5 != null) {
            interfaceC1162204ZtH5.setValue(Boolean.TRUE);
        }
        LinkFollowGuideDialog linkFollowGuideDialog = this.C;
        if (linkFollowGuideDialog != null && linkFollowGuideDialog.isShowing()) {
            return;
        }
        LinkFollowGuideDialog linkFollowGuideDialog2 = new LinkFollowGuideDialog(this.context, interfaceC1591810rPsLJIIJJI, this, false, new C07ED() { // from class: X.0C8l
            @Override // X.C07ED
            public final void onFollowFail() {
            }

            @Override // X.C07ED
            public final void LIZ() throws JSONException {
                VideoShowMode videoShowMode;
                Integer num2;
                if (C294890BaO.LJIIJJI()) {
                    this.LIZ.Dk();
                    return;
                }
                if (C308770Bwm.LJ() && this.LIZ.Zi() <= 0 && ((num2 = num) == null || num2.intValue() == 0)) {
                    MultiLinkVideoBaseGuestLinkWidget.Ik(this.LIZ, null, 1, null);
                    return;
                }
                C0C58.LJIIL().LJJIJL = this.LIZ.bj().getValue();
                C0C58.LJIIL().LJJIJLIJ = this.LIZ.pj();
                final int linkMode = VideoTalkRoomLinkTypeUtils.getLinkMode(2, this.LIZ.Mi(), C311220C1t.LIZ());
                if (linkMode == 1) {
                    ALogger.w("KtvDigitAvatar", "showFollowGuideDialog，reset show mode to video mode");
                    videoShowMode = VideoShowMode.VIDEO;
                } else {
                    ALogger.w("KtvDigitAvatar", "showFollowGuideDialog，reset show mode to audio mode");
                    videoShowMode = VideoShowMode.AUDIO;
                }
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ != null) {
                    c311320C2dLIZ.ll1(videoShowMode);
                }
                final MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget = this.LIZ;
                final Integer num3 = num;
                multiLinkVideoBaseGuestLinkWidget.Sk(linkMode, new C0C77() { // from class: X.0C8i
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
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b04);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        return strLJJIII;
                    }

                    @Override // X.C0C77
                    public final String getCancelText() {
                        if (C0Q6W.LJJLIIIJILLIZJL()) {
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119afb);
                            Intrinsics.checkNotNull(strLJJIII);
                            return strLJJIII;
                        }
                        return "";
                    }

                    @Override // X.C0C77
                    public final C20993716yq getSurfaceView() {
                        IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class);
                        MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget2 = multiLinkVideoBaseGuestLinkWidget;
                        InterfaceC313390CAc interfaceC313390CAcCreateVideoTalkView = iMiddlewareBroadcastService.createVideoTalkView(multiLinkVideoBaseGuestLinkWidget2.context, "", true, false, false, multiLinkVideoBaseGuestLinkWidget2);
                        if (interfaceC313390CAcCreateVideoTalkView != null) {
                            return new C20993716yq(interfaceC313390CAcCreateVideoTalkView);
                        }
                        return null;
                    }

                    @Override // X.C0C77
                    public final void onCancel() {
                        if (C0Q6W.LJJLIIIJILLIZJL()) {
                            ALogger.w("KtvDigitAvatar", "beauty dialog user change show mode to audio");
                            C311320C2d.q.getClass();
                            C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                            if (c311320C2dLIZ2 != null) {
                                c311320C2dLIZ2.ll1(VideoShowMode.AUDIO);
                            }
                            InterfaceC313180C9h interfaceC313180C9hGh = multiLinkVideoBaseGuestLinkWidget.Mh().Gh();
                            if (interfaceC313180C9hGh != null) {
                                interfaceC313180C9hGh.apply(new C312970C8m(multiLinkVideoBaseGuestLinkWidget.Zi(), 0, multiLinkVideoBaseGuestLinkWidget.bj().getValue(), 16, null, multiLinkVideoBaseGuestLinkWidget.Gj(), null, "video_from_follow_guide", 0, 0, 0, false, false, 0, null, null, 2, 130898));
                            }
                        }
                    }

                    @Override // X.C0C77
                    public final void onConfirm() {
                        int iIntValue;
                        InterfaceC313180C9h interfaceC313180C9hGh = multiLinkVideoBaseGuestLinkWidget.Mh().Gh();
                        if (interfaceC313180C9hGh != null) {
                            int iZi = multiLinkVideoBaseGuestLinkWidget.Zi();
                            int value = multiLinkVideoBaseGuestLinkWidget.bj().getValue();
                            boolean zGj = multiLinkVideoBaseGuestLinkWidget.Gj();
                            Integer num4 = num3;
                            if (num4 != null) {
                                iIntValue = num4.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            interfaceC313180C9hGh.apply(new C312970C8m(iZi, 0, value, 16, null, zGj, null, "video_from_follow_guide", iIntValue, 0, 0, false, false, 0, null, null, linkMode, 130642));
                        }
                    }
                }, "link_apply", false);
            }
        });
        this.C = linkFollowGuideDialog2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkFollowGuideDialog2);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0BP1, X.0C8x] */
    private final void Ck(final ILeaveChannelResponse iLeaveChannelResponse) {
        String str = String.format("showLinkResultDialog, showLinkResultDialog: %s", Arrays.copyOf(new Object[]{iLeaveChannelResponse}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.i("ttlive_link_video", str);
        if (iLeaveChannelResponse != null) {
            ?? r4 = new C0BP1() { // from class: X.0C8x
                @Override // X.C0BP1
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.C0BP1
                public final void LIZ(Map map, boolean z) {
                    TalkRoomLogUtils.LJJL(iLeaveChannelResponse, this.getMRoom(), this.Yi().LIZ, this.aj(), this.Fj(), this.gj(), z, C309430Bxq.LJJJJLL(), this.bj(), null);
                }
            };
            if (C309430Bxq.LJIILJJIL(C309430Bxq.LJI())) {
                if (C309430Bxq.LJIJJLI()) {
                    LinkResultDialogFragmentV2.Companion.getClass();
                    Observable<Long> observableTimer = Observable.timer(LinkResultDialogFragmentV2.FETCH_DELAY_SEC, TimeUnit.MILLISECONDS);
                    Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                    RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS229S0300000_6(this, iLeaveChannelResponse, (C313080C8x) r4, 3), 142)), this.U);
                    return;
                }
                LinkResultDialogFragment.Companion.getClass();
                LinkResultDialogFragment linkResultDialogFragmentLIZ = C0BP0.LIZ(iLeaveChannelResponse, r4);
                Context context = this.context;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                linkResultDialogFragmentLIZ.show(supportFragmentManager, LinkResultDialogFragment.TAG);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0C8w] */
    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313250C9o
    public void C(ILinkerMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.C(message);
        if (message.getMLinkerSysKickOutContent() != null && C309430Bxq.LJIJJLI()) {
            ?? r4 = new C0BP1() { // from class: X.0C8w
                @Override // X.C0BP1
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.C0BP1
                public final void LIZ(Map map, boolean z) {
                    TalkRoomLogUtils.LJJL(null, this.LIZ.getMRoom(), this.LIZ.Yi().LIZ, this.LIZ.aj(), this.LIZ.Fj(), this.LIZ.gj(), z, C309430Bxq.LJJJJLL(), this.LIZ.bj(), map);
                }
            };
            if (C309430Bxq.LJIILJJIL(C309430Bxq.LJI())) {
                LinkResultDialogFragmentV2.Companion.getClass();
                Observable<Long> observableTimer = Observable.timer(LinkResultDialogFragmentV2.FETCH_DELAY_SEC, TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS229S0300000_6(this, message, (C313070C8w) r4, 2), 142)), this.U);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313290C9s
    public void Ia(IBaseUser user) {
        String strY;
        IBaseUser user2;
        Intrinsics.checkNotNullParameter(user, "user");
        this.p1 = false;
        String idString = user.getIdString();
        LinkUserInfoCenterV2 linkUserInfoCenterV2Lh = Lh();
        if (linkUserInfoCenterV2Lh != null) {
            LinkUserInfoCenterV2 linkUserInfoCenterV2Lh2 = Lh();
            if (linkUserInfoCenterV2Lh2 != null) {
                strY = linkUserInfoCenterV2Lh2.y(idString);
            } else {
                strY = null;
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = linkUserInfoCenterV2Lh.z(idString, strY);
            if (iLinkPlayerInfoBridgeZ != null && (user2 = iLinkPlayerInfoBridgeZ.getUser()) != null) {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a207, ILinkPlayerInfoBridge.Companion.getUserNameWithCut(user2.getNickName())));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313250C9o
    public void LLJJJ(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C0CKL c0ckl = C0CKL.LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0ckl.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0ckl.LIZJ("sense_disconnect_by_other", linkedHashMap, callback, config);
        if (isViewValid() && Zh()) {
            Jk(false, "kickout");
            this.dataCenter.lambda$put$1("data_talk_room_capture_audio_notification_show_state", Boolean.FALSE);
        }
        if (message.getControlType() == 1) {
            Gk("kickout");
        }
        super.LLJJJ(message);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0C8v] */
    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313250C9o
    public void LJLIIIL(ILinkerMessageBridge message) {
        String string;
        SelfDisciplineContext selfDisciplineContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(message, "message");
        super.LJLIIIL(message);
        ILinkerKickOutContent mKickOut = message.getMKickOut();
        String string2 = null;
        if (mKickOut != null) {
            string = Integer.valueOf(mKickOut.getLink_duration()).toString();
        } else {
            string = null;
        }
        this.W = string;
        ILinkerKickOutContent mKickOut2 = message.getMKickOut();
        if (mKickOut2 != null) {
            string2 = Integer.valueOf(mKickOut2.getPaid_count()).toString();
        }
        this.f5947X = string2;
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LIZ() && (selfDisciplineContextLIZLLL = C311330C2e.LIZLLL()) != null && (interfaceC1162204ZtCl1 = selfDisciplineContextLIZLLL.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(Boolean.TRUE);
        }
        if (message.getMKickOut() != null && C309430Bxq.LJIJJLI()) {
            ?? r4 = new C0BP1() { // from class: X.0C8v
                @Override // X.C0BP1
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.C0BP1
                public final void LIZ(Map map, boolean z) {
                    TalkRoomLogUtils.LJJL(null, this.LIZ.getMRoom(), this.LIZ.Yi().LIZ, this.LIZ.aj(), this.LIZ.Fj(), this.LIZ.gj(), z, C309430Bxq.LJJJJLL(), this.LIZ.bj(), map);
                }
            };
            if (C309430Bxq.LJIILJJIL(C309430Bxq.LJI())) {
                LinkResultDialogFragmentV2.Companion.getClass();
                Observable<Long> observableTimer = Observable.timer(LinkResultDialogFragmentV2.FETCH_DELAY_SEC, TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS229S0300000_6(this, message, (C313060C8v) r4, 1), 142)), this.U);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4 A[PHI: r5
      0x00c4: PHI (r5v5 int) = (r5v0 int), (r5v0 int), (r5v0 int), (r5v7 int) binds: [B:22:0x0093, B:24:0x009b, B:26:0x00a1, B:35:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int Ni(int r12) throws org.json.JSONException {
        /*
            r11 = this;
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
            r2.<init>()
            r2.element = r12
            X.0Bzo r0 = X.C311320C2d.q
            r0.getClass()
            X.0C2d r0 = X.C310650Bzo.LIZ()
            if (r0 == 0) goto L6d
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r0 = r0.bl1()
            if (r0 == 0) goto L6d
            int r3 = r11.Mi()
            int[] r1 = X.C0C2O.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r4 = 0
            java.lang.String r6 = "KtvDigitAvatar"
            r5 = 2
            r7 = 1
            if (r0 == r7) goto Ld7
            if (r0 == r5) goto L8b
            r1 = 3
            if (r0 == r1) goto L70
            int r3 = r2.element
        L32:
            r5 = r3
        L33:
            r2.element = r5
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.String r5 = "apply_linkType"
            r1.put(r5, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            java.lang.String r3 = "videoDown2Audio"
            r1.put(r3, r0)
            java.lang.String r0 = "digit_avatar_video_talk_guest_apply"
            X.C0CB7.LJLJJL(r0, r1)
            com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor r1 = com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor.LIZ
            int r0 = r2.element
            r1.getClass()
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            r6.put(r5, r0)
            r6.put(r3, r4)
            com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData r5 = com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData.AvatarVideoTalkApplyMonitorData
            r7 = 0
            r8 = 0
            r10 = 28
            r9 = r7
            X.C0CKT.LJIJJ(r5, r6, r7, r8, r9, r10)
        L6d:
            int r0 = r2.element
            return r0
        L70:
            boolean r0 = X.C311220C1t.LIZ()
            int r3 = com.bytedance.android.livesdk.config.VideoTalkRoomLinkTypeUtils.getLinkMode(r1, r3, r0)
            if (r3 == r1) goto L32
            java.lang.String r0 = "主播开启默认视频连线，avatar降级为视频，reset audio mode to video mode"
            com.bytedance.android.live.core.log.ALogger.w(r6, r0)
            X.0C2d r1 = X.C310650Bzo.LIZ()
            if (r1 == 0) goto L32
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r0 = com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode.VIDEO
            r1.ll1(r0)
            goto L32
        L8b:
            X.0C62 r0 = X.C309360Bxj.LJI(r11)
            X.06ep r0 = r0.LLIIZ()
            if (r0 == 0) goto Lc4
            java.lang.Object r0 = r0.getValue()
            X.0CCE r0 = (X.C0CCE) r0
            if (r0 == 0) goto Lc4
            X.0C5M r3 = r0.LJJIII()
            if (r3 == 0) goto Lc4
            int r1 = r3.LIZ
            r0 = 12
            if (r1 != r0) goto Lb8
            java.util.List<java.lang.Integer> r1 = r3.LIZIZ
            if (r1 == 0) goto Lb8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lb8
            r5 = 1
        Lb8:
            int r1 = r3.LIZ
            boolean r0 = X.C311220C1t.LIZ()
            int r5 = com.bytedance.android.livesdk.config.VideoTalkRoomLinkTypeUtils.getLinkMode(r5, r1, r0)
            if (r5 == r7) goto L33
        Lc4:
            java.lang.String r0 = "主播关闭默认视频连线，视频降级为语音，reset video mode to audio mode"
            com.bytedance.android.live.core.log.ALogger.w(r6, r0)
            X.0C2d r1 = X.C310650Bzo.LIZ()
            if (r1 == 0) goto Ld4
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r0 = com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode.AUDIO
            r1.ll1(r0)
        Ld4:
            r4 = 1
            goto L33
        Ld7:
            boolean r0 = X.C311220C1t.LIZ()
            int r3 = com.bytedance.android.livesdk.config.VideoTalkRoomLinkTypeUtils.getLinkMode(r5, r3, r0)
            if (r3 == r5) goto L32
            java.lang.String r0 = "主播开启默认视频连线，reset audio mode to video mode"
            com.bytedance.android.live.core.log.ALogger.w(r6, r0)
            X.0C2d r1 = X.C310650Bzo.LIZ()
            if (r1 == 0) goto L32
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r0 = com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode.VIDEO
            r1.ll1(r0)
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.widgt.videolink.MultiLinkVideoBaseGuestLinkWidget.Ni(int):int");
    }

    private final void Gk(String str) {
        String str2;
        String str3 = C0Q6W.LJIILIIL().commentSchema;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String str4 = filter.getMap().get("enter_from_merge");
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        String str6 = filter.getMap().get("enter_method");
        if (str6 == null) {
            str6 = "";
        }
        String str7 = filter.getMap().get("action_type");
        if (str7 != null) {
            str5 = str7;
        }
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("service_provider_id", getMRoom().getOwnerUserIdString());
        pairArr[1] = TuplesKt.to("service_order_id", Ah());
        pairArr[2] = TuplesKt.to("room_id", String.valueOf(getMRoom().getId()));
        pairArr[3] = TuplesKt.to("anchor_id", getMRoom().getOwnerUserIdString());
        pairArr[4] = TuplesKt.to("live_type", "video_live");
        pairArr[5] = TuplesKt.to("enter_from_merge", str4);
        pairArr[6] = TuplesKt.to("enter_method", str6);
        pairArr[7] = TuplesKt.to("action_type", str5);
        if (C309430Bxq.LJIIZILJ()) {
            str2 = "party";
        } else {
            str2 = "radio";
        }
        pairArr[8] = TuplesKt.to("function_type", str2);
        pairArr[9] = TuplesKt.to("limited_time", String.valueOf(C294920BaR.LJIIJ().LIZIZ));
        String strLIZIZ = C1472005il.LIZIZ(str3, MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(pairArr), TuplesKt.to("connection_time", String.valueOf(this.W))), TuplesKt.to("connection_cost", String.valueOf(this.f5947X))));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPaidLinkCommentDialog from=");
        sb.append(str);
        sb.append(" commentSchema=");
        sb.append(strLIZIZ);
        ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.context, strLIZIZ);
    }

    public void Kk(final C312970C8m applyParams) throws JSONException {
        C286760B5r multiLinkPerfAbilityManager;
        boolean z;
        int iIntValue;
        int iIntValue2;
        InterfaceC313180C9h interfaceC313180C9hGh;
        InterfaceC313400CAd interfaceC313400CAdMw;
        Integer discount_amount;
        Intrinsics.checkNotNullParameter(applyParams, "applyParams");
        this.f5945J = applyParams.LIZ;
        this.G = applyParams.LIZIZ;
        this.f5946O = applyParams.LJII;
        this.I = Pi(applyParams.LIZJ);
        this.Q = applyParams.LJ;
        this.R = applyParams.LJI;
        Ij();
        if (TextUtils.equals(applyParams.LJII, "video_empty_stub_click") && C0Q6W.LJJLIIIJLLLLLLLZ()) {
            Jj();
        }
        int iNi = 2;
        int linkMode = VideoCameraABUtils.getLinkMode(2, C0C58.LJIIL().LJJIIZ);
        if ((this.Q != LinkMatchType.NONE && ((Boolean) C0Q6W.LLJJIJIIJIL.getValue(null, C0Q6W.LIZ[140])).booleanValue()) || applyParams.LJIIJJI || C0BP5.LIZ(0, C309430Bxq.LJI()) || ((this.P && (Intrinsics.areEqual(applyParams.LJII, "video_auto_link_mic") || Intrinsics.areEqual(applyParams.LJII, "paid_link"))) || Pi(applyParams.LIZJ) == LinkApplyType.LINK_FROM_LINK_RESULT || C311630C3i.LJI() || ((multiLinkPerfAbilityManager = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getMultiLinkPerfAbilityManager(true)) != null && !multiLinkPerfAbilityManager.LIZ("multilink_video_link_enable")))) {
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null) {
                c311320C2dLIZ.ll1(VideoShowMode.AUDIO);
            }
        } else {
            iNi = Ni(Xi(linkMode));
        }
        if (!Intrinsics.areEqual(applyParams.LJII, "video_auto_link_mic")) {
            this.P = false;
        }
        applyParams.LJIIZILJ = iNi;
        C306950Btq c306950Btq = C306940Btp.LIZIZ;
        if (applyParams.LJIIIZ > 0) {
            z = true;
        } else {
            z = false;
        }
        c306950Btq.LIZIZ = z;
        boolean z2 = applyParams.LJIIL;
        int i = applyParams.LJIILIIL;
        c306950Btq.LJI = z2;
        c306950Btq.LJII = i;
        PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo = applyParams.LJIILL;
        if (paidLinkMicApplyPaidLinkmicDiscountInfo != null && (discount_amount = paidLinkMicApplyPaidLinkmicDiscountInfo.getDiscount_amount()) != null) {
            iIntValue = discount_amount.intValue();
        } else {
            iIntValue = 0;
        }
        c306950Btq.LJIIIIZZ = iIntValue;
        if (C0Q6W.LJLILLLLZI() && ki() && C07P4.LJ(getMRoom(), null) && !C07P4.LIZIZ(getMRoom())) {
            ToastUtil.centerToast(R.string.__res_0x7f11a98b);
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            boolean zLJ = C07P4.LJ(getMRoom(), null);
            boolean zLIZIZ = C07P4.LIZIZ(getMRoom());
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJL(zLJ, zLIZIZ);
            return;
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue2 = numLJI.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (C0BP5.LIZ(0, Integer.valueOf(iIntValue2)) && (iNi == 1 || iNi == 3)) {
            ALogger.w("KtvDigitAvatar", "PC横屏开播，视频降级为语音，reset video mode to audio mode");
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
            if (c311320C2dLIZ2 != null) {
                c311320C2dLIZ2.ll1(VideoShowMode.AUDIO);
            }
        }
        C0C8G c0c8gNh = Nh();
        if (c0c8gNh != null && (interfaceC313400CAdMw = c0c8gNh.mw()) != null) {
            interfaceC313400CAdMw.LJIILLIIL(new C0CLC() { // from class: X.0C8f
                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZ() {
                    return C313020C8r.LJIIJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJFF(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
                    return C313020C8r.LIZLLL(iLinkMicMessage);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJII(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJFF(ILinkerMessageBridge iLinkerMessageBridge) {
                    return C313020C8r.LJIIL(iLinkerMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJI() {
                    return C313020C8r.LIZIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJII() {
                    return C313020C8r.LJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIIZZ(int i2, int i3, long j, String str, String str2) {
                    return C313020C8r.LJIIIZ(str, str2);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIZ() {
                    return C313020C8r.LJIIJJI();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIJ() {
                    return C313020C8r.LJI();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIJJI() {
                    return C313020C8r.LJIIIIZZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIL() {
                    return C313020C8r.LIZJ();
                }

                @Override // X.C0CLC
                public final Pair<Boolean, String> LIZIZ() throws JSONException {
                    boolean z3;
                    C0C3E c0c3eLIZ;
                    int value;
                    IBaseUser owner;
                    InteractLinkFullLinkMonitor.LJFF(OperateType.APPLY.ordinal(), applyParams.LIZJ);
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                    C0CB7.LJJJJIZL();
                    if (!C308770Bwm.LJ() && !Intrinsics.areEqual(C308770Bwm.LIZLLL(), Boolean.TRUE)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (C0C07.LLJJ.LIZ().booleanValue() && (owner = this.getMRoom().getOwner()) != null && !owner.isFollowing()) {
                        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
                        if (interfaceC292650BSiLIZ != null) {
                            interfaceC292650BSiLIZ.close();
                        }
                        this.Sj(true);
                        this.zk(Integer.valueOf(applyParams.LJIIIIZZ));
                        return new Pair<>(Boolean.TRUE, "show follow guide dialog.");
                    }
                    if (z3) {
                        C312970C8m c312970C8m = applyParams;
                        if (c312970C8m.LIZ <= 0 && c312970C8m.LJIIIIZZ <= 0) {
                            LinkApplyType linkApplyTypePi = this.Pi(c312970C8m.LIZJ);
                            Intrinsics.checkNotNullParameter(linkApplyTypePi, "<this>");
                            if (linkApplyTypePi != LinkApplyType.CITY && linkApplyTypePi != LinkApplyType.MATCH && linkApplyTypePi != LinkApplyType.STRONG_REACH && linkApplyTypePi != LinkApplyType.LINK_FROM_LINK_RESULT && !Intrinsics.areEqual(applyParams.LJII, "room_action_apply_video")) {
                                MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget = this;
                                multiLinkVideoBaseGuestLinkWidget.Hk(multiLinkVideoBaseGuestLinkWidget.Pi(applyParams.LIZJ));
                                return new Pair<>(Boolean.TRUE, "show team fight apply dialog.");
                            }
                        }
                    }
                    if ((C294890BaO.LJIIJJI() && !Intrinsics.areEqual(applyParams.LJII, "paid_link") && applyParams.LIZJ != LinkApplyType.STRONG_REACH.getValue() && this.Hj(applyParams.LJII)) || (applyParams.LIZJ == LinkApplyType.LINK_FROM_LINK_RESULT.getValue() && C294890BaO.LJIIIZ(this.getMRoom()))) {
                        this.Tj(applyParams.LIZ);
                        MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget2 = this;
                        multiLinkVideoBaseGuestLinkWidget2.Uj(multiLinkVideoBaseGuestLinkWidget2.bj());
                        this.Dk();
                        return new Pair<>(Boolean.TRUE, "show paid dialog.");
                    }
                    if (z3) {
                        C312970C8m c312970C8m2 = applyParams;
                        if (c312970C8m2.LIZ <= 0 && c312970C8m2.LJIIIIZZ <= 0 && (LinkApplyType.STRONG_REACH == this.Pi(c312970C8m2.LIZJ) || Intrinsics.areEqual(applyParams.LJII, "room_action_apply_video"))) {
                            applyParams.LJIIIIZZ = 1;
                        }
                    }
                    if (Intrinsics.areEqual(applyParams.LJII, "paid_link")) {
                        C312970C8m c312970C8m3 = applyParams;
                        if (c312970C8m3.LIZ == -1) {
                            c312970C8m3.LIZ = this.Ti();
                            this.Tj(-1);
                            C312970C8m c312970C8m4 = applyParams;
                            LinkApplyType linkApplyTypeUi = this.Ui();
                            if (linkApplyTypeUi != null) {
                                value = linkApplyTypeUi.getValue();
                            } else {
                                value = 0;
                            }
                            c312970C8m4.LIZJ = value;
                            this.Uj(null);
                        }
                    }
                    this.Sj(false);
                    C0C58.LJIIL().LJJIJL = this.bj().getValue();
                    C0C58.LJIIL().LJJIJLIJ = this.pj();
                    C0C58.LJIIL().LJJIL = this.tj();
                    if (applyParams.LJIIZILJ == 1 && (c0c3eLIZ = C292570BSa.LIZ()) != null && !c0c3eLIZ.Rg()) {
                        final MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget3 = this;
                        final C312970C8m c312970C8m5 = applyParams;
                        multiLinkVideoBaseGuestLinkWidget3.Sk(c312970C8m5.LJIIZILJ, new C0C77() { // from class: X.0C8h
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
                                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119afc);
                                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                                return strLJJIII;
                            }

                            @Override // X.C0C77
                            public final String getCancelText() {
                                if (C0Q6W.LJJLIIIJILLIZJL()) {
                                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119afb);
                                    Intrinsics.checkNotNull(strLJJIII);
                                    return strLJJIII;
                                }
                                return "";
                            }

                            @Override // X.C0C77
                            public final void onConfirm() {
                                InterfaceC313180C9h interfaceC313180C9hGh2;
                                C0C8G c0c8gNh2 = multiLinkVideoBaseGuestLinkWidget3.Nh();
                                if (c0c8gNh2 != null && (interfaceC313180C9hGh2 = c0c8gNh2.Gh()) != null) {
                                    interfaceC313180C9hGh2.apply(c312970C8m5);
                                }
                            }

                            @Override // X.C0C77
                            public final void onCancel() {
                                InterfaceC313180C9h interfaceC313180C9hGh2;
                                if (C0Q6W.LJJLIIIJILLIZJL()) {
                                    ALogger.w("KtvDigitAvatar", "beauty dialog user change show mode to audio");
                                    C311320C2d.q.getClass();
                                    C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
                                    if (c311320C2dLIZ3 != null) {
                                        c311320C2dLIZ3.ll1(VideoShowMode.AUDIO);
                                    }
                                    c312970C8m5.LJIIZILJ = 2;
                                    C0C8G c0c8gNh2 = multiLinkVideoBaseGuestLinkWidget3.Nh();
                                    if (c0c8gNh2 != null && (interfaceC313180C9hGh2 = c0c8gNh2.Gh()) != null) {
                                        interfaceC313180C9hGh2.apply(c312970C8m5);
                                    }
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
                            @Override // X.C0C77
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final X.C20993716yq getSurfaceView() {
                                /*
                                    r11 = this;
                                    X.0WAJ r1 = X.C1566205xx.LIZ
                                    java.lang.Class<com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService.class
                                    java.lang.Object r1 = r1.LIZIZ(r0)
                                    com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService r1 = (com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService) r1
                                    com.bytedance.android.live.liveinteract.plantform.widgt.videolink.MultiLinkVideoBaseGuestLinkWidget r7 = r2
                                    android.content.Context r2 = r7.context
                                    java.lang.String r3 = ""
                                    r4 = 1
                                    r5 = 0
                                    r6 = r5
                                    X.0CAc r2 = r1.createVideoTalkView(r2, r3, r4, r5, r6, r7)
                                    if (r2 == 0) goto L65
                                    X.0Ovs r7 = r2.getLiveStream()
                                    if (r7 == 0) goto L5b
                                    r3 = 9200013(0x8c618d, float:1.2891964E-38)
                                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
                                    java.lang.String r1 = "open beauty dialog"
                                    if (r0 != 0) goto L61
                                    java.lang.Object[] r8 = new java.lang.Object[r4]
                                    r8[r5] = r1
                                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
                                    if (r0 != 0) goto L61
                                    com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                    r3.<init>()
                                    com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                                    java.lang.String r0 = "(Ljava/lang/String;)V"
                                    r10.<init>(r5, r0)
                                    r0 = 1146997899(0x445dcc8b, float:887.196)
                                    r10.setHashTokenValue(r0)
                                    r10.psm = r5
                                    r4 = 9200013(0x8c618d, float:1.2891964E-38)
                                    java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
                                    java.lang.String r6 = "stopAudioCapture"
                                    java.lang.String r9 = "void"
                                    com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                                    boolean r0 = r0.isIntercept()
                                    if (r0 == 0) goto L61
                                L5b:
                                    X.16yq r0 = new X.16yq
                                    r0.<init>(r2)
                                    return r0
                                L61:
                                    r7.LJJJJLI(r1)
                                    goto L5b
                                L65:
                                    r0 = 0
                                    return r0
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C312920C8h.getSurfaceView():X.16yq");
                            }
                        }, "link_apply", false);
                        return new Pair<>(Boolean.TRUE, "show beauty dialog");
                    }
                    return new Pair<>(Boolean.FALSE, "");
                }
            }, false);
        }
        C0C8G c0c8gNh2 = Nh();
        if (c0c8gNh2 != null && (interfaceC313180C9hGh = c0c8gNh2.Gh()) != null) {
            interfaceC313180C9hGh.apply(applyParams);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.InterfaceC316450CLw
    public void LJL(C641020OyP c641020OyP) {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        if (c641020OyP == null) {
            return;
        }
        c641020OyP.LIZIZ = C1606010rmm.LIZ;
        c641020OyP.LIZLLL = zh().getRtcInfo();
        c641020OyP.LJJIIZI = 5;
        c641020OyP.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
        c641020OyP.LJI = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getChannel();
        c641020OyP.LJII = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).appId());
        c641020OyP.LJIIIIZZ = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getVersionCode();
        c641020OyP.LJIIIZ = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getUpdateVersionCode());
        if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).isBoe()) {
            c641020OyP.LJJIL = Config.Env.ENV_BOE;
        }
        if (LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV.INSTANCE.getValue().booleanValue()) {
            c641020OyP.LJJIL = Config.Env.ENV_TEST;
        }
        if (C309430Bxq.LJIIL()) {
            Config.MixStreamType mixStreamType = Config.MixStreamType.SERVER_MIX;
            c641020OyP.LJJIJIIJI = mixStreamType;
            if (C0Q6W.LJJIJIL()) {
                boolean zLJJIFFI = C0Q6W.LJJIFFI();
                c641020OyP.LJJIJIL = false;
                if (zLJJIFFI) {
                    mixStreamType = Config.MixStreamType.CLIENT_MIX;
                }
                c641020OyP.LJJIJIIJI = mixStreamType;
            }
        }
        if (C0Q6W.LLFII()) {
            c641020OyP.LJJLIIIJJI = 1;
        }
        c641020OyP.LJJLIIIJ = C639550Ow2.LIZ();
        if (C309430Bxq.LJJJJIZL()) {
            c641020OyP.LJJIZ = true;
            C0CB7.LJJJJL(true);
        } else {
            C0CB7.LJJJJL(false);
        }
        Config.InteractMode interactMode = Config.InteractMode.VIDEO_TALK;
        if (getMRoom().isVideoCameraVersion()) {
            interactMode = Config.InteractMode.VIDEO_TALK_CAMERA;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJI(this).LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && c0c5mLJJIII.LIZ == 12) {
            interactMode = Config.InteractMode.EQUAL_TALK_ROOM;
        }
        if (LinkPanelUtilKt.LJIILIIL(null)) {
            c641020OyP.LJJJJL = false;
        }
        c641020OyP.LJJJLZIJ = "#322542";
        c641020OyP.LJIILJJIL = interactMode;
        c641020OyP.LJJ = 300;
        c641020OyP.LJIIJJI = Config.Character.GUEST;
        c641020OyP.LJIIJ = Config.Type.VIDEO;
        c641020OyP.LJJJJZI = 8;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313300C9t
    public void LLLLLJIL(ILeaveChannelResponse iLeaveChannelResponse) {
        Object objValueOf;
        Object objValueOf2;
        super.LLLLLJIL(iLeaveChannelResponse);
        C0C7H.LJIIJ().LJIILL(0);
        Q2();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        if (iLeaveChannelResponse == null) {
            objValueOf = "";
        } else {
            objValueOf = Long.valueOf(iLeaveChannelResponse.getLink_duration());
        }
        sb.append(objValueOf);
        this.W = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        if (iLeaveChannelResponse == null) {
            objValueOf2 = "";
        } else {
            objValueOf2 = Long.valueOf(iLeaveChannelResponse.getPaid_count());
        }
        sb2.append(objValueOf2);
        this.f5947X = StringBuilderCache.release(sb2);
        C0C58.LJIIL().LJJIIZI = "";
        this.dataCenter.lambda$put$1("DATA_DISCONNECT_LINK", Boolean.TRUE);
        C0CAV c0cavAj = Aj();
        if (c0cavAj != null) {
            c0cavAj.s();
        }
        this.f5948Y = false;
        if (this.Z) {
            if (Intrinsics.areEqual(Ch(), "limit_time_up")) {
                ToastUtil.centerToast(R.string.__res_0x7f11a206);
            } else if (this.H0) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a205));
            } else if (Intrinsics.areEqual(Ch(), "kick_out") && !TextUtils.isEmpty(Bh())) {
                ToastUtil.centerToast(Bh());
                si("");
            } else if (C294890BaO.LIZLLL()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a1c8));
            } else if (C310600Bzj.LIZJ()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b1f6));
            } else {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b247));
            }
            if ((C309430Bxq.LJIJJLI() || !this.L0) && iLeaveChannelResponse != null && iLeaveChannelResponse.getControlType() == 1) {
                Gk("leave");
            }
        }
        if (this.L0) {
            Ck(iLeaveChannelResponse);
        }
        this.L0 = true;
        if (this.H0) {
            C0CKL c0ckl = C0CKL.LJFF;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC1448940nhR.LIZ.getClass();
            C1448910nhO callback = C1448920nhP.LIZIZ;
            C1451820nm5 config = C1451820nm5.LIZLLL;
            c0ckl.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(config, "config");
            c0ckl.LIZJ("sense_disconnect_by_self", linkedHashMap, callback, config);
        }
        this.dataCenter.lambda$put$1("DATA_DISCONNECT_LINK_BYSELF", Boolean.valueOf(this.H0));
        this.Z = true;
        LivePluginSPIManager.LJFF.getClass();
        C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IMiddlewareBroadcastService.class);
        c2320471Fla.LJ(new C04QC<IMiddlewareBroadcastService>() { // from class: X.0C7B
            @Override // X.C04QC
            public final void onSuccess(IMiddlewareBroadcastService iMiddlewareBroadcastService, String track) {
                IMiddlewareBroadcastService service = iMiddlewareBroadcastService;
                Intrinsics.checkNotNullParameter(service, "service");
                Intrinsics.checkNotNullParameter(track, "track");
                C0C7A c0c7aLinkEffectHelper = service.linkEffectHelper();
                if (c0c7aLinkEffectHelper != null) {
                    c0c7aLinkEffectHelper.LIZ();
                }
            }
        });
        c2320471Fla.LIZ.LIZ();
        c2320471Fla.LJI();
        c2320471Fla.requireByUser("MultiLinkVideoBaseGuestLinkWidget");
        InteractBeautyPreviewDialog interactBeautyPreviewDialog = this.D;
        if (interactBeautyPreviewDialog != null) {
            interactBeautyPreviewDialog.dismiss();
        }
        InterfaceC311570C3c interfaceC311570C3c = this.V0;
        if (interfaceC311570C3c != null) {
            interfaceC311570C3c.LIZIZ();
            this.V0 = null;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313310C9u
    public void e(IAudienceLinkReplyResult iAudienceLinkReplyResult, int i) {
        super.e(iAudienceLinkReplyResult, i);
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialog = this.T;
        if (guestTalkBeInvitedDialog != null) {
            guestTalkBeInvitedDialog.onReplySuccess();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313290C9s
    public void Je(IBaseUser user, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a231);
        this.p1 = false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C9V
    public void LJIILIIL(String userId, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        ExceptionUtils.handleException(this.context, th, R.string.__res_0x7f11a232);
        C0C95 c0c95 = this.b1;
        if (c0c95 != null) {
            c0c95.LIZ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313360C9z
    public void LJLIIL(String reqFrom, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (Intrinsics.areEqual(reqFrom, "paid_change")) {
            return;
        }
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a268);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313240C9n
    public void N(IBaseUser user, List<? extends INoticeInfo> list) {
        Intrinsics.checkNotNullParameter(user, "user");
        LinkUserInfoCenterV2 linkUserInfoCenterV2Lh = Lh();
        if (linkUserInfoCenterV2Lh != null) {
            String uid = user.getIdString();
            Intrinsics.checkNotNullParameter(uid, "uid");
            if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(uid)) {
                ((HashMap) linkUserInfoCenterV2Lh.r).put(uid, Long.valueOf(SystemClock.elapsedRealtime()));
            }
        }
    }

    public void Pk(String toUserId, String secToUid) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(secToUid, "secToUid");
        if (this.p1) {
            return;
        }
        this.p1 = true;
        IBaseUser iBaseUser = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        iBaseUser.setIdString(toUserId);
        iBaseUser.setSecUid(secToUid);
        InterfaceC313210C9k interfaceC313210C9kR1 = Mh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJFF(iBaseUser, "anchor_stop_normal");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313320C9v
    public void cb(long j, InterfaceC316240CLb client) {
        Intrinsics.checkNotNullParameter(client, "client");
        InterfaceC313400CAd interfaceC313400CAdMw = Mh().mw();
        if (interfaceC313400CAdMw != null) {
            interfaceC313400CAdMw.LJIILL(new C0CLV() { // from class: X.0C8Y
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
                public final String LIZLLL(Map params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return "";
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
                public final void LIZ(C641020OyP config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    this.LIZ.LJL(config);
                }
            }, true);
        }
        InterfaceC313400CAd interfaceC313400CAdMw2 = Mh().mw();
        if (interfaceC313400CAdMw2 != null) {
            interfaceC313400CAdMw2.LJIJJ(new C0CLA() { // from class: X.0C8j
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
                public final /* synthetic */ void g1(Client client2, String str) {
                    C0C93.LIZIZ(client2, str);
                }

                @Override // X.InterfaceC316350CLm
                public final /* synthetic */ void ha(int i, int i2, int i3) {
                }

                @Override // X.InterfaceC316040CKh
                public final void ja(long j2, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                    C0C93.LIZ(interfaceC316240CLb, str);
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
                    C0CAV c0cavAj = this.a.Aj();
                    Integer numValueOf = null;
                    if (c0cavAj != null && Integer.valueOf(c0cavAj.LJLLILLLL()) != null) {
                        C0CAV c0cavLJ = C309840ByV.LJ();
                        if (c0cavLJ != null) {
                            numValueOf = Integer.valueOf(c0cavLJ.LJLLILLLL());
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        if (C0PP1.LJ(numValueOf.intValue())) {
                            C314710CFe.LIZ("VideoGuestLinkWidget", "init enableSpatialAudioRender true");
                            client2.LIZJ(true);
                            client2.disableRemoteOrientation();
                        }
                    }
                }
            }, false);
        }
    }

    public final void Jk(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        boolean zIsCurrentUserIsSinger = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isCurrentUserIsSinger();
        this.u1 = new Pair<>(Boolean.valueOf(z), reason);
        if (zIsCurrentUserIsSinger && !z) {
            C0CBI c0cbiLLZ = LLZ();
            if (c0cbiLLZ != null) {
                c0cbiLLZ.LJZL(z, reason);
            }
        } else {
            C0CBI c0cbiLLZ2 = LLZ();
            if (c0cbiLLZ2 != null) {
                c0cbiLLZ2.LJJLIIIJ(reason, z);
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_self_is_silenced", Boolean.valueOf(!z));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget
    public InterfaceC316240CLb Lg(String str, boolean z) {
        boolean z2 = true;
        if (C0C7H.LJIIJ().LJI != 1 && C0C7H.LJIIJ().LJI != 3) {
            z2 = false;
        }
        IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class);
        Context context = this.context;
        if (!((Boolean) C668970Q5s.p0.getValue(null, C668970Q5s.LIZ[300])).booleanValue()) {
            z2 = false;
        }
        InterfaceC313390CAc interfaceC313390CAcCreateVideoTalkView = iMiddlewareBroadcastService.createVideoTalkView(context, str, z2, z, false, this);
        if (interfaceC313390CAcCreateVideoTalkView == null) {
            return null;
        }
        Lj(interfaceC313390CAcCreateVideoTalkView);
        return interfaceC313390CAcCreateVideoTalkView;
    }

    public void Lk(C04YE<Boolean> c04ye, boolean z, String str) {
        if (str == null || str.length() == 0) {
            str = "cancel_application";
        }
        InterfaceC313180C9h interfaceC313180C9hGh = Mh().Gh();
        if (interfaceC313180C9hGh != null) {
            interfaceC313180C9hGh.LJIIJ(str, z);
        }
    }

    private final void Mj(Map<String, String> map, int i, int i2) {
        int i3;
        String strValueOf;
        C306950Btq c306950Btq = C306940Btp.LIZIZ;
        int i4 = c306950Btq.LJII;
        int i5 = c306950Btq.LJIIIIZZ;
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                i3 = 0;
                strValueOf = String.valueOf(i3);
                map.put("pay_price", strValueOf);
            }
            i3 = i - i5;
        } else {
            i3 = i - i4;
        }
        if (i3 >= 0) {
            strValueOf = String.valueOf(i3);
        } else {
            strValueOf = "0";
        }
        map.put("pay_price", strValueOf);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313230C9m
    public void Zc(C312970C8m applyParams, long j, Throwable t2) throws JSONException, Resources.NotFoundException {
        ChatMatchWidget chatMatchWidget;
        C0C3E c0c3eLIZ;
        Intrinsics.checkNotNullParameter(applyParams, "applyParams");
        Intrinsics.checkNotNullParameter(t2, "t");
        if (!isViewValid()) {
            return;
        }
        if (t2 instanceof ApiServerException) {
            ApiException apiException = (ApiException) t2;
            if (apiException.getErrorCode() == 4004091 && (C294890BaO.LJIIIZ(getMRoom()) || C294890BaO.LJIIJJI())) {
                Dk();
                return;
            }
            if (apiException.getErrorCode() == 4004090 && (c0c3eLIZ = C292570BSa.LIZ()) != null) {
                c0c3eLIZ.Ug();
            }
            if (apiException.getErrorCode() == 31101 && (chatMatchWidget = this.A) != null) {
                chatMatchWidget.Kg(null, false, "", Boolean.FALSE);
                return;
            }
            return;
        }
        ExceptionUtils.handleException(this.context, t2, C1621630sBy.LJJIII(R.string.__res_0x7f11a1cb));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313230C9m
    public void la(C312970C8m applyParams, long j, C12M5<? extends IApplyResult> response) {
        ChatMatchWidget chatMatchWidget;
        InterfaceC292650BSi interfaceC292650BSiLIZ;
        InterfaceC292650BSi interfaceC292650BSiLIZ2;
        Intrinsics.checkNotNullParameter(applyParams, "applyParams");
        Intrinsics.checkNotNullParameter(response, "response");
        this.z = System.currentTimeMillis();
        IApplyResult iApplyResult = (IApplyResult) response.LIZJ;
        C306630BtK c306630BtK = TeamFightContext.j;
        int i = applyParams.LJIIIIZZ;
        int i2 = applyParams.LIZ;
        c306630BtK.getClass();
        C306630BtK.LJIIIZ(i, i2);
        String str = C0C58.LJIIL().LJJIIZI;
        if (!C294890BaO.LJIIJJI() || !C0BTP.LIZ(getMRoom())) {
            C0C58.LJIIL().LJJIIZI = "";
        }
        if (!isViewValid()) {
            return;
        }
        iApplyResult.getAutoJoin();
        if ((!iApplyResult.getAutoJoin() || iApplyResult.getAutoJoinFull()) && applyParams.LIZJ != LinkApplyType.MATCH.getValue()) {
            boolean zIsTalkRoomAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
            if (C308770Bwm.LJ()) {
                ALogger.w("ttlive_link", "team fight intercept apply success dialog");
            } else if (C0BTP.LIZ(getMRoom()) && !zIsTalkRoomAdmin) {
                Bk();
            } else if (C302690Bmy.LIZ(getMRoom())) {
                if ((!C309430Bxq.LJJJJLI() || (C309430Bxq.LJJJJLI() && ((interfaceC292650BSiLIZ2 = C0C8B.LIZ()) == null || !interfaceC292650BSiLIZ2.isShowing()))) && !Intrinsics.areEqual(applyParams.LJII, "lynx_apply_waiting_dialog") && (interfaceC292650BSiLIZ = C0C8B.LIZ()) != null) {
                    Context context = this.context;
                    IRoom mRoom = getMRoom();
                    IText displayText = iApplyResult.getDisplayText();
                    TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                    interfaceC292650BSiLIZ.ns(context, mRoom, displayText, TalkRoomLogUtils.LJIL(this.G, this.I), -1);
                }
            } else if (C0BTP.LIZIZ() && (chatMatchWidget = this.A) != null) {
                chatMatchWidget.Kg(iApplyResult.getDisplayText(), false, "", Boolean.FALSE);
            }
        }
        this.F = iApplyResult.getAutoJoin();
        C310360BzL c310360BzL = this.E;
        c310360BzL.getClass();
        c310360BzL.LIZ = "apply";
        this.M = iApplyResult.getAutoJoinFull();
        Kj(applyParams, iApplyResult, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x02a3 A[PHI: r7
      0x02a3: PHI (r7v8 com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo) = 
      (r7v6 com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo)
      (r7v5 com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo)
     binds: [B:111:0x02a1, B:107:0x028c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void Kj(X.C312970C8m r18, com.bytedance.android.livesdk.chatroom.model.IApplyResult r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.widgt.videolink.MultiLinkVideoBaseGuestLinkWidget.Kj(X.0C8m, com.bytedance.android.livesdk.chatroom.model.IApplyResult, java.lang.String):void");
    }

    public static /* synthetic */ void Ik(MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget, LinkApplyType linkApplyType, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                linkApplyType = LinkApplyType.NORMAL;
            }
            multiLinkVideoBaseGuestLinkWidget.Hk(linkApplyType);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showTeamFightApplyDialog");
    }

    public void Nk(int i, boolean z, boolean z2, InterfaceC311570C3c interfaceC311570C3c) {
        SelfDisciplineContext selfDisciplineContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LIZ() && (selfDisciplineContextLIZLLL = C311330C2e.LIZLLL()) != null && (interfaceC1162204ZtCl1 = selfDisciplineContextLIZLLL.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(Boolean.TRUE);
        }
        this.x1 = i;
        this.Z = z;
        this.L0 = z2;
        this.H0 = true;
        this.V0 = interfaceC311570C3c;
        if (i == 203) {
            ti("limit_time_up");
        } else {
            ti("leave_normally");
        }
        FK0();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoTalk disconnect source=");
        sb.append(i);
        sb.append(" isTurningOff=");
        sb.append(this.f5948Y);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        InterfaceC313180C9h interfaceC313180C9hGh = Mh().Gh();
        if (interfaceC313180C9hGh != null) {
            interfaceC313180C9hGh.LIZLLL(Ch(), true);
        }
        C1EPS c1epsVh = vh();
        if (c1epsVh != null) {
            c1epsVh.LIZJ();
        }
    }

    public void Sk(int i, final C0C77 c0c77, final String eventPage, final boolean z) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        int iMi = Mi();
        if ((iMi == 12 || iMi == 8 || iMi == 16) && i == 1 && ((VideoTalkRoomLinkTypeUtils.checkSetting() || !LiveInfraPluginProperties.LIVE_INTERACT_BEAUTY_PREVIEW_HAS_SHOWN.LIZ().booleanValue()) && Ii())) {
            C0C7H.LJIIJ().LJI = i;
            InteractBeautyPreviewDialog interactBeautyPreviewDialog = this.D;
            if (interactBeautyPreviewDialog != null && interactBeautyPreviewDialog.isShowing()) {
                return;
            }
            LivePluginSPIManager.LJFF.getClass();
            C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
            c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.0C2W
                @Override // X.InterfaceC2320531Flg
                public final void onSuccess(String track) {
                    Intrinsics.checkNotNullParameter(track, "track");
                    C0C2X c0c2x = InteractBeautyPreviewDialog.Companion;
                    C0C77 c0c772 = c0c77;
                    String str = eventPage;
                    c0c2x.getClass();
                    InteractBeautyPreviewDialog interactBeautyPreviewDialogLIZ = C0C2X.LIZ(c0c772, str);
                    MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget = this;
                    boolean z2 = z;
                    multiLinkVideoBaseGuestLinkWidget.bk(interactBeautyPreviewDialogLIZ);
                    if (z2) {
                        Dialog dialog = interactBeautyPreviewDialogLIZ.getDialog();
                        if (dialog != null) {
                            dialog.setCancelable(false);
                        }
                        interactBeautyPreviewDialogLIZ.setDisableBackPressed(true);
                    }
                    Context context = multiLinkVideoBaseGuestLinkWidget.context;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    interactBeautyPreviewDialogLIZ.show(supportFragmentManager, "InteractBeautyPreviewDialog");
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

    public final void Ek(int i, int i2, List<String> list, String str) {
        String strJoinToString$default;
        LiveDialogFragment liveDialogFragment = this.S;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            return;
        }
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
            sb.append("applySchema = ");
            sb.append(strLIZIZ);
            ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.context, strLIZIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0C99] */
    public void Rk(final long j, final String secToUserId, final String toUserIdString, final int i, int i2) {
        VideoShowMode videoShowMode;
        int i3;
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        this.N = false;
        final Ref.IntRef intRef = new Ref.IntRef();
        int iXi = Xi(2);
        intRef.element = iXi;
        int iNi = Ni(iXi);
        intRef.element = iNi;
        int linkMode = VideoTalkRoomLinkTypeUtils.getLinkMode(iNi, Mi(), C311220C1t.LIZ());
        intRef.element = linkMode;
        if (linkMode == 1) {
            ALogger.w("KtvDigitAvatar", "link invite reply，reset show mode to video mode");
            videoShowMode = VideoShowMode.VIDEO;
        } else {
            ALogger.w("KtvDigitAvatar", "link invite reply，reset show mode to audio mode");
            videoShowMode = VideoShowMode.AUDIO;
        }
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null) {
            c311320C2dLIZ.ll1(videoShowMode);
        }
        if (C0BP5.LIZ(0, C309430Bxq.LJI()) && ((i3 = intRef.element) == 1 || i3 == 3)) {
            intRef.element = 2;
            ALogger.w("KtvDigitAvatar", "PC横屏开播，视频降级为语音，reset video mode to audio mode");
            C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
            if (c311320C2dLIZ2 != null) {
                c311320C2dLIZ2.ll1(VideoShowMode.AUDIO);
            }
        }
        InterfaceC313180C9h interfaceC313180C9hGh = Mh().Gh();
        if (interfaceC313180C9hGh != 0) {
            interfaceC313180C9hGh.LJIIIIZZ(new Object() { // from class: X.0C99
            });
        }
        if (intRef.element == 1 && i == ReplyType.Agree.ordinal()) {
            Sk(intRef.element, new C0C77() { // from class: X.0C8g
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
                    if (C0Q6W.LJJLIIIJILLIZJL()) {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b02);
                        Intrinsics.checkNotNull(strLJJIII);
                        return strLJJIII;
                    }
                    return "";
                }

                @Override // X.C0C77
                public final String getConfirmText() {
                    if (C0Q6W.LJJLIIIJILLIZJL()) {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b03);
                        Intrinsics.checkNotNull(strLJJIII);
                        return strLJJIII;
                    }
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119afc);
                    Intrinsics.checkNotNull(strLJJIII2);
                    return strLJJIII2;
                }

                @Override // X.C0C77
                public final void onCancel() {
                    if (C0Q6W.LJJLIIIJILLIZJL()) {
                        ALogger.w("KtvDigitAvatar", "beauty dialog user change show mode to audio");
                        C311320C2d.q.getClass();
                        C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
                        if (c311320C2dLIZ3 != null) {
                            c311320C2dLIZ3.ll1(VideoShowMode.AUDIO);
                        }
                        InterfaceC313180C9h interfaceC313180C9hGh2 = this.LIZ.Mh().Gh();
                        if (interfaceC313180C9hGh2 != null) {
                            long j2 = j;
                            interfaceC313180C9hGh2.LJIIIZ(new C313200C9j(i, 2, secToUserId, j2, toUserIdString, 32));
                        }
                    }
                }

                @Override // X.C0C77
                public final void onConfirm() {
                    InterfaceC313180C9h interfaceC313180C9hGh2 = this.LIZ.Mh().Gh();
                    if (interfaceC313180C9hGh2 != null) {
                        long j2 = j;
                        interfaceC313180C9hGh2.LJIIIZ(new C313200C9j(i, intRef.element, secToUserId, j2, toUserIdString, 32));
                    }
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                    C0CB7.LJJJJIZL();
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
                @Override // X.C0C77
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C20993716yq getSurfaceView() {
                    /*
                        r11 = this;
                        X.0WAJ r1 = X.C1566205xx.LIZ
                        java.lang.Class<com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService.class
                        java.lang.Object r1 = r1.LIZIZ(r0)
                        com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService r1 = (com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService) r1
                        com.bytedance.android.live.liveinteract.plantform.widgt.videolink.MultiLinkVideoBaseGuestLinkWidget r7 = r11.LIZ
                        android.content.Context r2 = r7.context
                        java.lang.String r3 = ""
                        r4 = 1
                        r5 = 0
                        r6 = r5
                        X.0CAc r2 = r1.createVideoTalkView(r2, r3, r4, r5, r6, r7)
                        if (r2 == 0) goto L65
                        X.0Ovs r7 = r2.getLiveStream()
                        if (r7 == 0) goto L5b
                        r3 = 9200013(0x8c618d, float:1.2891964E-38)
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
                        java.lang.String r1 = "open beauty dialog"
                        if (r0 != 0) goto L61
                        java.lang.Object[] r8 = new java.lang.Object[r4]
                        r8[r5] = r1
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
                        if (r0 != 0) goto L61
                        com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
                        r3.<init>()
                        com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
                        java.lang.String r0 = "(Ljava/lang/String;)V"
                        r10.<init>(r5, r0)
                        r0 = 1020490684(0x3cd373bc, float:0.025812022)
                        r10.setHashTokenValue(r0)
                        r10.psm = r5
                        r4 = 9200013(0x8c618d, float:1.2891964E-38)
                        java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
                        java.lang.String r6 = "stopAudioCapture"
                        java.lang.String r9 = "void"
                        com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
                        boolean r0 = r0.isIntercept()
                        if (r0 == 0) goto L61
                    L5b:
                        X.16yq r0 = new X.16yq
                        r0.<init>(r2)
                        return r0
                    L61:
                        r7.LJJJJLI(r1)
                        goto L5b
                    L65:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C312910C8g.getSurfaceView():X.16yq");
                }
            }, "link_invite", false);
            return;
        }
        InterfaceC313180C9h interfaceC313180C9hGh2 = Mh().Gh();
        if (interfaceC313180C9hGh2 == null) {
            return;
        }
        interfaceC313180C9hGh2.LJIIIZ(new C313200C9j(i, intRef.element, secToUserId, j, toUserIdString, 32));
    }
}
