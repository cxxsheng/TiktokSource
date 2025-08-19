package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.AbstractC19783912Ly;
import X.C04NE;
import X.C04OI;
import X.C04YE;
import X.C05H1;
import X.C078W;
import X.C07ED;
import X.C07KC;
import X.C0BTP;
import X.C0C2G;
import X.C0C3E;
import X.C0C58;
import X.C0C5O;
import X.C0C61;
import X.C0C62;
import X.C0C6S;
import X.C0C7G;
import X.C0C7H;
import X.C0C8B;
import X.C0C8G;
import X.C0C95;
import X.C0CAT;
import X.C0CAV;
import X.C0CAY;
import X.C0CAZ;
import X.C0CB2;
import X.C0CB7;
import X.C0CBA;
import X.C0CBI;
import X.C0CBP;
import X.C0CBT;
import X.C0CBW;
import X.C0CBY;
import X.C0CC1;
import X.C0CCC;
import X.C0CCH;
import X.C0CCM;
import X.C0CCT;
import X.C0CD1;
import X.C0CDJ;
import X.C0CDS;
import X.C0CDT;
import X.C0CEH;
import X.C0CHZ;
import X.C0CIV;
import X.C0CIW;
import X.C0CKM;
import X.C0CKO;
import X.C0CL3;
import X.C0CLC;
import X.C0CLR;
import X.C0PAR;
import X.C0PP1;
import X.C0PWP;
import X.C0Q4F;
import X.C0Q6W;
import X.C0Q6Z;
import X.C0Q7B;
import X.C1469680oEt;
import X.C1483580obJ;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C21248617yr;
import X.C2269111Dkw;
import X.C270180Abd;
import X.C271020Acz;
import X.C274780Aj3;
import X.C292570BSa;
import X.C294740Ba9;
import X.C295700Bbh;
import X.C296230BcY;
import X.C297060Bdt;
import X.C297370BeO;
import X.C297540Bef;
import X.C297850BfA;
import X.C302690Bmy;
import X.C302750Bn4;
import X.C304610Bq4;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C306860Bth;
import X.C306870Bti;
import X.C306880Btj;
import X.C306890Btk;
import X.C307960BvT;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310000Byl;
import X.C310290BzE;
import X.C310440BzT;
import X.C310880C0l;
import X.C311230C1u;
import X.C311350C2g;
import X.C312210C5o;
import X.C312290C5w;
import X.C312360C6d;
import X.C312620C7d;
import X.C312650C7g;
import X.C312970C8m;
import X.C313120C9b;
import X.C313200C9j;
import X.C313870CBy;
import X.C313910CCc;
import X.C314120CCx;
import X.C314470CEg;
import X.C314670CFa;
import X.C315470CIc;
import X.C644470P9m;
import X.C654420Pev;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C668970Q5s;
import X.C918490Zts;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1618680s7D;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC2269091Dku;
import X.InterfaceC270600AcJ;
import X.InterfaceC292650BSi;
import X.InterfaceC304590Bq2;
import X.InterfaceC307540Bun;
import X.InterfaceC311570C3c;
import X.InterfaceC312270C5u;
import X.InterfaceC313180C9h;
import X.InterfaceC313210C9k;
import X.InterfaceC313400CAd;
import X.InterfaceC313580CAv;
import X.InterfaceC314030CCo;
import X.InterfaceC314210CDg;
import X.InterfaceC314230CDi;
import X.InterfaceC315430CHy;
import X.InterfaceC316030CKg;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC654430Pew;
import X.InterfaceC654470Pf0;
import X.InterfaceC659200Pmd;
import X.InterfaceC671650QGa;
import X.InterfaceC918970Zue;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS535S0100000_6;
import Y.ACListenerS62S0101000_6;
import Y.AConsumerS94S0100000_6;
import Y.ADListenerS699S0100000_6;
import Y.AObjectS11S0010000_6;
import Y.AObjectS146S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiHelper;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.linkbase.api.MediaOperation;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.BlackFrameManager;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.RTSVoiceWidget;
import com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkmicStreamInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.live.liveinteract.plantform.spatial.SpatialAudioStrategyManager;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget;
import com.bytedance.android.live.liveinteract.videotalk.themecompetition.ThemedCompetitionWidget;
import com.bytedance.android.live.liveinteract.videotalk.ui.SmoothLeaveRoomManager;
import com.bytedance.android.live.liveinteract.voicechat.MuteStateChecker;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.live.liveinteract.voicechat.dialog.LinkInRoomGuestCancelApplyDialog;
import com.bytedance.android.live.liveinteract.voicechat.dialog.LinkInRoomGuestManageDialog;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget;
import com.bytedance.android.live.liveinteract.widget.widget.ChatRoomGuestAppliedDialog;
import com.bytedance.android.live.liveinteract.widget.widget.LinkFollowGuideDialog;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.live.soloktv.ISoloKtvService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.model.IFastMatchData;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvSingerChangedEvent;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.service.KtvGuestDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.service.KtvRoomGlobalDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.filter.LinkmicSceneData;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkmicMediaParam;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.utils.StringUtils;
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
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS8S0101100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class KtvRoomGuestWidget extends MultiLinkVoiceBaseGuestLinkWidget implements C0CCH, WeakHandler.IHandler, C0CDT, Observer<KVData>, C0CC1, InterfaceC314230CDi, InterfaceC654470Pf0 {
    public Runnable C2;
    public long C3;
    public boolean G2;
    public long G3;
    public boolean H2;
    public int H3;
    public final RadioStateCallback P1;
    public long P2;
    public int P3;
    public boolean T1;
    public long T2;
    public C0CBA V1;
    public long V2;
    public boolean V3;
    public LiveSeiHelper b2;
    public C2269111Dkw b4;
    public KtvRoomContainerWidget g2;
    public KtvVideoManager k4;
    public final Map<String, Integer> l4;
    public final Map<String, Integer> m4;
    public MuteStateChecker n4;
    public long o3;
    public InteractAnimationController o4;
    public boolean p2;
    public C0CEH p4;
    public int q4;
    public String r4;
    public final C297060Bdt s4;
    public QuickInteractWidget t4;
    public final Lazy u2;
    public RTSVoiceWidget u4;
    public BlackFrameManager v2;
    public ThemedCompetitionWidget v4;
    public LinkmicSubtitleBusinessWidget w4;
    public LinkFollowGuideDialog x2;
    public final C312650C7g x4;
    public WeakHandler y2;
    public final C0CBP y4;

    public static void Bk(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs)) {
            interfaceC639450Ovs.stopVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.stopVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1346413144);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200010, "com/bytedance/android/live/pushstream/ILiveStream", "stopVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.stopVideoCapture();
    }

    public static void Ck(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs)) {
            interfaceC639450Ovs.startVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.startVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(905338127);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.startVideoCapture();
    }

    private final void Cl() {
    }

    public static void Dk(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs)) {
            interfaceC639450Ovs.stopVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.stopVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(905338127);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200010, "com/bytedance/android/live/pushstream/ILiveStream", "stopVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.stopVideoCapture();
    }

    private final String Nk(int i) {
        return i == 9 ? "multi_ktv" : i == 10 ? "share_video" : "fm";
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CA4
    public /* bridge */ /* synthetic */ void A2() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void C7() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void E7(int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313320C9v
    public void Fb(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LJJJJ() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313310C9u
    public void LJLIL(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, X.C0CC8
    public void LJLJJI(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, X.C0CC8
    public void LJLLJ(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public void LLFFF(boolean z) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313220C9l
    public void LLIIJLIL(ILinkerMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
        C0PAR.LIZIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313220C9l
    public void LLJJJJLIIL(ILinkSettingNotifyMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLJLL(String str) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
        C0PAR.LIZ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
        C0PAR.LIZJ(str, str2);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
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

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CA3
    public /* bridge */ /* synthetic */ void W4() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void Yd(int i, int i2, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d4270;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget
    public void hi(List invitedList, List list) {
        Intrinsics.checkNotNullParameter(invitedList, "invitedList");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313240C9n
    public void ia(IBaseUser user, Throwable th) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    /* renamed from: if */
    public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
    }

    public boolean isAnchor() {
        return false;
    }

    public boolean isKtvOn() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2
    public void n6(String interactId, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public final void onEvent(C314470CEg c314470CEg) {
    }

    public final void onEvent(LiveEvent liveEvent) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public void onPushStreamQuality(long j, long j2) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public void onUserJoined(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget
    public C0CAV tj() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CCH
    public void FK0() {
        super.FK0();
    }

    @Override // X.InterfaceC314030CCo
    public C0CCM cameraManager() {
        return this.k4;
    }

    public int getCurrentScene() {
        return this.H3;
    }

    @Override // X.InterfaceC314030CCo
    public InterfaceC671650QGa getInteractAnimationService() {
        return this.o4;
    }

    @Override // X.InterfaceC314030CCo
    public InterfaceC659200Pmd getLinkMicSeatCallback() {
        return this.g2;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, X.C0C8F
    public int getScene() {
        return this.H3;
    }

    public C078W Vk() {
        return new C297370BeO();
    }

    @Override // X.InterfaceC314030CCo
    public boolean canSilenceSelf() {
        return isEngineOn();
    }

    public boolean cl() {
        return isEngineOn();
    }

    @Override // X.InterfaceC314030CCo
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter() {
        return Lh();
    }

    @Override // X.C0CC1
    public C0CDJ getLinkVideoClient() {
        return fj();
    }

    public List<ILinkPlayerInfoBridge> getLinkWaitingList() {
        return Lh().h;
    }

    public InterfaceC639450Ovs getLiveStream() {
        return guestLiveStream();
    }

    @Override // X.InterfaceC314030CCo
    public List<ILinkPlayerInfoBridge> getOnlineUserList() {
        return Lh().e;
    }

    public InterfaceC307540Bun getStore() {
        return getMStore();
    }

    @Override // X.C0CC1
    public InterfaceC639450Ovs guestLiveStream() {
        return Wi();
    }

    @Override // X.InterfaceC314030CCo
    public boolean ktvWillAutoSilenceSelf() {
        return sj();
    }

    @Override // X.InterfaceC314030CCo
    public InterfaceC304590Bq2 muteManager() {
        return ij();
    }

    public void removePermitCallback() {
        dk(null);
    }

    @Override // X.InterfaceC314030CCo
    public C0CBI rtcManger() {
        C0CBI c0cbiLLZ = LLZ();
        Intrinsics.checkNotNull(c0cbiLLZ);
        return c0cbiLLZ;
    }

    private final long Gk() {
        return (this.C3 - pj()) / 1000;
    }

    private final int Ik() {
        if (isKtvOn()) {
            return 9;
        }
        return 5;
    }

    private final C296230BcY Qk() {
        return (C296230BcY) this.u2.getValue();
    }

    private final void Zk() {
        ChatMatchWidget chatMatchWidgetTi = Ti();
        if (chatMatchWidgetTi != null) {
            chatMatchWidgetTi.Jg();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget
    public int Oi() {
        C0CBA c0cba = this.V1;
        if (c0cba != null) {
            return c0cba.c;
        }
        return CameraPositionSearchWaitTime.DEFAULT;
    }

    @Override // X.C0CCH
    public void Q2() {
        Runnable runnable = this.C2;
        if (runnable != null) {
            runnable.run();
            this.C2 = null;
        }
    }

    @Override // X.InterfaceC314030CCo
    public List<LinkerHeadRenderInfo> getHeadPointList() {
        C0CCT c0cct;
        KtvRoomContainerWidget ktvRoomContainerWidget = this.g2;
        if (ktvRoomContainerWidget == null || (c0cct = ktvRoomContainerWidget.l) == null) {
            return null;
        }
        return c0cct.getHeadPointList();
    }

    @Override // X.C0C8F
    public String getSource() {
        String source = super.getSource();
        if (source == null) {
            return "";
        }
        return source;
    }

    @Override // X.InterfaceC314030CCo
    public boolean isEngineOn() {
        C0CBI c0cbiLLZ = LLZ();
        if (c0cbiLLZ != null) {
            return c0cbiLLZ.LJJ();
        }
        return false;
    }

    @Override // X.C0CC1
    public boolean isInvited() {
        return Intrinsics.areEqual("invite", Vi());
    }

    @Override // X.InterfaceC314030CCo
    public MuteStateChecker muteChecker() {
        MuteStateChecker muteStateChecker = this.n4;
        if (muteStateChecker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteStateChecker");
            return null;
        }
        return muteStateChecker;
    }

    @Override // X.C0CDT
    public boolean z7() {
        C0CBI c0cbiLLZ = LLZ();
        if (c0cbiLLZ == null || !c0cbiLLZ.LJJ()) {
            return false;
        }
        return true;
    }

    private final void Ak() {
        C654420Pev c654420Pev;
        if (C668970Q5s.LJJIIJZLJL()) {
            return;
        }
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (c654420Pev = ktvContextLJI.i) != null) {
            c654420Pev.LIZIZ.clear();
            c654420Pev.LIZ = null;
        }
    }

    private final boolean Al() {
        C04NE interactFloatWindowService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) == null || !((C0CAZ) interactFloatWindowService).LIZ()) {
            return false;
        }
        return true;
    }

    private final long Fk() {
        return (System.currentTimeMillis() - Math.max(this.C3, this.o3)) / 1000;
    }

    private final void Fl() {
        if (!C0Q6Z.LIZJ().supportAudienceCheckLinker()) {
            return;
        }
        LinkSecurityManager.LIZJ = null;
        LinkSecurityManager.LIZLLL = null;
        LinkSecurityManager.LJ = false;
        LinkSecurityManager.LIZIZ.clear();
    }

    private final long Hk() {
        if (this.G3 < 0) {
            this.G3 = (pj() - this.P2) / 1000;
        }
        return this.G3;
    }

    private final void Jl() {
        if (Ti() != null) {
            ALogger.d("voice_chat", "unloadMatchWidget");
            this.subWidgetManager.unload(Ti());
            Lj(null);
        }
    }

    private final C2269111Dkw Kk() {
        if (this.b4 == null) {
            this.b4 = new C2269111Dkw();
            C2269111Dkw c2269111Dkw = this.b4;
            if (c2269111Dkw != null) {
                c2269111Dkw.LJIIIZ(this.y4);
            }
        }
        C2269111Dkw c2269111Dkw2 = this.b4;
        Intrinsics.checkNotNull(c2269111Dkw2);
        return c2269111Dkw2;
    }

    private final long Rk() {
        return (System.currentTimeMillis() - Math.max(this.o3, this.P2)) / 1000;
    }

    private final long Sk() {
        return (System.currentTimeMillis() - Math.max(this.o3, this.T2)) / 1000;
    }

    private final long Tk() {
        return (System.currentTimeMillis() - Math.max(this.o3, this.V2)) / 1000;
    }

    private final boolean al() {
        if (xh() != 0 && xh() != -1) {
            return true;
        }
        return false;
    }

    private final void fl() {
        InterfaceC316030CKg interfaceC316030CKgLJIIJ;
        InterfaceC313400CAd interfaceC313400CAdB1 = B1();
        if (interfaceC313400CAdB1 != null && (interfaceC316030CKgLJIIJ = interfaceC313400CAdB1.LJIIJ()) != null) {
            interfaceC316030CKgLJIIJ.LJJIIZI("live_end", getMRoom().getId(), null);
        }
    }

    private final void kl() {
        if (this.t4 == null) {
            enableSubWidgetManager();
            this.t4 = new QuickInteractWidget();
            this.subWidgetManager.load(this.t4);
        }
    }

    private final void ml() {
        if (this.v4 == null) {
            enableSubWidgetManager();
            this.v4 = new ThemedCompetitionWidget();
            this.subWidgetManager.load(this.v4);
        }
    }

    public long Jk() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("GuestApplyViewModel");
        if (c1627510sLSLJFF instanceof C294740Ba9) {
            return ((C294740Ba9) c1627510sLSLJFF).bl1();
        }
        return 0L;
    }

    @Override // X.C0CDT
    public Boolean audioMute() {
        InterfaceC639450Ovs interfaceC639450OvsWi;
        if (Wi() == null || (interfaceC639450OvsWi = Wi()) == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC639450OvsWi.audioMute());
    }

    public C310290BzE getLogger() {
        C310290BzE c310290BzEOj = oj();
        if (c310290BzEOj == null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            return new C310290BzE(C309360Bxj.LJIIJJI(this), dataCenter);
        }
        return c310290BzEOj;
    }

    @Override // X.C0CC1
    public int getSelfSilenceType() {
        if (isEngineOn()) {
            VoiceChatMuteManager voiceChatMuteManagerIj = ij();
            Intrinsics.checkNotNull(voiceChatMuteManagerIj);
            return voiceChatMuteManagerIj.LJIILJJIL();
        }
        return -1;
    }

    public void hideFastMatchDialog() {
        if (C302690Bmy.LIZ(getMRoom())) {
            InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
            if (interfaceC292650BSiLIZ != null) {
                interfaceC292650BSiLIZ.close();
                return;
            }
            return;
        }
        ChatMatchWidget chatMatchWidgetTi = Ti();
        if (chatMatchWidgetTi == null) {
            return;
        }
        chatMatchWidgetTi.Ig();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onStop() {
        super.onStop();
        if (C0Q6W.LJFF()) {
            Kk().LJII();
        }
    }

    @Override // X.C0CC1
    public void tryAutoFastMatch() {
        ChatMatchWidget.q = "apply_panel";
        ChatMatchWidget chatMatchWidgetTi = Ti();
        if (chatMatchWidgetTi != null) {
            chatMatchWidgetTi.Kg(null, true, "apply_panel", Boolean.FALSE);
        }
    }

    private final void Il() {
        WidgetManager widgetManager;
        List<Widget> list;
        if (C0Q6W.LJJZZI() && (widgetManager = this.subWidgetManager) != null && (list = widgetManager.widgets) != null && list.size() > 0) {
            Iterator<Widget> it = this.subWidgetManager.widgets.iterator();
            while (it.hasNext()) {
                this.subWidgetManager.unload(it.next());
            }
        }
    }

    private final Long Uk() {
        Long lValueOf = null;
        MicPosTagInfo micPosTagInfo = (MicPosTagInfo) this.dataCenter.get("data_link_mic_pos_tag_info", (String) null);
        if (micPosTagInfo == null || (lValueOf = Long.valueOf(micPosTagInfo.getTagType())) == null || lValueOf.longValue() == 0) {
            if (hj() != null) {
                IMicPosTagInfo iMicPosTagInfoHj = hj();
                Intrinsics.checkNotNull(iMicPosTagInfoHj);
                return Long.valueOf(iMicPosTagInfoHj.getTagType());
            }
            return lValueOf;
        }
        return lValueOf;
    }

    private final void Xk() {
        Client client;
        BlackFrameManager blackFrameManager;
        C0CL3 c0cl3LJJJJIZL;
        C0CBI c0cbiLLZ = LLZ();
        LiveCore liveCore = null;
        if (c0cbiLLZ != null) {
            client = c0cbiLLZ.getClient();
        } else {
            client = null;
        }
        C0CBI c0cbiLLZ2 = LLZ();
        if (c0cbiLLZ2 != null && (c0cl3LJJJJIZL = c0cbiLLZ2.LJJJJIZL()) != null) {
            liveCore = c0cl3LJJJJIZL.LIZIZ;
        }
        if (client != null && liveCore != null && (blackFrameManager = this.v2) != null) {
            blackFrameManager.LIZLLL(new WeakReference<>(client), new WeakReference<>(liveCore));
        }
    }

    private final boolean dl() {
        IInteractService iInteractService;
        Integer numValueOf;
        DataCenter dataCenter = this.dataCenter;
        if ((dataCenter == null || (numValueOf = (Integer) dataCenter.get("data_link_state", (String) 0)) == null) && ((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || (numValueOf = Integer.valueOf(iInteractService.getLinkMode())) == null)) {
            return false;
        }
        numValueOf.intValue();
        return !C270180Abd.LIZ(numValueOf.intValue(), 8);
    }

    private final KtvRoomContainerWidget el() {
        InterfaceC639450Ovs interfaceC639450OvsWi = Wi();
        WidgetManager widgetManager = this.subWidgetManager;
        C0CHZ c0chzIh = Ih();
        KtvContext.L1.getClass();
        return new KtvRoomContainerWidget(interfaceC639450OvsWi, widgetManager, c0chzIh, C0PWP.LJI(), this.P1, Lh(), this.o4, this);
    }

    private final void hl() {
        ILinkMediaManager iLinkMediaManagerLIZ;
        LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget;
        if (this.w4 == null) {
            enableSubWidgetManager();
            this.w4 = new LinkmicSubtitleBusinessWidget();
            InterfaceC313400CAd interfaceC313400CAdB1 = B1();
            if (interfaceC313400CAdB1 != null && (iLinkMediaManagerLIZ = interfaceC313400CAdB1.LIZ()) != null && (linkmicSubtitleBusinessWidget = this.w4) != null) {
                linkmicSubtitleBusinessWidget.c = iLinkMediaManagerLIZ;
            }
            this.subWidgetManager.load(this.w4);
        }
    }

    private final void jl() {
        if (this.H3 == 9 && C0Q6W.LJ().ktvSupportFastMatch() && Ti() == null) {
            ALogger.d("voice_chat", "loadMatchWidget");
            enableSubWidgetManager();
            Lj(new ChatMatchWidget(true, this));
            this.subWidgetManager.load(Ti());
        }
    }

    private final void ll() {
        Widget.WidgetCallback widgetCallback;
        InterfaceC315430CHy interfaceC315430CHy;
        if (this.u4 == null && (widgetCallback = this.widgetCallback) != null && widgetCallback.getWidgetManager() != null) {
            enableSubWidgetManager();
            C0CBI c0cbiLLZ = LLZ();
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = getLinkUserInfoCenter();
            InterfaceC313180C9h interfaceC313180C9hGh = Mh().Gh();
            if (interfaceC313180C9hGh instanceof InterfaceC315430CHy) {
                interfaceC315430CHy = (InterfaceC315430CHy) interfaceC313180C9hGh;
            } else {
                interfaceC315430CHy = null;
            }
            this.u4 = new RTSVoiceWidget(c0cbiLLZ, linkUserInfoCenter, interfaceC315430CHy);
            this.subWidgetManager.load(this.u4);
        }
    }

    private final void ql() {
        this.dataCenter.lambda$put$1("data_multi_lick_dynamic_event_change", new C664430Pv4("linkmic", new C664440Pv5(9, 0, C297540Bef.LIZLLL(), 56), null, null, null, null, 96));
    }

    private final void tk() {
        C654420Pev c654420Pev;
        if (!C668970Q5s.LJJIIJZLJL()) {
            return;
        }
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            c654420Pev = ktvContextLJI.i;
            if (c654420Pev != null) {
                c654420Pev.LIZ = this;
                c654420Pev.LIZ();
            }
        } else {
            c654420Pev = null;
        }
        KtvRoomContainerWidget ktvRoomContainerWidget = this.g2;
        if (ktvRoomContainerWidget != null && c654420Pev != null) {
            c654420Pev.LIZIZ(ktvRoomContainerWidget);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() throws JSONException {
        ViewGroup viewGroup;
        super.onCreate();
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.startObserveKtvElementLoadEnd("ktv");
        }
        vl();
        if (KtvSettingHelper.LJIJ() && (viewGroup = this.containerView) != null && this.dataCenter != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            Disposable disposableLIZIZ = SmoothLeaveRoomManager.LIZIZ(viewGroup, dataCenter);
            if (disposableLIZIZ != null) {
                RxUtilKt.LIZIZ(disposableLIZIZ, Ui());
            }
        }
    }

    public void showCancelApplyDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C07KC c07kc = new C07KC(context);
        c07kc.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a417);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119414);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        c07kc.LIZ(strLJJIII, new ACListenerS535S0100000_6(this, 71));
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        c07kc.LIZIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0CDB
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int i) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
            }
        });
        c07kc.LIZJ();
    }

    private final KtvRoomContainerWidget Ek() {
        boolean z;
        KtvRoomContainerWidget ktvRoomContainerWidget = null;
        Object obj = this.dataCenter.get("ktv_scene_widget", (String) null);
        if ((obj instanceof KtvRoomContainerWidget) && (ktvRoomContainerWidget = (KtvRoomContainerWidget) obj) != null) {
            z = false;
        } else {
            z = true;
        }
        this.H2 = z;
        if (ktvRoomContainerWidget != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KtvRoomGuestWidget, ktvContext:");
            KtvContext.L1.getClass();
            sb.append(C0PWP.LJI());
            ALogger.i("KtvRoomGuestWidget", StringBuilderCache.release(sb));
            ktvRoomContainerWidget.d = this.subWidgetManager;
            ktvRoomContainerWidget.f = this.P1;
            ktvRoomContainerWidget.g = Lh();
            ktvRoomContainerWidget.h = this.o4;
            ktvRoomContainerWidget.e = Ih();
            return ktvRoomContainerWidget;
        }
        return el();
    }

    private final String Lk() {
        boolean z;
        String str;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIIJJI;
        InterfaceC313180C9h interfaceC313180C9hGh = Mh().Gh();
        if (interfaceC313180C9hGh != null && interfaceC313180C9hGh.LJI()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "anchor";
        if (z) {
            str = "anchor";
        } else {
            str = "audience";
        }
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI == null || (interfaceC1162204ZtLJIIJJI = c0c62LJI.LJIIJJI()) == null || !interfaceC1162204ZtLJIIJJI.getValue().booleanValue()) {
            str2 = str;
        }
        InterfaceC313180C9h interfaceC313180C9hGh2 = Mh().Gh();
        if (interfaceC313180C9hGh2 != null && interfaceC313180C9hGh2.LJII()) {
            str2 = "game";
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAdventureService() != null && C644470P9m.LJI) {
            return "meetgame_call";
        }
        return str2;
    }

    private final void Yk() {
        C0C62 c0c62LJI;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        if (C0Q4F.LIZJ() && C668970Q5s.LJJJJL().disableInitEnterRoomInfoOpt()) {
            return;
        }
        EnterRoomInfoResult enterRoomInfoResult = (EnterRoomInfoResult) this.dataCenter.get("data_room_enter_info");
        if (getMRoom() != null && enterRoomInfoResult != null && enterRoomInfoResult.getRoomId() == getMRoom().getRoomId() && (c0c62LJI = C309360Bxj.LJI(this)) != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            value.LJ(new C312290C5w(enterRoomInfoResult.getScene(), enterRoomInfoResult.getUiLayout(), enterRoomInfoResult.getPlayModes(), false, false, null, 32));
        }
    }

    private final void gl() {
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Pk() {
        /*
            r3 = this;
            com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource r0 = r3.Mi()
            if (r0 == 0) goto L3f
            com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource r0 = r3.Mi()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Integer r0 = r0.getInviteSource()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            if (r0 <= 0) goto L3f
            com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource r0 = r3.Mi()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Integer r0 = r0.getInviteSource()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r0.intValue()
        L2c:
            java.lang.String r1 = "invite"
            java.lang.String r0 = r3.Vi()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L41
            if (r2 <= 0) goto L41
            java.lang.String r0 = X.C0CB4.LIZ(r2)
            return r0
        L3f:
            r2 = -1
            goto L2c
        L41:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget.Pk():java.lang.String");
    }

    private final void pl() {
        String strLk;
        long j;
        boolean z;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        String strPk = Pk();
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZ == 5) {
            strLk = "anchor";
        } else {
            strLk = Lk();
        }
        C310290BzE c310290BzEOj = oj();
        IAudienceActionSource iAudienceActionSource = null;
        if (c310290BzEOj != null) {
            int iIk = Ik();
            String strSi = Si();
            int iOi = Oi();
            boolean zAj = aj();
            String strVi = Vi();
            long jFk = Fk();
            Long lValueOf = Long.valueOf(Gk());
            Long lValueOf2 = Long.valueOf(Hk());
            KtvVideoManager ktvVideoManager = this.k4;
            if (ktvVideoManager != null) {
                j = ktvVideoManager.z / 1000;
            } else {
                j = 0;
            }
            List<KtvMusic> listLJJJJLL = C309430Bxq.LJJJJLL();
            KtvVideoManager ktvVideoManager2 = this.k4;
            if (ktvVideoManager2 != null && ktvVideoManager2.A) {
                z = true;
            } else {
                z = false;
            }
            c310290BzEOj.LJJIIZ(iIk, strSi, iOi, zAj, strVi, strLk, jFk, lValueOf, lValueOf2, j, listLJJJJLL, z, this.x4.LIZIZ, getMRoom().getCircleInfo(), Uk(), KtvLoggerHelper.LJJIIJZLJL(9, null), null, ej(), gj(), null, null, strPk, wh());
            iAudienceActionSource = null;
        }
        Bj(iAudienceActionSource);
        C0C58.LJIIL().LJJIIZI = "";
    }

    private final void yk() throws JSONException {
        long jLongValue;
        int i = C0CBW.LIZ;
        getMRoom();
        if (!C0CBW.LIZ()) {
            return;
        }
        C315470CIc c315470CIc = LinkmicApplyFloatWindowManager.y;
        C0CBT c0cbtLJII = C271020Acz.LIZ().LJII(getMRoom().getRoomId());
        if (c0cbtLJII != null) {
            xk(1, new InterfaceC314210CDg() { // from class: X.0CDo
                @Override // X.InterfaceC314210CDg
                public final void onFailure() {
                }

                @Override // X.InterfaceC314210CDg
                public final void onSuccess() {
                }
            }, LinkApi.ApplyStashType.APPLY_WINDOW.ordinal());
            C0C58 c0c58LJIIL = C0C58.LJIIL();
            resetLinkmicReturnRoomParams(c0cbtLJII);
            C0C7H.LJIIJ().LJIILL(1);
            ILinkMicMessageBridge iLinkMicMessageBridge = c0cbtLJII.LJJIII;
            if (iLinkMicMessageBridge != null) {
                c0c58LJIIL.LJIIJ = iLinkMicMessageBridge.getRtcExtInfo();
                c0c58LJIIL.LJIILIIL = iLinkMicMessageBridge.getMultiRtcInfo();
                c0c58LJIIL.LJIJ = iLinkMicMessageBridge.getMcuContent();
                c0c58LJIIL.LJ = iLinkMicMessageBridge.getAnchorLinkMicIdStr();
                InterfaceC313180C9h interfaceC313180C9hGh = Mh().Gh();
                if (interfaceC313180C9hGh != null) {
                    interfaceC313180C9hGh.LJJLIIIJILLIZJL();
                }
                Long l = c0cbtLJII.LJJIIJ;
                if (l != null) {
                    Intrinsics.checkNotNull(l);
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                String str = c0c58LJIIL.LJFF;
                if (str == null) {
                    str = "";
                }
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJI(jLongValue, str);
            }
            C271020Acz.LIZ().s = null;
        }
    }

    @Override // X.C0CC1
    public C0CBT getLinkmicReturnRoomParams() {
        boolean zBooleanValue;
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        DataCenter dataCenter = this.dataCenter;
        MicPosTagInfo micPosTagInfo = null;
        if (dataCenter != null) {
            micPosTagInfo = (MicPosTagInfo) dataCenter.get("data_link_mic_pos_tag_info", (String) null);
            Object obj = this.dataCenter.get("data_link_mic_is_quick_invite", (String) Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            zBooleanValue = ((Boolean) obj).booleanValue();
        } else {
            zBooleanValue = false;
        }
        C0CAY c0cay = new C0CAY();
        c0cay.LIZ = c0c58LJIIL.LJJIL;
        c0cay.LIZLLL = ej();
        c0cay.LJ = Integer.valueOf(c0c58LJIIL.LJJIJL);
        c0cay.LJI = Si();
        c0cay.LJII = Boolean.valueOf(aj());
        c0cay.LJIIIIZZ = Boolean.valueOf(bj());
        c0cay.LJIIIZ = Boolean.valueOf(wj());
        c0cay.LJIIJ = micPosTagInfo;
        c0cay.LJIIJJI = Boolean.valueOf(zBooleanValue);
        c0cay.LJIIL = Long.valueOf(this.P2);
        c0cay.LJIILIIL = Long.valueOf(this.T2);
        c0cay.LJIILJJIL = Long.valueOf(this.V2);
        c0cay.LJIILL = Long.valueOf(this.o3);
        c0cay.LJIILLIIL = Long.valueOf(pj());
        c0cay.LJIIZILJ = Long.valueOf(this.C3);
        c0cay.LJIJ = Long.valueOf(this.G3);
        c0cay.LJIJI = c0c58LJIIL.LJFF;
        c0cay.LJIJJ = Integer.valueOf(c0c58LJIIL.LJIIIZ);
        c0cay.LJIJJLI = Integer.valueOf(C0C7H.LJIIJ().LJI);
        c0cay.LJIL = Boolean.valueOf(c0c58LJIIL.LJJIIJ);
        c0cay.LJJIFFI = Vi();
        c0cay.LJJII = c0c58LJIIL.LJJIIZI;
        return c0cay.LIZ();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        Integer numValueOf;
        C0CBI c0cbiLLZ;
        if (!Al() && (c0cbiLLZ = LLZ()) != null) {
            c0cbiLLZ.onPause();
        }
        if (isEngineOn() && Wi() != null) {
            if (C0Q6W.LJFF()) {
                Kk().LJFF();
            }
            if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).enableCaptureAudioOnBackground(true)) {
                qe(true, "onPause");
                VoiceChatMuteManager voiceChatMuteManagerIj = ij();
                if (voiceChatMuteManagerIj != null && (numValueOf = Integer.valueOf(voiceChatMuteManagerIj.LJIILJJIL())) != null) {
                    if (numValueOf.intValue() == 0) {
                        LinkUserInfoCenterV2 linkUserInfoCenterV2Lh = Lh();
                        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                        linkUserInfoCenterV2Lh.LJJIZ(3, currentUserIdStr, C0C58.LJIIL().LJFF);
                        ij().LJIIJ("onPause");
                    } else if (numValueOf.intValue() == 3) {
                        C0CB7.LJJJJZI(numValueOf.intValue());
                    }
                }
            } else {
                C0CB7.LJJJJ();
            }
            if (!Al()) {
                Lh().onEnterBackground();
            }
            KtvVideoManager ktvVideoManager = this.k4;
            if (ktvVideoManager != null) {
                ktvVideoManager.LJJ();
            }
        }
        lk(false);
        super.onPause();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        C0CBI c0cbiLLZ;
        super.onResume();
        WeakHandler weakHandler = this.y2;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
        lk(true);
        C0CBI c0cbiLLZ2 = LLZ();
        if (c0cbiLLZ2 != null) {
            c0cbiLLZ2.onResume();
        }
        KtvVideoManager ktvVideoManager = this.k4;
        if (ktvVideoManager != null) {
            ktvVideoManager.LJJI();
        }
        if (getCurrentScene() == 9 && this.G2) {
            tl(((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isCurrentUserIsSinger());
            this.G2 = false;
        }
        Lazy lazy = KtvSettingHelper.LIZ;
        if (!((Boolean) KtvSettingHelper.LLFFF.getValue()).booleanValue() ? !(!isEngineOn() || Wi() == null) : !((c0cbiLLZ = LLZ()) == null || !c0cbiLLZ.LJJ())) {
            if (C0Q6W.LJFF()) {
                Kk().LJI();
            }
            Lh().onEnterForeground();
            if ((!C0Q6W.LJFF() || !Kk().LJIILL) && ij().LJIILJJIL() == 3) {
                ij().LJIIJJI("onResume");
            }
            C0CBI c0cbiLLZ3 = LLZ();
            if (c0cbiLLZ3 != null) {
                c0cbiLLZ3.LLILLJJLI(false, "onResume");
            }
            this.dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
        }
        C0CBI c0cbiLLZ4 = LLZ();
        if (c0cbiLLZ4 != null) {
            c0cbiLLZ4.LIZJ(C0PP1.LJ(LJLLILLLL()));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313270C9q
    public void p4() {
        super.p4();
        Fl();
        pl();
        MuteStateChecker muteStateChecker = null;
        if (Wi() != null) {
            this.dataCenter.lambda$put$1("cmd_linker_live_core_release", Boolean.TRUE);
            InterfaceC639450Ovs interfaceC639450OvsWi = Wi();
            if (interfaceC639450OvsWi != null) {
                interfaceC639450OvsWi.release();
            }
            Nj(null);
        }
        C0CBA c0cba = this.V1;
        if (c0cba != null) {
            c0cba.d = false;
            c0cba.h.lambda$put$1("cmd_interact_state_change", new C304610Bq4(4));
            C0C7H.LJIIJ().LJIILL(0);
            if (c0cba.getViewInterface() != 0) {
                ((C0CCH) c0cba.getViewInterface()).Q2();
            }
        }
        C0CBI c0cbiLLZ = LLZ();
        if (c0cbiLLZ != null) {
            c0cbiLLZ.LJJLJ(this);
        }
        C0CDJ c0cdjFj = fj();
        if (c0cdjFj != null) {
            c0cdjFj.release();
        }
        InterfaceC307540Bun mStore = getMStore();
        if (mStore != null) {
            mStore.LJLLL(C306870Bti.LIZIZ, Boolean.FALSE);
        }
        Wj(null);
        MuteStateChecker muteStateChecker2 = this.n4;
        if (muteStateChecker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteStateChecker");
        } else {
            muteStateChecker = muteStateChecker2;
        }
        muteStateChecker.LJFF = 0L;
        muteStateChecker.LJI = 0L;
        this.x4.LIZIZ();
        QuickInteractWidget quickInteractWidget = this.t4;
        if (quickInteractWidget != null) {
            quickInteractWidget.Jg();
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.Pg(Nk(this.H3), false);
        }
    }

    private final void yl() {
        String str;
        ILinkPlayerInfoBridge next;
        String idString;
        Boolean boolLJJJJLI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJJLI;
        ILinkMediaManager iLinkMediaManagerLIZ;
        ILinkMediaManager iLinkMediaManagerLIZ2;
        ILinkMediaManager iLinkMediaManagerLIZ3;
        boolean z = true;
        xk(1, new InterfaceC314210CDg() { // from class: X.0CDn
            @Override // X.InterfaceC314210CDg
            public final void onFailure() {
            }

            @Override // X.InterfaceC314210CDg
            public final void onSuccess() {
            }
        }, LinkApi.ApplyStashType.ONLINE_WINDOW.ordinal());
        String str2 = LinkmicOnlineFloatWindowManager.W;
        Iterator<ILinkPlayerInfoBridge> it = C04OI.LIZ().LLIIJLIL().iterator();
        do {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                IBaseUser user = next.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
            } else {
                return;
            }
        } while (!Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr()));
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeCopy = ILinkPlayerInfoBridgeKt.copy(next);
        if (iLinkPlayerInfoBridgeCopy != null) {
            VoiceChatMuteManager voiceChatMuteManagerIj = ij();
            if (iLinkPlayerInfoBridgeCopy.getSilenceStatus() == 0) {
                z = false;
            }
            voiceChatMuteManagerIj.LJIJI(z);
            C0CBI c0cbiLLZ = LLZ();
            if (c0cbiLLZ != null) {
                c0cbiLLZ.LJIILJJIL(this);
            }
            String str3 = LinkmicOnlineFloatWindowManager.W;
            C0C58 c0c58 = (C0C58) C04OI.LIZ().LJLLILLLL();
            if (c0c58 != null) {
                str = c0c58.LJIIJ;
            }
            C0CBI c0cbiLLZ2 = LLZ();
            if (c0cbiLLZ2 != null) {
                c0cbiLLZ2.LJJJIL(str);
            }
            Nj(C04OI.LIZ().LLIIIILZ());
            Wj(C04OI.LIZ().LLJILJIL());
            C0CBI c0cbiLLJILJILJ = C04OI.LIZ().LLJILJILJ();
            if (B1() != null && c0cbiLLJILJILJ != null && c0cbiLLJILJILJ.getClient() != null) {
                InterfaceC313400CAd interfaceC313400CAdB1 = B1();
                if (interfaceC313400CAdB1 != null && (iLinkMediaManagerLIZ3 = interfaceC313400CAdB1.LIZ()) != null) {
                    InterfaceC316240CLb interfaceC316240CLb = (InterfaceC316240CLb) fj();
                    Intrinsics.checkNotNull(interfaceC316240CLb);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(KtvRoomGuestWidget.class.getSimpleName());
                    sb.append(" restoreLinkmicState");
                    iLinkMediaManagerLIZ3.LLJIJIL(interfaceC316240CLb, StringBuilderCache.release(sb));
                }
                InterfaceC313400CAd interfaceC313400CAdB12 = B1();
                if (interfaceC313400CAdB12 != null && (iLinkMediaManagerLIZ2 = interfaceC313400CAdB12.LIZ()) != null) {
                    Client client = c0cbiLLJILJILJ.getClient();
                    Intrinsics.checkNotNull(client);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(KtvRoomGuestWidget.class.getSimpleName());
                    sb2.append(" restoreLinkmicState");
                    iLinkMediaManagerLIZ2.LLI(client, StringBuilderCache.release(sb2));
                }
                InterfaceC313400CAd interfaceC313400CAdB13 = B1();
                if (interfaceC313400CAdB13 != null && (iLinkMediaManagerLIZ = interfaceC313400CAdB13.LIZ()) != null) {
                    iLinkMediaManagerLIZ.LLJILJIL(C04OI.LIZ().LLILZLL());
                }
            }
            C0C7H.LJIIJ().LJIILL(2);
            C04OI.LIZ().LJJIJ();
            C0C62 c0c62LJI = C309360Bxj.LJI(this);
            if (c0c62LJI != null && (interfaceC1162204ZtLJIJJLI = c0c62LJI.LJIJJLI()) != null) {
                interfaceC1162204ZtLJIJJLI.setValue(Boolean.TRUE);
            }
            if (c0cbiLLJILJILJ != null && (boolLJJJJLI = c0cbiLLJILJILJ.LJJJJLI()) != null) {
                this.dataCenter.lambda$put$1("data_self_is_silenced", Boolean.valueOf(boolLJJJJLI.booleanValue()));
            }
            this.dataCenter.lambda$put$1("data_recover_from_online_float_window_start_subtitle", Boolean.TRUE);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public void LJFF() {
        Client client;
        LiveCore liveCore;
        C0CL3 c0cl3LJJJJIZL;
        if (!isViewValid()) {
            return;
        }
        BlackFrameManager blackFrameManager = this.v2;
        MuteStateChecker muteStateChecker = null;
        if (blackFrameManager != null) {
            C0CBI c0cbiLLZ = LLZ();
            if (c0cbiLLZ != null) {
                client = c0cbiLLZ.getClient();
            } else {
                client = null;
            }
            WeakReference<Client> weakReference = new WeakReference<>(client);
            C0CBI c0cbiLLZ2 = LLZ();
            if (c0cbiLLZ2 != null && (c0cl3LJJJJIZL = c0cbiLLZ2.LJJJJIZL()) != null) {
                liveCore = c0cl3LJJJJIZL.LIZIZ;
            } else {
                liveCore = null;
            }
            blackFrameManager.LIZLLL(weakReference, new WeakReference<>(liveCore));
        }
        if (C0C58.LJIIL().LJJIIJ && Wi() != null) {
            ij().LJIJJLI();
            C0C58.LJIIL().LJJIIJ = false;
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.Pg(Nk(this.H3), false);
        }
        this.C3 = System.currentTimeMillis();
        String strPk = Pk();
        C310290BzE c310290BzEOj = oj();
        if (c310290BzEOj != null) {
            String strSi = Si();
            boolean zAj = aj();
            String strVi = Vi();
            int iLJIIIIZZ = C309430Bxq.LJIIIIZZ(Lh());
            isKtvOn();
            c310290BzEOj.LJJIIJ(strSi, zAj, strVi, iLJIIIIZZ, C309430Bxq.LJJJJLL(), dj(), bj(), wj(), getMRoom().getCircleInfo(), Long.valueOf(Gk()), Long.valueOf(Hk()), Uk(), null, null, ej(), gj(), Pi(), strPk);
        }
        Gj(false);
        Tj(null);
        Hj("");
        if (!yj()) {
            int iLJIILJJIL = ij().LJIILJJIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start link when background, try mute self silenceState=");
            sb.append(iLJIILJJIL);
            ALogger.i("voice_chat", StringBuilderCache.release(sb));
            if (iLJIILJJIL <= 0) {
                LinkUserInfoCenterV2 linkUserInfoCenterV2Lh = Lh();
                String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                linkUserInfoCenterV2Lh.LJJIZ(3, currentUserIdStr, C0C58.LJIIL().LJFF);
                ij().LJIIJ("start on background");
                qe(true, "start on background");
            }
            Lh().onEnterBackground();
        }
        C0CBA c0cba = this.V1;
        if (c0cba != null) {
            c0cba.d = true;
            c0cba.c = CameraPositionSearchWaitTime.DEFAULT;
            c0cba.h.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
            C0C7H.LJIIJ().LJIILL(2);
        }
        MuteStateChecker muteStateChecker2 = this.n4;
        if (muteStateChecker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMuteStateChecker");
        } else {
            muteStateChecker = muteStateChecker2;
        }
        muteStateChecker.LIZIZ();
        InterfaceC307540Bun mStore = getMStore();
        if (mStore != null) {
            mStore.LJLLL(C306880Btj.LIZIZ, Boolean.FALSE);
        }
        String str = C0C58.LJIIL().LJFF;
        if (!TextUtils.isEmpty(str)) {
            C312650C7g c312650C7g = this.x4;
            Intrinsics.checkNotNull(str);
            c312650C7g.LIZJ(str, true);
        } else {
            this.x4.LIZIZ();
        }
        if (isKtvOn() && !Intrinsics.areEqual(C309430Bxq.LJFF(), C309430Bxq.LJJJJZI()) && Wi() != null) {
            ALogger.w("ttlive_link", "stopVideoCapture since not singer!");
            InterfaceC639450Ovs interfaceC639450OvsWi = Wi();
            if (interfaceC639450OvsWi != null) {
                Bk(interfaceC639450OvsWi);
            }
            C0CB7.LJJIIJ(C309430Bxq.LJFF(), true);
        }
        El("on_start_rtc_success");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        InterfaceC1162704Zy<C1627510sLS> interfaceC1162704ZyLIZ;
        Widget.WidgetCallback widgetCallback;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa;
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialogZi;
        LinkFollowGuideDialog linkFollowGuideDialog;
        C0CBI c0cbiLJLJLJ;
        VoiceChatMuteManager voiceChatMuteManagerIj;
        ALogger.i("KtvRoomGuestWidget", "onDestroy");
        BlackFrameManager blackFrameManager = this.v2;
        if (blackFrameManager != null) {
            blackFrameManager.LIZIZ();
        }
        if (((Boolean) KtvSettingHelper.LIZJ.getValue()).booleanValue()) {
            SmoothLeaveRoomManager.LIZ(this.dataCenter);
        }
        Fl();
        if (C0Q6W.LJFF()) {
            Kk().LJ();
        }
        C0CKM c0ckm = C0CKM.LJFF;
        C0CKM.LJIILIIL(c0ckm);
        InteractAnimationController interactAnimationController = this.o4;
        if (interactAnimationController != null) {
            interactAnimationController.LJIIJJI();
        }
        if (isEngineOn()) {
            pl();
            C0CB7.LJJLL();
        }
        if (isKtvOn() && oj() != null) {
            C310290BzE.LJIJJ(Rk());
        }
        C310290BzE c310290BzEOj = oj();
        if (c310290BzEOj != null) {
            c310290BzEOj.LJJ(null, null, null, null);
        }
        HashMap<String, String> map = new HashMap<>();
        if (C668970Q5s.LJJJI()) {
            map.put("room_id", String.valueOf(getMRoom().getId()));
            String anchorId = getMRoom().getAnchorId();
            anchorId.toString();
            map.put("anchor_id", anchorId);
            map.put("live_type", C0C7G.LIZ(getMRoom().getStreamType()));
        }
        C310290BzE c310290BzEOj2 = oj();
        Object obj = null;
        if (c310290BzEOj2 != null) {
            c310290BzEOj2.LJIJ(map, Rk(), 9, null, KtvLoggerHelper.LJJIIJZLJL(9, null), getMRoom().getCircleInfo(), false, null);
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJJLIL(Long.valueOf(Sk()), map);
        TalkRoomLogUtils.LJJLJ(Long.valueOf(Tk()), map);
        DataCenter dataCenter = this.dataCenter;
        Boolean bool = Boolean.FALSE;
        dataCenter.lambda$put$1("data_enter_room_is_quick_invite", bool);
        this.dataCenter.lambda$put$1("data_self_is_silenced", bool);
        this.dataCenter.removeObserver(this);
        C0C58.LJIIL().LJIILIIL(bool);
        if (xj() && (voiceChatMuteManagerIj = ij()) != null) {
            voiceChatMuteManagerIj.LJIILIIL();
        }
        C0C8G c0c8gNh = Nh();
        if (c0c8gNh != null && (c0cbiLJLJLJ = c0c8gNh.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJJLJ(this);
        }
        KtvVideoManager ktvVideoManager = this.k4;
        if (ktvVideoManager != null) {
            ktvVideoManager.LJIILLIIL();
        }
        C0CBA c0cba = this.V1;
        if (c0cba != null) {
            c0cba.detachView();
        }
        this.x4.LIZIZ();
        C0CEH c0ceh = this.p4;
        if (c0ceh != null) {
            c0ceh.LIZJ(this.H3);
        }
        if (Xh()) {
            Lh().B(this.s4);
            if (C0Q6W.LJLJJI().LJIIL()) {
                Lh().I();
            } else {
                Lh().detach();
            }
        }
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.close();
        }
        LinkFollowGuideDialog linkFollowGuideDialog2 = this.x2;
        if (linkFollowGuideDialog2 != null && linkFollowGuideDialog2.isShowing() && (linkFollowGuideDialog = this.x2) != null) {
            linkFollowGuideDialog.dismiss();
        }
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialogZi2 = Zi();
        if (guestTalkBeInvitedDialogZi2 != null && guestTalkBeInvitedDialogZi2.isShowing() && (guestTalkBeInvitedDialogZi = Zi()) != null) {
            guestTalkBeInvitedDialogZi.dismiss();
        }
        if (!C0Q6W.LJJJJZI() && !Ui().isDisposed()) {
            Ui().dispose();
        }
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1162204ZtKa = c0c62LJI.Ka()) != null) {
            interfaceC1162204ZtKa.setValue(bool);
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.kh();
        }
        C0C58.LJIIL().LJJIIZI = "";
        if (C0Q6W.LJLI() && (widgetCallback = this.widgetCallback) != null && widgetCallback.getWidgetManager() != null && this.widgetCallback.getWidgetManager().getContext() == null) {
            this.subWidgetManager = null;
        }
        if (!dl() && !this.H2) {
            C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
            if (c0c62LJI2 != null && (interfaceC1162704ZyLIZ = c0c62LJI2.LIZ()) != null) {
                interfaceC1162704ZyLIZ.setValue(null);
            }
            KtvRoomContainerWidget ktvRoomContainerWidget = this.g2;
            if (ktvRoomContainerWidget != null) {
                ktvRoomContainerWidget.sU0();
            }
        } else {
            obj = null;
            ul(new C312290C5w(0, 0, null, false, false, null, 60), false);
        }
        Ak();
        super.onDestroy();
        C0C62 c0c62LJI3 = C309360Bxj.LJI(this);
        if (c0c62LJI3 != null && (interfaceC1702406epLJIJ = c0c62LJI3.LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
            value.al1();
        }
        C312620C7d.LIZ();
        c0ckm.LJIIJJI();
        Il();
        LJLLL(C306860Bth.LIZIZ, obj);
        C311230C1u.LIZ();
        C0CBI c0cbiLLZ = LLZ();
        if (c0cbiLLZ != null) {
            c0cbiLLZ.LIZJ(false);
        }
        if (C0Q6W.LJJJJZI()) {
            Ui().clear();
        }
    }

    private final void vl() throws JSONException {
        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epOc;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        C0C62 c0c62LJI;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ALJIJI;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe2;
        C0Q7B themeManager;
        IRoom mRoom;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII;
        C0CBI c0cbiLLZ;
        C0CDS c0cdsLJJIII;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIIJJI;
        ALogger.i("KtvRoomGuestWidget", "realOnCreate");
        C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
        if (c0c62LJI2 != null && (interfaceC1162204ZtLJIIJJI = c0c62LJI2.LJIIJJI()) != null) {
            interfaceC1162204ZtLJIIJJI.setValue(Boolean.FALSE);
        }
        fk(C311230C1u.LIZIZ(this));
        C0C62 c0c62LJI3 = C309360Bxj.LJI(this);
        if (c0c62LJI3 != null && (interfaceC1702406epLJJ = c0c62LJI3.LJJ()) != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value2.LJJIII()) != null && (c0cbiLLZ = LLZ()) != null && (c0cdsLJJIII = c0cbiLLZ.LJJIII()) != null) {
            c0cdsLJJIII.LIZ(c312290C5wLJJIII);
        }
        C0C58.LJIIL().LJJIII = 5;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.o4 = new InteractAnimationController(dataCenter);
        C0CKO c0cko = (C0CKO) C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(251)).getFirst();
        c0cko.Zk1().LIZLLL(this.o4);
        C183Q.LIZ(C0CKO.class, c0cko);
        Pair pairLIZ = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(252));
        KtvGuestDataContext ktvGuestDataContext = (KtvGuestDataContext) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        ((InterfaceC1702506eq) ktvGuestDataContext.b.LIZ(ktvGuestDataContext, KtvGuestDataContext.c[0])).LIZLLL(this);
        C183Q.LIZ("voice_chat_guest_context", ktvGuestDataContext);
        Ui().add(disposable);
        Pair pairLIZ2 = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(253));
        KtvRoomGlobalDataContext ktvRoomGlobalDataContext = (KtvRoomGlobalDataContext) pairLIZ2.getFirst();
        Disposable disposable2 = (Disposable) pairLIZ2.getSecond();
        C951570alE c951570alE = ktvRoomGlobalDataContext.b;
        KProperty<?>[] kPropertyArr = KtvRoomGlobalDataContext.e;
        ((InterfaceC1702506eq) c951570alE.LIZ(ktvRoomGlobalDataContext, kPropertyArr[0])).LIZLLL(this);
        C183Q.LIZ("voice_chat_admin_context", ktvRoomGlobalDataContext);
        Ui().add(disposable2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.P2 = jCurrentTimeMillis;
        long j = TalkRoomLogUtils.LJIL;
        long j2 = jCurrentTimeMillis - j;
        if (j2 < 0 || j2 > 15000) {
            j = jCurrentTimeMillis;
        }
        this.T2 = j;
        TalkRoomLogUtils.LJIL = 0L;
        long j3 = TalkRoomLogUtils.LJJI;
        long j4 = jCurrentTimeMillis - j3;
        if (j4 >= 0 && j4 <= 15000) {
            jCurrentTimeMillis = j3;
        }
        this.V2 = jCurrentTimeMillis;
        TalkRoomLogUtils.LJJI = 0L;
        ((InterfaceC1702506eq) ktvRoomGlobalDataContext.c.LIZ(ktvRoomGlobalDataContext, kPropertyArr[1])).LIZLLL(Lh());
        enableSubWidgetManager();
        ml();
        KtvRoomContainerWidget ktvRoomContainerWidgetEk = Ek();
        this.g2 = ktvRoomContainerWidgetEk;
        zl(ktvRoomContainerWidgetEk);
        final KtvRoomContainerWidget ktvRoomContainerWidget = this.g2;
        final C0CHZ c0chzIh = Ih();
        final KtvRoomGuestWidget$realOnCreate$videoSeiCallback$1 ktvRoomGuestWidget$realOnCreate$videoSeiCallback$1 = new KtvRoomGuestWidget$realOnCreate$videoSeiCallback$1(this);
        C0CD1 c0cd1 = new C0CD1(ktvRoomContainerWidget, c0chzIh, ktvRoomGuestWidget$realOnCreate$videoSeiCallback$1) { // from class: X.0CBf
            public final KtvRoomContainerWidget a;
            public final C0CHZ b;
            public final Function1<SeiAppData, Unit> c;

            @Override // X.C0CD1, X.InterfaceC21043117Gg
            public final void LJLL(VideoStateSeiData videoStateSeiData) {
                C0CCT c0cct;
                KtvRoomContainerWidget ktvRoomContainerWidget2 = this.a;
                if (ktvRoomContainerWidget2 != null && (c0cct = ktvRoomContainerWidget2.l) != null) {
                    c0cct.LJLL(videoStateSeiData);
                }
            }

            @Override // X.C0CD1, X.InterfaceC909140Zen
            public final void onSeiUpdated(SeiAppData seiAppData) {
                AbstractC315700CIz abstractC315700CIz;
                if (seiAppData != null && ((Boolean) C668970Q5s.LLIIIJ.getValue(null, C668970Q5s.LIZ[110])).booleanValue()) {
                    C0CHZ c0chz = this.b;
                    if (c0chz != null && (abstractC315700CIz = c0chz.LJJIII) != null) {
                        abstractC315700CIz.LJFF(seiAppData);
                    }
                    this.c.invoke(seiAppData);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(ktvRoomGuestWidget$realOnCreate$videoSeiCallback$1, "onSeiCallback");
                this.a = ktvRoomContainerWidget;
                this.b = c0chzIh;
                this.c = ktvRoomGuestWidget$realOnCreate$videoSeiCallback$1;
            }
        };
        this.b2 = new LiveSeiHelper(c0cd1, c0cd1);
        this.V1 = new C0CBA(getMRoom(), this.dataCenter, C309360Bxj.LJI(this), Mh());
        IRoom mRoom2 = getMRoom();
        LinkUserInfoCenterV2 linkUserInfoCenterV2Lh = Lh();
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        Zj(new VoiceChatMuteManager(mRoom2, false, linkUserInfoCenterV2Lh, dataCenter2, this, this));
        ij().LJIIIZ();
        ij().LIZIZ(this, new Observer() { // from class: X.0C40
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C0C3E c0c3eLIZ = C292570BSa.LIZ();
                if (c0c3eLIZ != null) {
                    c0c3eLIZ.bh(!zBooleanValue);
                }
            }
        });
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        this.n4 = new MuteStateChecker(dataCenter3, Lh(), ij());
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "KtvRoomGuestWidget_realOnCreate_mHandler");
        this.y2 = weakHandler;
        DataCenter dataCenter4 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
        gk(new C310290BzE(C309360Bxj.LJIIJJI(this), dataCenter4));
        C0CBI c0cbiLLZ2 = LLZ();
        if (c0cbiLLZ2 != null && (mRoom = getMRoom()) != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            DataCenter dataCenter5 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter5, "dataCenter");
            this.k4 = new KtvVideoManager(context, mRoom, false, dataCenter5, c0cbiLLZ2, Lh());
        }
        gl();
        kl();
        hl();
        if (!C0Q6W.LJLJJI().LJIIL()) {
            Lh().L = Xi();
            Lh().LIZIZ();
        }
        ((InterfaceC1702506eq) ktvRoomGlobalDataContext.d.LIZ(ktvRoomGlobalDataContext, kPropertyArr[2])).LIZLLL(this.subWidgetManager);
        C0CBA c0cba = this.V1;
        if (c0cba != null) {
            c0cba.attachView(this);
        }
        this.dataCenter.observe("cmd_video_talk_guest_battle_open_panel", this);
        this.dataCenter.observe("cmd_open_interact_manage_dialog_by_anchor", this);
        this.dataCenter.observe("cmd_audio_talk_invite", this);
        this.dataCenter.observe("cmd_show_guest_apply_dialog", this);
        this.dataCenter.observe("cmd_operate_interact_media", this);
        Lh().K(this.s4);
        xl(C314470CEg.class, new AConsumerS94S0100000_6(this, 370));
        xl(LiveEvent.class, new AConsumerS94S0100000_6(this, 371));
        xl(C1483580obJ.class, new AConsumerS94S0100000_6(this, 372));
        xl(C312210C5o.class, new AConsumerS94S0100000_6(this, 373));
        xl(C314120CCx.class, new AConsumerS94S0100000_6(this, 365));
        xl(C0CCC.class, new AConsumerS94S0100000_6(this, 366));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (themeManager = iInteractService.getThemeManager(false)) != null) {
            themeManager.LJIILIIL(1, this, new AObjectS146S0100000_6(this, 100));
            IVoiceLiveTheme voiceLiveTheme = getMRoom().getVoiceLiveTheme();
            if (voiceLiveTheme != null) {
                themeManager.LIZJ(voiceLiveTheme, 1);
            }
        }
        C0C7H.LJIIJ().LJII.observe(this, new AObjectS11S0010000_6(1));
        this.p4 = new C0CEH(getMRoom(), Lh());
        if (C0Q6W.LJFF() && (getContext() instanceof FragmentActivity)) {
            C2269111Dkw c2269111DkwKk = Kk();
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c2269111DkwKk.LJIIIIZZ((FragmentActivity) context2);
        }
        if (c0c62LJI3 != null) {
            Disposable disposableObserverCurrentIsSinger = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).observerCurrentIsSinger(null, false, new AConsumerS94S0100000_6(this, 367));
            if (disposableObserverCurrentIsSinger != null) {
                RxUtilKt.LIZIZ(disposableObserverCurrentIsSinger, Ui());
            }
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = c0c62LJI3.LJJ();
            if (interfaceC1702406epLJJ2 != null && (value = interfaceC1702406epLJJ2.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe2 = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 614), 364))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, Ui());
            }
            InterfaceC1616790s4A<KtvSingerChangedEvent> interfaceC1616790s4AKtvComponentSingerChangedEvent = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).ktvComponentSingerChangedEvent();
            if (interfaceC1616790s4AKtvComponentSingerChangedEvent != null) {
                Ui().add(interfaceC1616790s4AKtvComponentSingerChangedEvent.onEvent().subscribe(new AConsumerS94S0100000_6(this, 368)));
            }
        }
        Yk();
        if (isKtvOn() && oj() != null) {
            C310290BzE.LJIJI();
        }
        if (!isKtvOn() || (isKtvOn() && C0Q6W.LJ().ktvSupportFastMatch())) {
            jl();
        }
        String str = LinkmicOnlineFloatWindowManager.W;
        if (C04OI.LIZ().LLJILJILJ() != null) {
            yl();
        }
        ll();
        yk();
        InterfaceC1162204Zt<Boolean> hasBgm = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getHasBgm();
        if (hasBgm != null) {
            Ui().add(hasBgm.onValueChanged().subscribe(new AConsumerS94S0100000_6(this, 369)));
        }
        if (C0Q6W.LLIIL() && (c0c62LJI = C309360Bxj.LJI(this)) != null && (interfaceC1616790s4ALJIJI = c0c62LJI.LJIJI()) != null) {
            Ui().add(RxUtilKt.LJIIJ(interfaceC1616790s4ALJIJI.onEvent(), "KtvRoomGuestWidget", new ALambdaS890S0100000_6(this, 615)));
        }
        C0CBY.c.getClass();
        C0CBY c0cbyLIZ = C313910CCc.LIZ();
        if (c0cbyLIZ != null && (interfaceC1162204ZtAl1 = c0cbyLIZ.al1()) != null && (observableOnValueChanged = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 616), 364))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, Ui());
        }
        C0CKM.LJFF.LJIIJ(this.dataCenter);
        InterfaceC1618680s7D value3 = null;
        TalkRoomLogUtils.LJIJJLI = null;
        BlackFrameManager blackFrameManager = new BlackFrameManager(getMRoom(), this.dataCenter, getLinkUserInfoCenter());
        this.v2 = blackFrameManager;
        blackFrameManager.LIZ();
        Xk();
        if (C0Q6W.LJJIIJZLJL() && C0Q6W.LJJIIJ()) {
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
            if (interfaceC1591810rPsLJIIJJI != null && (interfaceC1702406epOc = interfaceC1591810rPsLJIIJJI.oc()) != null) {
                value3 = interfaceC1702406epOc.getValue();
            }
            if ((value3 instanceof InterfaceC1618680s7D) && value3 != null) {
                value3.H1(26);
                ALogger.i("KtvRoomGuestWidget", "[LinkmicIconDoubleCheck] voiceChatRoomGuestWidget load refresh icon");
            }
        }
        InterfaceC313400CAd interfaceC313400CAdB1 = B1();
        if (interfaceC313400CAdB1 != null) {
            interfaceC313400CAdB1.LJIILLIIL(new C0CLC() { // from class: X.0C9Q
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
                public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j5, String str2, String str3) {
                    return C313020C8r.LJIIIZ(str2, str3);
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
                public final Pair<Boolean, String> LJII() {
                    InterfaceC267380ATd adventureService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAdventureService();
                    if (adventureService != null && ((C300370BjE) adventureService).LIZIZ(true)) {
                        return new Pair<>(Boolean.TRUE, "adventureCall");
                    }
                    C299980Bib.d.getClass();
                    if (C299990Bic.LIZLLL(true)) {
                        return new Pair<>(Boolean.TRUE, "GuestLinkCall");
                    }
                    return new Pair<>(Boolean.FALSE, "");
                }

                @Override // X.C0CLC
                public final Pair<Boolean, String> LJI() {
                    InterfaceC267380ATd adventureService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAdventureService();
                    if (adventureService != null && ((C300370BjE) adventureService).LIZIZ(false)) {
                        return new Pair<>(Boolean.TRUE, "adventureCall");
                    }
                    C299980Bib.d.getClass();
                    if (C299990Bic.LIZLLL(false)) {
                        return new Pair<>(Boolean.TRUE, "GuestLinkCall");
                    }
                    return new Pair<>(Boolean.FALSE, "");
                }
            }, true);
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null && (filter instanceof IMiddlewarePageFilter) && TextUtils.equals(((IMiddlewarePageFilter) filter).getLinkMicFloatHint(), ProfileManager.VERSION)) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119bba));
        }
    }

    public void F5(int i) {
        rl(i);
    }

    @Override // X.C0CC1
    public void onClickToolbar(int i) {
        rl(i);
    }

    @Override // X.InterfaceC314030CCo
    public void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv) {
        Pj(interfaceC313580CAv);
    }

    @Override // X.InterfaceC314030CCo
    public void setPermitCallback(C0C95 c0c95) {
        dk(c0c95);
    }

    @Override // X.InterfaceC314030CCo
    public void onSwitchSceneMessage(ILinkMicMessageBridge iLinkMicMessageBridge) {
        if (iLinkMicMessageBridge != null) {
            L3(iLinkMicMessageBridge);
        }
    }

    private final void zl(KtvRoomContainerWidget ktvRoomContainerWidget) {
        C296230BcY c296230BcYQk = Qk();
        if (c296230BcYQk != null && ktvRoomContainerWidget != null) {
            ktvRoomContainerWidget.Hh(c296230BcYQk);
        }
    }

    @Override // X.InterfaceC314230CDi
    public void Z4(ILinkPlayerInfoBridge info) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        Kl(info);
    }

    public void apply(C312970C8m applyParams) {
        Intrinsics.checkNotNullParameter(applyParams, "applyParams");
        x4(applyParams, null);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        isViewValid();
    }

    public void logChatMatchClick(int i) {
        new C302750Bn4(getMRoom()).LIZLLL(i, false);
    }

    public final void onEvent(C1483580obJ c1483580obJ) {
        KtvRoomContainerWidget ktvRoomContainerWidget = this.g2;
        if (ktvRoomContainerWidget != null) {
            boolean z = c1483580obJ.LIZIZ;
            C0CCT c0cct = ktvRoomContainerWidget.l;
            if (c0cct != null) {
                c0cct.LJLLL(z);
            }
        }
    }

    private final void El(String str) {
        if (!C0Q6Z.LIZJ().supportAudienceCheckLinker()) {
            return;
        }
        LinkSecurityManager.LIZJ = new C0CIV() { // from class: X.0CCa
            @Override // X.C0CIV
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C0CIV
            public final int LIZ() {
                C0CBI c0cbiLLZ = this.LIZ.LLZ();
                if (c0cbiLLZ != null) {
                    return c0cbiLLZ.LJJIZ();
                }
                return 0;
            }

            @Override // X.C0CIV
            public final boolean LIZJ() {
                C0CBI c0cbiLLZ = this.LIZ.LLZ();
                if (c0cbiLLZ != null) {
                    return c0cbiLLZ.LJZ();
                }
                return false;
            }
        };
        LinkSecurityManager.LIZLLL = new C0CIW() { // from class: X.0CBn
            @Override // X.C0CIW
            public final Config.MixStreamType getMixStreamType() {
                return Config.MixStreamType.NONE;
            }

            @Override // X.C0CIW
            public final boolean LIZ() {
                AtomicBoolean atomicBoolean;
                BlackFrameManager blackFrameManager = this.LIZ.v2;
                if (blackFrameManager == null || (atomicBoolean = blackFrameManager.LJIIIZ) == null || !atomicBoolean.get()) {
                    return false;
                }
                return true;
            }

            @Override // X.C0CIW
            public final String getRtcExtInfo() {
                Client client;
                C641020OyP config;
                String str2;
                C0CBI c0cbiLLZ = this.LIZ.LLZ();
                if (c0cbiLLZ == null || (client = c0cbiLLZ.getClient()) == null || (config = client.getConfig()) == null || (str2 = config.LIZLLL) == null) {
                    return "";
                }
                return str2;
            }
        };
        LinkSecurityManager.LJ("live", str, false);
    }

    private final boolean bl(LinkMicGuideMessage.AnchorGuideInfo anchorGuideInfo) {
        for (LinkMicGuideMessage.AnchorGuideInfoItem anchorGuideInfoItem : anchorGuideInfo.infoItems) {
            if (anchorGuideInfoItem != null && !TextUtils.isEmpty(anchorGuideInfoItem.content)) {
                return true;
            }
        }
        return false;
    }

    public final void Dl(KtvSingerChangedEvent ktvSingerChangedEvent) {
        C0CCT c0cct;
        if (C0PP1.LJ(LJLLILLLL())) {
            ALogger.d("SpatialAudio_KtvRoomGuestWidget", "singerChanged updateSpatialAudioPosition------");
            KtvRoomContainerWidget ktvRoomContainerWidget = this.g2;
            if (ktvRoomContainerWidget != null && (c0cct = ktvRoomContainerWidget.l) != null) {
                c0cct.LJLLJ();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public void LLLILZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWarn: ");
        sb.append(str);
        ALogger.w("voice_chat", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC314030CCo
    public void accept(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        InterfaceC313210C9k interfaceC313210C9kR1 = Mh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJJIJLIJ(user);
        }
    }

    @Override // X.InterfaceC314030CCo
    public void invite(C313120C9b params) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.H3 == 9) {
            i = 64;
        } else {
            i = 8;
        }
        params.LIZJ = i;
        InterfaceC313210C9k interfaceC313210C9kR1 = Mh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.invite(params);
        }
    }

    @Override // X.InterfaceC314030CCo
    public void kickOut(IBaseUser targetUser) {
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        InterfaceC313210C9k interfaceC313210C9kR1 = Mh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJFF(targetUser, "admin_stop_normal");
        }
    }

    public final void onEvent(C312210C5o c312210C5o) {
        C0CCM c0ccmCameraManager;
        KtvRoomContainerWidget ktvRoomContainerWidget;
        if (c312210C5o.LIZ == 1 && (c0ccmCameraManager = cameraManager()) != null && c0ccmCameraManager.LJIIIIZZ() && (ktvRoomContainerWidget = this.g2) != null) {
            ktvRoomContainerWidget.uh();
        }
    }

    @Override // X.C0CC1
    public void tryFastMatch(String str) {
        ChatMatchWidget chatMatchWidgetTi = Ti();
        if (chatMatchWidgetTi != null) {
            if (str == null) {
                str = "";
            }
            chatMatchWidgetTi.Kg(null, true, str, Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313250C9o
    public void u(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.u(message);
        ISoloKtvService iSoloKtvService = (ISoloKtvService) ServiceManager.getService(ISoloKtvService.class);
        if (iSoloKtvService != null) {
            iSoloKtvService.onGuestLinkPermit();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313290C9s
    public void Ia(IBaseUser user) {
        LinkInRoomGuestManageDialog linkInRoomGuestManageDialog;
        LinkInRoomGuestManageDialog linkInRoomGuestManageDialog2;
        Intrinsics.checkNotNullParameter(user, "user");
        String nickName = user.getNickName();
        Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a207, ILinkPlayerInfoBridge.Companion.getUserNameWithCut(nickName)));
        KtvRoomContainerWidget ktvRoomContainerWidget = this.g2;
        if (ktvRoomContainerWidget != null && (linkInRoomGuestManageDialog = ktvRoomContainerWidget.f6742t) != null && linkInRoomGuestManageDialog.isShowing() && (linkInRoomGuestManageDialog2 = ktvRoomContainerWidget.f6742t) != null) {
            linkInRoomGuestManageDialog2.dismiss();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313270C9q
    public void LLZLL(C0CLR error) {
        Intrinsics.checkNotNullParameter(error, "error");
        super.LLZLL(error);
        if (oj() != null) {
            C310290BzE.LJJIIJZLJL(Vi(), Si(), ej(), Pi(), Pk(), error.LIZ, error.LIZIZ);
        }
    }

    public final void onEvent(C314120CCx c314120CCx) {
        Iterator<String> it = c314120CCx.LIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual("30000001", it.next())) {
                if (oj() != null) {
                    String ownerUserIdString = getMRoom().getOwnerUserIdString();
                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                    C310290BzE.LJJIJIIJIL(ownerUserIdString, c314120CCx.LIZIZ);
                    return;
                }
                return;
            }
        }
    }

    public void showFastMatchDialog(String str) {
        if (C302690Bmy.LIZ(getMRoom())) {
            InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
            if (interfaceC292650BSiLIZ != null) {
                interfaceC292650BSiLIZ.ns(this.context, getMRoom(), null, str, -1);
                return;
            }
            return;
        }
        ChatMatchWidget chatMatchWidgetTi = Ti();
        if (chatMatchWidgetTi == null) {
            return;
        }
        chatMatchWidgetTi.Kg(null, false, "", Boolean.FALSE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Bdt] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0CBP] */
    public KtvRoomGuestWidget(RadioStateCallback radioStateCallback) {
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        Intrinsics.checkNotNullExpressionValue(c0c58LJIIL, "inst(...)");
        super(c0c58LJIIL);
        this.P1 = radioStateCallback;
        this.u2 = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 217));
        this.H2 = true;
        this.G3 = -1L;
        this.l4 = new HashMap(9);
        this.m4 = new HashMap();
        this.s4 = new C310000Byl() { // from class: X.0Bdt
            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIJ(List<? extends ILinkPlayerInfoBridge> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.a.dataCenter.lambda$put$1("data_online_changed_list", new ArrayList(list));
                if (this.a.H3 != 16) {
                    C312620C7d.LJ(((CopyOnWriteArrayList) list).size());
                }
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                if (copyOnWriteArrayList.size() > C0C58.LJIIL().LIZLLL) {
                    C0C58.LJIIL().LIZLLL = copyOnWriteArrayList.size();
                }
            }

            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIZILJ(List<ILinkPlayerInfoBridge> list, long j, IWaitingListUser iWaitingListUser) {
                if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
                    String str = "";
                    if (Lists.isEmpty(list)) {
                        this.a.dataCenter.lambda$put$1("data_audio_talk_dot_with_number_show", "");
                        return;
                    }
                    int size = ((ArrayList) this.a.Lh().C()).size();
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
            }
        };
        this.x4 = new C312650C7g();
        this.y4 = new InterfaceC2269091Dku() { // from class: X.0CBP
            @Override // X.InterfaceC2269091Dku
            public final /* synthetic */ void LIZIZ(boolean z) {
            }

            @Override // X.InterfaceC2269091Dku
            public final void LIZ(boolean z) {
                InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
                C0CCM c0ccmCameraManager;
                InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl12;
                KtvSingMode value;
                C0CCM c0ccmCameraManager2;
                InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl13;
                KtvSingMode value2;
                Integer numValueOf = null;
                if (z) {
                    this.LIZ.qe(true, "on particular page show");
                    if (this.LIZ.ij().LJIILJJIL() == 0) {
                        LinkUserInfoCenterV2 linkUserInfoCenterV2Lh = this.LIZ.Lh();
                        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                        linkUserInfoCenterV2Lh.LJJIZ(3, currentUserIdStr, C0C58.LJIIL().LJFF);
                        this.LIZ.ij().LJIIJ("onPause");
                    }
                    C311320C2d.q.getClass();
                    if (C310650Bzo.LIZ() != null) {
                        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                        if (c311320C2dLIZ != null && (interfaceC1162204ZtHl13 = c311320C2dLIZ.hl1()) != null && (value2 = interfaceC1162204ZtHl13.getValue()) != null) {
                            numValueOf = Integer.valueOf(value2.getType());
                        }
                        int type = KtvSingMode.VIDEO.getType();
                        if (numValueOf != null && numValueOf.intValue() == type) {
                            InterfaceC314030CCo.LJIIIZ.getClass();
                            InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
                            if (interfaceC314030CCoLIZ != null && (c0ccmCameraManager2 = interfaceC314030CCoLIZ.cameraManager()) != null) {
                                c0ccmCameraManager2.LJFF(C315060CGn.LJ);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!this.LIZ.isEngineOn() || this.LIZ.Wi() == null) {
                    return;
                }
                if (this.LIZ.ij().LJIILJJIL() == 3 && (!C0Q6W.LJII() || ActivityUtil.LIZ.isSameWithTopActivity(this.LIZ.context))) {
                    this.LIZ.ij().LJIIJJI("on particular page close");
                }
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                if (c311320C2dLIZ2 == null || (interfaceC1162204ZtHl1 = c311320C2dLIZ2.hl1()) == null || interfaceC1162204ZtHl1.getValue() == null) {
                    return;
                }
                C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
                if (c311320C2dLIZ3 != null && (interfaceC1162204ZtHl12 = c311320C2dLIZ3.hl1()) != null && (value = interfaceC1162204ZtHl12.getValue()) != null) {
                    numValueOf = Integer.valueOf(value.getType());
                }
                int type2 = KtvSingMode.VIDEO.getType();
                if (numValueOf == null || numValueOf.intValue() != type2) {
                    return;
                }
                if (C0Q6W.LJII() && !ActivityUtil.LIZ.isSameWithTopActivity(this.LIZ.context)) {
                    return;
                }
                InterfaceC314030CCo.LJIIIZ.getClass();
                InterfaceC314030CCo interfaceC314030CCoLIZ2 = C313870CBy.LIZ();
                if (interfaceC314030CCoLIZ2 == null || (c0ccmCameraManager = interfaceC314030CCoLIZ2.cameraManager()) == null) {
                    return;
                }
                c0ccmCameraManager.LIZ("on_resume");
            }
        };
    }

    public final void Gl(SeiAppData seiAppData) {
        boolean z;
        if (seiAppData != null && seiAppData.LJFF() != null && !seiAppData.LJFF().isEmpty()) {
            List<SeiRegion> listLJFF = seiAppData.LJFF();
            Intrinsics.checkNotNullExpressionValue(listLJFF, "getGrids(...)");
            int size = listLJFF.size();
            String[] strArr = new String[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = "";
            }
            boolean[] zArr = new boolean[size];
            int[] iArr = new int[size];
            for (int i2 = 0; i2 < size; i2++) {
                SeiRegion seiRegion = listLJFF.get(i2);
                String interactId = seiRegion.getInteractId();
                interactId.toString();
                strArr[i2] = interactId;
                if (seiRegion.getTalk() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[i2] = z;
                iArr[i2] = seiRegion.getTalk();
            }
            wl(strArr, zArr, iArr);
        }
    }

    public final void onEvent(C0CCC c0ccc) {
        if (c0ccc != null && c0ccc.LIZ != null) {
            this.r4 = c0ccc.LIZIZ;
            this.dataCenter.lambda$put$1("cmd_audio_talk_invite", c0ccc.LIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void Kl(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r8) throws org.json.JSONException {
        /*
            r7 = this;
            com.bytedance.android.livesdk.config.LiveLinkCameraBackUpConfig r6 = X.C0Q6Z.LIZJ()
            boolean r0 = r6.supportMsgUpdateForAudience()
            if (r0 != 0) goto Lb
            return
        Lb:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r8.getUser()
            if (r0 == 0) goto L87
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r8.getUser()
            r5 = 0
            if (r0 == 0) goto L8a
            java.lang.String r1 = r0.getIdString()
        L1c:
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L87
            boolean r0 = r8.isBackground()
            if (r0 != 0) goto L87
            boolean r0 = r7.yj()
            if (r0 == 0) goto L87
            X.0Ovs r0 = r7.Wi()
            r4 = 0
            if (r0 == 0) goto L88
            X.0Ovs r0 = r7.Wi()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r0.getLiveCore()
            if (r0 == 0) goto L88
            X.0Ovs r0 = r7.Wi()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r0.getLiveCore()
            boolean r1 = r0.audioMute()
        L55:
            int r0 = r8.getSilenceStatus()
            if (r0 == 0) goto L8f
            if (r1 != 0) goto L8c
            int r0 = r7.q4
            int r3 = r0 + 1
            r7.q4 = r3
            java.util.Set<java.lang.Long> r0 = com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor.LIZ
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            int r1 = r8.getSilenceStatus()
            int r0 = r8.getLinkType()
            com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor.LJJ(r3, r5, r2, r1, r0)
            int r1 = r7.q4
            int r0 = r6.getMaxDiffCount()
            if (r1 < r0) goto L87
            X.0CBI r0 = r7.LLZ()
            if (r0 == 0) goto L85
            r0.LJJJ()
        L85:
            r7.q4 = r4
        L87:
            return
        L88:
            r1 = 0
            goto L55
        L8a:
            r1 = r5
            goto L1c
        L8c:
            r7.q4 = r4
            return
        L8f:
            r7.q4 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget.Kl(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge):void");
    }

    private final void L3(ILinkMicMessageBridge iLinkMicMessageBridge) {
        KtvRoomContainerWidget ktvRoomContainerWidget;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        if (C0Q6W.LJLJLLL()) {
            C312360C6d.LJI(iLinkMicMessageBridge);
            String strLJFF = TalkRoomLogUtils.LJFF();
            Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
            TalkRoomLogUtils.LJIIJ = strLJFF;
        }
        c0c58LJIIL.LJIIZILJ = iLinkMicMessageBridge.getMultiLiveCoreInfo();
        c0c58LJIIL.LJIIL = iLinkMicMessageBridge.getLiveCoreExtInfo();
        c0c58LJIIL.LJIILIIL = iLinkMicMessageBridge.getMultiRtcInfo();
        c0c58LJIIL.LJIIJ = iLinkMicMessageBridge.getRtcExtInfo();
        c0c58LJIIL.LJIJ = iLinkMicMessageBridge.getMcuContent();
        if (C309360Bxj.LJI(this) == null) {
            return;
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ != null && iLinkMicMessageBridge.getLinkedListUsers() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realSwitchScene ListUser=");
            sb.append(C309430Bxq.LJJLI(iLinkMicMessageBridge.getLinkedListUsers()));
            ALogger.i("ttlive_link_audio", StringBuilderCache.release(sb));
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = interfaceC314030CCoLIZ.getLinkUserInfoCenter();
            if ((linkUserInfoCenter instanceof LinkUserInfoCenterV2) && (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserInfoCenter) != null) {
                linkUserInfoCenterV2.F(iLinkMicMessageBridge.getLinkedListUsers(), iLinkMicMessageBridge.getClientUIInfo(), iLinkMicMessageBridge.getVersion(), "switchSceneMsg", iLinkMicMessageBridge.getLinkerContentMap());
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room_audio_chat_ui_layout_before", Integer.valueOf(iLinkMicMessageBridge.getUiLayout()));
        }
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            C312290C5w c312290C5w = new C312290C5w(iLinkMicMessageBridge.getValidScene(), iLinkMicMessageBridge.getUiLayout(), iLinkMicMessageBridge.getPlayModes(), false, false, null, 32);
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("data_room_audio_chat_ui_layout_before", Integer.valueOf(iLinkMicMessageBridge.getUiLayout()));
            }
            value.LIZLLL(value.LJJIII());
            value.LJ(c312290C5w);
        }
        if (!KtvUtilsKt.LJJIJIL(iLinkMicMessageBridge.getValidScene(), iLinkMicMessageBridge.getUiLayout()) && (ktvRoomContainerWidget = this.g2) != null) {
            ktvRoomContainerWidget.O10();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    @Override // X.C0CCH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIL(int r5) {
        /*
            r4 = this;
            boolean r0 = r4.isViewValid()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r4.isEngineOn()
            if (r0 == 0) goto L39
            X.0Ovs r0 = r4.Wi()
            if (r0 == 0) goto L39
            r2 = 1
            if (r5 == 0) goto L7b
            if (r5 == r2) goto L5d
            r0 = 2
            if (r5 == r0) goto L5d
            r3 = 3
            if (r5 == r3) goto L3a
            r0 = 4
            if (r5 == r0) goto L5d
        L21:
            r2 = 0
        L22:
            r1 = r2 ^ 1
            com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager r0 = r4.ij()
            r0.LJIJI(r1)
            java.lang.String r0 = "silence message"
            r4.qe(r1, r0)
            X.0C3E r0 = X.C292570BSa.LIZ()
            if (r0 == 0) goto L39
            r0.bh(r2)
        L39:
            return
        L3a:
            com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r2 = r4.Lh()
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            java.lang.String r1 = r0.getCurrentUserIdStr()
            java.lang.String r0 = "getCurrentUserIdStr(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0C58 r0 = X.C0C58.LJIIL()
            java.lang.String r0 = r0.LJFF
            r2.LJJIZ(r3, r1, r0)
            goto L21
        L5d:
            r0 = 2131862141(0x7f11a27d, float:1.9358175E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            X.0CKM r0 = X.C0CKM.LJFF
            X.C0CKM.LJIIL(r0)
            boolean r0 = r4.yj()
            if (r0 != 0) goto L21
            X.C0CB7.LJJJJJ()
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r4.dataCenter
            java.lang.String r1 = "data_talk_room_capture_audio_notification_show_state"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.lambda$put$1(r1, r0)
            goto L21
        L7b:
            r0 = 2131862178(0x7f11a2a2, float:1.935825E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget.LJIL(int):void");
    }

    private final void rl(int i) {
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            showInviteAndPermitDialog(false, "bottom", -1);
            return;
        }
        if (i != 0) {
            boolean z = true;
            if (i != 1) {
                if (i == 2) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS = Lh().S(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF);
                    if (iLinkPlayerInfoBridgeS != null) {
                        DataCenter dataCenter = this.dataCenter;
                        if (iLinkPlayerInfoBridgeS.getSilenceStatus() == 0) {
                            z = false;
                        }
                        dataCenter.lambda$put$1("data_self_is_silenced", Boolean.valueOf(z));
                    }
                    if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isEnableTalkRoomEmoji()) {
                        C0C2G c0c2g = new C0C2G();
                        Context context = this.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        c0c2g.LIZIZ(context);
                        DataCenter dataCenter2 = this.dataCenter;
                        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                        c0c2g.LIZJ(dataCenter2);
                        c0c2g.LIZJ = Boolean.TRUE;
                        c0c2g.LIZLLL = "bottom";
                        c0c2g.LIZ().showDialog();
                        return;
                    }
                    if (iLinkPlayerInfoBridgeS != null) {
                        LinkInRoomGuestManageDialog linkInRoomGuestManageDialog = new LinkInRoomGuestManageDialog(this.context, this.dataCenter, iLinkPlayerInfoBridgeS, false);
                        linkInRoomGuestManageDialog.setParams("bottom");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkInRoomGuestManageDialog);
                        return;
                    }
                    ALogger.e("ttlive_link", "try show dialog when user info is null");
                    return;
                }
                return;
            }
            if (C0BTP.LIZ(getMRoom())) {
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                DataCenter dataCenter3 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChatRoomGuestAppliedDialog(context2, dataCenter3, new C05H1() { // from class: X.0CCg
                    @Override // X.C05H1
                    public final void show() {
                        KtvRoomGuestWidget ktvRoomGuestWidget = this.LIZ;
                        ktvRoomGuestWidget.Bl(true, ktvRoomGuestWidget.getMRoom());
                    }
                }));
                return;
            }
            if (C302690Bmy.LIZ(getMRoom())) {
                if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
                    showInviteAndPermitDialog(false, "bottom", -1);
                    return;
                }
                InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
                if (interfaceC292650BSiLIZ == null) {
                    return;
                }
                interfaceC292650BSiLIZ.ns(this.context, getMRoom(), null, "bottom", -1);
                return;
            }
            if (C0BTP.LIZIZ()) {
                Bl(false, getMRoom());
                return;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LinkInRoomGuestCancelApplyDialog(this.context, this.dataCenter, getMRoom()));
                return;
            }
        }
        apply(new C312970C8m(-1, 102, LinkApplyType.NORMAL.getValue(), 0, LinkMatchType.NONE, false, "", "guest_tool_bar_click", 0, 0, 0, false, false, 0, null, null, 0, 261888));
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        IRoom mRoom;
        InterfaceC292650BSi interfaceC292650BSiLIZ;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            switch (key.hashCode()) {
                case -1658987843:
                    if (!key.equals("cmd_show_guest_apply_dialog") || !Intrinsics.areEqual(kVData.getData(), Boolean.TRUE) || (mRoom = getMRoom()) == null || (interfaceC292650BSiLIZ = C0C8B.LIZ()) == null) {
                        return;
                    }
                    interfaceC292650BSiLIZ.ns(this.context, mRoom, null, null, -1);
                    return;
                case -995894777:
                    if (!key.equals("cmd_open_interact_manage_dialog_by_anchor")) {
                        return;
                    }
                    if (C309430Bxq.LJJJLIIL() && C0C7H.LJIIJ().LJIIL()) {
                        LinkUserInfoCenterV2 linkUserInfoCenterV2Lh = Lh();
                        String ownerUserIdString = getMRoom().getOwnerUserIdString();
                        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = linkUserInfoCenterV2Lh.z(ownerUserIdString, "");
                        if (iLinkPlayerInfoBridgeZ == null) {
                            return;
                        }
                        Context context = this.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        DataCenter dataCenter = this.dataCenter;
                        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                        C310880C0l c310880C0l = new C310880C0l(context, dataCenter, (LinkPlayerInfo) iLinkPlayerInfoBridgeZ);
                        c310880C0l.LIZLLL = "seat";
                        c310880C0l.LIZ().showDialog();
                        return;
                    }
                    RxBus rxBusLIZJ = RxBus.LIZJ();
                    UserProfileEvent userProfileEvent = new UserProfileEvent(getMRoom().getOwner());
                    userProfileEvent.setReportType("data_card_linked_anchor");
                    rxBusLIZJ.LIZ(userProfileEvent);
                    return;
                case -846932146:
                    if (!key.equals("cmd_audio_talk_invite")) {
                        return;
                    }
                    if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
                        IBaseUser iBaseUser = (IBaseUser) kVData.getData();
                        C313120C9b c313120C9b = new C313120C9b(getMRoom(), iBaseUser, -1);
                        if (this.r4 != null) {
                            c313120C9b.LJII = 3;
                        }
                        this.r4 = null;
                        invite(c313120C9b);
                        Intrinsics.checkNotNull(iBaseUser);
                        TalkRoomLogUtils.LJJIIJ(-1, "administrator", iBaseUser.getIdString(), "card");
                        return;
                    }
                    if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                        ToastUtil.centerToast(R.string.__res_0x7f118dff);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                    }
                    C0CB7.LJLLLL(TalkRoomOperate.INVITE);
                    return;
                case -844507419:
                    if (!key.equals("cmd_video_talk_guest_battle_open_panel")) {
                        return;
                    }
                    LJLLL(C306890Btk.LIZIZ, null);
                    return;
                case 1170977115:
                    if (!key.equals("cmd_operate_interact_media") || kVData.getData() == null || MediaOperation.Type.MIC != null) {
                        return;
                    }
                    int i = C314670CFa.LIZ;
                    throw null;
                default:
                    return;
            }
        }
    }

    public void resetLinkmicReturnRoomParams(C0CBT params) {
        DataCenter dataCenter;
        DataCenter dataCenter2;
        Intrinsics.checkNotNullParameter(params, "params");
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        String str = params.LIZ;
        if (str != null) {
            c0c58LJIIL.LJJIL = str;
        }
        LinkApplyType linkApplyType = params.LIZLLL;
        if (linkApplyType != null) {
            Vj(linkApplyType);
        }
        Integer num = params.LJ;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            c0c58LJIIL.LJJIJL = num.intValue();
        }
        String str2 = params.LJI;
        if (str2 != null) {
            Kj(str2);
        }
        Boolean bool = params.LJII;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            Rj(bool.booleanValue());
        }
        Boolean bool2 = params.LJIIIIZZ;
        if (bool2 != null) {
            Intrinsics.checkNotNull(bool2);
            Sj(bool2.booleanValue());
        }
        Boolean bool3 = params.LJIIIZ;
        if (bool3 != null) {
            Intrinsics.checkNotNull(bool3);
            Gj(bool3.booleanValue());
        }
        IMicPosTagInfo iMicPosTagInfo = params.LJIIJ;
        if (iMicPosTagInfo != null && (dataCenter2 = this.dataCenter) != null) {
            dataCenter2.lambda$put$1("data_link_mic_pos_tag_info", iMicPosTagInfo);
        }
        Boolean bool4 = params.LJIIJJI;
        if (bool4 != null && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("data_link_mic_is_quick_invite", bool4);
        }
        Long l = params.LJIIL;
        if (l != null) {
            Intrinsics.checkNotNull(l);
            this.P2 = l.longValue();
        }
        Long l2 = params.LJIILIIL;
        if (l2 != null) {
            Intrinsics.checkNotNull(l2);
            this.T2 = l2.longValue();
        }
        Long l3 = params.LJIILJJIL;
        if (l3 != null) {
            Intrinsics.checkNotNull(l3);
            this.V2 = l3.longValue();
        }
        Long l4 = params.LJIILL;
        if (l4 != null) {
            Intrinsics.checkNotNull(l4);
            this.o3 = l4.longValue();
        }
        Long l5 = params.LJIILLIIL;
        if (l5 != null) {
            Intrinsics.checkNotNull(l5);
            hk(l5.longValue());
        }
        Long l6 = params.LJIIZILJ;
        if (l6 != null) {
            Intrinsics.checkNotNull(l6);
            this.C3 = l6.longValue();
        }
        Long l7 = params.LJIJ;
        if (l7 != null) {
            Intrinsics.checkNotNull(l7);
            this.G3 = l7.longValue();
        }
        String str3 = params.LJIJI;
        if (str3 != null) {
            c0c58LJIIL.LJFF = str3;
        }
        Integer num2 = params.LJIJJ;
        if (num2 != null) {
            Intrinsics.checkNotNull(num2);
            c0c58LJIIL.LJIIIZ = num2.intValue();
        }
        if (params.LJIJJLI != null) {
            C0C7H c0c7hLJIIJ = C0C7H.LJIIJ();
            Integer num3 = params.LJIJJLI;
            Intrinsics.checkNotNull(num3);
            c0c7hLJIIJ.LJI = num3.intValue();
        }
        Boolean bool5 = params.LJIL;
        if (bool5 != null) {
            Intrinsics.checkNotNull(bool5);
            c0c58LJIIL.LJJIIJ = bool5.booleanValue();
        }
        String str4 = params.LJJIFFI;
        if (str4 != null) {
            Mj(str4);
        }
        String str5 = params.LJJII;
        if (str5 != null) {
            c0c58LJIIL.LJJIIZI = str5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void tl(boolean z) {
        Boolean boolValueOf;
        int i;
        C0CCT c0cct;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIsSingerChanged ");
        sb.append(z);
        sb.append(" mute=");
        VoiceChatMuteManager voiceChatMuteManagerIj = ij();
        if (voiceChatMuteManagerIj != null) {
            boolValueOf = Boolean.valueOf(voiceChatMuteManagerIj.isMute());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" shouldRestore=");
        sb.append(sj());
        sb.append(" isResumed=");
        sb.append(yj());
        sb.append(" rtcOn=");
        sb.append(isEngineOn());
        sb.append(", isGuestMute=");
        sb.append(al());
        ALogger.i("voice_chat", StringBuilderCache.release(sb));
        if (!isEngineOn()) {
            return;
        }
        boolean z2 = true;
        if (z) {
            if (com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LJII()) {
                if ((ij().isMute() || al()) && yj()) {
                    ij().LIZJ("force UnSilence", true, null, true);
                    kk(true);
                } else if (!this.T1) {
                    kk(false);
                }
                if (!yj() && ij().isMute()) {
                    this.G2 = true;
                }
            } else if (ij().isMute() && yj()) {
                ij().LIZJ("force UnSilence", true, null, true);
            }
            C0CBI c0cbiLLZ = LLZ();
            if (c0cbiLLZ != null) {
                c0cbiLLZ.LJJL(false);
            }
            if (Wi() != null) {
                KtvSingMode ktvSingModeLIZ = C311350C2g.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ktv singer startVideoCapture singMode:");
                sb2.append(ktvSingModeLIZ);
                ALogger.i("ttlive_link_rtc", StringBuilderCache.release(sb2));
                InterfaceC639450Ovs interfaceC639450OvsWi = Wi();
                if (interfaceC639450OvsWi != null) {
                    Ck(interfaceC639450OvsWi);
                }
                C0CBI c0cbiLLZ2 = LLZ();
                if (c0cbiLLZ2 != null) {
                    if (ktvSingModeLIZ == KtvSingMode.AUDIO) {
                        z2 = false;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("guestBecomeSinger ");
                    sb3.append(ktvSingModeLIZ);
                    c0cbiLLZ2.LJJJLZIJ(StringBuilderCache.release(sb3), z2);
                }
            }
        } else {
            if (sj()) {
                Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num != null && num.intValue() == 2) {
                    ij().LJIJ();
                    if (!yj()) {
                        this.dataCenter.lambda$put$1("data_talk_room_capture_audio_notification_show_state", Boolean.FALSE);
                    }
                }
                kk(false);
            }
            C0CBI c0cbiLLZ3 = LLZ();
            if (c0cbiLLZ3 != null) {
                c0cbiLLZ3.LJJL(true);
            }
            if (Wi() != null) {
                ALogger.i("ttlive_link_rtc", "ktv not singer stopVideoCapture");
                InterfaceC639450Ovs interfaceC639450OvsWi2 = Wi();
                if (interfaceC639450OvsWi2 != null) {
                    Dk(interfaceC639450OvsWi2);
                }
            }
        }
        this.T1 = z;
        if (C0PP1.LJ(LJLLILLLL())) {
            ALogger.d("SpatialAudio_KtvRoomGuestWidget", "onKtvSingerStateChanged updateSpatialAudioPosition------");
            KtvRoomContainerWidget ktvRoomContainerWidget = this.g2;
            if (ktvRoomContainerWidget != null && (c0cct = ktvRoomContainerWidget.l) != null) {
                c0cct.LJLLJ();
            }
        }
        if (C0Q6W.LJL()) {
            if (z) {
                i = 4;
            } else {
                i = 3;
            }
            C0CBI c0cbiLLZ4 = LLZ();
            if (c0cbiLLZ4 != null) {
                c0cbiLLZ4.LJJIJL(i, "currentUserSingerChanged");
            }
        }
    }

    public void D2(String str, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public void LJJI(long j, Exception exc) {
        ToastUtil.centerToast(R.string.__res_0x7f11a2a0);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public void LJJIL(String str, long j) {
        Lh().getClass();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public void LLILIL(long j, Exception exc) {
        C0CBA c0cba = this.V1;
        if (c0cba != null) {
            c0cba.d = false;
        }
    }

    private final void LJLLL(C0CAT c0cat, Object obj) {
        InterfaceC307540Bun mStore = getMStore();
        if (mStore != null) {
            mStore.LJLLL(c0cat, obj);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313310C9u
    public void e(IAudienceLinkReplyResult iAudienceLinkReplyResult, int i) {
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialogZi = Zi();
        if (guestTalkBeInvitedDialogZi != null) {
            guestTalkBeInvitedDialogZi.onReplySuccess();
        }
    }

    private final long Ok(boolean z, long j) {
        if (z) {
            return -1L;
        }
        if (j != 0 && j <= System.currentTimeMillis()) {
            return j;
        }
        return System.currentTimeMillis();
    }

    private final <T> void xl(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public final void Bl(boolean z, IRoom iRoom) {
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget");
        if (chatMatchViewModel != null) {
            chatMatchViewModel.dl1(z);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LinkInRoomGuestCancelApplyDialog(this.context, this.dataCenter, iRoom));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0C9V
    public void LJIILIIL(String userId, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        ExceptionUtils.handleException(this.context, th, R.string.__res_0x7f11a232);
        C0C95 c0c95Mj = mj();
        if (c0c95Mj != null) {
            c0c95Mj.LIZ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.InterfaceC313240C9n
    public void N(IBaseUser user, List<? extends INoticeInfo> list) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.N(user, list);
        InterfaceC313580CAv interfaceC313580CAvYi = Yi();
        if (interfaceC313580CAvYi != null) {
            interfaceC313580CAvYi.N(user, list);
        }
    }

    public void logChatMatchShow(String str, boolean z) {
        LinkMatchType linkMatchType;
        if (str == null) {
            str = "";
        }
        ChatMatchWidget.q = str;
        if (z) {
            linkMatchType = LinkMatchType.SING_MATCH;
        } else {
            linkMatchType = LinkMatchType.MATCH;
        }
        new C302750Bn4(getMRoom()).LIZJ(linkMatchType.getValue());
    }

    @Override // X.C0CC1
    public void onSei(String sei, C0C61 info) {
        LiveSeiHelper liveSeiHelper;
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(info, "info");
        if (this.isViewValid && !isEngineOn() && (liveSeiHelper = this.b2) != null) {
            liveSeiHelper.LIZ(sei, info);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public void LJII(long j, Exception exc) {
        Tj(null);
        C0CBA c0cba = this.V1;
        if (c0cba != null) {
            c0cba.j.clear();
            if (c0cba.LJJJJLL() != null) {
                c0cba.LJJJJLL().LJIIJ().LJJIIZI("leave_on_rtc_error", c0cba.e.getId(), null);
            }
            C0C7H.LJIIJ().LJIILL(0);
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a29e);
    }

    @Override // X.C0CCH
    public boolean LLILLL(int i, LinkMicGuideMessage.AnchorGuideInfo guideInfo) {
        Intrinsics.checkNotNullParameter(guideInfo, "guideInfo");
        if (Lh().LIZJ() >= i) {
            ALogger.d("ttlive_link", "intercept guide since online count hits limit");
            return false;
        }
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialogZi = Zi();
        if (guestTalkBeInvitedDialogZi != null && guestTalkBeInvitedDialogZi.isShowing()) {
            ALogger.d("ttlive_link", "intercept guide since guest is being invited");
            return false;
        }
        isKtvOn();
        return false;
    }

    @Override // X.InterfaceC314030CCo
    public void accept(String idString, String secUid) {
        Intrinsics.checkNotNullParameter(idString, "idString");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        IBaseUser iBaseUser = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        iBaseUser.setIdString(idString);
        iBaseUser.setSecUid(secUid);
        InterfaceC313210C9k interfaceC313210C9kR1 = Mh().r1();
        if (interfaceC313210C9kR1 != null) {
            interfaceC313210C9kR1.LJJIJLIJ(iBaseUser);
        }
    }

    public void applyVoiceTalk(String str, LinkApplyType linkApplyType) {
        int value;
        String str2 = str;
        if (str2 == null) {
            str2 = "";
        }
        if (linkApplyType != null) {
            value = linkApplyType.getValue();
        } else {
            value = LinkApplyType.NORMAL.getValue();
        }
        apply(new C312970C8m(0, 0, value, 0, null, false, null, str2, 0, 0, 0, false, false, 0, null, null, 0, 262011));
    }

    @Override // X.InterfaceC314030CCo
    public void logKtvCameraOperation(String clickType, boolean z) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C310290BzE c310290BzEOj = oj();
        if (c310290BzEOj != null) {
            c310290BzEOj.LJJIJ(clickType, Si(), Vi(), C309430Bxq.LJJJJLL(), z, aj());
        }
    }

    public void openEmojiDialog(String toUserId, String requestPage) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = Lh().z(toUserId, "");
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
        if (Wi() != null) {
            if (z) {
                C0CBI c0cbiLLZ = LLZ();
                if (c0cbiLLZ != null) {
                    c0cbiLLZ.LJLZ(reason);
                }
                this.dataCenter.lambda$put$1("data_self_is_silenced", Boolean.TRUE);
            } else {
                C0CBI c0cbiLLZ2 = LLZ();
                if (c0cbiLLZ2 != null) {
                    c0cbiLLZ2.LL(reason);
                }
                this.dataCenter.lambda$put$1("data_self_is_silenced", Boolean.FALSE);
            }
            ij().o = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget, X.C0CC1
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
        LinkFollowGuideDialog linkFollowGuideDialog = this.x2;
        if (linkFollowGuideDialog != null && linkFollowGuideDialog.isShowing()) {
            return;
        }
        LinkFollowGuideDialog linkFollowGuideDialog2 = new LinkFollowGuideDialog(this.context, C309360Bxj.LJIIJJI(this), this, z, callback);
        this.x2 = linkFollowGuideDialog2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkFollowGuideDialog2);
    }

    public final void ul(C312290C5w c312290C5w, boolean z) {
        boolean z2;
        int i = this.H3;
        int i2 = this.P3;
        int i3 = c312290C5w.LIZ;
        this.H3 = i3;
        int i4 = c312290C5w.LIZIZ;
        this.P3 = i4;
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
        if (KtvUtilsKt.LJJIJIL(i3, i4)) {
            Hl(c312290C5w.LIZ, c312290C5w.LIZIZ);
        } else {
            zk(c312290C5w, i, i2);
        }
        KtvRoomContainerWidget ktvRoomContainerWidget = this.g2;
        if (ktvRoomContainerWidget != null) {
            ktvRoomContainerWidget.Dh(c312290C5w, false);
        }
        wk(c312290C5w, i, i2);
    }

    private final void Hl(int i, int i2) {
        InterfaceC654430Pew interfaceC654430Pew;
        C654420Pev c654420Pev;
        KtvRoomContainerWidget ktvRoomContainerWidget;
        KtvRoomContainerWidget ktvRoomContainerWidget2;
        if (!KtvUtilsKt.LJJIJIL(i, i2)) {
            return;
        }
        if (KtvSettingHelper.LJIJ() && this.p2) {
            return;
        }
        this.p2 = true;
        C296230BcY c296230BcYQk = Qk();
        if (c296230BcYQk != null && (ktvRoomContainerWidget2 = this.g2) != null) {
            ktvRoomContainerWidget2.Hh(c296230BcYQk);
        }
        tk();
        this.subWidgetManager.load(R.id._0_5_res_0x7f0ab19d, (Widget) this.g2, false);
        if (KtvSettingHelper.LJIJ() && (ktvRoomContainerWidget = this.g2) != null) {
            ktvRoomContainerWidget.gp0();
        }
        KtvRoomContainerWidget ktvRoomContainerWidget3 = this.g2;
        KeyEvent.Callback callback = null;
        if (ktvRoomContainerWidget3 != null) {
            callback = ktvRoomContainerWidget3.contentView;
        }
        if ((callback instanceof InterfaceC654430Pew) && (interfaceC654430Pew = (InterfaceC654430Pew) callback) != null) {
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            if (ktvContextLJI != null && (c654420Pev = ktvContextLJI.i) != null) {
                c654420Pev.LIZIZ(interfaceC654430Pew);
            }
        }
    }

    @Override // X.InterfaceC314030CCo
    public void onChangeMediaInfo(ILinkerChangeMediaInfoContent info, int i) {
        String liveCoreExtInfo;
        C0CBI c0cbiLLZ;
        C0CBI c0cbiLLZ2;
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
            if (liveCoreExtInfo != null && (c0cbiLLZ2 = LLZ()) != null) {
                c0cbiLLZ2.LJJLIIIIJ(liveCoreExtInfo);
            }
            if (rtcExtInfo != null && (c0cbiLLZ = LLZ()) != null) {
                c0cbiLLZ.LJIIIIZZ(rtcExtInfo);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0CC1
    public boolean interceptCloseRoom(Runnable runnable, boolean z) {
        IFastMatchData value;
        Integer num;
        MutableLiveData<IFastMatchData> mutableLiveData;
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget");
        if (C1469680oEt.LIZ(this.context)) {
            return true;
        }
        if (chatMatchViewModel != null && (mutableLiveData = chatMatchViewModel.d) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value != null) {
            return false;
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter instanceof IMiddlewarePageFilter) {
            IMiddlewarePageFilter iMiddlewarePageFilter = (IMiddlewarePageFilter) filter;
            String chatAutoJoin = iMiddlewarePageFilter.getChatAutoJoin();
            if (chatAutoJoin != null && TextUtils.equals(chatAutoJoin, "true")) {
                return false;
            }
            String autoLinkMic = iMiddlewarePageFilter.getAutoLinkMic();
            if (autoLinkMic != null && TextUtils.equals(autoLinkMic, "true")) {
                return false;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intercept close room: online state = ");
        sb.append(C0C7H.LJIIJ().LIZIZ);
        ALogger.e("KtvRoomGuestWidget", StringBuilderCache.release(sb));
        Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
        if ((num2 == null || num2.intValue() != 0) && (num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && 2 == num.intValue()) {
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 4);
            builder.LJFF(R.string.__res_0x7f11a26b);
            builder.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS242S0200000_6(runnable, this, 27));
            builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0CDE
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialog, int i) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    dialog.dismiss();
                }
            });
            builder.LJII();
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC314030CCo
    public void showInviteAndPermitDialog(boolean z, String requestPage, int i) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        showInviteAndPermitDialog(z, requestPage, i, "");
    }

    @Override // X.C0CC1
    public void showInviteDialog(boolean z, String requestPage, int i) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        showInviteDialog(z, requestPage, i, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget
    public void mk(boolean z, String requestPage, int i) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        if (this.g2 != null) {
            InterfaceC314030CCo.LJIIIZ.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
            if (interfaceC314030CCoLIZ != null) {
                interfaceC314030CCoLIZ.showInviteAndPermitDialog(z, requestPage, i);
            }
        }
    }

    public void updateSelfMuteStatus(boolean z, boolean z2, C0CB2 c0cb2) {
        if (z) {
            ij().LJ("self_panel", c0cb2);
        } else {
            ij().LIZJ("self_panel", false, c0cb2, true);
        }
    }

    private final void wl(String[] strArr, boolean[] zArr, int[] iArr) {
        if (iArr != null && strArr != null && iArr.length >= strArr.length) {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                ((HashMap) this.l4).put(strArr[i], Integer.valueOf(iArr[i]));
            }
            Wk(strArr, iArr, zArr);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.MultiLinkBaseGuestLinkWidget, X.C0CL2, X.C0CL8
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
        HashMap map = new HashMap();
        Intrinsics.checkNotNull(strArr);
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            Intrinsics.checkNotNull(iArr);
            boolean z = true;
            int volumeState = VolumeAnimUtils.getVolumeState(iArr[i], true);
            Integer numValueOf = Integer.valueOf(volumeState);
            ((HashMap) this.l4).put(strArr[i], numValueOf);
            String str = strArr[i];
            if (volumeState <= 0) {
                z = false;
            }
            map.put(str, Boolean.valueOf(z));
        }
        Wk(strArr, iArr, zArr);
    }

    @Override // X.C0CC1
    public void cancelApply(C04YE<Boolean> c04ye, boolean z, String str) {
        if (this.dataCenter != null) {
            C0CBA c0cba = this.V1;
            if (c0cba != null) {
                c0cba.getClass();
            }
            ik(z);
            C304610Bq4 c304610Bq4 = new C304610Bq4(9);
            if (str != null) {
                c304610Bq4.LIZIZ = str;
            }
            this.dataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq4);
        }
    }

    private final void xk(int i, InterfaceC314210CDg interfaceC314210CDg, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<AbstractC19783912Ly> singleApplyStash = ((LinkApi) LiveClient.get().getService(LinkApi.class)).applyStash(getMRoom().getRoomId(), i, i2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Ui().add(singleApplyStash.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(interfaceC314210CDg, i, jCurrentTimeMillis, 22), 364), new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(interfaceC314210CDg, i, jCurrentTimeMillis, 23), 364)));
    }

    private final void Wk(String[] strArr, int[] iArr, boolean[] zArr) {
        int iIntValue;
        boolean z;
        C0CCT c0cct;
        IBaseUser owner = getMRoom().getOwner();
        if (owner != null) {
            String strY = Lh().y(owner.getIdString());
            if (((HashMap) this.l4).containsKey(strY)) {
                Integer num = (Integer) ((HashMap) this.l4).get(strY);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                KtvRoomContainerWidget ktvRoomContainerWidget = this.g2;
                if (ktvRoomContainerWidget != null && (c0cct = ktvRoomContainerWidget.l) != null) {
                    c0cct.LJLLILLLL(iIntValue);
                }
                RadioStateCallback radioStateCallback = this.P1;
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
        KtvRoomContainerWidget ktvRoomContainerWidget2 = this.g2;
        if (ktvRoomContainerWidget2 != null) {
            Map<String, Integer> talkStateMap = this.l4;
            Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
            C0CCT c0cct2 = ktvRoomContainerWidget2.l;
            if (c0cct2 != null) {
                c0cct2.LL(talkStateMap);
            }
        }
        Intrinsics.checkNotNull(strArr);
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            Map<String, Integer> map = this.m4;
            String str = strArr[i];
            Intrinsics.checkNotNull(iArr);
            ((HashMap) map).put(str, Integer.valueOf(VolumeAnimUtils.getVolumeState(iArr[i], true)));
        }
        this.x4.LIZ(strArr, iArr);
    }

    private final void wk(C312290C5w c312290C5w, int i, int i2) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        int i3;
        C0CEH c0ceh;
        C0CEH c0ceh2;
        KtvRoomContainerWidget ktvRoomContainerWidget;
        if (!KtvUtilsKt.LJJIJIL(c312290C5w.LIZ, c312290C5w.LIZIZ)) {
            if (KtvUtilsKt.LJJIJIL(i, i2) && (ktvRoomContainerWidget = this.g2) != null) {
                ktvRoomContainerWidget.O10();
            }
        } else {
            KtvRoomContainerWidget ktvRoomContainerWidget2 = this.g2;
            if (ktvRoomContainerWidget2 != null) {
                ktvRoomContainerWidget2.Oe0();
            }
            ql();
        }
        if (KtvUtilsKt.LJJIJIL(c312290C5w.LIZ, c312290C5w.LIZIZ)) {
            if (this.H3 != 0 || this.P3 != 0) {
                this.o3 = System.currentTimeMillis();
            }
            uk(i, i2, this.H3, this.P3);
        }
        KtvVideoManager ktvVideoManager = this.k4;
        if (ktvVideoManager != null) {
            ktvVideoManager.LJJIFFI(this.H3);
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(LinkmicSceneData.class);
        if (filter != null) {
            filter.setData(new LinkmicSceneData(this.H3));
        }
        int i4 = this.H3;
        if (i != i4 && (c0ceh2 = this.p4) != null) {
            if (i4 != 0) {
                c0ceh2.LIZ(i, this.H3, Integer.valueOf(i2), Integer.valueOf(this.P3));
            } else {
                c0ceh2.LIZJ(i);
            }
        }
        int i5 = this.H3;
        if (i5 == 5 && (i3 = this.P3) != i2 && (c0ceh = this.p4) != null) {
            c0ceh.LIZIZ(i5, i2, i3);
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.Pg(Nk(this.H3), false);
        }
        C0CBY.c.getClass();
        if (C313910CCc.LIZ() == null) {
            SpatialAudioStrategyManager.LIZIZ.LIZ();
        }
        C0CBY c0cbyLIZ = C313910CCc.LIZ();
        if (c0cbyLIZ != null && (interfaceC1162204ZtAl1 = c0cbyLIZ.al1()) != null) {
            interfaceC1162204ZtAl1.setValue(Integer.valueOf(LJLLILLLL()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zk(C312290C5w c312290C5w, int i, int i2) {
        LinkFollowGuideDialog linkFollowGuideDialog;
        Hl(c312290C5w.LIZ, c312290C5w.LIZIZ);
        Li();
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 1 && C0C58.LJIIL().LJJIJL == LinkApplyType.PREPARE_APPLY.getValue()) {
            int i3 = this.H3;
        }
        int i4 = this.H3;
        if (i4 == 5) {
            if (i == 9) {
                Zk();
            }
        } else if (i4 == 9 && C0Q6W.LJ().ktvSupportFastMatch() && i == 5) {
            Zk();
        }
        if (this.H3 == 9) {
            if (oj() != null) {
                C310290BzE.LJIJI();
            }
        } else {
            Uj(null);
            Tj(null);
            LinkFollowGuideDialog linkFollowGuideDialog2 = this.x2;
            if (linkFollowGuideDialog2 != null && linkFollowGuideDialog2.isShowing() && (linkFollowGuideDialog = this.x2) != null) {
                linkFollowGuideDialog.dismiss();
            }
        }
        if (i == 9 && oj() != null) {
            C310290BzE.LJIJJ(Rk());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "switch_scene_event");
        C312360C6d.LIZJ(c312290C5w.LIZ, c312290C5w.LIZIZ, linkedHashMap);
    }

    @Override // X.InterfaceC654470Pf0
    public void gb(String name, boolean z, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ == null) {
            return;
        }
        switch (name.hashCode()) {
            case -1753661428:
                if (!name.equals("guest_seat")) {
                    return;
                }
                multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("guest_seat_load", Ok(z, j));
                return;
            case -1332194002:
                if (!name.equals("background")) {
                    return;
                }
                multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("background_Load", Ok(z, j));
                return;
            case -1059173961:
                if (!name.equals("empty_seat")) {
                    return;
                }
                multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("empty_seat_load", Ok(z, j));
                return;
            case -629268598:
                if (!name.equals("main_widget")) {
                    return;
                }
                break;
            case -410956671:
                if (!name.equals("container")) {
                    return;
                }
                break;
            case 3497:
                if (!name.equals("mv")) {
                    return;
                }
                multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("mv_load", Ok(z, j));
                multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("background_Load", Ok(z, j));
                return;
            case 3351329:
                if (!name.equals("midi")) {
                    return;
                }
                multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("midi_load", Ok(z, j));
                return;
            case 103457887:
                if (!name.equals("lyric")) {
                    return;
                }
                multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("lyric_load", Ok(z, j));
                return;
            default:
                return;
        }
        multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("widget_load", Ok(z, j));
        multiSceneEnterRoomStatisticsUtilsLIZ.recordSubElementShow("container_load", Ok(z, j));
    }

    public void LLLLLLZZ(String interactId, boolean z, String reason, boolean z2) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C0CBI c0cbiLLZ = LLZ();
        if (c0cbiLLZ != null) {
            c0cbiLLZ.LLLLLLZZ(interactId, z, reason, z2);
        }
    }

    public void checkAndApplyFromH5(String applySource, int i, String taskName, String fromSource) {
        Intrinsics.checkNotNullParameter(applySource, "applySource");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        apply(new C312970C8m(0, C918490Zts.LIZLLL(applySource), i, 0, null, false, taskName, fromSource, 0, 0, 0, false, false, 0, null, null, 0, 261945));
    }

    @Override // X.C0CC1
    public void checkAndReply(long j, String secToUserId, String toUserIdString, int i) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        InterfaceC313180C9h interfaceC313180C9hGh = Mh().Gh();
        if (interfaceC313180C9hGh != null) {
            interfaceC313180C9hGh.LJIIIZ(new C313200C9j(i, 0, secToUserId, j, toUserIdString, 48));
        }
    }

    @Override // X.C0CC1
    public void checkAndApply(int i, String applySource, int i2, String fromSource) {
        Intrinsics.checkNotNullParameter(applySource, "applySource");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        apply(new C312970C8m(-1, C918490Zts.LIZLLL(applySource), i2, 0, null, false, null, fromSource, 0, 0, 0, false, false, 0, null, null, 0, 262008));
    }

    public void showInviteAndPermitDialog(boolean z, String requestPage, int i, String taskName) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (!isViewValid()) {
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin() && !this.V3) {
            this.dataCenter.lambda$put$1("data_task_name_when_open_invite_panel", taskName);
            InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
            if (interfaceC292650BSiLIZ != null) {
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                interfaceC292650BSiLIZ.Oi1(context, dataCenter, 0, requestPage, i, getMRoom(), this);
            }
            InterfaceC292650BSi interfaceC292650BSiLIZ2 = C0C8B.LIZ();
            if (interfaceC292650BSiLIZ2 != null) {
                interfaceC292650BSiLIZ2.setOnDismissListener(new ADListenerS699S0100000_6(this, 8));
            }
            this.V3 = true;
        }
        if (z && oj() != null) {
            C310290BzE.LIZLLL("administrator");
        }
    }

    public void showInviteDialog(boolean z, String requestPage, int i, String taskName) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (isViewValid() && !this.V3) {
            this.dataCenter.lambda$put$1("data_task_name_when_open_invite_panel", taskName);
            InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
            if (interfaceC292650BSiLIZ != null) {
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                interfaceC292650BSiLIZ.sl(context, dataCenter, requestPage, i, this);
            }
            InterfaceC292650BSi interfaceC292650BSiLIZ2 = C0C8B.LIZ();
            if (interfaceC292650BSiLIZ2 != null) {
                interfaceC292650BSiLIZ2.setOnDismissListener(new ADListenerS699S0100000_6(this, 9));
            }
            this.V3 = true;
        }
    }

    private final void nl(int i, int i2, int i3, int i4) {
        C310290BzE c310290BzEOj;
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        if (TalkRoomLogUtils.LJII(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), null, null)) {
            return;
        }
        String strLJIILJJIL = TalkRoomLogUtils.LJIILJJIL(Integer.valueOf(i), Integer.valueOf(i2), null);
        String strLJIILJJIL2 = TalkRoomLogUtils.LJIILJJIL(Integer.valueOf(i3), Integer.valueOf(i4), null);
        String strLJIIIIZZ = C297540Bef.LJIIIIZZ(Integer.valueOf(i2));
        String strLJIIIIZZ2 = C297540Bef.LJIIIIZZ(Integer.valueOf(i4));
        Bj(null);
        if (i3 != 0 && (!StringUtils.equalsIgnoreCase(strLJIILJJIL, strLJIILJJIL2) || i == 0)) {
            if (C0C7H.LJIIJ().LJIIL()) {
                C310290BzE c310290BzEOj2 = oj();
                if (c310290BzEOj2 != null) {
                    String strSi = Si();
                    boolean zAj = aj();
                    String strVi = Vi();
                    int iLJIIIIZZ = C309430Bxq.LJIIIIZZ(Lh());
                    isKtvOn();
                    c310290BzEOj2.LJJIIJ(strSi, zAj, strVi, iLJIIIIZZ, C309430Bxq.LJJJJLL(), dj(), bj(), wj(), getMRoom().getCircleInfo(), null, Long.valueOf(Hk()), Uk(), strLJIILJJIL2, strLJIIIIZZ2, null, null, null, null);
                }
                Hj("");
            }
            C310290BzE c310290BzEOj3 = oj();
            if (c310290BzEOj3 != null) {
                c310290BzEOj3.LJJIFFI(strLJIILJJIL2, strLJIIIIZZ2, null, null);
                return;
            }
            return;
        }
        if (StringUtils.equalsIgnoreCase(strLJIIIIZZ, strLJIIIIZZ2) || (c310290BzEOj = oj()) == null) {
            return;
        }
        c310290BzEOj.LJJIFFI(null, strLJIIIIZZ2, null, null);
    }

    private final void uk(int i, int i2, int i3, int i4) {
        nl(i, i2, i3, i4);
        if (i3 != 0) {
            int i5 = this.H3;
            if ((i == 0 || (i != 16 && i5 != 16)) && oj() != null) {
                HashMap<String, String> map = new HashMap<>();
                if (C668970Q5s.LJJJI()) {
                    map.put("room_id", String.valueOf(getMRoom().getId()));
                    String anchorId = getMRoom().getAnchorId();
                    anchorId.toString();
                    map.put("anchor_id", anchorId);
                    map.put("live_type", C0C7G.LIZ(getMRoom().getStreamType()));
                }
                C310290BzE c310290BzEOj = oj();
                if (c310290BzEOj != null) {
                    c310290BzEOj.LJIILLIIL(map, i3, i4, getMRoom().getCircleInfo());
                }
                C310290BzE c310290BzEOj2 = oj();
                if (c310290BzEOj2 != null) {
                    c310290BzEOj2.LJIIZILJ(map, i3, i4, getMRoom().getCircleInfo());
                }
                if (Intrinsics.areEqual("syncRoom", getSource()) && i == 0) {
                    long j = this.T2;
                    long j2 = this.P2;
                    if (j < j2) {
                        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                        TalkRoomLogUtils.LJJJJJL(Long.valueOf(j2 - j));
                    } else {
                        TalkRoomLogUtils talkRoomLogUtils2 = TalkRoomLogUtils.LIZ;
                        TalkRoomLogUtils.LJJLIIIJLJLI(getMRoom(), System.currentTimeMillis(), TalkRoomLogUtils.LJJ);
                    }
                } else {
                    TalkRoomLogUtils talkRoomLogUtils3 = TalkRoomLogUtils.LIZ;
                    TalkRoomLogUtils.LJJLIIIJLLLLLLLZ(map);
                }
                if (!Intrinsics.areEqual("syncRoom", getSource()) || i != 0) {
                    TalkRoomLogUtils talkRoomLogUtils4 = TalkRoomLogUtils.LIZ;
                    TalkRoomLogUtils.LJJLIIJ(map);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afterSceneChange fromScene:");
        sb.append(i);
        sb.append(",fromUiLayout:");
        sb.append(i2);
        sb.append(",toScene:");
        sb.append(i3);
        sb.append(",toUiLayout:");
        sb.append(i4);
        ALogger.d("InteractAnimationController", StringBuilderCache.release(sb));
    }

    private final void ol(int i, int i2, int i3, int i4) {
        C310290BzE c310290BzEOj;
        boolean z;
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        if (TalkRoomLogUtils.LJII(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), null, null)) {
            return;
        }
        String strLJIILJJIL = TalkRoomLogUtils.LJIILJJIL(Integer.valueOf(i), Integer.valueOf(i2), null);
        String strLJIILJJIL2 = TalkRoomLogUtils.LJIILJJIL(Integer.valueOf(i3), Integer.valueOf(i4), null);
        String strLJIIIIZZ = C297540Bef.LJIIIIZZ(Integer.valueOf(i2));
        String strLJIIIIZZ2 = C297540Bef.LJIIIIZZ(Integer.valueOf(i4));
        if (C0Q6W.LJLJLLL() && !TextUtils.isEmpty(TalkRoomLogUtils.LJIIJ)) {
            strLJIILJJIL = TalkRoomLogUtils.LJIIJ;
        }
        if (!StringUtils.equalsIgnoreCase(strLJIILJJIL, strLJIILJJIL2) && i3 != 0) {
            if (C0C7H.LJIIJ().LJIIL()) {
                if (strLJIILJJIL != null && i != 0) {
                    long j = 0;
                    if (this.C3 > 0) {
                        String strPk = Pk();
                        C310290BzE c310290BzEOj2 = oj();
                        if (c310290BzEOj2 != null) {
                            int iIk = Ik();
                            String strSi = Si();
                            int iOi = Oi();
                            boolean zAj = aj();
                            String strVi = Vi();
                            long jFk = Fk();
                            Long lValueOf = Long.valueOf(Hk());
                            KtvVideoManager ktvVideoManager = this.k4;
                            if (ktvVideoManager != null) {
                                j = ktvVideoManager.z / 1000;
                            }
                            List<KtvMusic> listLJJJJLL = C309430Bxq.LJJJJLL();
                            KtvVideoManager ktvVideoManager2 = this.k4;
                            if (ktvVideoManager2 != null && ktvVideoManager2.A) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c310290BzEOj2.LJJIIZ(iIk, strSi, iOi, zAj, strVi, "anchor", jFk, null, lValueOf, j, listLJJJJLL, z, this.x4.LIZIZ, getMRoom().getCircleInfo(), Uk(), strLJIILJJIL, strLJIIIIZZ, ej(), null, null, null, strPk, null);
                        }
                    }
                } else {
                    return;
                }
            } else if (strLJIILJJIL == null || i == 0) {
                return;
            }
            C310290BzE c310290BzEOj3 = oj();
            if (c310290BzEOj3 != null) {
                c310290BzEOj3.LJJ(strLJIILJJIL, strLJIIIIZZ, null, null);
                return;
            }
            return;
        }
        if (StringUtils.equalsIgnoreCase(strLJIIIIZZ, strLJIIIIZZ2) || strLJIIIIZZ == null || (c310290BzEOj = oj()) == null) {
            return;
        }
        c310290BzEOj.LJJ(null, strLJIIIIZZ, null, null);
    }

    @Override // X.C0CC1
    public void ktvApply(KtvMusic ktvMusic, String str, LinkApplyType applyType, int i, InterfaceC270600AcJ interfaceC270600AcJ) {
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        if (str == null) {
            str = "";
        }
        zj(ktvMusic, str, applyType, i, interfaceC270600AcJ);
    }

    @Override // X.C0CC1
    public void disconnect(int i, boolean z, boolean z2, boolean z3, InterfaceC311570C3c interfaceC311570C3c) {
        String str = String.format("disconnect, disconnectSource: %s, needSureAgain: %s, needToastWhenSuccess: %s, needShowLinkResult: %s", Arrays.copyOf(new Object[]{Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.i("KtvRoomGuestWidget", str);
        ck(z2);
        bk(z3);
        Fj(interfaceC311570C3c);
        if (jj()) {
            if (this.dataCenter != null) {
                C304610Bq4 c304610Bq4 = new C304610Bq4(5);
                c304610Bq4.LIZIZ = Integer.valueOf(i);
                this.dataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq4);
                return;
            }
            return;
        }
        if (isKtvOn() && !C302690Bmy.LIZJ(false)) {
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LIZ = 5;
            c297850BfA.LJIIJ = false;
            builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a415);
            builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11a2c9);
            builder.LIZJ(0, C1621630sBy.LJJIII(R.string.__res_0x7f11a1f1), new ACListenerS62S0101000_6(i, this, 6));
            builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11921e), new DialogInterface.OnClickListener() { // from class: X.0CDC
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialog, int i2) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    dialog.dismiss();
                }
            });
            builder.LJII();
            return;
        }
        if (!z) {
            if (this.dataCenter != null) {
                C304610Bq4 c304610Bq42 = new C304610Bq4(5);
                c304610Bq42.LIZIZ = Integer.valueOf(i);
                this.dataCenter.lambda$put$1("cmd_interact_state_change", c304610Bq42);
                return;
            }
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C07KC c07kc = new C07KC(context);
        c07kc.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a415);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f1);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        c07kc.LIZ(strLJJIII, new ACListenerS62S0101000_6(i, this, 7));
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        c07kc.LIZIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0CDD
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int i2) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
            }
        });
        c07kc.LIZJ();
    }

    @Override // X.InterfaceC314030CCo
    public void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> data, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends RoomLinkerContent> map, String reason) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reason, "reason");
        qe(z, reason);
        ij().LJIJI(z);
        LinkUserInfoCenterV2 linkUserInfoCenterV2Lh = Lh();
        if (z) {
            str = "silence";
        } else {
            str = "unsilence";
        }
        linkUserInfoCenterV2Lh.F(data, clientUIInfo, j, str, map);
    }

    @Override // X.C0CC1
    public void checkAndApply(int i, String applySource, int i2, LinkMatchType matchType, String fromSource, String taskName) {
        Intrinsics.checkNotNullParameter(applySource, "applySource");
        Intrinsics.checkNotNullParameter(matchType, "matchType");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        apply(new C312970C8m(i, C918490Zts.LIZLLL(applySource), i2, 0, matchType, false, taskName, fromSource, 0, 0, 0, false, false, 0, null, null, 0, 261928));
    }

    public void checkAndApply(int i, int i2, String fromSource, int i3, int i4, boolean z, boolean z2, int i5, PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo linkmicDiscountInfo) {
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(linkmicDiscountInfo, "linkmicDiscountInfo");
        apply(new C312970C8m(i, 0, i2, 0, null, false, null, fromSource, 0, i3, i4, z, z2, i5, null, linkmicDiscountInfo, 0, 213370));
    }
}
