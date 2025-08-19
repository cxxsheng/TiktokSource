package com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor;

import X.C02IB;
import X.C078W;
import X.C0AZG;
import X.C0BYY;
import X.C0C07;
import X.C0C2G;
import X.C0C2N;
import X.C0C3E;
import X.C0C58;
import X.C0C5O;
import X.C0C62;
import X.C0C6S;
import X.C0C7H;
import X.C0C7I;
import X.C0C8Q;
import X.C0C95;
import X.C0CAT;
import X.C0CAV;
import X.C0CB2;
import X.C0CB6;
import X.C0CB7;
import X.C0CBF;
import X.C0CBI;
import X.C0CBY;
import X.C0CCC;
import X.C0CCD;
import X.C0CCX;
import X.C0CD3;
import X.C0CDK;
import X.C0CDS;
import X.C0CDT;
import X.C0CF7;
import X.C0CHZ;
import X.C0CI6;
import X.C0CKM;
import X.C0CKO;
import X.C0CL2;
import X.C0CL3;
import X.C0PAL;
import X.C0PAR;
import X.C0PP1;
import X.C0PQW;
import X.C0PWP;
import X.C0Q6W;
import X.C0Q6Z;
import X.C0Q7B;
import X.C0WAJ;
import X.C12M5;
import X.C1483580obJ;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1673506aA;
import X.C183P;
import X.C183Q;
import X.C21248617yr;
import X.C2269111Dkw;
import X.C2566809ux;
import X.C270180Abd;
import X.C274780Aj3;
import X.C292570BSa;
import X.C295180Bar;
import X.C295560BbT;
import X.C295700Bbh;
import X.C296210BcW;
import X.C297030Bdq;
import X.C297370BeO;
import X.C297540Bef;
import X.C300230Bj0;
import X.C302750Bn4;
import X.C304610Bq4;
import X.C304670BqA;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C306860Bth;
import X.C306890Btk;
import X.C307980BvV;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310000Byl;
import X.C310290BzE;
import X.C310440BzT;
import X.C310600Bzj;
import X.C310880C0l;
import X.C311230C1u;
import X.C311420C2n;
import X.C312290C5w;
import X.C312360C6d;
import X.C313120C9b;
import X.C313630CBa;
import X.C313910CCc;
import X.C314040CCp;
import X.C314680CFb;
import X.C641020OyP;
import X.C641190Oyg;
import X.C641740OzZ;
import X.C644470P9m;
import X.C648770PQa;
import X.C648850PQi;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1450060njF;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC2269091Dku;
import X.InterfaceC304590Bq2;
import X.InterfaceC307540Bun;
import X.InterfaceC310990C0w;
import X.InterfaceC312270C5u;
import X.InterfaceC313210C9k;
import X.InterfaceC313400CAd;
import X.InterfaceC313450CAi;
import X.InterfaceC313580CAv;
import X.InterfaceC314230CDi;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC648780PQb;
import X.InterfaceC648870PQk;
import X.InterfaceC659200Pmd;
import X.InterfaceC671650QGa;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import Y.ADListenerS699S0100000_6;
import Y.AFunctionS440S0100000_6;
import Y.AObjectS146S0100000_6;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.event.RealTimeChorusAudioEvent;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linkbase.api.MediaOperation;
import com.bytedance.android.live.liveinteract.linkpanel.model.AudienceInviteSource;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.BlackFrameManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkmicStreamInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget;
import com.bytedance.android.live.liveinteract.videotalk.themecompetition.ThemedCompetitionWidget;
import com.bytedance.android.live.liveinteract.voicechat.MuteStateChecker;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.live.liveinteract.voicechat.dialog.LinkInRoomGuestManageDialog;
import com.bytedance.android.live.liveinteract.voicechat.dialog.VoiceChatAnchorManageDialog;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.IInteractEntranceResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IKTVLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.KTVLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.SwitchSceneResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LiveLinkCameraBackUpConfig;
import com.bytedance.android.livesdk.config.MultiLinkRecommendRoomOptConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvSingerChangedEvent;
import com.bytedance.android.livesdk.ktvapi.model.ChorusGuestStatus;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji.KtvRoomInteractEmojiPanel;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusGlobalDataContext;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.api.RealTimeChorusApi;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.filter.LinkmicSceneData;
import com.bytedance.android.livesdk.message.linker.AnchorLinkmicInfo;
import com.bytedance.android.livesdk.message.linker.LinkmicInfoWithRtcInfoData;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.KtvHostConfig;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkmicMediaParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS0S1103100_6;
import kotlin.jvm.internal.ALambdaS1S1102100_6;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class RealTimeChorusAnchorWidget extends C0CB6 implements C0CD3, WeakHandler.IHandler, Observer<KVData>, C0PQW, C0CDT, InterfaceC314230CDi {
    public C0CDK C1;
    public final InterfaceC639450Ovs D;
    public final boolean E;
    public String F;
    public long G;
    public C307980BvV H;
    public Disposable H0;
    public InterfaceC310990C0w H1;
    public C0CBF I;

    /* renamed from: J, reason: collision with root package name */
    public VoiceChatMuteManager f6798J;
    public C0CBI K;
    public RealTimeChorusMainViewWidget L;
    public C2269111Dkw L0;
    public final C0PAL L1;
    public final Lazy M;
    public WeakHandler N;

    /* renamed from: O, reason: collision with root package name */
    public final RadioStateCallback f6799O;
    public long P;
    public ChatMatchWidget P0;
    public final C297030Bdq P1;
    public int Q;
    public int R;
    public boolean S;
    public boolean T;
    public final C313630CBa T1;
    public boolean U;
    public InteractAnimationController V;
    public ThemedCompetitionWidget V0;
    public String V1;
    public final C295560BbT W;

    /* renamed from: X, reason: collision with root package name */
    public C310290BzE f6800X;

    /* renamed from: Y, reason: collision with root package name */
    public MuteStateChecker f6801Y;
    public int Z;
    public QuickInteractWidget b1;
    public boolean b2;
    public LinkmicSubtitleBusinessWidget g1;
    public final boolean p1;
    public final C304670BqA u1;
    public final ArrayList<ILinkPlayerInfoBridge> v1;
    public RealTimeChorusBusinessWidget x1;
    public LinkInRoomGuestManageDialog y1;

    private final void Wi() {
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // X.C0CB6, X.InterfaceC645010PBo
    public boolean G8() {
        return false;
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // X.C0CB6, X.InterfaceC645010PBo
    public int LJLLILLLL() {
        return -1;
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void Nb(int i, String deviceId, int i2) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    public InterfaceC314230CDi O1() {
        return this;
    }

    public int Q6(String str) {
        return -1;
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget
    public void Qh(List invitedList, List list) {
        Intrinsics.checkNotNullParameter(invitedList, "invitedList");
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    public boolean Yi() {
        return true;
    }

    @Override // X.C0CB6, X.InterfaceC645010PBo
    public int a3() {
        return -1;
    }

    @Override // X.C0CF1
    public boolean canSilenceSelf() {
        return true;
    }

    public void d1(String str, int i, int i2, String str2) {
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d42d2;
    }

    public InterfaceC659200Pmd getLinkMicSeatCallback() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    public boolean isAnchor() {
        return true;
    }

    public boolean isKtvOn() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public final void onEvent(C02IB c02ib) {
    }

    public final void onEvent(LiveEvent liveEvent) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void onPushStreamQuality(long j, long j2) {
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void onUserJoined(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CB6
    public C0CAV qi() {
        return null;
    }

    @Override // X.C0PQW
    public InterfaceC648870PQk LLJJIII() {
        return this.L;
    }

    public int getCurrentScene() {
        return this.Q;
    }

    @Override // X.C0CF1
    public InterfaceC671650QGa getInteractAnimationService() {
        return this.V;
    }

    @Override // X.C0CB6, X.C0C8F
    public int getScene() {
        return this.Q;
    }

    public InterfaceC307540Bun getStore() {
        return this.H;
    }

    private final void wj() {
        if (this.f6800X != null) {
            C310290BzE.LJ();
        }
    }

    public C078W Si() {
        return new C297370BeO();
    }

    public InterfaceC639450Ovs c() {
        return gi();
    }

    @Override // X.C0CF1
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter() {
        return Ch();
    }

    public List<ILinkPlayerInfoBridge> getLinkWaitingList() {
        return Ch().h;
    }

    public InterfaceC639450Ovs getLiveStream() {
        return gi();
    }

    @Override // X.C0CF1
    public List<ILinkPlayerInfoBridge> getOnlineUserList() {
        return Ch().e;
    }

    public boolean ktvWillAutoSilenceSelf() {
        return pi();
    }

    public MuteStateChecker muteChecker() {
        MuteStateChecker muteStateChecker = this.f6801Y;
        Intrinsics.checkNotNull(muteStateChecker);
        return muteStateChecker;
    }

    public void qj() {
        showInviteAndPermitDialog(false, "bottom", -1);
    }

    public void removePermitCallback() {
        wi(null);
    }

    @Override // X.C0CF1
    public C0CBI rtcManger() {
        C0CBI c0cbi = this.K;
        Intrinsics.checkNotNull(c0cbi);
        return c0cbi;
    }

    private final C296210BcW Qi() {
        return (C296210BcW) this.M.getValue();
    }

    private final void Vi() {
        this.K = Eh().LJLJLJ();
    }

    public InterfaceC313400CAd B1() {
        InterfaceC313400CAd interfaceC313400CAdMw = Eh().mw();
        Intrinsics.checkNotNull(interfaceC313400CAdMw);
        return interfaceC313400CAdMw;
    }

    @Override // X.C0CB6, X.InterfaceC645010PBo
    public int LJI() {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            return numLJI.intValue();
        }
        return 0;
    }

    @Override // X.C0CF1
    public List<LinkerHeadRenderInfo> getHeadPointList() {
        if (this.L != null) {
            return new ArrayList();
        }
        return null;
    }

    public Config.MixStreamType getMixStreamType() {
        C0CBI c0cbiRtcManger = rtcManger();
        if (c0cbiRtcManger != null) {
            return c0cbiRtcManger.getMixStreamType();
        }
        return null;
    }

    @Override // X.C0PQW
    public int getSelfSilenceType() {
        if (isEngineOn()) {
            return Mi();
        }
        return 0;
    }

    @Override // X.C0CF1
    public boolean isEngineOn() {
        C0CBI c0cbi = this.K;
        if (c0cbi == null || !c0cbi.isEngineOn()) {
            return false;
        }
        return true;
    }

    @Override // X.C0CF1
    public InterfaceC304590Bq2 muteManager() {
        VoiceChatMuteManager voiceChatMuteManager = this.f6798J;
        if (voiceChatMuteManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
            return null;
        }
        return voiceChatMuteManager;
    }

    @Override // X.C0CDT
    public boolean z7() {
        C0CBI c0cbi = this.K;
        if (c0cbi == null || !c0cbi.isEngineOn()) {
            return false;
        }
        return true;
    }

    private final RealTimeChorusMainViewWidget Gi() {
        C0CHZ c0chzBh = Bh();
        RadioStateCallback radioStateCallback = this.f6799O;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        Ch();
        return new RealTimeChorusMainViewWidget(c0chzBh, radioStateCallback, ktvContextLJI, this);
    }

    private final void Hi() {
        InterfaceC310990C0w interfaceC310990C0w;
        InterfaceC310990C0w interfaceC310990C0w2 = this.H1;
        if (interfaceC310990C0w2 != null && interfaceC310990C0w2.isDialogShowing() && (interfaceC310990C0w = this.H1) != null) {
            interfaceC310990C0w.dismissDialog();
        }
    }

    private final void Ii() {
        C0CDK c0cdk;
        C0CDK c0cdk2 = this.C1;
        if (c0cdk2 != null && c0cdk2.isDialogShowing() && (c0cdk = this.C1) != null) {
            c0cdk.dismissDialog();
        }
    }

    private final void Ki() {
        LinkInRoomGuestManageDialog linkInRoomGuestManageDialog;
        LinkInRoomGuestManageDialog linkInRoomGuestManageDialog2 = this.y1;
        if (linkInRoomGuestManageDialog2 != null && linkInRoomGuestManageDialog2.isShowing() && (linkInRoomGuestManageDialog = this.y1) != null) {
            linkInRoomGuestManageDialog.dismiss();
        }
    }

    private final C2269111Dkw Ni() {
        if (this.L0 == null) {
            this.L0 = new C2269111Dkw();
            C2269111Dkw c2269111Dkw = this.L0;
            if (c2269111Dkw != null) {
                c2269111Dkw.LJIIIZ(this.T1);
            }
        }
        C2269111Dkw c2269111Dkw2 = this.L0;
        Intrinsics.checkNotNull(c2269111Dkw2);
        return c2269111Dkw2;
    }

    private final boolean Xi() {
        if (Mi() != 0 && Mi() != -1) {
            return true;
        }
        return false;
    }

    private final void bj() {
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget;
        enableSubWidgetManager();
        C296210BcW c296210BcWQi = Qi();
        if (c296210BcWQi != null && (realTimeChorusMainViewWidget = this.L) != null) {
            realTimeChorusMainViewWidget.Vh(c296210BcWQi);
        }
        WidgetManager widgetManager = this.subWidgetManager;
        if (widgetManager != null) {
            widgetManager.load(R.id._096_res_0x7f0ab126, (Widget) this.L, false);
        }
    }

    private final void ej() {
        if (C0Q6W.LJIL() && this.P0 == null) {
            enableSubWidgetManager();
            this.P0 = new ChatMatchWidget(true, this);
            this.subWidgetManager.load(this.P0);
        }
    }

    private final void fj() {
        if (this.b1 == null) {
            enableSubWidgetManager();
            this.b1 = new QuickInteractWidget();
            this.subWidgetManager.load(this.b1);
        }
    }

    private final void gj() {
        if (this.x1 == null) {
            enableSubWidgetManager();
            this.x1 = new RealTimeChorusBusinessWidget();
            this.subWidgetManager.load(this.x1);
        }
    }

    private final void hj() {
        if (this.V0 == null) {
            enableSubWidgetManager();
            this.V0 = new ThemedCompetitionWidget();
            this.subWidgetManager.load(this.V0);
        }
    }

    public String Pi() {
        C0CBF c0cbf = this.I;
        if (c0cbf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbf = null;
        }
        String strLIZIZ = c0cbf.g.r1().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getLastKickOutUserId(...)");
        return strLIZIZ;
    }

    @Override // X.C0CDT
    public Boolean audioMute() {
        InterfaceC639450Ovs interfaceC639450OvsGi = gi();
        if (interfaceC639450OvsGi != null) {
            return Boolean.valueOf(interfaceC639450OvsGi.audioMute());
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onStop() {
        super.onStop();
        if (C0Q6W.LJFF()) {
            Ni().LJII();
        }
    }

    private final void Dj() {
        WidgetManager widgetManager;
        List<Widget> list;
        if (C0Q6W.LJJZZI() && (widgetManager = this.subWidgetManager) != null && (list = widgetManager.widgets) != null && list.size() > 0) {
            Iterator<Widget> it = this.subWidgetManager.widgets.iterator();
            while (it.hasNext()) {
                this.subWidgetManager.unload(it.next());
            }
        }
    }

    private final KTVLiveCoreInfo Oi() {
        C312290C5w c312290C5wLJJIII;
        FlexModel flexOriginInstance;
        IKTVLiveCoreInfo ktvLiveCoreInfo;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            c312290C5wLJJIII = value.LJJIII();
        } else {
            c312290C5wLJJIII = null;
        }
        if (!(c312290C5wLJJIII instanceof C0C7I)) {
            return null;
        }
        IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge = ((C0C7I) c312290C5wLJJIII).LJIIIIZZ;
        if (iMultiLiveCoreInfoBridge != null && (ktvLiveCoreInfo = iMultiLiveCoreInfoBridge.getKtvLiveCoreInfo()) != null) {
            flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(ktvLiveCoreInfo);
        } else {
            flexOriginInstance = null;
        }
        if (!(flexOriginInstance instanceof KTVLiveCoreInfo)) {
            return null;
        }
        return (KTVLiveCoreInfo) flexOriginInstance;
    }

    private final C312290C5w Ri() {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        if (aj()) {
            return new C312290C5w(0, 0, null, false, false, null, 60);
        }
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            return c312290C5wLJJIII;
        }
        return new C312290C5w(0, 0, null, false, false, null, 60);
    }

    private final void Ui() {
        Client client;
        BlackFrameManager blackFrameManagerBi;
        C0CL3 c0cl3LJJJJIZL;
        C0CBI c0cbi = this.K;
        LiveCore liveCore = null;
        if (c0cbi != null) {
            client = c0cbi.getClient();
        } else {
            client = null;
        }
        C0CBI c0cbi2 = this.K;
        if (c0cbi2 != null && (c0cl3LJJJJIZL = c0cbi2.LJJJJIZL()) != null) {
            liveCore = c0cl3LJJJJIZL.LIZIZ;
        }
        if (client != null && liveCore != null && (blackFrameManagerBi = bi()) != null) {
            blackFrameManagerBi.LIZLLL(new WeakReference<>(client), new WeakReference<>(liveCore));
        }
    }

    private final boolean aj() {
        IInteractService iInteractService;
        Integer numValueOf;
        DataCenter dataCenter = this.dataCenter;
        if ((dataCenter == null || (numValueOf = (Integer) dataCenter.get("data_link_state", (String) 0)) == null) && ((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || (numValueOf = Integer.valueOf(iInteractService.getLinkMode())) == null)) {
            return false;
        }
        numValueOf.intValue();
        return !C270180Abd.LIZ(numValueOf.intValue(), 8);
    }

    private final void dj() {
        if (this.g1 == null) {
            enableSubWidgetManager();
            LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget = new LinkmicSubtitleBusinessWidget();
            this.g1 = linkmicSubtitleBusinessWidget;
            ILinkMediaManager mediaManager = B1().LIZ();
            Intrinsics.checkNotNullParameter(mediaManager, "mediaManager");
            linkmicSubtitleBusinessWidget.c = mediaManager;
            LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget2 = this.g1;
            if (linkmicSubtitleBusinessWidget2 != null) {
                InterfaceC639450Ovs liveStream = gi();
                Intrinsics.checkNotNullParameter(liveStream, "liveStream");
                linkmicSubtitleBusinessWidget2.d = liveStream;
            }
            this.subWidgetManager.load(this.g1);
        }
    }

    private final void ij() {
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dataCenter.get("data_talk_room_admin_allowed_flag", (String) bool)).booleanValue()) {
            Boolean boolLIZ = LiveInfraPluginProperties.LINK_MIC_SUPPORT_ADMIN_OPERATE.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            TalkRoomLogUtils.LLIL("live_chat", boolLIZ.booleanValue());
            this.dataCenter.lambda$put$1("data_talk_room_admin_allowed_flag", bool);
        }
    }

    private final void mj() {
        this.dataCenter.lambda$put$1("data_multi_lick_dynamic_event_change", new C664430Pv4("linkmic", new C664440Pv5(9, 61, C297540Bef.LIZLLL(), 56), null, null, null, null, 96));
    }

    private final void zj() {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && ((IMiddlewarePageFilter) filter).isNeedOpenInvite()) {
            ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).dismissInvitePanel();
        }
    }

    @Override // X.C0CB6, X.InterfaceC645010PBo
    public List<Integer> A() {
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        ClientUIInfo clientUIInfoLIZ;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && (clientUIInfoLIZ = c312290C5wLJJIII.LIZ()) != null) {
            return clientUIInfoLIZ.getUiFeatureList();
        }
        return null;
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJJJJ() {
        super.LJJJJ();
        C0CBF c0cbf = this.I;
        if (c0cbf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbf = null;
        }
        c0cbf.getClass();
        C0C7H.LJIIJ().LJIILL(0);
        DataCenter dataCenter = c0cbf.e;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
        }
        RxBus.LIZJ().LIZ(new C0BYY(1));
    }

    public final int Mi() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (iLinkPlayerInfoBridgeS = linkUserInfoCenter.S(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), C0C58.LJIIL().LJFF)) != null) {
            return iLinkPlayerInfoBridgeS.getSilenceStatus();
        }
        return -1;
    }

    @Override // X.C0PQW
    public void finishAudioTalk() {
        if (this.f6800X != null) {
            C310290BzE.LJIILL(this.Q, "link_icon");
        }
        this.dataCenter.lambda$put$1("data_audio_talk_dot_with_number_show", "");
        C0CBF c0cbf = this.I;
        if (c0cbf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbf = null;
        }
        c0cbf.g.r1().LIZLLL("stop_normally");
        ij();
    }

    private final void cj() {
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null) {
            C314040CCp c314040CCp = new SSettingKey<MultiLinkRecommendRoomOptConfig>() { // from class: X.0CCp
                {
                    new MultiLinkRecommendRoomOptConfig();
                    new MultiLinkRecommendRoomOptConfig();
                }
            };
            if (c314040CCp.getValue().getApplyWaitingDialogLynxOpt() || c314040CCp.getValue().getFastMatchRecommendRoomOpt() || C295700Bbh.LIZIZ()) {
                if (!C0C6S.LIZIZ()) {
                    SceneType sceneType = SceneType.SCENE_KTV;
                    ViewGroup containerView = this.containerView;
                    Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
                    c0c5oLJ.LIZIZ(this, sceneType, containerView);
                }
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                c0c5oLJ.LIZJ(dataCenter);
            }
        }
    }

    private final void tj() {
        int i;
        int i2;
        InterfaceC312270C5u value;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII;
        if (getRoomContext() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value2.LJJIII()) != null) {
            i = c312290C5wLJJIII.LIZ;
            i2 = c312290C5wLJJIII.LIZIZ;
            List<Integer> list = c312290C5wLJJIII.LIZJ;
            if (list != null) {
                arrayList.addAll(list);
            }
        } else {
            i = 0;
            i2 = 0;
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ2 != null && (value = interfaceC1702406epLJJ2.getValue()) != null) {
            value.LIZLLL(new C312290C5w(i, i2, arrayList, false, false, null, 32));
        }
    }

    public final String Li() {
        Object obj;
        ILiveLogFilter filter;
        Map<String, String> map;
        String str;
        Map<String, String> map2;
        DataCenter dataCenter = this.dataCenter;
        String str2 = null;
        if (dataCenter != null) {
            obj = dataCenter.get("data_voice_chat_room_shoot_way", "null");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, "direct_shoot")) {
            ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter2 != null && (map2 = filter2.getMap()) != null) {
                str2 = map2.get("enter_from_merge");
            }
            if (Intrinsics.areEqual(str2, "chorus_page") && (filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class)) != null && (map = filter.getMap()) != null && (str = map.get("enter_from_merge")) != null) {
                return str;
            }
        }
        return "";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        C0C8Q c0c8qAi;
        InterfaceC1450060njF interfaceC1450060njFBroadcastFloatWindowManager;
        this.T = false;
        C0CBI c0cbi = this.K;
        if (c0cbi != null) {
            c0cbi.onPause();
        }
        if (C0Q6W.LJFF()) {
            Ni().LJFF();
        }
        C0WAJ c0waj = C1566205xx.LIZ;
        if (((IMiddlewareBroadcastService) c0waj.LIZIZ(IMiddlewareBroadcastService.class)).broadcastFloatWindowManager() != null && (interfaceC1450060njFBroadcastFloatWindowManager = ((IMiddlewareBroadcastService) c0waj.LIZIZ(IMiddlewareBroadcastService.class)).broadcastFloatWindowManager()) != null && interfaceC1450060njFBroadcastFloatWindowManager.LIZIZ(getMRoom())) {
            this.U = true;
            super.onPause();
            ALogger.i("RealTimeChorusAnchorWidget", "anchor onPause interceptByBroadcastFloatWindow");
            return;
        }
        this.U = false;
        if (isEngineOn() && gi() != null) {
            if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).enableCaptureAudioOnBackground(true)) {
                qe(true, "onPause");
                VoiceChatMuteManager voiceChatMuteManager = this.f6798J;
                VoiceChatMuteManager voiceChatMuteManager2 = null;
                if (voiceChatMuteManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                    voiceChatMuteManager = null;
                }
                if (voiceChatMuteManager.LJIILJJIL() == 0) {
                    LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = Ch();
                    String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                    Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                    linkUserInfoCenterV2Ch.LJJIZ(3, currentUserIdStr, C0C58.LJIIL().LJFF);
                    VoiceChatMuteManager voiceChatMuteManager3 = this.f6798J;
                    if (voiceChatMuteManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                    } else {
                        voiceChatMuteManager2 = voiceChatMuteManager3;
                    }
                    voiceChatMuteManager2.LJIIJ("onPause");
                }
                if (ai() != null && (c0c8qAi = ai()) != null) {
                    c0c8qAi.pause();
                }
            } else {
                C0CB7.LJJJJ();
            }
        }
        Ch().onEnterBackground();
        super.onPause();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        C0C8Q c0c8qAi;
        super.onResume();
        this.T = true;
        C0CBI c0cbi = this.K;
        if (c0cbi != null) {
            c0cbi.onResume();
        }
        if (this.U) {
            ALogger.i("RealTimeChorusAnchorWidget", "anchor onResume interceptByBroadcastFloatWindow");
            return;
        }
        WeakHandler weakHandler = this.N;
        VoiceChatMuteManager voiceChatMuteManager = null;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
        if (C0Q6W.LJFF()) {
            Ni().LJI();
        }
        if (isEngineOn() && gi() != null) {
            if (ai() != null && (c0c8qAi = ai()) != null) {
                c0c8qAi.resume();
            }
            if ((!C0Q6W.LJFF() || !Ni().LJIILL) && Mi() == 3) {
                VoiceChatMuteManager voiceChatMuteManager2 = this.f6798J;
                if (voiceChatMuteManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                } else {
                    voiceChatMuteManager = voiceChatMuteManager2;
                }
                voiceChatMuteManager.LJIIJJI("onResume");
            }
            C0CBI c0cbi2 = this.K;
            if (c0cbi2 != null) {
                c0cbi2.LLILLJJLI(false, "onResume");
            }
        }
        C0CBI c0cbi3 = this.K;
        if (c0cbi3 != null) {
            c0cbi3.LIZJ(C0PP1.LJ(LJLLILLLL()));
        }
        Ch().onEnterForeground();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        boolean z;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa;
        Disposable disposable;
        C310290BzE c310290BzE;
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.L;
        if (realTimeChorusMainViewWidget != null) {
            realTimeChorusMainViewWidget.O10();
        }
        Ii();
        Hi();
        Ki();
        this.u1.LIZIZ();
        LinkSecurityManager.LIZJ = null;
        LinkSecurityManager.LIZLLL = null;
        BlackFrameManager blackFrameManagerBi = bi();
        if (blackFrameManagerBi != null) {
            blackFrameManagerBi.LIZIZ();
        }
        InteractAnimationController interactAnimationController = this.V;
        if (interactAnimationController != null) {
            interactAnimationController.LJIIJJI();
        }
        C644470P9m c644470P9m = C644470P9m.LIZ;
        C644470P9m.LIZLLL("talkroom destroy");
        if (C0Q6W.LJFF()) {
            Ni().LJ();
        }
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        dataCenter.lambda$put$1("data_self_is_silenced", bool);
        this.dataCenter.lambda$put$1("cmd_interact_real_time_chorus", new RealTimeChorusAudioEvent(false));
        this.dataCenter.removeObserver(this);
        if (getMRoom().getLinkInitResult() != null) {
            z = true;
        } else {
            z = false;
        }
        if (isKtvOn() && (c310290BzE = this.f6800X) != null) {
            c310290BzE.LJI(this.P, z);
        }
        C310290BzE c310290BzE2 = this.f6800X;
        if (c310290BzE2 != null) {
            c310290BzE2.LJIIIZ(null, null, C295180Bar.LIZJ(9, 61), null, "layout_type_close", null);
        }
        C310290BzE c310290BzE3 = this.f6800X;
        if (c310290BzE3 != null) {
            c310290BzE3.LJIIJJI(this.P, this.Q, Integer.valueOf(this.R), z, 0L, false, getMRoom().getCircleInfo(), C295180Bar.LIZJ(9, 61), null);
        }
        zj();
        C0C58.LJIIL().LJIILIIL(bool);
        C0CBF c0cbf = this.I;
        if (c0cbf != null) {
            c0cbf.detachView();
        }
        VoiceChatMuteManager voiceChatMuteManager = this.f6798J;
        if (voiceChatMuteManager != null) {
            voiceChatMuteManager.LJIILIIL();
        }
        if (Mh()) {
            Ch().B(this.P1);
            if (C0Q6W.LJLJJI().LJIIL()) {
                Ch().I();
            } else {
                Ch().detach();
            }
        }
        this.W.LIZIZ(8);
        C1673506aA.LJFF().LJFF(this.W, ToolbarButton.INTERACTION_ROOM);
        if (C292570BSa.LIZ() != null) {
            C292570BSa.LIZ().sh();
        }
        if (getCompositeDisposable() != null && !getCompositeDisposable().isDisposed()) {
            getCompositeDisposable().dispose();
        }
        C0CF7 c0cf7Oi = oi();
        if (c0cf7Oi != null) {
            c0cf7Oi.LIZIZ();
        }
        Disposable disposable2 = this.H0;
        if (disposable2 != null) {
            Intrinsics.checkNotNull(disposable2);
            if (!disposable2.isDisposed() && (disposable = this.H0) != null) {
                disposable.dispose();
            }
        }
        ij();
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1162204ZtKa = c0c62LJI.Ka()) != null) {
            interfaceC1162204ZtKa.setValue(bool);
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.kh();
        }
        pj(Ri(), false);
        Dj();
        super.onDestroy();
        C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
        if (c0c62LJI2 != null && (interfaceC1702406epLJIJ = c0c62LJI2.LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
            value.al1();
        }
        C0CKM.LJFF.LJIIJJI();
        LJLLL(C306860Bth.LIZIZ, null);
        C311230C1u.LIZ();
        C0CBI c0cbi = this.K;
        if (c0cbi != null) {
            c0cbi.LIZJ(false);
        }
        String duration = String.valueOf((System.currentTimeMillis() - this.G) / 1000);
        String str = this.F;
        Intrinsics.checkNotNullParameter(duration, "duration");
        HashMap map = new HashMap();
        map.put("duration", duration);
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            if (str == null) {
                str = "";
            }
            map.put("source", str);
        }
        map.put("order_limit", C648850PQi.LJFF(C648850PQi.LIZJ));
        map.put("join_limit", C648850PQi.LJFF(C648850PQi.LIZLLL));
        map.put("stage_level", C648850PQi.LJI());
        map.put("function_type2", "chorus");
        map.put("function_type", "chorus");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_chorus_over", map, IRoom.class, C274780Aj3.class);
        this.G = 0L;
        this.x1 = null;
        this.L = null;
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        long roomId;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        C300230Bj0 c300230Bj0;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        C0C62 c0c62LJFF;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ALJIJI;
        InterfaceC312270C5u value2;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe2;
        C0Q7B themeManager;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value3;
        InterfaceC312270C5u value4;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value5;
        C312290C5w c312290C5wLJJIII;
        C0CBI anchorRtcManager;
        C0CDS c0cdsLJJIII;
        DataCenter dataCenter;
        IKtvService iKtvService;
        super.onCreate();
        if (((Boolean) KtvSettingHelper.LJIJJLI.getValue()).booleanValue() && (iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class)) != null) {
            iKtvService.removeKtvComponent();
        }
        Vi();
        this.u1.LIZJ();
        this.H = C311230C1u.LIZIZ(this);
        C0C58.LJIIL().LJJIII = 9;
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        this.V = new InteractAnimationController(dataCenter2);
        C0CKO c0cko = (C0CKO) C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(255)).getFirst();
        c0cko.Zk1().LIZLLL(this.V);
        C183Q.LIZ(C0CKO.class, c0cko);
        Pair pairLIZ = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(256));
        RealTimeChorusAnchorDataContext realTimeChorusAnchorDataContext = (RealTimeChorusAnchorDataContext) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        int i = 0;
        ((InterfaceC1702506eq) realTimeChorusAnchorDataContext.b.LIZ(realTimeChorusAnchorDataContext, RealTimeChorusAnchorDataContext.c[0])).LIZLLL(this);
        C183Q.LIZ("real_time_chorus_anchor_context", realTimeChorusAnchorDataContext);
        getCompositeDisposable().add(disposable);
        Pair pairLIZ2 = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(257));
        RealTimeChorusGlobalDataContext realTimeChorusGlobalDataContext = (RealTimeChorusGlobalDataContext) pairLIZ2.getFirst();
        Disposable disposable2 = (Disposable) pairLIZ2.getSecond();
        ((InterfaceC1702506eq) realTimeChorusGlobalDataContext.b.LIZ(realTimeChorusGlobalDataContext, RealTimeChorusGlobalDataContext.e[0])).LIZLLL(this);
        C183Q.LIZ("real_time_chorus_admin_context", realTimeChorusGlobalDataContext);
        getCompositeDisposable().add(disposable2);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.P = jElapsedRealtime;
        this.dataCenter.lambda$put$1("data_room_audio_chat_anchor_uilayout_start_time", Long.valueOf(jElapsedRealtime));
        Ch().LIZIZ();
        enableSubWidgetManager();
        hj();
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidgetGi = Gi();
        this.L = realTimeChorusMainViewWidgetGi;
        InteractAnimationController interactAnimationController = this.V;
        if (interactAnimationController != null) {
            Intrinsics.checkNotNull(realTimeChorusMainViewWidgetGi);
            interactAnimationController.LJI(realTimeChorusMainViewWidgetGi);
        }
        bj();
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(getMRoom());
        Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.IRoom");
        this.I = new C0CBF((IRoom) flexOriginInstance, this.dataCenter, C309360Bxj.LJI(this), Eh());
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "RealTimeChorusAnchorWidget_onCreate_mHandler");
        this.N = weakHandler;
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        this.f6800X = new C310290BzE(C309360Bxj.LJIIJJI(this), dataCenter3);
        cj();
        fj();
        dj();
        gj();
        IRoom mRoom = getMRoom();
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = Ch();
        DataCenter dataCenter4 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
        VoiceChatMuteManager voiceChatMuteManager = new VoiceChatMuteManager(mRoom, true, linkUserInfoCenterV2Ch, dataCenter4, this, this);
        this.f6798J = voiceChatMuteManager;
        voiceChatMuteManager.LJIIIZ();
        DataCenter dataCenter5 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter5, "dataCenter");
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch2 = Ch();
        VoiceChatMuteManager voiceChatMuteManager2 = this.f6798J;
        if (voiceChatMuteManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
            voiceChatMuteManager2 = null;
        }
        this.f6801Y = new MuteStateChecker(dataCenter5, linkUserInfoCenterV2Ch2, voiceChatMuteManager2);
        C0CBF c0cbf = this.I;
        if (c0cbf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbf = null;
        }
        c0cbf.attachView(this);
        si(((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).createLinkInRoomView(gi(), this.context, 0));
        ILinkMediaManager iLinkMediaManagerLIZ = B1().LIZ();
        InterfaceC316240CLb interfaceC316240CLb = (InterfaceC316240CLb) ai();
        Intrinsics.checkNotNull(interfaceC316240CLb);
        iLinkMediaManagerLIZ.LLJIJIL(interfaceC316240CLb, "RealTimeChorusAnchorWidget setLiveClient");
        C1673506aA.LJFF().LJFF(this.W, ToolbarButton.INTERACTION_ROOM);
        this.W.LIZIZ(8);
        if (C309360Bxj.LIZLLL() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_show_hide_scene_btn", Boolean.TRUE);
        }
        if (C0Q6W.LJFF() && (getContext() instanceof FragmentActivity)) {
            C2269111Dkw c2269111DkwNi = Ni();
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c2269111DkwNi.LJIIIIZZ((FragmentActivity) context);
        }
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1702406epLJJ2 = c0c62LJI.LJJ()) != null && (value5 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII = value5.LJJIII()) != null && (anchorRtcManager = getAnchorRtcManager()) != null && (c0cdsLJJIII = anchorRtcManager.LJJIII()) != null) {
            c0cdsLJJIII.LIZ(c312290C5wLJJIII);
        }
        C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
        if (c0c62LJI2 != null && (interfaceC1702406epLJJ = c0c62LJI2.LJJ()) != null && interfaceC1702406epLJJ.getValue() != null) {
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ3 = c0c62LJI2.LJJ();
            if (interfaceC1702406epLJJ3 != null) {
                value3 = interfaceC1702406epLJJ3.getValue();
            } else {
                value3 = null;
            }
            Intrinsics.checkNotNull(value3);
            value3.LJJIII();
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ4 = c0c62LJI2.LJJ();
            if (interfaceC1702406epLJJ4 != null) {
                value4 = interfaceC1702406epLJJ4.getValue();
            } else {
                value4 = null;
            }
            Intrinsics.checkNotNull(value4);
            value4.LJJIII();
        }
        this.dataCenter.observe("cmd_open_interact_manage_dialog_by_anchor", this);
        this.dataCenter.observe("cmd_audio_talk_invite", this);
        this.dataCenter.observeForever("data_interact_anchor_param_change", this);
        this.dataCenter.observe("data_room_audio_chat_anchor_uilayout_switch_time", this);
        this.dataCenter.observe("cmd_auto_join_channel", this);
        this.dataCenter.observe("cmd_video_talk_guest_battle_open_panel", this);
        this.dataCenter.observe("cmd_operate_interact_media", this);
        this.dataCenter.lambda$put$1("cmd_interact_real_time_chorus", new RealTimeChorusAudioEvent(true));
        Ch().K(this.P1);
        sj(LiveEvent.class, new AConsumerS94S0100000_6(this, 377));
        sj(C1483580obJ.class, new AConsumerS94S0100000_6(this, 378));
        sj(C0CCC.class, new AConsumerS94S0100000_6(this, 379));
        sj(C02IB.class, new AConsumerS94S0100000_6(this, 380));
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        observableCompat.getClass();
        this.H0 = ObservableCompat.LIZ(1L, 1L, timeUnit).subscribe(new AConsumerS94S0100000_6(this, 381));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (themeManager = iInteractService.getThemeManager(true)) != null) {
            themeManager.LJIILIIL(100, this, new AObjectS146S0100000_6(this, 101));
            IVoiceLiveTheme voiceLiveTheme = getMRoom().getVoiceLiveTheme();
            if (voiceLiveTheme != null) {
                themeManager.LIZJ(voiceLiveTheme, 100);
            }
        }
        if (c0c62LJI2 != null) {
            Disposable disposableObserverCurrentIsSinger = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).observerCurrentIsSinger(null, false, new AConsumerS94S0100000_6(this, 374));
            if (disposableObserverCurrentIsSinger != null) {
                RxUtilKt.LIZIZ(disposableObserverCurrentIsSinger, getCompositeDisposable());
            }
            InterfaceC1616790s4A<KtvSingerChangedEvent> interfaceC1616790s4AKtvComponentSingerChangedEvent = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).ktvComponentSingerChangedEvent();
            if (interfaceC1616790s4AKtvComponentSingerChangedEvent != null) {
                getCompositeDisposable().add(interfaceC1616790s4AKtvComponentSingerChangedEvent.onEvent().subscribe(new AConsumerS94S0100000_6(this, 375)));
            }
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ5 = c0c62LJI2.LJJ();
            if (interfaceC1702406epLJJ5 != null && (value2 = interfaceC1702406epLJJ5.getValue()) != null && (behaviorSubjectLJJIIJ = value2.LJJIIJ()) != null && (disposableSubscribe2 = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 621), 382))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, getCompositeDisposable());
            }
        }
        ej();
        InterfaceC1162204Zt<Boolean> hasBgm = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getHasBgm();
        if (hasBgm != null) {
            getCompositeDisposable().add(hasBgm.onValueChanged().subscribe(new AConsumerS94S0100000_6(this, 376)));
        }
        Observable<C12M5<IInteractEntranceResponse>> observableFetchInteractEntrances = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).fetchInteractEntrances(getMRoom().getRoomId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableFetchInteractEntrances.compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 622), 382), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(106), 382));
        if (C0Q6W.LLIIL() && (c0c62LJFF = C309360Bxj.LJFF()) != null && (interfaceC1616790s4ALJIJI = c0c62LJFF.LJIJI()) != null) {
            getCompositeDisposable().add(RxUtilKt.LJIIJ(interfaceC1616790s4ALJIJI.onEvent(), "RealTimeChorusAnchorWidget", new ALambdaS890S0100000_6(this, 623)));
        }
        C0CBY.c.getClass();
        C0CBY c0cbyLIZ = C313910CCc.LIZ();
        if (c0cbyLIZ != null && (interfaceC1162204ZtAl1 = c0cbyLIZ.al1()) != null && (observableOnValueChanged = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 624), 382))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, getCompositeDisposable());
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null && (c300230Bj0 = (C300230Bj0) dataCenter6.get("data_gift_message_board_linkmic_event", (String) new C300230Bj0(i))) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(c300230Bj0.LIZ)) {
            RxBus.LIZJ().LIZ(c300230Bj0);
            this.dataCenter.lambda$put$1("data_gift_message_board_linkmic_event", null);
        }
        C0CKM c0ckm = C0CKM.LJFF;
        c0ckm.LJIIIZ();
        c0ckm.LJIIJ(this.dataCenter);
        C0CF7 c0cf7Oi = oi();
        if (c0cf7Oi != null) {
            c0cf7Oi.LIZ(getMRoom().getRoomId());
        }
        DataCenter dataCenter7 = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dataCenter7.get("data_audio_chat_continue_linkmic_update_send_gift_status", (String) bool)).booleanValue()) {
            C292570BSa.LIZ().Ug();
            this.dataCenter.lambda$put$1("data_audio_chat_continue_linkmic_update_send_gift_status", bool);
        }
        ti(new BlackFrameManager(getMRoom(), this.dataCenter, getLinkUserInfoCenter()));
        BlackFrameManager blackFrameManagerBi = bi();
        if (blackFrameManagerBi != null) {
            blackFrameManagerBi.LIZ();
        }
        Ui();
        RxBus.LIZJ().LIZ(new C0CCX());
        Ref.LongRef longRef = new Ref.LongRef();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
        if (interfaceC1591810rPsLJIIJJI != null && (room = interfaceC1591810rPsLJIIJJI.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        longRef.element = roomId;
        RxUtilKt.LIZIZ(((RealTimeChorusApi) LiveClient.get().getService(RealTimeChorusApi.class)).getChorusSetting(longRef.element).compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS478S0200000_5(this, longRef, 43), 382), new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 206), 382)), getCompositeDisposable());
        this.G = System.currentTimeMillis();
    }

    public final void onEvent(C1483580obJ c1483580obJ) {
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.L;
    }

    @Override // X.C0CF1
    public void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv) {
        ui(interfaceC313580CAv);
    }

    @Override // X.C0CF1
    public void setPermitCallback(C0C95 c0c95) {
        wi(c0c95);
    }

    public final void xj(KtvSingerChangedEvent ktvSingerChangedEvent) {
        C0CBI c0cbi = this.K;
        if (c0cbi != null) {
            c0cbi.LIZLLL();
        }
    }

    private final void Aj(C312290C5w c312290C5w) {
        if (C310600Bzj.LIZIZ(c312290C5w.LIZ, c312290C5w.LIZIZ)) {
            bj();
        }
    }

    private final void uj(RealTimeChorusMainViewWidget realTimeChorusMainViewWidget) {
        C296210BcW c296210BcWQi = Qi();
        if (c296210BcWQi != null && realTimeChorusMainViewWidget != null) {
            realTimeChorusMainViewWidget.Vh(c296210BcWQi);
        }
    }

    @Override // X.C0PQW
    public void G(C0CL2 c0cl2) {
        C0CBI c0cbi;
        if (c0cl2 != null && (c0cbi = this.K) != null) {
            c0cbi.LJIILJJIL(c0cl2);
        }
    }

    public void LLFFF(boolean z) {
        InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI;
        C0CBI c0cbi = this.K;
        if (c0cbi != null && (interfaceC313450CAiLJJIJIIJI = c0cbi.LJJIJIIJI()) != null) {
            interfaceC313450CAiLJJIJIIJI.LJJIJ();
        }
    }

    @Override // X.C0PQW
    public void LLJJL(C0CL2 c0cl2) {
        C0CBI c0cbi;
        if (c0cl2 != null && (c0cbi = this.K) != null) {
            c0cbi.LJJLJ(c0cl2);
        }
    }

    @Override // X.InterfaceC314230CDi
    public void Z4(ILinkPlayerInfoBridge info) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        Fj(info);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        isViewValid();
    }

    @Override // X.C0CB6
    public int li(String str) {
        if (str == null || this.L == null) {
            return -1;
        }
        return 0;
    }

    @Override // X.C0CB6, X.InterfaceC645010PBo
    public String y(String str) {
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = Ch();
        if (str == null) {
            str = "";
        }
        return linkUserInfoCenterV2Ch.y(str);
    }

    private final boolean Zi(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String idString;
        IBaseUser user;
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        return Intrinsics.areEqual(idString, LinkPanelUtilKt.LJJIJIL());
    }

    @Override // X.C0CF1
    public void LJJJJL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        B1().LIZ().LJJJJL(reason);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LLLILZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWarn: ");
        sb.append(str);
        ALogger.w("RealTimeChorusAnchorWidget", StringBuilderCache.release(sb));
    }

    public void accept(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJJIJLIJ(user);
        }
    }

    @Override // X.C0CF1
    public void kickOut(IBaseUser targetUser) {
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJFF(targetUser, "anchor_stop_normal");
        }
    }

    public final void onEvent(C0CCC c0ccc) {
        if (c0ccc != null && c0ccc.LIZ != null) {
            this.V1 = c0ccc.LIZIZ;
            this.dataCenter.lambda$put$1("cmd_audio_talk_invite", c0ccc.LIZ);
        }
    }

    public void vj(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C0CBF c0cbf = this.I;
        if (c0cbf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbf = null;
        }
        c0cbf.g.r1().LIZ(uid);
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.InterfaceC316450CLw
    public void LJL(C641020OyP c641020OyP) {
        super.LJL(c641020OyP);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateConfig  ");
        sb.append(c641020OyP);
        C0AZG.LIZ("RealTimeChorusAnchorWidget", StringBuilderCache.release(sb));
        if (c641020OyP != null) {
            C0PAL c0pal = this.L1;
            c0pal.getClass();
            c0pal.LIZ = c641020OyP;
        }
    }

    public void uf(int i) {
        if (this.P0 != null) {
            ChatMatchWidget.q = "live_end";
            new C302750Bn4(getMRoom()).LIZLLL(0, false);
            ChatMatchWidget chatMatchWidget = this.P0;
            if (chatMatchWidget != null) {
                chatMatchWidget.Kg(null, true, "live_end", Boolean.FALSE);
            }
        }
    }

    private final boolean Bj(String str) {
        int i;
        if (TextUtils.equals(str, "ktv")) {
            i = R.string.__res_0x7f119d4a;
        } else {
            i = R.string.__res_0x7f119d4b;
        }
        String strLJJIII = C1621630sBy.LJJIII(i);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && ((IMiddlewarePageFilter) filter).isNeedOpenInvite()) {
            ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).showInvitePanel(this.context, getMRoom(), strLJJIII, "homepage_familiar", str);
            return true;
        }
        return false;
    }

    private final void Fj(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) throws JSONException {
        String idString;
        boolean zAudioMute;
        C0CBI c0cbi;
        LiveLinkCameraBackUpConfig liveLinkCameraBackUpConfigLIZJ = C0Q6Z.LIZJ();
        if (liveLinkCameraBackUpConfigLIZJ.supportMsgUpdateForAnchor() && iLinkPlayerInfoBridge.getUser() != null) {
            IBaseUser user = iLinkPlayerInfoBridge.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI()) && !iLinkPlayerInfoBridge.isBackground() && this.T) {
                if (gi().getLiveCore() != null) {
                    zAudioMute = gi().getLiveCore().audioMute();
                } else {
                    zAudioMute = false;
                }
                if (iLinkPlayerInfoBridge.getSilenceStatus() != 0) {
                    if (!zAudioMute) {
                        int i = this.Z + 1;
                        this.Z = i;
                        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
                        InteractLinkFullLinkMonitor.LJJ(i, null, Boolean.valueOf(zAudioMute), iLinkPlayerInfoBridge.getSilenceStatus(), iLinkPlayerInfoBridge.getLinkType());
                        if (this.Z >= liveLinkCameraBackUpConfigLIZJ.getMaxDiffCount() && (c0cbi = this.K) != null) {
                            c0cbi.LJJJ();
                            return;
                        }
                        return;
                    }
                    this.Z = 0;
                    return;
                }
                this.Z = 0;
            }
        }
    }

    private final void jj(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String idString;
        String str;
        String idString2;
        String ownerUserIdString = null;
        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null) {
            IBaseUser user = iLinkPlayerInfoBridge.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            IRoom mRoom = getMRoom();
            if (mRoom != null) {
                ownerUserIdString = mRoom.getOwnerUserIdString();
            }
            boolean zAreEqual = Intrinsics.areEqual(idString, ownerUserIdString);
            if (Zi(iLinkPlayerInfoBridge)) {
                str = "oneself";
            } else if (zAreEqual) {
                str = "anchor";
            } else {
                str = "audience";
            }
            IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
            if (user2 == null || (idString2 = user2.getIdString()) == null) {
                idString2 = "";
            }
            TalkRoomLogUtils.LIZLLL(ILinkPlayerInfoBridgeKt.getLinkMicPosTagType(iLinkPlayerInfoBridge), idString2, str);
        }
    }

    @Override // X.C0CF1
    public void invite(C313120C9b params) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZJ = 61;
        params.LJII = Integer.valueOf(AudienceInviteSource.REALTIME_CHORUS.getValue());
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = Ch();
        String strLIZIZ = params.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getUserId(...)");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJIIIIZZ = linkUserInfoCenterV2Ch.S(strLIZIZ, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invite, chorusGuestStatus: ");
        if (iLinkPlayerInfoBridgeLJIIIIZZ != null) {
            lValueOf = Long.valueOf(iLinkPlayerInfoBridgeLJIIIIZZ.getChorusGuestStatus());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ALogger.i("RealTimeChorusAnchorWidget", StringBuilderCache.release(sb));
        if (iLinkPlayerInfoBridgeLJIIIIZZ != null && iLinkPlayerInfoBridgeLJIIIIZZ.getChorusGuestStatus() == ChorusGuestStatus.STATUS_UNKNOWN.getValue()) {
            C311420C2n.c.getClass();
            InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
            if (interfaceC648780PQbLIZJ != null) {
                String strLIZIZ2 = params.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getUserId(...)");
                interfaceC648780PQbLIZJ.d4(ChorusGuestStatus.STATUS_NORMAL.getValue(), strLIZIZ2, null);
                return;
            }
            return;
        }
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 == null) {
            return;
        }
        interfaceC313210C9kR1.invite(params);
    }

    public final void oj(boolean z) {
        C0CBI c0cbi;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIsSingerChanged ");
        sb.append(z);
        sb.append(" mute=");
        VoiceChatMuteManager voiceChatMuteManager = this.f6798J;
        VoiceChatMuteManager voiceChatMuteManager2 = null;
        if (voiceChatMuteManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
            voiceChatMuteManager = null;
        }
        sb.append(voiceChatMuteManager.isMute());
        sb.append(" shouldRestore=");
        sb.append(pi());
        sb.append(" isResumed=");
        sb.append(this.T);
        sb.append("， isAnchorMute= ");
        sb.append(Xi());
        ALogger.i("RealTimeChorusAnchorWidget", StringBuilderCache.release(sb));
        if (z) {
            if (KtvUtilsKt.LJFF()) {
                zi(false);
            } else {
                boolean zIsAudienceSingEnableSwitchOn = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isAudienceSingEnableSwitchOn();
                VoiceChatMuteManager voiceChatMuteManager3 = this.f6798J;
                if (voiceChatMuteManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                } else {
                    voiceChatMuteManager2 = voiceChatMuteManager3;
                }
                if (voiceChatMuteManager2.isMute() && this.T && zIsAudienceSingEnableSwitchOn) {
                    ToastUtil.centerToast(R.string.__res_0x7f119f16);
                }
                if (!this.p1 && (c0cbi = this.K) != null) {
                    c0cbi.LJJJJLL("", false);
                }
            }
        } else {
            if (pi()) {
                VoiceChatMuteManager voiceChatMuteManager4 = this.f6798J;
                if (voiceChatMuteManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                } else {
                    voiceChatMuteManager2 = voiceChatMuteManager4;
                }
                voiceChatMuteManager2.LJIJ();
                if (!this.T) {
                    this.dataCenter.lambda$put$1("data_talk_room_capture_audio_notification_show_state", Boolean.FALSE);
                }
                zi(false);
            }
            C0CBI c0cbi2 = this.K;
            if (c0cbi2 != null) {
                c0cbi2.LJJJLZIJ("songEnd", false);
            }
        }
        C0CBI c0cbi3 = this.K;
        if (c0cbi3 != null) {
            c0cbi3.LIZLLL();
        }
    }

    @Override // X.C0CF1
    public void onSwitchSceneMessage(ILinkMicMessageBridge iLinkMicMessageBridge) {
        if (iLinkMicMessageBridge == null) {
            return;
        }
        long scene = iLinkMicMessageBridge.getScene();
        int uiLayout = iLinkMicMessageBridge.getUiLayout();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSwitchSceneMessage: msgScene = ");
        sb.append(scene);
        sb.append(", msgUILayout = ");
        sb.append(uiLayout);
        sb.append(", msgId = ");
        sb.append(iLinkMicMessageBridge.getMessageId());
        ALogger.i("RealTimeChorusAnchorWidget", StringBuilderCache.release(sb));
        SwitchSceneResponse switchSceneResponse = new SwitchSceneResponse();
        switchSceneResponse.scene = iLinkMicMessageBridge.getValidScene();
        switchSceneResponse.playModes = iLinkMicMessageBridge.getPlayModes();
        switchSceneResponse.uiLayout = iLinkMicMessageBridge.getUiLayout();
        switchSceneResponse.linkedUsers = iLinkMicMessageBridge.getLinkedListUsers();
        switchSceneResponse.version = iLinkMicMessageBridge.getVersion();
        switchSceneResponse.multiLiveCoreInfo = iLinkMicMessageBridge.getMultiLiveCoreInfo();
        switchSceneResponse.multiRtcInfo = iLinkMicMessageBridge.getMultiRtcInfo();
        switchSceneResponse.liveCoreExtInfo = iLinkMicMessageBridge.getLiveCoreExtInfo();
        switchSceneResponse.rtcExtInfo = iLinkMicMessageBridge.getRtcExtInfo();
        switchSceneResponse.linkerContentMap = iLinkMicMessageBridge.getLinkerContentMap();
        C2566809ux chorusCDNInfo = iLinkMicMessageBridge.getChorusCDNInfo();
        if (chorusCDNInfo != null) {
            C311420C2n.c.getClass();
            InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
            if (interfaceC648780PQbLIZJ != null) {
                interfaceC648780PQbLIZJ.setChorusCDNInfo(chorusCDNInfo);
            }
        }
        if (C0Q6W.LJLJLLL()) {
            C312360C6d.LJI(iLinkMicMessageBridge);
        }
        if (C292570BSa.LIZ() != null) {
            C292570BSa.LIZ().rh((int) iLinkMicMessageBridge.getScene(), iLinkMicMessageBridge.getUiLayout(), iLinkMicMessageBridge.getPlayModes());
        }
        B4(switchSceneResponse, "switchSceneMsg", "receive switch_scene msg");
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        InterfaceC313210C9k interfaceC313210C9kR1;
        Object idString;
        C0CBI c0cbi;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            boolean z = false;
            VoiceChatMuteManager voiceChatMuteManager = null;
            switch (key.hashCode()) {
                case -995894777:
                    if (!key.equals("cmd_open_interact_manage_dialog_by_anchor")) {
                        return;
                    }
                    if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isEnableTalkRoomEmoji()) {
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJIIIIZZ = Ch().S(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF);
                        if (iLinkPlayerInfoBridgeLJIIIIZZ != null) {
                            DataCenter dataCenter = this.dataCenter;
                            if (iLinkPlayerInfoBridgeLJIIIIZZ.getSilenceStatus() != 0) {
                                z = true;
                            }
                            dataCenter.lambda$put$1("data_self_is_silenced", Boolean.valueOf(z));
                        }
                        C0C2G c0c2g = new C0C2G();
                        Context context = this.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        c0c2g.LIZIZ(context);
                        DataCenter dataCenter2 = this.dataCenter;
                        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                        c0c2g.LIZJ(dataCenter2);
                        c0c2g.LIZJ = Boolean.TRUE;
                        c0c2g.LIZLLL = "seat";
                        c0c2g.LIZ().showDialog();
                        return;
                    }
                    Context context2 = this.context;
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    VoiceChatMuteManager voiceChatMuteManager2 = this.f6798J;
                    if (voiceChatMuteManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                    } else {
                        voiceChatMuteManager = voiceChatMuteManager2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new VoiceChatAnchorManageDialog(context2, voiceChatMuteManager));
                    return;
                case -861452840:
                    if (!key.equals("data_interact_anchor_param_change") || (c0cbi = this.K) == null) {
                        return;
                    }
                    String str = "";
                    String str2 = (String) kVData.getData("");
                    if (str2 != null) {
                        str = str2;
                    }
                    c0cbi.LJJLIIIJL(str);
                    return;
                case -846932146:
                    if (!key.equals("cmd_audio_talk_invite")) {
                        return;
                    }
                    IBaseUser iBaseUser = (IBaseUser) kVData.getData();
                    C313120C9b c313120C9b = new C313120C9b(getMRoom(), iBaseUser, -1);
                    if (this.V1 != null) {
                        c313120C9b.LJII = 3;
                    }
                    this.V1 = null;
                    invite(c313120C9b);
                    if (iBaseUser == null || (idString = iBaseUser.getIdString()) == null) {
                        idString = 0;
                    }
                    TalkRoomLogUtils.LJJIIJ(-1, "anchor", idString.toString(), "card");
                    return;
                case -844507419:
                    if (!key.equals("cmd_video_talk_guest_battle_open_panel")) {
                        return;
                    }
                    LJLLL(C306890Btk.LIZIZ, null);
                    return;
                case -581691918:
                    if (!key.equals("data_room_audio_chat_anchor_uilayout_switch_time")) {
                        return;
                    }
                    long jLongValue = 0;
                    Long l = (Long) kVData.getData(0L);
                    if (l != null) {
                        jLongValue = l.longValue();
                    }
                    if (jLongValue <= this.P) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update starttime : ");
                    sb.append(this.P);
                    sb.append("->");
                    sb.append(jLongValue);
                    ALogger.d("RealTimeChorusAnchorWidget", StringBuilderCache.release(sb));
                    this.P = jLongValue;
                    return;
                case -136837191:
                    if (!key.equals("cmd_auto_join_channel") || !C0Q6W.LJJIJIIJI() || (interfaceC313210C9kR1 = Eh().r1()) == null) {
                        return;
                    }
                    interfaceC313210C9kR1.LJJLIIIJILLIZJL();
                    return;
                case 1170977115:
                    if (!key.equals("cmd_operate_interact_media") || kVData.getData() == null || MediaOperation.Type.MIC != null) {
                        return;
                    }
                    int i = C314680CFb.LIZ;
                    throw null;
                default:
                    return;
            }
        }
    }

    private final void LJLLL(C0CAT c0cat, Object obj) {
        C307980BvV c307980BvV = this.H;
        if (c307980BvV != null) {
            c307980BvV.LJLLL(c0cat, obj);
        }
    }

    public void D2(String str, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJJIL(String str, long j) {
        Ch().getClass();
    }

    public void logKtvCameraOperation(String clickType, boolean z) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C310290BzE c310290BzE = this.f6800X;
        if (c310290BzE != null) {
            c310290BzE.LJFF(clickType, z);
        }
    }

    private final <T> void sj(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJJI(long j, Exception exc) {
        ToastUtil.centerToast(R.string.__res_0x7f11a2a0);
        C0CBF c0cbf = this.I;
        if (c0cbf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbf = null;
        }
        c0cbf.g.r1().LIZLLL("stop_on_rtc_error");
    }

    @Override // X.C0CD3
    public boolean LLILLL(int i, LinkMicGuideMessage.AnchorGuideInfo guideInfo) {
        Intrinsics.checkNotNullParameter(guideInfo, "guideInfo");
        if (Ch().LIZJ() >= i) {
            ALogger.d("RealTimeChorusAnchorWidget", "intercept guide since online count hits limit");
        }
        return false;
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.InterfaceC313240C9n
    public void N(IBaseUser user, List<? extends INoticeInfo> list) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.N(user, list);
        InterfaceC313580CAv interfaceC313580CAvCi = ci();
        if (interfaceC313580CAvCi != null) {
            interfaceC313580CAvCi.N(user, list);
        }
    }

    public void yj(long j, String taskId) {
        Client client;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        C0CBI c0cbi = this.K;
        if (c0cbi != null && (client = c0cbi.getClient()) != null) {
            client.LLLIL(taskId);
        }
    }

    @Override // X.C0PQW
    public void LLLLZLLIL(int i, LinkmicInfoWithRtcInfoData linkmicInfoWithRtcInfoData) {
        C0CBI c0cbi;
        C0CDS c0cdsLJJIII;
        String str;
        if (linkmicInfoWithRtcInfoData != null && (c0cbi = this.K) != null && (c0cdsLJJIII = c0cbi.LJJIII()) != null) {
            int i2 = linkmicInfoWithRtcInfoData.uiLayout;
            List<Integer> list = linkmicInfoWithRtcInfoData.playModes;
            AnchorLinkmicInfo anchorLinkmicInfo = linkmicInfoWithRtcInfoData.mainAnchorLinkmicInfo;
            if (anchorLinkmicInfo == null || (str = anchorLinkmicInfo.rtcExtInfo) == null) {
                str = "";
            }
            String liveCoreExtInfo = linkmicInfoWithRtcInfoData.liveCoreExtInfo;
            Intrinsics.checkNotNullExpressionValue(liveCoreExtInfo, "liveCoreExtInfo");
            c0cdsLJJIII.LIZ(new C0C7I(i, i2, list, true, str, liveCoreExtInfo, null, linkmicInfoWithRtcInfoData.clientUIInfo));
        }
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJJLIIIJILLIZJL();
        }
    }

    @Override // X.C0CF1
    public void accept(String idString, String secUid) {
        Intrinsics.checkNotNullParameter(idString, "idString");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        IBaseUser iBaseUser = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        iBaseUser.setIdString(idString);
        iBaseUser.setSecUid(secUid);
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJJIJLIJ(iBaseUser);
        }
    }

    public final void pj(C312290C5w c312290C5w, boolean z) {
        boolean z2;
        int i = this.Q;
        int i2 = this.R;
        int i3 = c312290C5w.LIZ;
        this.Q = i3;
        int i4 = c312290C5w.LIZIZ;
        this.R = i4;
        boolean z3 = true;
        if (i == i3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 != i4) {
            z3 = false;
        }
        if (z2 && z3) {
            return;
        }
        if (C310600Bzj.LIZIZ(i3, i4)) {
            Aj(c312290C5w);
        } else {
            Di(c312290C5w, i, i2);
        }
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.L;
        if (realTimeChorusMainViewWidget != null) {
            realTimeChorusMainViewWidget.Ih(c312290C5w, false);
        }
        Ci(c312290C5w, i, i2);
    }

    @Override // X.C0CDT
    public void qe(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (gi() != null) {
            if (z) {
                C0CBI c0cbi = this.K;
                if (c0cbi != null) {
                    c0cbi.LJLZ(reason);
                }
            } else {
                C0CBI c0cbi2 = this.K;
                if (c0cbi2 != null) {
                    c0cbi2.LL(reason);
                }
            }
            VoiceChatMuteManager voiceChatMuteManager = this.f6798J;
            if (voiceChatMuteManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                voiceChatMuteManager = null;
            }
            voiceChatMuteManager.o = System.currentTimeMillis();
        }
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        RadioStateCallback radioStateCallback = this.f6799O;
        if (radioStateCallback != null) {
            radioStateCallback.onSilenceStateChanged(strLJJJJZI, z);
        }
    }

    @Override // X.C0CB6, X.InterfaceC645010PBo
    public int LJJJJLI(List<C641740OzZ> list, Map<String, Integer> map) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        String str = C0C58.LJIIL().LJFF;
        String strLJFF = C309430Bxq.LJFF();
        String strY = y(strLJFF);
        for (C641740OzZ c641740OzZ : list) {
            c641740OzZ.LIZ(Boolean.FALSE);
            if (isKtvOn() && !TextUtils.isEmpty(strY)) {
                if (TextUtils.equals(strY, c641740OzZ.LIZIZ)) {
                    c641740OzZ.LIZ = 1;
                    c641740OzZ.LJFF = 1.0d;
                    c641740OzZ.LJI = 1.0d;
                    c641740OzZ.LIZJ = strLJFF;
                    c641740OzZ.LIZLLL = 0.0d;
                    c641740OzZ.LJ = 0.0d;
                    c641740OzZ.LJII = 0;
                } else {
                    c641740OzZ.LIZ = 2;
                    c641740OzZ.LJFF = 0.1d;
                    c641740OzZ.LJI = 0.1d;
                    c641740OzZ.LIZJ = Ef(c641740OzZ.LIZIZ);
                    c641740OzZ.LIZLLL = 1.0d;
                    c641740OzZ.LJ = 1.0d;
                    if (TextUtils.equals(str, c641740OzZ.LIZIZ)) {
                        c641740OzZ.LIZ = 1;
                    }
                }
            }
        }
        return 0;
    }

    public void nj(LinkerChangeMediaInfoContent info, int i) {
        String liveCoreExtInfo;
        C0CBI c0cbi;
        C0CBI c0cbi2;
        Intrinsics.checkNotNullParameter(info, "info");
        LinkmicMediaParam linkmicMediaParam = info.getLinkmicMediaParam();
        if (linkmicMediaParam != null && linkmicMediaParam.getLinkmicMediaType() == LinkmicMediaParam.TYPE_LINKMIC_STREAM_INFO && linkmicMediaParam.getLinkmicStreamInfo() != null) {
            LinkmicStreamInfo linkmicStreamInfo = linkmicMediaParam.getLinkmicStreamInfo();
            String rtcExtInfo = null;
            if (linkmicStreamInfo != null) {
                liveCoreExtInfo = linkmicStreamInfo.getLiveCoreExtInfo();
            } else {
                liveCoreExtInfo = null;
            }
            LinkmicStreamInfo linkmicStreamInfo2 = linkmicMediaParam.getLinkmicStreamInfo();
            if (linkmicStreamInfo2 != null) {
                rtcExtInfo = linkmicStreamInfo2.getRtcExtInfo();
            }
            if (liveCoreExtInfo != null && (c0cbi2 = this.K) != null) {
                c0cbi2.LJJLIIIIJ(liveCoreExtInfo);
            }
            if (rtcExtInfo != null && (c0cbi = this.K) != null) {
                c0cbi.LJIIIIZZ(rtcExtInfo);
            }
        }
    }

    @Override // X.C0CF1
    public void openEmojiDialog(String toUserId, String requestPage) {
        String idString;
        Object next;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        boolean z;
        String idString2;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI;
        InterfaceC1162204Zt<Integer> cleanMode;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        if (!isEngineOn() && (interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this)) != null && (cleanMode = interfaceC1591810rPsLJIIJJI.getCleanMode()) != null && cleanMode.getValue().intValue() == 2 && C0Q6W.LJJLIIIJLLLLLLLZ()) {
            ALogger.w("RealTimeChorusAnchorWidget", "rejected guest stub click for pure clean mode");
            return;
        }
        Iterator<T> it = Bh().LJJLJ().iterator();
        while (true) {
            idString = null;
            if (it.hasNext()) {
                next = it.next();
                IBaseUser user = ((C0CI6) next).LIZ.getUser();
                if (user != null) {
                    idString2 = user.getIdString();
                } else {
                    idString2 = null;
                }
                if (Intrinsics.areEqual(idString2, toUserId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0CI6 c0ci6 = (C0CI6) next;
        if (c0ci6 != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
            if (Intrinsics.areEqual(toUserId, getMRoom().getOwnerUserIdString())) {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_open_interact_manage_dialog_by_anchor", Boolean.TRUE);
                }
                jj(iLinkPlayerInfoBridge);
                return;
            }
            jj(iLinkPlayerInfoBridge);
            if (Zi(iLinkPlayerInfoBridge)) {
                IService service = ServiceManager.getService(IInteractService.class);
                Intrinsics.checkNotNull(service);
                if (((IInteractService) service).isEnableTalkRoomEmoji()) {
                    DataCenter dataCenter2 = this.dataCenter;
                    if (dataCenter2 != null) {
                        if (iLinkPlayerInfoBridge.getSilenceStatus() != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        dataCenter2.lambda$put$1("data_self_is_silenced", Boolean.valueOf(z));
                    }
                    if (C0C7H.LJIIJ().LJIIL()) {
                        C0C2G c0c2g = new C0C2G();
                        Context context = this.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        c0c2g.LIZIZ(context);
                        DataCenter dataCenter3 = this.dataCenter;
                        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
                        c0c2g.LIZJ(dataCenter3);
                        c0c2g.LIZJ = Boolean.TRUE;
                        c0c2g.LIZLLL = "seat";
                        InterfaceC310990C0w interfaceC310990C0wLIZ = c0c2g.LIZ();
                        this.H1 = interfaceC310990C0wLIZ;
                        interfaceC310990C0wLIZ.showDialog();
                        return;
                    }
                    if (C0C7H.LJIIJ().LJIIJJI()) {
                        RxBus rxBusLIZJ = RxBus.LIZJ();
                        UserProfileEvent userProfileEvent = new UserProfileEvent(iLinkPlayerInfoBridge.getUser());
                        userProfileEvent.setClickUserPosition("linked_audience_multiaudience");
                        userProfileEvent.setReportSource("audience_audio");
                        userProfileEvent.setReportType("data_card_linked_audience_mutiaudience");
                        userProfileEvent.setShowSendGift(true);
                        rxBusLIZJ.LIZ(userProfileEvent);
                        return;
                    }
                }
            }
            if (C309430Bxq.LJJJLIIL() && (isAnchor() || (!Zi(iLinkPlayerInfoBridge) && C0C7H.LJIIJ().LJIIL()))) {
                C0CDK c0cdk = this.C1;
                if ((c0cdk instanceof KtvRoomInteractEmojiPanel) && c0cdk != null && c0cdk.isDialogShowing()) {
                    return;
                }
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                DataCenter dataCenter4 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
                C310880C0l c310880C0l = new C310880C0l(context2, dataCenter4, (LinkPlayerInfo) iLinkPlayerInfoBridge);
                c310880C0l.LIZLLL = "seat";
                C0CDK c0cdkLIZ = c310880C0l.LIZ();
                this.C1 = c0cdkLIZ;
                c0cdkLIZ.showDialog();
                return;
            }
            boolean zLJIIL = C0C7H.LJIIJ().LJIIL();
            boolean zIsTalkRoomAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
            if (!isAnchor() && ((!zIsTalkRoomAdmin || (!zLJIIL && iLinkPlayerInfoBridge.isLinkRoomUser())) && !Zi(iLinkPlayerInfoBridge))) {
                IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
                if (user2 != null) {
                    idString = user2.getIdString();
                }
                if (!Intrinsics.areEqual(idString, LinkPanelUtilKt.LJJIJIL())) {
                    RxBus rxBusLIZJ2 = RxBus.LIZJ();
                    UserProfileEvent userProfileEvent2 = new UserProfileEvent(iLinkPlayerInfoBridge.getUser());
                    userProfileEvent2.setClickUserPosition("linked_audience_multiaudience");
                    userProfileEvent2.setReportSource("audience_audio");
                    userProfileEvent2.setReportType("data_card_linked_audience_mutiaudience");
                    userProfileEvent2.setShowSendGift(true);
                    rxBusLIZJ2.LIZ(userProfileEvent2);
                    return;
                }
                return;
            }
            LinkInRoomGuestManageDialog linkInRoomGuestManageDialog = new LinkInRoomGuestManageDialog(this.context, this.dataCenter, iLinkPlayerInfoBridge, isAnchor());
            linkInRoomGuestManageDialog.setParams("seat");
            this.y1 = linkInRoomGuestManageDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkInRoomGuestManageDialog);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJJIZ(String str, int i, int i2) {
        if (i > 64 && i2 > 64) {
            d1(str, i, i2, "remoteVideoSizeChanged");
        }
    }

    public void showInviteAndPermitDialog(boolean z, String requestPage, int i) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        showInviteAndPermitDialog(z, requestPage, i, "");
    }

    public void updateSelfMuteStatus(boolean z, boolean z2, C0CB2 c0cb2) {
        if (z) {
            muteManager().LJ("self_panel", c0cb2);
        } else {
            muteManager().LIZJ("self_panel", z2, c0cb2, true);
        }
    }

    private final void Di(C312290C5w c312290C5w, int i, int i2) {
        Aj(c312290C5w);
        if (i != 0) {
            if (C0Q6W.LJJIJIIJIL()) {
                this.dataCenter.lambda$put$1("data_voice_chat_room_shoot_way", "interact_panel");
            } else {
                this.dataCenter.lambda$put$1("data_voice_chat_room_shoot_way", "null");
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "switch_scene_api");
        C312360C6d.LIZJ(c312290C5w.LIZ, c312290C5w.LIZIZ, linkedHashMap);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Bdq] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0CBa] */
    public RealTimeChorusAnchorWidget(InterfaceC639450Ovs liveStream, RadioStateCallback radioStateCallback, boolean z) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        Intrinsics.checkNotNullExpressionValue(c0c58LJIIL, "inst(...)");
        super(liveStream, c0c58LJIIL);
        this.D = liveStream;
        this.E = z;
        this.F = "";
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 218));
        this.W = new C295560BbT();
        new HashMap(9);
        new HashMap();
        this.p1 = true;
        this.u1 = new C304670BqA();
        this.v1 = new ArrayList<>();
        C0PAL c0pal = new C0PAL();
        c0pal.LIZIZ = this;
        this.L1 = c0pal;
        yi(new C0CF7(gi()));
        this.f6799O = radioStateCallback;
        this.P1 = new C310000Byl() { // from class: X.0Bdq
            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIJ(List<? extends ILinkPlayerInfoBridge> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.a.v1.clear();
                this.a.v1.addAll(list);
                if (((Boolean) KtvSettingHelper.LJIILIIL.getValue()).booleanValue()) {
                    this.a.dataCenter.lambda$put$1("data_online_changed_list", new ArrayList(list));
                }
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                C312620C7d.LJ(copyOnWriteArrayList.size());
                if (copyOnWriteArrayList.size() > C0C58.LJIIL().LIZLLL) {
                    C0C58.LJIIL().LIZLLL = copyOnWriteArrayList.size();
                }
            }

            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIZILJ(List<ILinkPlayerInfoBridge> list, long j, IWaitingListUser iWaitingListUser) {
                String str = "";
                if (Lists.isEmpty(list)) {
                    this.a.dataCenter.lambda$put$1("data_audio_talk_dot_with_number_show", "");
                    return;
                }
                int size = ((ArrayList) this.a.Ch().C()).size();
                if (size <= 99) {
                    size += C294890BaO.LIZ();
                }
                String strValueOf = String.valueOf(size);
                if (size > 99) {
                    strValueOf = "99+";
                } else {
                    if (size > 0) {
                    }
                    this.a.dataCenter.lambda$put$1("data_audio_talk_dot_with_number_show", str);
                }
                str = strValueOf;
                this.a.dataCenter.lambda$put$1("data_audio_talk_dot_with_number_show", str);
            }
        };
        this.T1 = new InterfaceC2269091Dku() { // from class: X.0CBa
            @Override // X.InterfaceC2269091Dku
            public final /* synthetic */ void LIZIZ(boolean z2) {
            }

            @Override // X.InterfaceC2269091Dku
            public final void LIZ(boolean z2) {
                VoiceChatMuteManager voiceChatMuteManager = null;
                if (z2) {
                    this.LIZ.qe(true, "on particular page show");
                    VoiceChatMuteManager voiceChatMuteManager2 = this.LIZ.f6798J;
                    if (voiceChatMuteManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                        voiceChatMuteManager2 = null;
                    }
                    if (voiceChatMuteManager2.LJIILJJIL() == 0) {
                        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = this.LIZ.Ch();
                        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                        linkUserInfoCenterV2Ch.LJJIZ(3, currentUserIdStr, C0C58.LJIIL().LJFF);
                        VoiceChatMuteManager voiceChatMuteManager3 = this.LIZ.f6798J;
                        if (voiceChatMuteManager3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                        } else {
                            voiceChatMuteManager = voiceChatMuteManager3;
                        }
                        voiceChatMuteManager.LJIIJ("onPause");
                        return;
                    }
                    return;
                }
                if (this.LIZ.Mi() != 3) {
                    return;
                }
                VoiceChatMuteManager voiceChatMuteManager4 = this.LIZ.f6798J;
                if (voiceChatMuteManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                } else {
                    voiceChatMuteManager = voiceChatMuteManager4;
                }
                voiceChatMuteManager.LJIIJJI("on particular page close");
            }
        };
    }

    @Override // X.C0PQW
    public void Lf(long j, String taskId, String streamUrl) {
        String strW5;
        Client client;
        Client client2;
        C641020OyP config;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        C0CCD c0ccd = new C0CCD();
        c0ccd.LIZ = Config.MixStreamType.SERVER_MIX;
        c0ccd.LIZIZ = streamUrl;
        c0ccd.LIZJ = this.L1;
        C0CBI anchorRtcManager = getAnchorRtcManager();
        if (anchorRtcManager != null && (client2 = anchorRtcManager.getClient()) != null && (config = client2.getConfig()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPushChorusCDNStream updateConfig ");
            sb.append(c0ccd);
            C0AZG.LIZ("RealTimeChorusAnchorWidget", StringBuilderCache.release(sb));
            C0PAL c0pal = this.L1;
            c0pal.getClass();
            c0pal.LIZ = config;
        }
        C0PAL c0pal2 = this.L1;
        c0pal2.getClass();
        c0pal2.LIZJ = c0ccd;
        C641190Oyg c641190Oyg = c0ccd.LIZLLL;
        C311420C2n.c.getClass();
        InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
        if (interfaceC648780PQbLIZJ == null || (strW5 = interfaceC648780PQbLIZJ.W5()) == null) {
            strW5 = "";
        }
        c641190Oyg.LJII = strW5;
        C0CBI c0cbi = this.K;
        if (c0cbi != null && (client = c0cbi.getClient()) != null) {
            client.LLJZIJLIL(taskId, c0ccd);
        }
    }

    private final void Ci(C312290C5w c312290C5w, int i, int i2) {
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget;
        if (!C310600Bzj.LIZIZ(c312290C5w.LIZ, c312290C5w.LIZIZ)) {
            KtvContext.L1.getClass();
            C0PWP.LJI().i.LIZ = null;
            if (C310600Bzj.LIZIZ(i, i2) && (realTimeChorusMainViewWidget = this.L) != null) {
                realTimeChorusMainViewWidget.O10();
            }
        } else {
            RealTimeChorusMainViewWidget realTimeChorusMainViewWidget2 = this.L;
            if (realTimeChorusMainViewWidget2 != null) {
                realTimeChorusMainViewWidget2.Oe0();
            }
            mj();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.P = jElapsedRealtime;
        this.dataCenter.lambda$put$1("data_room_audio_chat_anchor_uilayout_start_time", Long.valueOf(jElapsedRealtime));
        if (C310600Bzj.LIZIZ(c312290C5w.LIZ, c312290C5w.LIZIZ)) {
            Ai(i, i2, this.Q, this.R, c312290C5w.LIZLLL);
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(LinkmicSceneData.class);
        C0CBI anchorRtcManager = getAnchorRtcManager();
        if (anchorRtcManager != null) {
            anchorRtcManager.LJJII(c312290C5w.LIZ, "RealTimeChorusAnchorWidget afterSwitchScene");
        }
        if (filter != null) {
            filter.setData(new LinkmicSceneData(this.Q));
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.Pg(ki(this.Q), true);
        }
    }

    private final void lj(int i, int i2, boolean z) {
        String str;
        String circleName;
        Integer numValueOf;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLIZJ;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLIZJ2;
        String str2;
        if (!z && !this.E) {
            HashMap map = new HashMap();
            if (i != 5) {
                if (i == 9) {
                    if (i2 == 61) {
                        map.put("function_type", "chorus");
                        map.put("function_type2", "chorus");
                    } else {
                        map.put("function_type", "ktv");
                        map.put("function_type2", "ktv");
                    }
                    if (C0C07.LLIIIILZ.LIZ().booleanValue()) {
                        str2 = "on";
                    } else {
                        str2 = "off";
                    }
                    map.put("is_camera_allow", str2);
                }
            } else {
                if (LinkMicPlayMode.isEqualOnVoice(getMRoom())) {
                    str = "party";
                } else {
                    str = "radio";
                }
                map.put("function_type", str);
            }
            ICircleInfo circleInfo = getMRoom().getCircleInfo();
            Integer numValueOf2 = null;
            if (circleInfo != null) {
                circleName = circleInfo.getCircleName();
            } else {
                circleName = null;
            }
            if (!TextUtils.isEmpty(circleName)) {
                map.put("circle_name", getMRoom().getCircleInfo().getCircleName());
            }
            String str3 = TalkRoomLogUtils.LJ;
            if (str3 != null) {
                map.put("source", str3);
            }
            if (C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
                map.put("is_invite_only", ProfileManager.VERSION);
            } else {
                map.put("is_invite_only", "0");
            }
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if ((filter instanceof IMiddlewarePageFilter) && filter != null && filter.getMap().containsKey("enter_from")) {
                if (TextUtils.equals(filter.getMap().get("enter_from"), "chat_match")) {
                    map.put("source", "chat_match");
                } else if (TextUtils.equals(filter.getMap().get("solo_ktv"), "solo_ktv")) {
                    map.put("source", "solo_ktv");
                }
            }
            map.put("shoot_way", "switch_layout");
            C0C62 c0c62LJI = C309360Bxj.LJI(this);
            if (c0c62LJI != null && (interfaceC1702406epLJJ2 = c0c62LJI.LJJ()) != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLIZJ2 = value2.LIZJ()) != null) {
                numValueOf = Integer.valueOf(c312290C5wLIZJ2.LIZ);
            } else {
                numValueOf = null;
            }
            C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
            if (c0c62LJI2 != null && (interfaceC1702406epLJJ = c0c62LJI2.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLIZJ = value.LIZJ()) != null) {
                numValueOf2 = Integer.valueOf(c312290C5wLIZJ.LIZIZ);
            }
            map.put("before_function", C297540Bef.LIZ(numValueOf, numValueOf2));
            if (this.f6800X != null) {
                C310290BzE.LIZJ(i, i2, map);
            }
        }
    }

    public final void B4(ISwitchSceneResponse iSwitchSceneResponse, String str, String str2) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHb;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value2;
        int scene = iSwitchSceneResponse.getScene();
        int uiLayout = iSwitchSceneResponse.getUiLayout();
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        boolean z = true;
        if (c0c62LJI != null && (interfaceC1702406epLJJ2 = c0c62LJI.LJJ()) != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && value2.LIZIZ(scene, uiLayout)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSwitchSceneMessage already same layout, current scene = ");
            sb.append(scene);
            sb.append(" layout = ");
            sb.append(uiLayout);
            ALogger.i("RealTimeChorusAnchorWidget", StringBuilderCache.release(sb));
            return;
        }
        InteractAnimationController interactAnimationController = this.V;
        if (interactAnimationController != null) {
            interactAnimationController.LJIIL();
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = getLinkUserInfoCenter();
        List<IAnchorLinkUserBridge> linkedUsers = iSwitchSceneResponse.getLinkedUsers();
        if (linkUserInfoCenter != null && linkedUsers != null) {
            linkUserInfoCenter.F(linkedUsers, iSwitchSceneResponse.getClientUiInfo(), iSwitchSceneResponse.getVersion(), str, iSwitchSceneResponse.getLinkerContentMap());
        }
        rj(iSwitchSceneResponse.getMultiLiveCoreInfo(), iSwitchSceneResponse.getMultiRtcInfo(), iSwitchSceneResponse.getLiveCoreExtInfo(), iSwitchSceneResponse.getRtcExtInfo());
        if (!C310600Bzj.LIZIZ(scene, uiLayout) && (realTimeChorusMainViewWidget = this.L) != null) {
            realTimeChorusMainViewWidget.O10();
        }
        C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
        if (c0c62LJI2 != null && (interfaceC1702406epLJJ = c0c62LJI2.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            int uiLayout2 = iSwitchSceneResponse.getUiLayout();
            List<Integer> playModes = iSwitchSceneResponse.getPlayModes();
            String rtcExtInfo = iSwitchSceneResponse.getRtcExtInfo();
            String str3 = "";
            if (rtcExtInfo == null) {
                rtcExtInfo = "";
            }
            String liveCoreExtInfo = iSwitchSceneResponse.getLiveCoreExtInfo();
            if (liveCoreExtInfo != null) {
                str3 = liveCoreExtInfo;
            }
            C0C7I c0c7i = new C0C7I(scene, uiLayout2, playModes, false, rtcExtInfo, str3, iSwitchSceneResponse.getMultiLiveCoreInfo(), iSwitchSceneResponse.getClientUiInfo());
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_room_audio_chat_ui_layout_before", Integer.valueOf(c0c7i.LIZIZ));
            }
            tj();
            value.LJ(c0c7i);
        }
        C0C62 c0c62LJI3 = C309360Bxj.LJI(this);
        if (c0c62LJI3 != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa = c0c62LJI3.Ka();
            if (interfaceC1162204ZtKa != null) {
                if (scene != 9 || uiLayout == 61) {
                    z = false;
                }
                interfaceC1162204ZtKa.setValue(Boolean.valueOf(z));
            }
            InterfaceC1162204Zt<KtvHostConfig> interfaceC1162204ZtLJFF = c0c62LJI3.LJFF();
            if (interfaceC1162204ZtLJFF != null) {
                interfaceC1162204ZtLJFF.setValue(new C0C2N(0, iSwitchSceneResponse.getMaxMcNum()));
            }
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
        if (interfaceC1591810rPsLJIIJJI != null && (interfaceC1162204ZtHb = interfaceC1591810rPsLJIIJJI.Hb()) != null) {
            interfaceC1162204ZtHb.setValue(Boolean.TRUE);
        }
    }

    private final void rj(IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge, IMultiRtcInfoBridge iMultiRtcInfoBridge, String str, String str2) {
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        c0c58LJIIL.LJIIZILJ = iMultiLiveCoreInfoBridge;
        c0c58LJIIL.LJIILIIL = iMultiRtcInfoBridge;
        c0c58LJIIL.LJIIJ = str2;
        c0c58LJIIL.LJIIL = str;
    }

    public void LLLLLLZZ(String interactId, boolean z, String reason, boolean z2) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C0CBI c0cbi = this.K;
        if (c0cbi != null) {
            c0cbi.LLLLLLZZ(interactId, z, reason, z2);
        }
    }

    public void showInviteAndPermitDialog(boolean z, String requestPage, int i, String taskName) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (!isViewValid()) {
            return;
        }
        if (!this.S) {
            this.dataCenter.lambda$put$1("data_task_name_when_open_invite_panel", taskName);
            C292570BSa.LIZ().hh(requestPage, i, 0, new ADListenerS699S0100000_6(this, 10));
            this.S = true;
        }
        if (z && this.f6800X != null) {
            C310290BzE.LIZLLL("anchor");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void Ti(int r10, int r11, int r12, int r13) {
        /*
            r9 = this;
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LIZ
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r11)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r13)
            r7 = 0
            r1 = 0
            r8 = r7
            boolean r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJII(r3, r4, r5, r6, r7, r8)
            if (r0 == 0) goto L1c
            return
        L1c:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r5 = 0
            java.lang.String r6 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJIILJJIL(r2, r0, r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            java.lang.String r4 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJIILJJIL(r2, r0, r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            java.lang.String r3 = X.C297540Bef.LJIIIIZZ(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            java.lang.String r2 = X.C297540Bef.LJIIIIZZ(r0)
            boolean r0 = com.ss.avframework.livestreamv2.utils.StringUtils.equalsIgnoreCase(r6, r4)
            if (r0 == 0) goto L5b
            if (r10 == 0) goto L73
            boolean r0 = com.ss.avframework.livestreamv2.utils.StringUtils.equalsIgnoreCase(r3, r2)
            if (r0 != 0) goto L5a
            X.0BzE r0 = r9.f6800X
            if (r0 == 0) goto L5a
            r0.LJII(r1, r2, r1, r1)
        L5a:
            return
        L5b:
            if (r10 == 0) goto L73
            r0 = 0
        L5e:
            X.0BzE r1 = r9.f6800X
            if (r1 == 0) goto L5a
            if (r0 != 0) goto L6e
            if (r3 == 0) goto L6e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r0 == 0) goto L6e
            java.lang.String r5 = "function_switch"
        L6e:
            r0 = 0
            r1.LJII(r4, r2, r5, r0)
            return
        L73:
            r0 = 1
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorWidget.Ti(int, int, int, int):void");
    }

    public void switchScene(int i, int i2, int i3, String str) {
        if (this.b2) {
            return;
        }
        this.b2 = true;
        if (getRoomContext() != null && getMRoom() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Disposable disposableSubscribe = ((LinkApi) LiveClient.get().getService(LinkApi.class)).switchScene(getMRoom().getId(), getMRoom().getId(), i, i2, i3, str).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(241), 36)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS0S1103100_6(this, i, i2, str, jCurrentTimeMillis, i3, 1), 382), new AConsumerS94S0100000_6((Function1) new ALambdaS1S1102100_6(this, i, i2, str, jCurrentTimeMillis, 3), 382));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            getCompositeDisposable().add(disposableSubscribe);
        }
    }

    private final void Ai(int i, int i2, int i3, int i4, boolean z) {
        Ti(i, i2, i3, i4);
        lj(i3, i4, z);
    }

    @Override // X.C0CF1
    public void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> data, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends RoomLinkerContent> map, String reason) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reason, "reason");
        qe(z, reason);
        VoiceChatMuteManager voiceChatMuteManager = this.f6798J;
        if (voiceChatMuteManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
            voiceChatMuteManager = null;
        }
        voiceChatMuteManager.LJIJI(z);
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = Ch();
        if (z) {
            str = "silence";
        } else {
            str = "unsilence";
        }
        linkUserInfoCenterV2Ch.F(data, clientUIInfo, j, str, map);
    }
}
