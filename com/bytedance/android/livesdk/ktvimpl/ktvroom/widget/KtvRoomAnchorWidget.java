package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.AbstractC658900Pm9;
import X.C02IB;
import X.C078W;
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
import X.C0CBG;
import X.C0CBI;
import X.C0CBZ;
import X.C0CCC;
import X.C0CCM;
import X.C0CCT;
import X.C0CCX;
import X.C0CD4;
import X.C0CDO;
import X.C0CDS;
import X.C0CDT;
import X.C0CF7;
import X.C0CFZ;
import X.C0CHZ;
import X.C0CID;
import X.C0CKM;
import X.C0CKO;
import X.C0CL3;
import X.C0PAR;
import X.C0PP1;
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
import X.C270180Abd;
import X.C274780Aj3;
import X.C292570BSa;
import X.C292850BTc;
import X.C295180Bar;
import X.C295560BbT;
import X.C295700Bbh;
import X.C296230BcY;
import X.C297040Bdr;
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
import X.C309330Bxg;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310000Byl;
import X.C310290BzE;
import X.C310440BzT;
import X.C310880C0l;
import X.C311230C1u;
import X.C312210C5o;
import X.C312290C5w;
import X.C312360C6d;
import X.C313120C9b;
import X.C641740OzZ;
import X.C644470P9m;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C665820PxJ;
import X.C668970Q5s;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1450060njF;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC2269091Dku;
import X.InterfaceC304590Bq2;
import X.InterfaceC307540Bun;
import X.InterfaceC312270C5u;
import X.InterfaceC313210C9k;
import X.InterfaceC313400CAd;
import X.InterfaceC313450CAi;
import X.InterfaceC313580CAv;
import X.InterfaceC313930CCe;
import X.InterfaceC314230CDi;
import X.InterfaceC639450Ovs;
import X.InterfaceC659200Pmd;
import X.InterfaceC671650QGa;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import Y.ADListenerS699S0100000_6;
import Y.AFunctionS440S0100000_6;
import Y.AObjectS146S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.linkbase.api.MediaOperation;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.BlackFrameManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.RTSVoiceWidget;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkmicStreamInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.live.liveinteract.plantform.spatial.SpatialAudioStrategyManager;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget;
import com.bytedance.android.live.liveinteract.videotalk.themecompetition.ThemedCompetitionWidget;
import com.bytedance.android.live.liveinteract.voicechat.MuteStateChecker;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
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
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IKTVLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.KTVLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.SwitchSceneResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LiveLinkCameraBackUpConfig;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvSingerChangedEvent;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.service.KtvAnchorDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.service.KtvRoomGlobalDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager;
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
import com.bytedance.android.livesdk.model.SpatialPosition;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkmicMediaParam;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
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
import io.reactivex.Single;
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
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS0S1103100_6;
import kotlin.jvm.internal.ALambdaS1S1102100_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class KtvRoomAnchorWidget extends C0CB6 implements C0CD4, WeakHandler.IHandler, Observer<KVData>, InterfaceC313930CCe, C0CDT, InterfaceC314230CDi {
    public final ArrayList<ILinkPlayerInfoBridge> C1;
    public final InterfaceC639450Ovs D;
    public final boolean E;
    public C307980BvV F;
    public C0CBG G;
    public VoiceChatMuteManager H;
    public Disposable H0;
    public final C292850BTc H1;
    public C0CBI I;

    /* renamed from: J, reason: collision with root package name */
    public KtvRoomContainerWidget f6767J;
    public int K;
    public final Lazy L;
    public final Map<String, Integer> L0;
    public final C297040Bdr L1;
    public WeakHandler M;
    public final RadioStateCallback N;

    /* renamed from: O, reason: collision with root package name */
    public long f6768O;
    public int P;
    public final Map<String, Integer> P0;
    public final C0CBZ P1;
    public int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public String T1;
    public InteractAnimationController U;
    public final C295560BbT V;
    public C2269111Dkw V0;
    public boolean V1;
    public KtvVideoManager W;

    /* renamed from: X, reason: collision with root package name */
    public C310290BzE f6769X;

    /* renamed from: Y, reason: collision with root package name */
    public MuteStateChecker f6770Y;
    public int Z;
    public ChatMatchWidget b1;
    public ThemedCompetitionWidget g1;
    public QuickInteractWidget p1;
    public LinkmicSubtitleBusinessWidget u1;
    public final boolean v1;
    public RTSVoiceWidget x1;
    public final C304670BqA y1;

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
        return 9;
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

    @Override // X.InterfaceC314030CCo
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

    public boolean Xi() {
        return true;
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // X.C0CB6, X.InterfaceC645010PBo
    public int a3() {
        return -1;
    }

    @Override // X.InterfaceC314030CCo
    public boolean canSilenceSelf() {
        return true;
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return 0;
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

    @Override // X.InterfaceC314030CCo
    public C0CCM cameraManager() {
        return this.W;
    }

    public int getCurrentScene() {
        return this.P;
    }

    @Override // X.InterfaceC314030CCo
    public InterfaceC671650QGa getInteractAnimationService() {
        return this.U;
    }

    @Override // X.InterfaceC314030CCo
    public InterfaceC659200Pmd getLinkMicSeatCallback() {
        return this.f6767J;
    }

    @Override // X.C0CB6, X.C0C8F
    public int getScene() {
        return this.P;
    }

    public InterfaceC307540Bun getStore() {
        return this.F;
    }

    private final KtvRoomContainerWidget Gi() {
        return Zi();
    }

    public C078W Oi() {
        return new C297370BeO();
    }

    @Override // X.InterfaceC313930CCe
    public InterfaceC639450Ovs c() {
        return gi();
    }

    @Override // X.InterfaceC314030CCo
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter() {
        return Ch();
    }

    public List<ILinkPlayerInfoBridge> getLinkWaitingList() {
        return Ch().h;
    }

    public InterfaceC639450Ovs getLiveStream() {
        return gi();
    }

    @Override // X.InterfaceC314030CCo
    public List<ILinkPlayerInfoBridge> getOnlineUserList() {
        return Ch().e;
    }

    @Override // X.InterfaceC314030CCo
    public boolean ktvWillAutoSilenceSelf() {
        return pi();
    }

    public void mj() {
        showInviteAndPermitDialog(false, "bottom", -1);
    }

    @Override // X.InterfaceC314030CCo
    public MuteStateChecker muteChecker() {
        MuteStateChecker muteStateChecker = this.f6770Y;
        Intrinsics.checkNotNull(muteStateChecker);
        return muteStateChecker;
    }

    public void removePermitCallback() {
        wi(null);
    }

    @Override // X.InterfaceC314030CCo
    public C0CBI rtcManger() {
        C0CBI c0cbi = this.I;
        Intrinsics.checkNotNull(c0cbi);
        return c0cbi;
    }

    private final C296230BcY Mi() {
        return (C296230BcY) this.L.getValue();
    }

    private final void Ti() {
        this.I = Eh().LJLJLJ();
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

    @Override // X.InterfaceC314030CCo
    public List<LinkerHeadRenderInfo> getHeadPointList() {
        C0CCT c0cct;
        KtvRoomContainerWidget ktvRoomContainerWidget = this.f6767J;
        if (ktvRoomContainerWidget == null || (c0cct = ktvRoomContainerWidget.l) == null) {
            return null;
        }
        return c0cct.getHeadPointList();
    }

    public Config.MixStreamType getMixStreamType() {
        return rtcManger().getMixStreamType();
    }

    @Override // X.InterfaceC313930CCe
    public int getSelfSilenceType() {
        if (isEngineOn()) {
            return Hi();
        }
        return 0;
    }

    @Override // X.InterfaceC314030CCo
    public boolean isEngineOn() {
        C0CBI c0cbi = this.I;
        if (c0cbi == null || !c0cbi.LJJ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC314030CCo
    public InterfaceC304590Bq2 muteManager() {
        VoiceChatMuteManager voiceChatMuteManager = this.H;
        if (voiceChatMuteManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
            return null;
        }
        return voiceChatMuteManager;
    }

    @Override // X.C0CDT
    public boolean z7() {
        C0CBI c0cbi = this.I;
        if (c0cbi == null || !c0cbi.LJJ()) {
            return false;
        }
        return true;
    }

    private final C2269111Dkw Ii() {
        if (this.V0 == null) {
            this.V0 = new C2269111Dkw();
            C2269111Dkw c2269111Dkw = this.V0;
            if (c2269111Dkw != null) {
                c2269111Dkw.LJIIIZ(this.P1);
            }
        }
        C2269111Dkw c2269111Dkw2 = this.V0;
        Intrinsics.checkNotNull(c2269111Dkw2);
        return c2269111Dkw2;
    }

    private final boolean Vi() {
        if (Hi() != 0 && Hi() != -1) {
            return true;
        }
        return false;
    }

    private final void cj() {
        if (C0Q6W.LJIL() && this.b1 == null) {
            enableSubWidgetManager();
            this.b1 = new ChatMatchWidget(true, this);
            this.subWidgetManager.load(this.b1);
        }
    }

    private final void dj() {
        if (this.p1 == null) {
            enableSubWidgetManager();
            this.p1 = new QuickInteractWidget();
            this.subWidgetManager.load(this.p1);
        }
    }

    private final void ej() {
        if (this.x1 == null) {
            enableSubWidgetManager();
            this.x1 = new RTSVoiceWidget(this.I, getLinkUserInfoCenter(), null);
            this.subWidgetManager.load(this.x1);
        }
    }

    private final void fj() {
        if (this.g1 == null) {
            enableSubWidgetManager();
            this.g1 = new ThemedCompetitionWidget();
            this.subWidgetManager.load(this.g1);
        }
    }

    public String Li() {
        C0CBG c0cbg = this.G;
        if (c0cbg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbg = null;
        }
        String strLIZIZ = c0cbg.g.r1().LIZIZ();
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
            Ii().LJII();
        }
    }

    private final KTVLiveCoreInfo Ki() {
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

    private final C312290C5w Ni() {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        if (Yi()) {
            return new C312290C5w(0, 0, null, false, false, null, 60);
        }
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            return c312290C5wLJJIII;
        }
        return new C312290C5w(0, 0, null, false, false, null, 60);
    }

    private final void Ri() {
        Client client;
        BlackFrameManager blackFrameManagerBi;
        C0CL3 c0cl3LJJJJIZL;
        C0CBI c0cbi = this.I;
        LiveCore liveCore = null;
        if (c0cbi != null) {
            client = c0cbi.getClient();
        } else {
            client = null;
        }
        C0CBI c0cbi2 = this.I;
        if (c0cbi2 != null && (c0cl3LJJJJIZL = c0cbi2.LJJJJIZL()) != null) {
            liveCore = c0cl3LJJJJIZL.LIZIZ;
        }
        if (client != null && liveCore != null && (blackFrameManagerBi = bi()) != null) {
            blackFrameManagerBi.LIZLLL(new WeakReference<>(client), new WeakReference<>(liveCore));
        }
    }

    private final boolean Wi() {
        IRoom mRoom;
        if (getMRoom().getLinkInitResult() == null) {
            return false;
        }
        if (getMRoom().getLinkMicScene() != 5 && ((mRoom = getMRoom()) == null || mRoom.getLinkMicScene() != 9)) {
            return false;
        }
        return true;
    }

    private final boolean Yi() {
        IInteractService iInteractService;
        Integer numValueOf;
        DataCenter dataCenter = this.dataCenter;
        if ((dataCenter == null || (numValueOf = (Integer) dataCenter.get("data_link_state", (String) 0)) == null) && ((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || (numValueOf = Integer.valueOf(iInteractService.getLinkMode())) == null)) {
            return false;
        }
        numValueOf.intValue();
        return !C270180Abd.LIZ(numValueOf.intValue(), 8);
    }

    private final KtvRoomContainerWidget Zi() {
        InterfaceC639450Ovs liveStream = getLiveStream();
        WidgetManager widgetManager = this.subWidgetManager;
        C0CHZ c0chzBh = Bh();
        KtvContext.L1.getClass();
        return new KtvRoomContainerWidget(liveStream, widgetManager, c0chzBh, C0PWP.LJI(), this.N, Ch(), this.U, this);
    }

    private final void bj() {
        if (this.u1 == null) {
            enableSubWidgetManager();
            LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget = new LinkmicSubtitleBusinessWidget();
            this.u1 = linkmicSubtitleBusinessWidget;
            ILinkMediaManager mediaManager = B1().LIZ();
            Intrinsics.checkNotNullParameter(mediaManager, "mediaManager");
            linkmicSubtitleBusinessWidget.c = mediaManager;
            LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget2 = this.u1;
            if (linkmicSubtitleBusinessWidget2 != null) {
                InterfaceC639450Ovs liveStream = gi();
                Intrinsics.checkNotNullParameter(liveStream, "liveStream");
                linkmicSubtitleBusinessWidget2.d = liveStream;
            }
            this.subWidgetManager.load(this.u1);
        }
    }

    private final void gj() {
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dataCenter.get("data_talk_room_admin_allowed_flag", (String) bool)).booleanValue()) {
            Boolean boolLIZ = C0C07.LLJJJIL.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            TalkRoomLogUtils.LLIL("live_chat", boolLIZ.booleanValue());
            this.dataCenter.lambda$put$1("data_talk_room_admin_allowed_flag", bool);
        }
    }

    private final void ij() {
        this.dataCenter.lambda$put$1("data_multi_lick_dynamic_event_change", new C664430Pv4("linkmic", new C664440Pv5(9, 0, C297540Bef.LIZLLL(), 56), null, null, null, null, 96));
    }

    private final void oj() {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C665820PxJ.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 612), 363)), getCompositeDisposable());
    }

    private final void vj() {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && ((IMiddlewarePageFilter) filter).isNeedOpenInvite()) {
            ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).dismissInvitePanel();
        }
    }

    private final void yj() {
        WidgetManager widgetManager;
        List<Widget> list;
        if (C0Q6W.LJJZZI() && (widgetManager = this.subWidgetManager) != null && (list = widgetManager.widgets) != null && list.size() > 0) {
            Iterator<Widget> it = this.subWidgetManager.widgets.iterator();
            while (it.hasNext()) {
                this.subWidgetManager.unload(it.next());
            }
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

    public final int Hi() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (iLinkPlayerInfoBridgeS = linkUserInfoCenter.S(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), C0C58.LJIIL().LJFF)) != null) {
            return iLinkPlayerInfoBridgeS.getSilenceStatus();
        }
        return -1;
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJJJJ() {
        super.LJJJJ();
        C0CBG c0cbg = this.G;
        if (c0cbg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbg = null;
        }
        c0cbg.getClass();
        C0C7H.LJIIJ().LJIILL(0);
        DataCenter dataCenter = c0cbg.e;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
        }
        RxBus.LIZJ().LIZ(new C0BYY(1));
    }

    @Override // X.InterfaceC313930CCe
    public void finishAudioTalk() {
        if (this.f6769X != null) {
            C310290BzE.LJIILL(this.P, "link_icon");
        }
        this.dataCenter.lambda$put$1("data_audio_talk_dot_with_number_show", "");
        C0CBG c0cbg = this.G;
        if (c0cbg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbg = null;
        }
        c0cbg.g.r1().LIZLLL("stop_normally");
        gj();
    }

    private final void aj() {
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null) {
            if (C668970Q5s.LJJJJJ().getApplyWaitingDialogLynxOpt() || C668970Q5s.LJJJJJ().getFastMatchRecommendRoomOpt() || C295700Bbh.LIZIZ()) {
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

    private final void qj() {
        int i;
        int i2;
        InterfaceC312270C5u value;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII;
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = c0c62LJI.LJJ();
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
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = c0c62LJI.LJJ();
        if (interfaceC1702406epLJJ2 != null && (value = interfaceC1702406epLJJ2.getValue()) != null) {
            value.LIZLLL(new C312290C5w(i, i2, arrayList, false, false, null, 32));
        }
    }

    private final void uj() {
        if (C0Q6W.LJJIIZ() && ((C0CDO) C0Q6W.LJJLIIIJLLLLLLLZ.getValue(null, C0Q6W.LIZ[64])).LIZ == 1) {
            ((InterfaceC918970Zue) Observable.timer(C0Q6W.LJJJJZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 613), 363));
        }
    }

    private final void Ui() {
        IVoiceLiveTheme iVoiceLiveThemeLJIIIZ;
        IInteractService iInteractService;
        C0Q7B themeManager;
        C0Q7B themeManager2;
        C0Q7B themeManager3;
        C0Q7B themeManager4;
        if (C0Q6W.LJJJZ().LIZ()) {
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null && (themeManager4 = iInteractService2.getThemeManager(true)) != null) {
                themeManager4.LJIILIIL(1, this, new AObjectS146S0100000_6(this, 99));
            }
            IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService3 != null && (themeManager3 = iInteractService3.getThemeManager(true)) != null) {
                iVoiceLiveThemeLJIIIZ = themeManager3.LJIIIZ(1);
            } else {
                iVoiceLiveThemeLJIIIZ = null;
            }
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(getMRoom());
            Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.IRoom");
            if (TextUtils.equals(((IRoom) flexOriginInstance).getLivePlatformSource(), "activity_auto_create")) {
                IInteractService iInteractService4 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService4 != null && (themeManager2 = iInteractService4.getThemeManager(true)) != null) {
                    themeManager2.LJIILL(1);
                    return;
                }
                return;
            }
            if (iVoiceLiveThemeLJIIIZ != null || (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || (themeManager = iInteractService.getThemeManager(true)) == null) {
                return;
            }
            themeManager.LJIILJJIL(1, null);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        C0C8Q c0c8qAi;
        InterfaceC1450060njF interfaceC1450060njFBroadcastFloatWindowManager;
        this.S = false;
        C0CBI c0cbi = this.I;
        if (c0cbi != null) {
            c0cbi.onPause();
        }
        if (C0Q6W.LJFF()) {
            Ii().LJFF();
        }
        KtvVideoManager ktvVideoManager = this.W;
        if (ktvVideoManager != null) {
            ktvVideoManager.LJJ();
        }
        C0WAJ c0waj = C1566205xx.LIZ;
        if (((IMiddlewareBroadcastService) c0waj.LIZIZ(IMiddlewareBroadcastService.class)).broadcastFloatWindowManager() != null && (interfaceC1450060njFBroadcastFloatWindowManager = ((IMiddlewareBroadcastService) c0waj.LIZIZ(IMiddlewareBroadcastService.class)).broadcastFloatWindowManager()) != null && interfaceC1450060njFBroadcastFloatWindowManager.LIZIZ(getMRoom())) {
            this.T = true;
            super.onPause();
            ALogger.i("KtvRoomAnchorWidget", "anchor onPause interceptByBroadcastFloatWindow");
            return;
        }
        this.T = false;
        if (isEngineOn() && gi() != null) {
            if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).enableCaptureAudioOnBackground(true)) {
                qe(true, "onPause");
                VoiceChatMuteManager voiceChatMuteManager = this.H;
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
                    VoiceChatMuteManager voiceChatMuteManager3 = this.H;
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
        this.S = true;
        C0CBI c0cbi = this.I;
        if (c0cbi != null) {
            c0cbi.onResume();
        }
        KtvVideoManager ktvVideoManager = this.W;
        if (ktvVideoManager != null) {
            ktvVideoManager.LJJI();
        }
        if (this.T) {
            ALogger.i("KtvRoomAnchorWidget", "anchor onResume interceptByBroadcastFloatWindow");
            return;
        }
        WeakHandler weakHandler = this.M;
        VoiceChatMuteManager voiceChatMuteManager = null;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
        if (C0Q6W.LJFF()) {
            Ii().LJI();
        }
        if (isEngineOn() && gi() != null) {
            if (ai() != null && (c0c8qAi = ai()) != null) {
                c0c8qAi.resume();
            }
            if ((!C0Q6W.LJFF() || !Ii().LJIILL) && Hi() == 3) {
                VoiceChatMuteManager voiceChatMuteManager2 = this.H;
                if (voiceChatMuteManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                } else {
                    voiceChatMuteManager = voiceChatMuteManager2;
                }
                voiceChatMuteManager.LJIIJJI("onResume");
            }
            C0CBI c0cbi2 = this.I;
            if (c0cbi2 != null) {
                c0cbi2.LLILLJJLI(false, "onResume");
            }
        }
        C0CBI c0cbi3 = this.I;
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
        long j;
        boolean z2;
        C310290BzE c310290BzE;
        KtvRoomContainerWidget ktvRoomContainerWidget = this.f6767J;
        if (ktvRoomContainerWidget != null) {
            ktvRoomContainerWidget.O10();
        }
        this.y1.LIZIZ();
        LinkSecurityManager.LIZJ = null;
        LinkSecurityManager.LIZLLL = null;
        BlackFrameManager blackFrameManagerBi = bi();
        if (blackFrameManagerBi != null) {
            blackFrameManagerBi.LIZIZ();
        }
        InteractAnimationController interactAnimationController = this.U;
        if (interactAnimationController != null) {
            interactAnimationController.LJIIJJI();
        }
        C644470P9m c644470P9m = C644470P9m.LIZ;
        C644470P9m.LIZLLL("talkroom destroy");
        if (C0Q6W.LJFF()) {
            Ii().LJ();
        }
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        dataCenter.lambda$put$1("data_self_is_silenced", bool);
        this.dataCenter.removeObserver(this);
        if (getMRoom().getLinkInitResult() != null) {
            z = true;
        } else {
            z = false;
        }
        if (isKtvOn() && (c310290BzE = this.f6769X) != null) {
            c310290BzE.LJI(this.f6768O, z);
        }
        C310290BzE c310290BzE2 = this.f6769X;
        if (c310290BzE2 != null) {
            c310290BzE2.LJIIIZ(null, null, C295180Bar.LIZJ(9, null), null, "layout_type_close", null);
        }
        C310290BzE c310290BzE3 = this.f6769X;
        if (c310290BzE3 != null) {
            long j2 = this.f6768O;
            int i = this.P;
            Integer numValueOf = Integer.valueOf(this.Q);
            KtvVideoManager ktvVideoManager = this.W;
            if (ktvVideoManager != null) {
                j = ktvVideoManager.z / 1000;
                z2 = ktvVideoManager.A;
            } else {
                j = 0;
                z2 = false;
            }
            c310290BzE3.LJIIJJI(j2, i, numValueOf, z, j, z2, getMRoom().getCircleInfo(), C295180Bar.LIZJ(9, null), null);
        }
        vj();
        C0C58.LJIIL().LJIILIIL(bool);
        C0CBG c0cbg = this.G;
        if (c0cbg != null) {
            c0cbg.detachView();
        }
        KtvVideoManager ktvVideoManager2 = this.W;
        if (ktvVideoManager2 != null) {
            ktvVideoManager2.LJIILLIIL();
        }
        VoiceChatMuteManager voiceChatMuteManager = this.H;
        if (voiceChatMuteManager != null) {
            voiceChatMuteManager.LJIILIIL();
        }
        if (Mh()) {
            Ch().B(this.L1);
            if (C0Q6W.LJLJJI().LJIIL()) {
                Ch().I();
            } else {
                Ch().detach();
            }
        }
        this.V.LIZIZ(8);
        C1673506aA.LJFF().LJFF(this.V, ToolbarButton.INTERACTION_ROOM);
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
        gj();
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1162204ZtKa = c0c62LJI.Ka()) != null) {
            interfaceC1162204ZtKa.setValue(bool);
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.kh();
        }
        lj(Ni(), false);
        yj();
        super.onDestroy();
        C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
        if (c0c62LJI2 != null && (interfaceC1702406epLJIJ = c0c62LJI2.LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
            value.al1();
        }
        C0CKM.LJFF.LJIIJJI();
        LJLLL(C306860Bth.LIZIZ, null);
        C311230C1u.LIZ();
        C0CBI c0cbi = this.I;
        if (c0cbi != null) {
            c0cbi.LIZJ(false);
        }
        this.f6767J = null;
    }

    @Override // X.C0CB6, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        C300230Bj0 c300230Bj0;
        C0C62 c0c62LJI;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ALJIJI;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        InterfaceC312270C5u value2;
        InterfaceC312270C5u value3;
        C312290C5w c312290C5wLJJIII;
        C0CBI anchorRtcManager;
        C0CDS c0cdsLJJIII;
        DataCenter dataCenter;
        IKtvService iKtvService;
        super.onCreate();
        if (((Boolean) KtvSettingHelper.LJIJJLI.getValue()).booleanValue() && (iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class)) != null) {
            iKtvService.removeKtvComponent();
        }
        Ti();
        this.y1.LIZJ();
        this.F = C311230C1u.LIZIZ(this);
        C0C58.LJIIL().LJJIII = 9;
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        this.U = new InteractAnimationController(dataCenter2);
        C0CKO c0cko = (C0CKO) C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(248)).getFirst();
        c0cko.Zk1().LIZLLL(this.U);
        C183Q.LIZ(C0CKO.class, c0cko);
        Pair pairLIZ = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(249));
        KtvAnchorDataContext ktvAnchorDataContext = (KtvAnchorDataContext) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        ((InterfaceC1702506eq) ktvAnchorDataContext.b.LIZ(ktvAnchorDataContext, KtvAnchorDataContext.c[0])).LIZLLL(this);
        C183Q.LIZ("ktv_room_anchor_context", ktvAnchorDataContext);
        getCompositeDisposable().add(disposable);
        Pair pairLIZ2 = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(250));
        KtvRoomGlobalDataContext ktvRoomGlobalDataContext = (KtvRoomGlobalDataContext) pairLIZ2.getFirst();
        Disposable disposable2 = (Disposable) pairLIZ2.getSecond();
        C951570alE c951570alE = ktvRoomGlobalDataContext.b;
        KProperty<?>[] kPropertyArr = KtvRoomGlobalDataContext.e;
        ((InterfaceC1702506eq) c951570alE.LIZ(ktvRoomGlobalDataContext, kPropertyArr[0])).LIZLLL(this);
        C183Q.LIZ("voice_chat_admin_context", ktvRoomGlobalDataContext);
        getCompositeDisposable().add(disposable2);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f6768O = jElapsedRealtime;
        this.dataCenter.lambda$put$1("data_room_audio_chat_anchor_uilayout_start_time", Long.valueOf(jElapsedRealtime));
        Ch().LIZIZ();
        ((InterfaceC1702506eq) ktvRoomGlobalDataContext.c.LIZ(ktvRoomGlobalDataContext, kPropertyArr[1])).LIZLLL(Ch());
        enableSubWidgetManager();
        ((InterfaceC1702506eq) ktvRoomGlobalDataContext.d.LIZ(ktvRoomGlobalDataContext, kPropertyArr[2])).LIZLLL(this.subWidgetManager);
        fj();
        KtvRoomContainerWidget ktvRoomContainerWidgetGi = Gi();
        this.f6767J = ktvRoomContainerWidgetGi;
        rj(ktvRoomContainerWidgetGi);
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(getMRoom());
        Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.IRoom");
        this.G = new C0CBG((IRoom) flexOriginInstance, this.dataCenter, C309360Bxj.LJI(this), Eh());
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "KtvRoomAnchorWidget_onCreate_mHandler");
        this.M = weakHandler;
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        this.f6769X = new C310290BzE(C309360Bxj.LJIIJJI(this), dataCenter3);
        C0CBI c0cbi = this.I;
        if (c0cbi != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            FlexModel flexOriginInstance2 = ModelXCastToKt.getFlexOriginInstance(getMRoom());
            Intrinsics.checkNotNull(flexOriginInstance2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.IRoom");
            DataCenter dataCenter4 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
            this.W = new KtvVideoManager(context, (IRoom) flexOriginInstance2, true, dataCenter4, c0cbi, Ch());
        }
        aj();
        dj();
        ej();
        bj();
        IRoom mRoom = getMRoom();
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = Ch();
        DataCenter dataCenter5 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter5, "dataCenter");
        VoiceChatMuteManager voiceChatMuteManager = new VoiceChatMuteManager(mRoom, true, linkUserInfoCenterV2Ch, dataCenter5, this, this);
        this.H = voiceChatMuteManager;
        voiceChatMuteManager.LJIIIZ();
        DataCenter dataCenter6 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter6, "dataCenter");
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch2 = Ch();
        VoiceChatMuteManager voiceChatMuteManager2 = this.H;
        if (voiceChatMuteManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
            voiceChatMuteManager2 = null;
        }
        this.f6770Y = new MuteStateChecker(dataCenter6, linkUserInfoCenterV2Ch2, voiceChatMuteManager2);
        C0CBG c0cbg = this.G;
        if (c0cbg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbg = null;
        }
        c0cbg.attachView(this);
        C1673506aA.LJFF().LIZJ(this.V, ToolbarButton.INTERACTION_ROOM);
        this.V.LIZIZ(0);
        if (C309360Bxj.LIZLLL() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_show_hide_scene_btn", Boolean.TRUE);
        }
        if (C0Q6W.LJFF() && (getContext() instanceof FragmentActivity)) {
            C2269111Dkw c2269111DkwIi = Ii();
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c2269111DkwIi.LJIIIIZZ((FragmentActivity) context2);
        }
        C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = c0c62LJI2.LJJ();
        if (interfaceC1702406epLJJ != null && (value3 = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value3.LJJIII()) != null && (anchorRtcManager = getAnchorRtcManager()) != null && (c0cdsLJJIII = anchorRtcManager.LJJIII()) != null) {
            c0cdsLJJIII.LIZ(c312290C5wLJJIII);
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = c0c62LJI2.LJJ();
        if (interfaceC1702406epLJJ2 != null && interfaceC1702406epLJJ2.getValue() != null) {
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ3 = c0c62LJI2.LJJ();
            if (interfaceC1702406epLJJ3 != null) {
                value2 = interfaceC1702406epLJJ3.getValue();
            } else {
                value2 = null;
            }
            Intrinsics.checkNotNull(value2);
            if (value2.LJJIII().LIZ == 9) {
                if (!Wi() || !xj("ktv")) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a22c);
                }
            } else if (!Wi()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a1c4);
            } else {
                xj("radio");
            }
        }
        this.dataCenter.observe("cmd_open_interact_manage_dialog_by_anchor", this);
        this.dataCenter.observe("cmd_audio_talk_invite", this);
        this.dataCenter.observe("data_member_count", this);
        this.dataCenter.observeForever("data_interact_anchor_param_change", this);
        this.dataCenter.observe("data_room_audio_chat_anchor_uilayout_switch_time", this);
        this.dataCenter.observe("cmd_auto_join_channel", this);
        this.dataCenter.observe("cmd_video_talk_guest_battle_open_panel", this);
        this.dataCenter.observe("cmd_operate_interact_media", this);
        Ch().K(this.L1);
        pj(LiveEvent.class, new AConsumerS94S0100000_6(this, 359));
        pj(C1483580obJ.class, new AConsumerS94S0100000_6(this, 360));
        pj(C312210C5o.class, new AConsumerS94S0100000_6(this, 361));
        pj(C0CCC.class, new AConsumerS94S0100000_6(this, 362));
        pj(C02IB.class, new AConsumerS94S0100000_6(this, 354));
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        observableCompat.getClass();
        this.H0 = ObservableCompat.LIZ(1L, 1L, timeUnit).subscribe(new AConsumerS94S0100000_6(this, 355));
        Ui();
        Disposable disposableObserverCurrentIsSinger = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).observerCurrentIsSinger(null, false, new AConsumerS94S0100000_6(this, 356));
        if (disposableObserverCurrentIsSinger != null) {
            RxUtilKt.LIZIZ(disposableObserverCurrentIsSinger, getCompositeDisposable());
        }
        InterfaceC1616790s4A<KtvSingerChangedEvent> interfaceC1616790s4AKtvComponentSingerChangedEvent = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).ktvComponentSingerChangedEvent();
        if (interfaceC1616790s4AKtvComponentSingerChangedEvent != null) {
            getCompositeDisposable().add(interfaceC1616790s4AKtvComponentSingerChangedEvent.onEvent().subscribe(new AConsumerS94S0100000_6(this, 357)));
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ4 = c0c62LJI2.LJJ();
        if (interfaceC1702406epLJJ4 != null && (value = interfaceC1702406epLJJ4.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 609), 363))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, getCompositeDisposable());
        }
        cj();
        uj();
        InterfaceC1162204Zt<Boolean> hasBgm = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getHasBgm();
        if (hasBgm != null) {
            getCompositeDisposable().add(hasBgm.onValueChanged().subscribe(new AConsumerS94S0100000_6(this, 358)));
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(7);
        Single<C12M5<ILinkmicAudienceSettingResponse>> audienceSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).getAudienceSettings(jSONArray.toString(), getMRoom().getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC1419010mvA) audienceSettings.compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(238), 363), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(104), 363));
        ((InterfaceC918970Zue) ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).fetchInteractEntrances(getMRoom().getRoomId()).compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 610), 363), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(105), 363));
        if (C0Q6W.LLIIL() && (c0c62LJI = C309360Bxj.LJI(this)) != null && (interfaceC1616790s4ALJIJI = c0c62LJI.LJIJI()) != null) {
            getCompositeDisposable().add(RxUtilKt.LJIIJ(interfaceC1616790s4ALJIJI.onEvent(), "KtvRoomAnchorWidget", new ALambdaS890S0100000_6(this, 611)));
        }
        DataCenter dataCenter7 = this.dataCenter;
        if (dataCenter7 != null && (c300230Bj0 = (C300230Bj0) dataCenter7.get("data_gift_message_board_linkmic_event", (String) new C300230Bj0(0))) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(c300230Bj0.LIZ)) {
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
        DataCenter dataCenter8 = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dataCenter8.get("data_audio_chat_continue_linkmic_update_send_gift_status", (String) bool)).booleanValue()) {
            C292570BSa.LIZ().Ug();
            this.dataCenter.lambda$put$1("data_audio_chat_continue_linkmic_update_send_gift_status", bool);
        }
        ti(new BlackFrameManager(getMRoom(), this.dataCenter, getLinkUserInfoCenter()));
        BlackFrameManager blackFrameManagerBi = bi();
        if (blackFrameManagerBi != null) {
            blackFrameManagerBi.LIZ();
        }
        Ri();
        RxBus.LIZJ().LIZ(new C0CCX());
        oj();
    }

    @Override // X.InterfaceC314030CCo
    public void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv) {
        ui(interfaceC313580CAv);
    }

    @Override // X.InterfaceC314030CCo
    public void setPermitCallback(C0C95 c0c95) {
        wi(c0c95);
    }

    private final void rj(KtvRoomContainerWidget ktvRoomContainerWidget) {
        C296230BcY c296230BcYMi = Mi();
        if (c296230BcYMi != null && ktvRoomContainerWidget != null) {
            ktvRoomContainerWidget.Hh(c296230BcYMi);
        }
    }

    @Override // X.C0CB6
    public String Ef(String str) {
        return Ch().LJIIJ(str);
    }

    public void LLFFF(boolean z) {
        InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI;
        C0CBI c0cbi = this.I;
        if (c0cbi != null && (interfaceC313450CAiLJJIJIIJI = c0cbi.LJJIJIIJI()) != null) {
            interfaceC313450CAiLJJIJIIJI.LJJIJ();
        }
    }

    @Override // X.InterfaceC314230CDi
    public void Z4(ILinkPlayerInfoBridge info) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        zj(info);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        isViewValid();
    }

    @Override // X.C0CB6
    public int li(String str) {
        KtvRoomContainerWidget ktvRoomContainerWidget;
        C0CCT c0cct;
        if (str == null || (ktvRoomContainerWidget = this.f6767J) == null || (c0cct = ktvRoomContainerWidget.l) == null) {
            return -1;
        }
        return c0cct.LJLLLLLL(str);
    }

    public final void onEvent(C1483580obJ c1483580obJ) {
        KtvRoomContainerWidget ktvRoomContainerWidget = this.f6767J;
        if (ktvRoomContainerWidget != null) {
            boolean z = c1483580obJ.LIZIZ;
            C0CCT c0cct = ktvRoomContainerWidget.l;
            if (c0cct != null) {
                c0cct.LJLLL(z);
            }
        }
    }

    @Override // X.C0CB6, X.InterfaceC645010PBo
    public String y(String str) {
        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = Ch();
        if (str == null) {
            str = "";
        }
        return linkUserInfoCenterV2Ch.y(str);
    }

    private final void Si(InteractAnimationController interactAnimationController) {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            value.LJJIII();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LLLILZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWarn: ");
        sb.append(str);
        ALogger.w("KtvRoomAnchorWidget", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC314030CCo
    public void accept(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJJIJLIJ(user);
        }
    }

    @Override // X.InterfaceC314030CCo
    public void invite(C313120C9b params) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.P == 9) {
            i = 64;
        } else {
            i = 8;
        }
        params.LIZJ = i;
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.invite(params);
        }
    }

    @Override // X.InterfaceC314030CCo
    public void kickOut(IBaseUser targetUser) {
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        InterfaceC313210C9k interfaceC313210C9kR1 = Eh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJFF(targetUser, "anchor_stop_normal");
        }
    }

    public final void onEvent(C312210C5o c312210C5o) {
        C0CCM c0ccmCameraManager;
        KtvRoomContainerWidget ktvRoomContainerWidget;
        if (c312210C5o.LIZ == 1 && (c0ccmCameraManager = cameraManager()) != null && c0ccmCameraManager.LJIIIIZZ() && (ktvRoomContainerWidget = this.f6767J) != null) {
            ktvRoomContainerWidget.uh();
        }
    }

    public void sj(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C0CBG c0cbg = this.G;
        if (c0cbg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbg = null;
        }
        c0cbg.g.r1().LIZ(uid);
    }

    private final void Qi(boolean z) {
        Activity activity;
        View viewFindViewById;
        if (C668970Q5s.LJJJJZ()) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_ktv_luanch", Boolean.valueOf(z));
            }
            Context context = this.context;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id.zkf)) != null) {
                viewFindViewById.setVisibility(8);
            }
        }
    }

    public final void onEvent(C0CCC c0ccc) {
        if (c0ccc != null && c0ccc.LIZ != null) {
            this.T1 = c0ccc.LIZIZ;
            this.dataCenter.lambda$put$1("cmd_audio_talk_invite", c0ccc.LIZ);
        }
    }

    public final void tj(KtvSingerChangedEvent ktvSingerChangedEvent) {
        C0CCT c0cct;
        if (C0PP1.LJ(LJLLILLLL())) {
            ALogger.d("SpatialAudio_KtvRoomAnchorWidget", "singerChanged updateSpatialAudioPosition------");
            KtvRoomContainerWidget ktvRoomContainerWidget = this.f6767J;
            if (ktvRoomContainerWidget != null && (c0cct = ktvRoomContainerWidget.l) != null) {
                c0cct.LJLLJ();
            }
        }
        C0CBI c0cbi = this.I;
        if (c0cbi != null) {
            c0cbi.LIZLLL();
        }
    }

    public void uf(int i) {
        if (this.b1 != null) {
            ChatMatchWidget.q = "live_end";
            new C302750Bn4(getMRoom()).LIZLLL(0, false);
            ChatMatchWidget chatMatchWidget = this.b1;
            if (chatMatchWidget != null) {
                chatMatchWidget.Kg(null, true, "live_end", Boolean.FALSE);
            }
        }
    }

    private final boolean xj(String str) {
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

    private final void zj(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) throws JSONException {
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
            if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI()) && !iLinkPlayerInfoBridge.isBackground() && this.S) {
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
                        if (this.Z >= liveLinkCameraBackUpConfigLIZJ.getMaxDiffCount() && (c0cbi = this.I) != null) {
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

    @Override // X.InterfaceC314030CCo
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
        ALogger.i("KtvRoomAnchorWidget", StringBuilderCache.release(sb));
        SwitchSceneResponse switchSceneResponse = new SwitchSceneResponse();
        switchSceneResponse.scene = iLinkMicMessageBridge.getValidScene();
        switchSceneResponse.playModes = iLinkMicMessageBridge.getPlayModes();
        switchSceneResponse.uiLayout = iLinkMicMessageBridge.getUiLayout();
        switchSceneResponse.linkedUsers = ModelXCastToKt.castToRealModelList(iLinkMicMessageBridge.getLinkedListUsers());
        switchSceneResponse.version = iLinkMicMessageBridge.getVersion();
        switchSceneResponse.multiLiveCoreInfo = iLinkMicMessageBridge.getMultiLiveCoreInfo();
        switchSceneResponse.multiRtcInfo = iLinkMicMessageBridge.getMultiRtcInfo();
        switchSceneResponse.liveCoreExtInfo = iLinkMicMessageBridge.getLiveCoreExtInfo();
        switchSceneResponse.rtcExtInfo = iLinkMicMessageBridge.getRtcExtInfo();
        switchSceneResponse.linkerContentMap = KotlinTypeUtilsKt.LIZIZ(iLinkMicMessageBridge.getLinkerContentMap());
        if (C0Q6W.LJLJLLL()) {
            C312360C6d.LJI(iLinkMicMessageBridge);
        }
        if (C292570BSa.LIZ() != null) {
            C292570BSa.LIZ().rh((int) iLinkMicMessageBridge.getScene(), iLinkMicMessageBridge.getUiLayout(), iLinkMicMessageBridge.getPlayModes());
        }
        B4(switchSceneResponse, "switchSceneMsg", "receive switch_scene msg");
    }

    public final void jj(boolean z) {
        int i;
        C0CCT c0cct;
        boolean zIsAudienceSingEnableSwitchOn;
        C0CBI c0cbi;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIsSingerChanged ");
        sb.append(z);
        sb.append(" mute=");
        VoiceChatMuteManager voiceChatMuteManager = this.H;
        VoiceChatMuteManager voiceChatMuteManager2 = null;
        if (voiceChatMuteManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
            voiceChatMuteManager = null;
        }
        sb.append(voiceChatMuteManager.isMute());
        sb.append(" shouldRestore=");
        sb.append(pi());
        sb.append(" isResumed=");
        sb.append(this.S);
        sb.append("， isAnchorMute= ");
        sb.append(Vi());
        ALogger.i("KtvRoomAnchorWidget", StringBuilderCache.release(sb));
        boolean z2 = false;
        if (z) {
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                boolean zIsInKtvState = iKtvService.isInKtvState(8);
                zIsAudienceSingEnableSwitchOn = iKtvService.isAudienceSingEnableSwitchOn();
                if (zIsInKtvState) {
                    VoiceChatMuteManager voiceChatMuteManager3 = this.H;
                    if (voiceChatMuteManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                        voiceChatMuteManager3 = null;
                    }
                    if ((voiceChatMuteManager3.isMute() || Vi()) && this.S) {
                        VoiceChatMuteManager voiceChatMuteManager4 = this.H;
                        if (voiceChatMuteManager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                            voiceChatMuteManager4 = null;
                        }
                        voiceChatMuteManager4.LIZJ("force UnSilence", true, null, true);
                        z2 = true;
                    }
                    zi(z2);
                }
            } else {
                zIsAudienceSingEnableSwitchOn = false;
            }
            VoiceChatMuteManager voiceChatMuteManager5 = this.H;
            if (voiceChatMuteManager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
            } else {
                voiceChatMuteManager2 = voiceChatMuteManager5;
            }
            if (voiceChatMuteManager2.isMute() && this.S && zIsAudienceSingEnableSwitchOn) {
                ToastUtil.centerToast(R.string.__res_0x7f119f16);
            }
            if (!this.v1 && (c0cbi = this.I) != null) {
                c0cbi.LJJJJLL("", false);
            }
        } else {
            if (pi()) {
                VoiceChatMuteManager voiceChatMuteManager6 = this.H;
                if (voiceChatMuteManager6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                } else {
                    voiceChatMuteManager2 = voiceChatMuteManager6;
                }
                voiceChatMuteManager2.LJIJ();
                if (!this.S) {
                    this.dataCenter.lambda$put$1("data_talk_room_capture_audio_notification_show_state", Boolean.FALSE);
                }
                zi(false);
            }
            C0CBI c0cbi2 = this.I;
            if (c0cbi2 != null) {
                c0cbi2.LJJJLZIJ("songEnd", false);
            }
        }
        if (C0PP1.LJ(LJLLILLLL())) {
            ALogger.d("SpatialAudio_KtvRoomAnchorWidget", "onKtvSingerStateChanged updateSpatialAudioPosition------");
            KtvRoomContainerWidget ktvRoomContainerWidget = this.f6767J;
            if (ktvRoomContainerWidget != null && (c0cct = ktvRoomContainerWidget.l) != null) {
                c0cct.LJLLJ();
            }
        }
        C0CBI c0cbi3 = this.I;
        if (c0cbi3 != null) {
            c0cbi3.LIZLLL();
        }
        if (C0Q6W.LJL()) {
            if (z) {
                i = 4;
            } else {
                i = 3;
            }
            C0CBI c0cbi4 = this.I;
            if (c0cbi4 != null) {
                c0cbi4.LJJIJL(i, "currentUserSingerChanged");
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        InterfaceC313210C9k interfaceC313210C9kR1;
        String idString;
        C0CBI c0cbi;
        boolean z;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            String str = "";
            VoiceChatMuteManager voiceChatMuteManager = null;
            switch (key.hashCode()) {
                case -995894777:
                    if (!key.equals("cmd_open_interact_manage_dialog_by_anchor")) {
                        return;
                    }
                    if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isEnableTalkRoomEmoji()) {
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS = Ch().S(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF);
                        if (iLinkPlayerInfoBridgeS != null) {
                            DataCenter dataCenter = this.dataCenter;
                            if (iLinkPlayerInfoBridgeS.getSilenceStatus() != 0) {
                                z = true;
                            } else {
                                z = false;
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
                    VoiceChatMuteManager voiceChatMuteManager2 = this.H;
                    if (voiceChatMuteManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                    } else {
                        voiceChatMuteManager = voiceChatMuteManager2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new VoiceChatAnchorManageDialog(context2, voiceChatMuteManager));
                    return;
                case -970251873:
                    key.equals("data_member_count");
                    return;
                case -861452840:
                    if (!key.equals("data_interact_anchor_param_change") || (c0cbi = this.I) == null) {
                        return;
                    }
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
                    if (this.T1 != null) {
                        c313120C9b.LJII = 3;
                    }
                    this.T1 = null;
                    invite(c313120C9b);
                    if (iBaseUser != null && (idString = iBaseUser.getIdString()) != null) {
                        str = idString;
                    }
                    TalkRoomLogUtils.LJJIIJ(-1, "anchor", str, "card");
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
                    if (jLongValue <= this.f6768O) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update starttime : ");
                    sb.append(this.f6768O);
                    sb.append("->");
                    sb.append(jLongValue);
                    ALogger.d("KtvRoomAnchorWidget", StringBuilderCache.release(sb));
                    this.f6768O = jLongValue;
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
                    int i = C0CFZ.LIZ;
                    throw null;
                default:
                    return;
            }
        }
    }

    private final void LJLLL(C0CAT c0cat, Object obj) {
        C307980BvV c307980BvV = this.F;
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

    @Override // X.InterfaceC314030CCo
    public void logKtvCameraOperation(String clickType, boolean z) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C310290BzE c310290BzE = this.f6769X;
        if (c310290BzE != null) {
            c310290BzE.LJFF(clickType, z);
        }
    }

    @Override // X.InterfaceC313930CCe
    public void switchVoiceSceneWithCheck(Context context, String toScene) {
        Intrinsics.checkNotNullParameter(toScene, "toScene");
        this.H1.cl1(context, toScene);
    }

    private final <T> void pj(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJJI(long j, Exception exc) {
        ToastUtil.centerToast(R.string.__res_0x7f11a2a0);
        C0CBG c0cbg = this.G;
        if (c0cbg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c0cbg = null;
        }
        c0cbg.g.r1().LIZLLL("stop_on_rtc_error");
    }

    @Override // X.C0CD4
    public boolean LLILLL(int i, LinkMicGuideMessage.AnchorGuideInfo guideInfo) {
        Intrinsics.checkNotNullParameter(guideInfo, "guideInfo");
        if (Ch().LIZJ() >= i) {
            ALogger.d("KtvRoomAnchorWidget", "intercept guide since online count hits limit");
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

    private final void wj(int i, int i2) {
        KtvRoomContainerWidget ktvRoomContainerWidget;
        if (!KtvUtilsKt.LJJIJIL(i, i2)) {
            return;
        }
        C296230BcY c296230BcYMi = Mi();
        if (c296230BcYMi != null && (ktvRoomContainerWidget = this.f6767J) != null) {
            ktvRoomContainerWidget.Hh(c296230BcYMi);
        }
        WidgetManager widgetManager = this.subWidgetManager;
        ViewGroup viewGroup = this.containerView;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
        widgetManager.load(viewGroup, (Widget) this.f6767J, false);
    }

    @Override // X.InterfaceC313930CCe
    public void LLLLZLLIL(int i, LinkmicInfoWithRtcInfoData linkmicInfoWithRtcInfoData) {
        C0CBI c0cbi;
        C0CDS c0cdsLJJIII;
        String str;
        if (linkmicInfoWithRtcInfoData != null && (c0cbi = this.I) != null && (c0cdsLJJIII = c0cbi.LJJIII()) != null) {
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

    @Override // X.InterfaceC314030CCo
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

    public final void lj(C312290C5w c312290C5w, boolean z) {
        boolean z2;
        boolean z3;
        int i = this.P;
        int i2 = this.Q;
        int i3 = c312290C5w.LIZ;
        this.P = i3;
        int i4 = c312290C5w.LIZIZ;
        this.Q = i4;
        if (i == i3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 == i4) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            return;
        }
        if (KtvUtilsKt.LJJIJIL(i3, i4)) {
            wj(c312290C5w.LIZ, c312290C5w.LIZIZ);
            Qi(true);
        } else {
            Di(c312290C5w, i, i2);
            Qi(false);
        }
        KtvRoomContainerWidget ktvRoomContainerWidget = this.f6767J;
        if (ktvRoomContainerWidget != null) {
            ktvRoomContainerWidget.Dh(c312290C5w, false);
        }
        Ci(c312290C5w, i, i2);
    }

    public void openEmojiDialog(String toUserId, String requestPage) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = Ch().z(toUserId, "");
        if (iLinkPlayerInfoBridgeZ != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            C310880C0l c310880C0l = new C310880C0l(context, dataCenter, (LinkPlayerInfo) iLinkPlayerInfoBridgeZ);
            c310880C0l.LIZLLL = requestPage;
            c310880C0l.LIZ().showDialog();
        }
    }

    @Override // X.C0CDT
    public void qe(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (gi() != null) {
            if (z) {
                C0CBI c0cbi = this.I;
                if (c0cbi != null) {
                    c0cbi.LJLZ(reason);
                }
            } else {
                C0CBI c0cbi2 = this.I;
                if (c0cbi2 != null) {
                    c0cbi2.LL(reason);
                }
            }
            VoiceChatMuteManager voiceChatMuteManager = this.H;
            if (voiceChatMuteManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                voiceChatMuteManager = null;
            }
            voiceChatMuteManager.o = System.currentTimeMillis();
        }
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        RadioStateCallback radioStateCallback = this.N;
        if (radioStateCallback != null) {
            radioStateCallback.onSilenceStateChanged(strLJJJJZI, z);
        }
    }

    @Override // X.InterfaceC314030CCo
    public void onChangeMediaInfo(ILinkerChangeMediaInfoContent info, int i) {
        String liveCoreExtInfo;
        C0CBI c0cbi;
        C0CBI c0cbi2;
        Intrinsics.checkNotNullParameter(info, "info");
        ILinkmicMediaParam linkmicMediaParam = info.getLinkmicMediaParam();
        if (linkmicMediaParam != null && linkmicMediaParam.getLinkmicMediaType() == LinkmicMediaParam.TYPE_LINKMIC_STREAM_INFO && linkmicMediaParam.getLinkmicStreamInfo() != null) {
            ILinkmicStreamInfo linkmicStreamInfo = linkmicMediaParam.getLinkmicStreamInfo();
            String rtcExtInfo = null;
            if (linkmicStreamInfo != null) {
                liveCoreExtInfo = linkmicStreamInfo.getLiveCoreExtInfo();
            } else {
                liveCoreExtInfo = null;
            }
            ILinkmicStreamInfo linkmicStreamInfo2 = linkmicMediaParam.getLinkmicStreamInfo();
            if (linkmicStreamInfo2 != null) {
                rtcExtInfo = linkmicStreamInfo2.getRtcExtInfo();
            }
            if (liveCoreExtInfo != null && (c0cbi2 = this.I) != null) {
                c0cbi2.LJJLIIIIJ(liveCoreExtInfo);
            }
            if (rtcExtInfo != null && (c0cbi = this.I) != null) {
                c0cbi.LJIIIIZZ(rtcExtInfo);
            }
        }
    }

    @Override // X.C0CB6, X.InterfaceC645010PBo
    public int LJJJJLI(List<C641740OzZ> list, Map<String, Integer> map) {
        boolean z;
        boolean z2;
        String value;
        SpatialPosition spatialPosition;
        boolean z3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        boolean zLIZ = KtvCommonSettingHelper.LIZ(null);
        String str = C0C58.LJIIL().LJFF;
        String strLJFF = C309430Bxq.LJFF();
        String strY = y(strLJFF);
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsPushingExternalVideo = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isPushingExternalVideo();
        if (interfaceC1162204ZtIsPushingExternalVideo != null && interfaceC1162204ZtIsPushingExternalVideo.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        int i = this.K;
        if (i > 0) {
            this.K = i - 1;
            z2 = true;
        } else {
            z2 = false;
        }
        for (C641740OzZ c641740OzZ : list) {
            if (C0PP1.LJ(LJLLILLLL())) {
                int iLi = li(c641740OzZ.LIZIZ);
                int iLJLLILLLL = LJLLILLLL();
                HashMap map2 = new HashMap();
                String ktvRoomCurrentSingerIdString = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvRoomCurrentSingerIdString();
                InteractiveSongContext.x.getClass();
                InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
                if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
                    value = "";
                }
                if (iLi >= 0) {
                    SpatialAudioStrategyManager spatialAudioStrategyManager = SpatialAudioStrategyManager.LIZJ;
                    if (spatialAudioStrategyManager == null || (spatialPosition = spatialAudioStrategyManager.LIZJ(map2, iLJLLILLLL, iLi, 0)) == null) {
                        spatialPosition = new SpatialPosition(0, 0, 0);
                    }
                    if (z2) {
                        ALogger.d("SpatialAudio_RadioStreamMixer", "isFirst == true");
                    } else {
                        if (Intrinsics.areEqual(ktvRoomCurrentSingerIdString, Ef(c641740OzZ.LIZIZ)) || Intrinsics.areEqual(value, Ef(c641740OzZ.LIZIZ)) || ((ktvRoomCurrentSingerIdString == null || ktvRoomCurrentSingerIdString.length() == 0) && Intrinsics.areEqual(Ef(c641740OzZ.LIZIZ), C309430Bxq.LIZ()))) {
                            z3 = false;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mixStream spatialAudioStrategyId ");
                        sb.append(iLJLLILLLL);
                        sb.append(" enable :");
                        sb.append(z3);
                        sb.append(" position: ");
                        sb.append(iLi);
                        sb.append(" spatialRegion :");
                        sb.append(spatialPosition);
                        ALogger.d("SpatialAudio_RadioStreamMixer", StringBuilderCache.release(sb));
                        c641740OzZ.LIZIZ(spatialPosition.getX(), spatialPosition.getY(), spatialPosition.getZ());
                        c641740OzZ.LIZ(Boolean.valueOf(z3));
                    }
                    z3 = true;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mixStream spatialAudioStrategyId ");
                    sb2.append(iLJLLILLLL);
                    sb2.append(" enable :");
                    sb2.append(z3);
                    sb2.append(" position: ");
                    sb2.append(iLi);
                    sb2.append(" spatialRegion :");
                    sb2.append(spatialPosition);
                    ALogger.d("SpatialAudio_RadioStreamMixer", StringBuilderCache.release(sb2));
                    c641740OzZ.LIZIZ(spatialPosition.getX(), spatialPosition.getY(), spatialPosition.getZ());
                    c641740OzZ.LIZ(Boolean.valueOf(z3));
                }
            } else {
                ALogger.d("SpatialAudio_RadioStreamMixer", "isSpatialAudioEnable == false");
                c641740OzZ.LIZ(Boolean.FALSE);
            }
            if (isKtvOn() && !TextUtils.isEmpty(strY)) {
                if (zLIZ && z) {
                    if (TextUtils.equals(str, c641740OzZ.LIZIZ)) {
                        c641740OzZ.LIZ = 1;
                        c641740OzZ.LJFF = 1.0d;
                        c641740OzZ.LJI = 1.0d;
                        c641740OzZ.LIZJ = C309430Bxq.LJJJJZI();
                        c641740OzZ.LIZLLL = 0.0d;
                        c641740OzZ.LJ = 0.0d;
                        c641740OzZ.LJIIL = 1;
                        c641740OzZ.LJII = 0;
                    } else {
                        c641740OzZ.LIZ = 1;
                        c641740OzZ.LJFF = 0.1d;
                        c641740OzZ.LJI = 0.1d;
                        c641740OzZ.LIZJ = Ef(c641740OzZ.LIZIZ);
                        c641740OzZ.LIZLLL = 1.0d;
                        c641740OzZ.LJ = 1.0d;
                    }
                } else if (TextUtils.equals(strY, c641740OzZ.LIZIZ)) {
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

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJJIZ(String str, int i, int i2) {
        if (i > 64 && i2 > 64) {
            d1(str, i, i2, "remoteVideoSizeChanged");
        }
    }

    @Override // X.InterfaceC314030CCo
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
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Bdr] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0CBZ] */
    public KtvRoomAnchorWidget(InterfaceC639450Ovs liveStream, RadioStateCallback radioStateCallback, boolean z) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        Intrinsics.checkNotNullExpressionValue(c0c58LJIIL, "inst(...)");
        super(liveStream, c0c58LJIIL);
        this.D = liveStream;
        this.E = z;
        this.K = 5;
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 216));
        this.V = new C295560BbT();
        new C309330Bxg();
        this.L0 = new HashMap(9);
        this.P0 = new HashMap();
        this.v1 = true;
        this.y1 = new C304670BqA();
        this.C1 = new ArrayList<>();
        new ArrayList();
        this.H1 = new C292850BTc();
        yi(new C0CF7(gi()));
        this.N = radioStateCallback;
        this.L1 = new C310000Byl() { // from class: X.0Bdr
            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIJ(List<? extends ILinkPlayerInfoBridge> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.a.C1.clear();
                this.a.C1.addAll(list);
                this.a.dataCenter.lambda$put$1("data_online_changed_list", new ArrayList(list));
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
        this.P1 = new InterfaceC2269091Dku() { // from class: X.0CBZ
            @Override // X.InterfaceC2269091Dku
            public final /* synthetic */ void LIZIZ(boolean z2) {
            }

            @Override // X.InterfaceC2269091Dku
            public final void LIZ(boolean z2) {
                VoiceChatMuteManager voiceChatMuteManager = null;
                if (z2) {
                    this.LIZ.qe(true, "on particular page show");
                    VoiceChatMuteManager voiceChatMuteManager2 = this.LIZ.H;
                    if (voiceChatMuteManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                        voiceChatMuteManager2 = null;
                    }
                    if (voiceChatMuteManager2.LJIILJJIL() == 0) {
                        LinkUserInfoCenterV2 linkUserInfoCenterV2Ch = this.LIZ.Ch();
                        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                        linkUserInfoCenterV2Ch.LJJIZ(3, currentUserIdStr, C0C58.LJIIL().LJFF);
                        VoiceChatMuteManager voiceChatMuteManager3 = this.LIZ.H;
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
                if (this.LIZ.Hi() != 3) {
                    return;
                }
                VoiceChatMuteManager voiceChatMuteManager4 = this.LIZ.H;
                if (voiceChatMuteManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMuteManager");
                } else {
                    voiceChatMuteManager = voiceChatMuteManager4;
                }
                voiceChatMuteManager.LJIIJJI("on particular page close");
            }
        };
    }

    private final void Ci(C312290C5w c312290C5w, int i, int i2) {
        KtvRoomContainerWidget ktvRoomContainerWidget;
        if (!KtvUtilsKt.LJJIJIL(c312290C5w.LIZ, c312290C5w.LIZIZ)) {
            KtvContext.L1.getClass();
            C0PWP.LJI().i.LIZ = null;
            if (KtvUtilsKt.LJJIJIL(i, i2) && (ktvRoomContainerWidget = this.f6767J) != null) {
                ktvRoomContainerWidget.O10();
            }
        } else {
            KtvRoomContainerWidget ktvRoomContainerWidget2 = this.f6767J;
            if (ktvRoomContainerWidget2 != null) {
                ktvRoomContainerWidget2.Oe0();
            }
            ij();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f6768O = jElapsedRealtime;
        this.dataCenter.lambda$put$1("data_room_audio_chat_anchor_uilayout_start_time", Long.valueOf(jElapsedRealtime));
        if (KtvUtilsKt.LJJIJIL(c312290C5w.LIZ, c312290C5w.LIZIZ)) {
            Ai(i, i2, this.P, this.Q, c312290C5w.LIZLLL);
        }
        KtvVideoManager ktvVideoManager = this.W;
        if (ktvVideoManager != null) {
            ktvVideoManager.LJJIFFI(this.P);
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(LinkmicSceneData.class);
        if (filter != null) {
            filter.setData(new LinkmicSceneData(this.P));
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.Pg(ki(this.P), true);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseAnchorLinkWidget, X.C0CL2, X.C0CL8
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
        int iIntValue;
        boolean z;
        C0CCT c0cct;
        HashMap map = new HashMap();
        Intrinsics.checkNotNull(strArr);
        int length = strArr.length;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= length) {
                break;
            }
            Intrinsics.checkNotNull(iArr);
            int volumeState = VolumeAnimUtils.getVolumeState(iArr[i], true);
            ((HashMap) this.L0).put(strArr[i], Integer.valueOf(volumeState));
            String str = strArr[i];
            if (volumeState <= 0) {
                z2 = false;
            }
            map.put(str, Boolean.valueOf(z2));
            i++;
        }
        IBaseUser owner = getMRoom().getOwner();
        if (owner != null) {
            String strY = Ch().y(owner.getIdString());
            if (((HashMap) this.L0).containsKey(strY)) {
                Integer num = (Integer) ((HashMap) this.L0).get(strY);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                KtvRoomContainerWidget ktvRoomContainerWidget = this.f6767J;
                if (ktvRoomContainerWidget != null && (c0cct = ktvRoomContainerWidget.l) != null) {
                    c0cct.LJLLILLLL(iIntValue);
                }
                RadioStateCallback radioStateCallback = this.N;
                if (radioStateCallback != null) {
                    if (iIntValue > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    radioStateCallback.onTalkStateUpdated(strY, z);
                }
            }
        }
        KtvRoomContainerWidget ktvRoomContainerWidget2 = this.f6767J;
        if (ktvRoomContainerWidget2 != null) {
            Map<String, Integer> talkStateMap = this.L0;
            Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
            C0CCT c0cct2 = ktvRoomContainerWidget2.l;
            if (c0cct2 != null) {
                c0cct2.LL(talkStateMap);
            }
        }
        int length2 = strArr.length;
        for (int i2 = 0; i2 < length2; i2++) {
            Map<String, Integer> map2 = this.P0;
            String str2 = strArr[i2];
            Intrinsics.checkNotNull(iArr);
            ((HashMap) map2).put(str2, Integer.valueOf(VolumeAnimUtils.getVolumeState(iArr[i2], true)));
        }
    }

    private final void hj(int i, int i2, boolean z) {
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
                    MiddlewareLiveLogger.inst().sendLog("anchor_ktv_open_success", MapsKt__MapsKt.emptyMap(), IRoom.class, C274780Aj3.class);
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
            if (this.f6769X != null) {
                C310290BzE.LIZJ(i, i2, map);
            }
        }
    }

    public final void B4(ISwitchSceneResponse iSwitchSceneResponse, String str, String str2) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHb;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        KtvRoomContainerWidget ktvRoomContainerWidget;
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
            ALogger.i("KtvRoomAnchorWidget", StringBuilderCache.release(sb));
            return;
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = getLinkUserInfoCenter();
        List<IAnchorLinkUserBridge> linkedUsers = iSwitchSceneResponse.getLinkedUsers();
        ClientUIInfo clientUiInfo = iSwitchSceneResponse.getClientUiInfo();
        if (linkUserInfoCenter != null && linkedUsers != null && clientUiInfo != null) {
            linkUserInfoCenter.F(linkedUsers, clientUiInfo, iSwitchSceneResponse.getVersion(), str, iSwitchSceneResponse.getLinkerContentMap());
        }
        nj(iSwitchSceneResponse.getMultiLiveCoreInfo(), iSwitchSceneResponse.getMultiRtcInfo(), iSwitchSceneResponse.getLiveCoreExtInfo(), iSwitchSceneResponse.getRtcExtInfo());
        if (!KtvUtilsKt.LJJIJIL(scene, uiLayout) && (ktvRoomContainerWidget = this.f6767J) != null) {
            ktvRoomContainerWidget.O10();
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
            qj();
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

    private final void nj(IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge, IMultiRtcInfoBridge iMultiRtcInfoBridge, String str, String str2) {
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        c0c58LJIIL.LJIIZILJ = iMultiLiveCoreInfoBridge;
        c0c58LJIIL.LJIILIIL = iMultiRtcInfoBridge;
        c0c58LJIIL.LJIIJ = str2;
        c0c58LJIIL.LJIIL = str;
    }

    public void LLLLLLZZ(String interactId, boolean z, String reason, boolean z2) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C0CBI c0cbi = this.I;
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
        if (!this.R) {
            this.dataCenter.lambda$put$1("data_task_name_when_open_invite_panel", taskName);
            C292570BSa.LIZ().hh(requestPage, i, 0, new ADListenerS699S0100000_6(this, 7));
            this.R = true;
        }
        if (z && this.f6769X != null) {
            C310290BzE.LIZLLL("anchor");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void Pi(int r10, int r11, int r12, int r13) {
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
            X.0BzE r0 = r9.f6769X
            if (r0 == 0) goto L5a
            r0.LJII(r1, r2, r1, r1)
        L5a:
            return
        L5b:
            if (r10 == 0) goto L73
            r0 = 0
        L5e:
            X.0BzE r1 = r9.f6769X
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomAnchorWidget.Pi(int, int, int, int):void");
    }

    @Override // X.InterfaceC313930CCe
    public void d1(String str, int i, int i2, String str2) {
        int iLJJJJZI;
        AbstractC658900Pm9 abstractC658900Pm9LJIIZILJ;
        String str3;
        if (this.P == 9 && !TextUtils.isEmpty(str)) {
            C0CBI c0cbi = this.I;
            int iLJJIIZI = 0;
            if (c0cbi != null) {
                iLJJJJZI = c0cbi.LJJJJZI();
            } else {
                iLJJJJZI = 0;
            }
            C0CBI c0cbi2 = this.I;
            if (c0cbi2 != null) {
                iLJJIIZI = c0cbi2.LJJIIZI();
            }
            if (iLJJJJZI < 720 && iLJJIIZI < 540) {
                String singerId = C309430Bxq.LJFF();
                String strY = Ch().y(singerId);
                KtvVideoManager ktvVideoManager = this.W;
                String liveCoreInfo = null;
                if (ktvVideoManager != null) {
                    abstractC658900Pm9LJIIZILJ = ktvVideoManager.LJIIZILJ();
                } else {
                    abstractC658900Pm9LJIIZILJ = null;
                }
                KTVLiveCoreInfo kTVLiveCoreInfoKi = Ki();
                if (kTVLiveCoreInfoKi != null && kTVLiveCoreInfoKi.mLiveCoreExtInfoMap != null && kTVLiveCoreInfoKi != null) {
                    liveCoreInfo = kTVLiveCoreInfoKi.getLiveCoreInfo("2");
                }
                String str4 = "";
                if (str == null) {
                    str = "";
                }
                if (str2 != null) {
                    str4 = str2;
                }
                Intrinsics.checkNotNullParameter(singerId, "singerId");
                HashMap map = new HashMap();
                map.put("singer_id", singerId);
                map.put("link_id", str);
                map.put("video_width", Integer.valueOf(i));
                map.put("video_height", Integer.valueOf(i2));
                map.put(MiPushCommandMessage.KEY_REASON, str4);
                if (liveCoreInfo == null) {
                    str3 = "null";
                } else {
                    str3 = liveCoreInfo;
                }
                map.put("live_core_info", str3);
                C0CB7.LJLJJL("update_video_size_with_singer", map);
                if (!TextUtils.isEmpty(liveCoreInfo)) {
                    C0CBI c0cbi3 = this.I;
                    if (c0cbi3 != null) {
                        c0cbi3.LJJLIIIIJ(liveCoreInfo);
                    }
                } else {
                    C0CBI c0cbi4 = this.I;
                    if (c0cbi4 != null) {
                        c0cbi4.LJJLIIIJLJLI();
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ktvAdaptStreamSize from:");
                sb.append(str2);
                sb.append(" singer:");
                sb.append(singerId);
                sb.append(' ');
                sb.append(strY);
                sb.append(' ');
                sb.append(abstractC658900Pm9LJIIZILJ);
                ALogger.w("ttlive_link_video", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ktv stream already adapted, w=");
            sb2.append(iLJJJJZI);
            sb2.append(" h=");
            sb2.append(iLJJIIZI);
            sb2.append(" from=");
            sb2.append(str2);
            ALogger.w("KtvRoomAnchorWidget", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC313930CCe
    public void switchScene(int i, int i2, int i3, String str) {
        if (this.V1) {
            return;
        }
        this.V1 = true;
        if (C309360Bxj.LJIIJJI(this) != null && getMRoom() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Disposable disposableSubscribe = ((LinkApi) LiveClient.get().getService(LinkApi.class)).switchScene(getMRoom().getId(), getMRoom().getId(), i, i2, i3, str).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(239), 35)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS0S1103100_6(this, i, i2, str, jCurrentTimeMillis, i3, 0), 363), new AConsumerS94S0100000_6((Function1) new ALambdaS1S1102100_6(this, i, i2, str, jCurrentTimeMillis, 2), 363));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            getCompositeDisposable().add(disposableSubscribe);
        }
    }

    private final void Ai(int i, int i2, int i3, int i4, boolean z) {
        Pi(i, i2, i3, i4);
        hj(i3, i4, z);
    }

    @Override // X.InterfaceC314030CCo
    public void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> data, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends RoomLinkerContent> map, String reason) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reason, "reason");
        qe(z, reason);
        VoiceChatMuteManager voiceChatMuteManager = this.H;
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
