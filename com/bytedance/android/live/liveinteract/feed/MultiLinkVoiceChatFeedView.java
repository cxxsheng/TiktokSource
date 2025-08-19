package com.bytedance.android.live.liveinteract.feed;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C0BRT;
import X.C0C3A;
import X.C0C3V;
import X.C0C3W;
import X.C0C6S;
import X.C0CD0;
import X.C0CI6;
import X.C0CIC;
import X.C0CID;
import X.C0CIO;
import X.C0PZC;
import X.C0Q2G;
import X.C0Q35;
import X.C0Q36;
import X.C0Q3Q;
import X.C0Q54;
import X.C0Q5E;
import X.C0Q6W;
import X.C0Q6X;
import X.C0Q72;
import X.C0Q7Y;
import X.C0Q7Z;
import X.C0Q85;
import X.C0Q8A;
import X.C0Q93;
import X.C0Q99;
import X.C0Q9B;
import X.C0Q9F;
import X.C0XNL;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C17G0;
import X.C183P;
import X.C183Q;
import X.C260980A4n;
import X.C302690Bmy;
import X.C307600But;
import X.C309360Bxj;
import X.C311790C3y;
import X.C315230CHe;
import X.C645510PDm;
import X.C662690PsG;
import X.C664400Pv1;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C664550PvG;
import X.C664570PvI;
import X.C666080Pxj;
import X.C666110Pxm;
import X.C666190Pxu;
import X.C666200Pxv;
import X.C666250Py0;
import X.C666310Py6;
import X.C666690Pyi;
import X.C666700Pyj;
import X.C666830Pyw;
import X.C666860Pyz;
import X.C666890Pz2;
import X.C666900Pz3;
import X.C668340Q3h;
import X.C668640Q4l;
import X.C668690Q4q;
import X.C668770Q4y;
import X.C668890Q5k;
import X.C668970Q5s;
import X.C669340Q7d;
import X.C669440Q7n;
import X.C670250QAq;
import X.C670840QCx;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1429805bx;
import X.InterfaceC644870PBa;
import X.InterfaceC666280Py3;
import X.InterfaceC668160Q2p;
import X.InterfaceC668580Q4f;
import X.InterfaceC669630Q8g;
import X.InterfaceC669640Q8h;
import X.InterfaceC904270ZSs;
import X.InterfaceC908010Zcy;
import X.InterfaceC908770ZeC;
import X.InterfaceC908870ZeM;
import X.RunnableC669380Q7h;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.feed.MultiLinkVoiceChatFeedView;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewAudioMVBackgroundDataHandler;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewInteractSongDataHandler;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvManager;
import com.bytedance.android.live.liveinteract.interactivesong.speech.SpeechEffectEvent;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidget;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidgetNew;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import com.bytedance.android.live.liveinteract.radio.RadioDarkMaskView;
import com.bytedance.android.live.liveinteract.view.RadioTextBoardView;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.SubtitleRecyclerView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.ui.BackgroundLoadCallback;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleStyle;
import com.bytedance.android.livesdk.chatroom.model.interact.SubtitleEventType;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage;
import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.message.IMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2;
import com.bytedance.android.livesdkapi.depend.message.IOrderSingSyncData;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.IUserMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.wrds.MultiPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.service.InteractFeedActionCaller;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MultiLinkVoiceChatFeedView extends FrameLayout implements IInteractFeedView, InterfaceC908770ZeC, InterfaceC1429805bx, ViewModelStoreOwner, C0Q2G, InterfaceC668160Q2p {
    public IRenderView A;
    public AbstractC665900PxR B;
    public View C;
    public ViewModelProvider C1;
    public View D;
    public FrameLayout E;
    public RadioDarkMaskView F;
    public C666690Pyi G;
    public LiveThemeController H;
    public final JSONObject H0;
    public DataCenter H1;
    public C0Q72 I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC669630Q8g f5847J;
    public ILivePlayerClient K;
    public final IKtvComponentFeedView L;
    public C0BRT L0;
    public C0Q8A L1;
    public boolean M;
    public C0Q9F N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f5848O;
    public boolean P;
    public IMultiScenePreviewStatistics P0;
    public int P1;
    public boolean Q;
    public LinkmicSubtitleSettingStatus R;
    public HybridCard S;
    public int T;
    public LifecycleRegistry T1;
    public boolean U;
    public final C669440Q7n V;
    public boolean V0;
    public IInteractPlayView W;
    public int a;
    public int b;
    public boolean b1;
    public int c;
    public Map<Integer, View> d;
    public Disposable e;
    public IRoom f;
    public FeedViewRoomInfoStore g;
    public boolean g1;
    public int h;
    public C668890Q5k i;
    public IRoomTextBgMessage j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public LinkWindowLayoutConfig f5849m;
    public final Map<Integer, LinkWindowLayoutConfig> n;
    public int o;
    public MessageHub p;
    public boolean p1;
    public C669340Q7d q;
    public C0Q7Y r;
    public C0Q7Z s;

    /* renamed from: t, reason: collision with root package name */
    public FeedViewAudioMVBackgroundDataHandler f5850t;
    public FeedViewInteractSongDataHandler u;
    public Boolean u1;
    public C666890Pz2 v;
    public KtvComponentSetting v1;
    public C666860Pyz w;
    public FeedViewWindowListHelper x;
    public final HashMap<String, Boolean> x1;
    public final CompositeDisposable y;
    public ViewModelStore y1;
    public final CompositeDisposable z;

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void A0(String str, String str2) {
    }

    @Override // X.C0Q2G
    public final void LJII() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIILJJIL(String str) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final Observable<InterfaceC908870ZeM> LJJIJIL() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJLIJ(String str) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJLZIJ(HashMap<String, Boolean> talkStateMap) {
        Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
    }

    public String getFeedViewName() {
        return "CommonMultiLinkFeedView";
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public InterfaceC908770ZeC getIKtvInteractFeedView() {
        return null;
    }

    public C0PZC getIMultiFeedView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public InterfaceC904270ZSs getIPkFeedView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public List<String> getImCacheTags() {
        return null;
    }

    public int getResourceLayout() {
        return R.layout.__res_0x7f0d382d;
    }

    @Override // X.C0Q2G
    public final boolean LJI() {
        return this.P;
    }

    @Override // X.C0Q2G
    public final MessageHub LJIILIIL() {
        return this.p;
    }

    @Override // X.C0Q2G
    public final IRoom LJIILL() {
        return this.f;
    }

    public final View getAnimRecyclerView() {
        return this.D;
    }

    public final AbstractC665900PxR getBaseWindowView() {
        return this.B;
    }

    public final C0Q8A getDynamicWidget() {
        return this.L1;
    }

    public final DataCenter getFeedDataCenter() {
        return this.H1;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public IKtvComponentFeedView getKtvComponentFeedView() {
        return this.L;
    }

    public final IRoom getMRoom() {
        return this.f;
    }

    public final ViewModelStore getMViewModelStore() {
        return this.y1;
    }

    public final Map<Integer, LinkWindowLayoutConfig> getOriginLayoutConfigMap() {
        return this.n;
    }

    public final View getRecyclerView() {
        return this.C;
    }

    public final int getSeiVer() {
        return this.a;
    }

    public final int getShowFrom() {
        return this.c;
    }

    public final int getUiLayout() {
        return this.b;
    }

    public final ViewModelProvider getViewModelProvider() {
        return this.C1;
    }

    private final int getLinkmicSubtitleHeight() {
        int i = C0Q9B.r;
        return C0Q9B.u;
    }

    @Override // X.InterfaceC908770ZeC
    public final void LJIIIIZZ() {
        IKtvComponentFeedView iKtvComponentFeedView = this.L;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.LJIIIIZZ();
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public List<ILinkPlayerInfoBridge> getOnlineList() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public View getViewCompat() {
        return IInteractFeedView.DefaultImpls.LIZ(this);
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return LJJLIIIJJIZ();
    }

    private final SubtitleRecyclerView getLinkmicSubtitleRecyclerView() {
        return (SubtitleRecyclerView) LJIILLIIL(R.id.oxr);
    }

    @Override // X.C0Q2G
    public final boolean LIZ() {
        Boolean bool = this.u1;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.C0Q2G
    public final Integer LJ() {
        return Integer.valueOf(LJJIIJ(this.b, this.a));
    }

    @Override // X.C0Q2G
    public final int LJIIL() {
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.f5849m;
        if (linkWindowLayoutConfig != null) {
            return linkWindowLayoutConfig.LJIIJ();
        }
        return 0;
    }

    public final ViewModelStore LJJLIIIJJIZ() {
        ViewModelStore viewModelStore = this.y1;
        if (viewModelStore == null) {
            return new ViewModelStore();
        }
        return viewModelStore;
    }

    @Override // X.InterfaceC908770ZeC
    public String getCurrentSingUserId() {
        String currentSingUserIdString;
        IKtvComponentFeedView iKtvComponentFeedView = this.L;
        if (iKtvComponentFeedView == null || (currentSingUserIdString = iKtvComponentFeedView.getCurrentSingUserIdString()) == null) {
            return "";
        }
        return currentSingUserIdString;
    }

    public String getCurrentSingUserIdString() {
        String currentSingUserIdString;
        IKtvComponentFeedView iKtvComponentFeedView = this.L;
        if (iKtvComponentFeedView == null || (currentSingUserIdString = iKtvComponentFeedView.getCurrentSingUserIdString()) == null) {
            return "";
        }
        return currentSingUserIdString;
    }

    public final C0BRT getItemDecoration() {
        C0BRT c0brt = this.L0;
        if (c0brt != null) {
            return c0brt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemDecoration");
        return null;
    }

    @Override // X.InterfaceC908770ZeC
    public Object getKtvSeiModelObject() {
        IKtvComponentFeedView iKtvComponentFeedView = this.L;
        if (iKtvComponentFeedView != null) {
            return iKtvComponentFeedView.getKtvSeiModelObject();
        }
        return null;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        LifecycleRegistry lifecycleRegistry = this.T1;
        if (lifecycleRegistry == null) {
            return new LifecycleRegistry(this);
        }
        return lifecycleRegistry;
    }

    private final IInteractPlayView getMInteractPlayView() {
        if (this.W != null && C670250QAq.LJ(this.c)) {
            return this.W;
        }
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null) {
            return liveService.getInteractPlayView(getContext());
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIIIZ() {
        C0Q8A c0q8a;
        if ((this.b == 24 || C0Q6W.LLIIJI()) && (c0q8a = this.L1) != null) {
            c0q8a.onPause();
        }
    }

    public final boolean LJJIII() {
        if (C666900Pz3.LIZ(this.c) && this.f5848O && C0Q6X.LIZIZ().getAudioSubtitleGuestEnable()) {
            return true;
        }
        return false;
    }

    public final boolean LJJJI() {
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        IRoom iRoom = this.f;
        if (iRoom == null || (linkerDetail = iRoom.getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null || !playModes.contains(7L)) {
            return false;
        }
        return true;
    }

    public final boolean LJJJJIZL() {
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        IRoom iRoom = this.f;
        if (iRoom == null || (linkerDetail = iRoom.getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null || !playModes.contains(19L)) {
            return false;
        }
        return true;
    }

    public final boolean LJJJJZI() {
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null && liveService.shouldUseNewLivePlayerLayout()) {
            int i = this.c;
            if (i == 2 || i == 3 || i == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJJZ() {
        MessageHub messageHub = this.p;
        if (messageHub != null) {
            messageHub.removeMessageListener(MessageType.LINK_MIC_PLAYMODE.getIntType(), this.V);
        }
        MessageHub messageHub2 = this.p;
        if (messageHub2 != null) {
            messageHub2.removeMessageListener(MessageType.ROOM_TEXT_BG_MESSAGE.getIntType(), this.V);
        }
    }

    public final int getDragContainerStubHeight() {
        if (C0Q99.LIZIZ(this.f)) {
            return UtilityKotlinExtentionsKt.LJIIJ(326) + getLinkmicSubtitleHeight();
        }
        return UtilityKotlinExtentionsKt.LJIIJ(326);
    }

    public FeedViewRoomInfoStore getFeedViewRoomInfoStore() {
        FeedViewRoomInfoStore feedViewRoomInfoStore;
        if (this.g == null) {
            IMiddlewareBaseInteractService iMiddlewareBaseInteractService = (IMiddlewareBaseInteractService) ServiceManager.getService(IInteractService.class);
            if (iMiddlewareBaseInteractService != null) {
                feedViewRoomInfoStore = iMiddlewareBaseInteractService.getFeedViewRoomInfoStore();
            } else {
                feedViewRoomInfoStore = null;
            }
            this.g = feedViewRoomInfoStore;
        }
        return this.g;
    }

    public final ConstraintLayout getLinkmicSubtitleRootContainer() {
        if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
            return (ConstraintLayout) LJIILLIIL(R.id.oxn);
        }
        return (ConstraintLayout) LJIILLIIL(R.id.oxp);
    }

    private final Pair<Integer, Integer> getLivePlayerVideoSize() {
        IRoomEventHub eventHub;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        Pair<Integer, Integer> value;
        ILivePlayerClient iLivePlayerClient = this.K;
        if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (videoSizeChanged = eventHub.getVideoSizeChanged()) != null && (value = videoSizeChanged.getValue()) != null) {
            return new Pair<>(value.getFirst(), value.getSecond());
        }
        return new Pair<>(0, 0);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIJI() {
        if (this.b == 24 || C0Q6W.LLIIJI()) {
            C0Q8A c0q8a = this.L1;
            if (c0q8a != null) {
                c0q8a.pe();
            }
            C0Q8A c0q8a2 = this.L1;
            if (c0q8a2 != null) {
                c0q8a2.initDataContext();
            }
            C0Q8A c0q8a3 = this.L1;
            if (c0q8a3 != null) {
                c0q8a3.onResume();
            }
        }
        InteractiveSongContext.x.getClass();
        if (C0CID.LIZIZ() == null) {
            this.l = false;
            LJJIZ();
            FeedViewWindowListHelper feedViewWindowListHelper = this.x;
            if (feedViewWindowListHelper != null) {
                feedViewWindowListHelper.LJIILLIIL();
            }
        }
    }

    public final boolean LJJJIL() {
        InteractiveSongContext interactiveSongContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        if (!C302690Bmy.LJI(this.f) || this.h != 27) {
            return false;
        }
        InteractiveSongContext.x.getClass();
        if (!C0CID.LJFF() || (interactiveSongContextLIZIZ = C0CID.LIZIZ()) == null || (interfaceC1162204ZtFl1 = interactiveSongContextLIZIZ.fl1()) == null || !interfaceC1162204ZtFl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public final void LJJJJZ() {
        IVoiceLiveTheme iVoiceLiveThemeDefaultVoiceLiveTheme;
        IRoom iRoom = this.f;
        if (iRoom == null || (iVoiceLiveThemeDefaultVoiceLiveTheme = iRoom.getVoiceLiveTheme()) == null || (2 != iVoiceLiveThemeDefaultVoiceLiveTheme.getBgType() && 5 != iVoiceLiveThemeDefaultVoiceLiveTheme.getBgType())) {
            iVoiceLiveThemeDefaultVoiceLiveTheme = LiveAudioBgConfig.defaultVoiceLiveTheme();
        }
        LiveThemeController liveThemeController = this.H;
        if (liveThemeController != null) {
            liveThemeController.unload(iVoiceLiveThemeDefaultVoiceLiveTheme);
        }
        this.I = null;
        this.H = null;
    }

    public final void LJJJLL() {
        if (this.b == 24 || C0Q6W.LLIIJI()) {
            if (this.T1 == null) {
                this.T1 = new LifecycleRegistry(this);
            }
            if (this.y1 == null) {
                this.y1 = new ViewModelStore();
            }
            if (this.C1 == null) {
                this.C1 = new ViewModelProvider(this);
            }
            if (this.H1 == null) {
                this.H1 = DataCenter.create(this.C1, this);
            }
        }
    }

    public final void LJJLI() {
        boolean ktvComponentLyricsViewShowStatus;
        boolean z;
        IKtvComponentFeedView iKtvComponentFeedView;
        if (!C0Q6X.LIZIZ().LIZIZ()) {
            return;
        }
        IKtvComponentFeedView iKtvComponentFeedView2 = this.L;
        if (iKtvComponentFeedView2 != null) {
            ktvComponentLyricsViewShowStatus = iKtvComponentFeedView2.getKtvComponentLyricsViewShowStatus();
        } else {
            ktvComponentLyricsViewShowStatus = true;
        }
        boolean z2 = false;
        if (this.P) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = this.v1.e;
        if (z && this.p1 && z3) {
            z2 = true;
        }
        boolean z4 = true ^ z2;
        if (ktvComponentLyricsViewShowStatus != z4 && (iKtvComponentFeedView = this.L) != null) {
            iKtvComponentFeedView.updateKtvComponentLyricsViewShowStatus(z4);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        HashMap<String, Object> map = new HashMap<>();
        if (((Boolean) C0Q6W.Q2.getValue(null, C0Q6W.LIZ[430])).booleanValue() && this.p1 && !LJJJIL()) {
            map.put("is_subtitle_stage_showing", Boolean.valueOf(this.p1));
        }
        return map;
    }

    @Override // X.C0Q2G
    public JsonObject getLinkmicSeatListInfo() {
        List<? extends AbstractC664820Pvh> listEmptyList;
        C664400Pv1 multiAdapterWrapper;
        AbstractC665900PxR abstractC665900PxR = this.B;
        if (abstractC665900PxR == null || (multiAdapterWrapper = abstractC665900PxR.getMultiAdapterWrapper()) == null || (listEmptyList = multiAdapterWrapper.LIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C664430Pv4("seat", null, listEmptyList, null, null, null, 118).LIZIZ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onDetachedFromWindow();
        InterfaceC669630Q8g interfaceC669630Q8g = this.f5847J;
        FrameLayout.LayoutParams layoutParams3 = null;
        if (interfaceC669630Q8g != null) {
            layoutParams = interfaceC669630Q8g.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
        }
        if (layoutParams3 != null) {
            layoutParams3.topMargin = 0;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = 0;
        }
        if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.topMargin = 0;
        }
    }

    public final void LJIJ() {
        if (LJJJJZI()) {
            return;
        }
        if (C670250QAq.LJ(this.c)) {
            InterfaceC669630Q8g interfaceC669630Q8g = this.f5847J;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C670250QAq.LIZ(interfaceC669630Q8g, context, this.f);
            IRenderView iRenderView = this.A;
            IInteractPlayView mInteractPlayView = getMInteractPlayView();
            int i = this.a;
            int i2 = this.b;
            JSONObject jSONObject = this.H0;
            int i3 = this.c;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C670250QAq.LJIIIIZZ(iRenderView, mInteractPlayView, i, i2, jSONObject, i3, context2, this.f, null);
            return;
        }
        C670250QAq.LIZIZ(this.f5847J);
        int containerWidth = getContainerWidth();
        int containerHeight = getContainerHeight();
        int i4 = this.c;
        int i5 = this.a;
        int i6 = this.b;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C670250QAq.LJIIIZ(containerWidth, containerHeight, i4, i5, i6, context3, this.A, getMInteractPlayView(), this.f, this.H0, null, null);
    }

    public final void LJJIJIIJIL() {
        IVoiceLiveTheme voiceLiveTheme;
        IRoom iRoom = this.f;
        if (iRoom != null && (voiceLiveTheme = iRoom.getVoiceLiveTheme()) != null) {
            if ((2 == voiceLiveTheme.getBgType() || 5 == voiceLiveTheme.getBgType()) && voiceLiveTheme.getPlayMode() != 16) {
                LiveThemeController liveThemeController = this.H;
                if (liveThemeController != null) {
                    liveThemeController.changeTheme(voiceLiveTheme);
                }
                if (C0Q6W.LJLJJLL() && voiceLiveTheme.isUgcImage()) {
                    RadioDarkMaskView radioDarkMaskView = this.F;
                    if (radioDarkMaskView != null) {
                        UtilityKotlinExtentionsKt.LJIL(radioDarkMaskView);
                        return;
                    }
                    return;
                }
                RadioDarkMaskView radioDarkMaskView2 = this.F;
                if (radioDarkMaskView2 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIJI(radioDarkMaskView2);
                return;
            }
            LiveThemeController liveThemeController2 = this.H;
            if (liveThemeController2 == null) {
                return;
            }
            liveThemeController2.changeTheme(LiveAudioBgConfig.defaultVoiceLiveTheme());
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJJ() {
        IRoom iRoom = this.f;
        if (iRoom != null) {
            LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
            long id = iRoom.getId();
            long j = KtExtFunsKt.parseLong(iRoom.getAnchorId());
            String anchorId = iRoom.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            Disposable disposableSubscribe = linkAnchorApi.getLinkListV2(id, j, anchorId, true, iRoom.isOfficialChannelRoom()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 131), 72), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(57), 72));
            if (disposableSubscribe != null) {
                this.z.add(disposableSubscribe);
            }
        }
    }

    public final void LJJJJJL() {
        IVoiceLiveTheme voiceLiveTheme;
        if (this.M && this.b == 28) {
            return;
        }
        this.I = new C0Q72((HSImageView) LJIILLIIL(R.id._0fr_res_0x7f0aac4c), (HSImageView) LJIILLIIL(R.id.gql), new BackgroundLoadCallback() { // from class: X.0Q8E
            @Override // com.bytedance.android.live.ui.BackgroundLoadCallback
            public final void onStart(IVoiceLiveTheme iVoiceLiveTheme, IImageModel iImageModel) {
                BackgroundLoadCallback.DefaultImpls.onStart(this, iVoiceLiveTheme, iImageModel);
            }

            @Override // com.bytedance.android.live.ui.BackgroundLoadCallback
            public final void onComplete(boolean z, IVoiceLiveTheme theme, IImageModel iImageModel) {
                IMultiScenePreviewStatistics iMultiScenePreviewStatistics;
                Intrinsics.checkNotNullParameter(theme, "theme");
                MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView = this.LIZ;
                multiLinkVoiceChatFeedView.V0 = true;
                if (multiLinkVoiceChatFeedView.getVisibility() == 0 && (iMultiScenePreviewStatistics = this.LIZ.P0) != null) {
                    IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(iMultiScenePreviewStatistics, "background_Load", 0L, 2, null);
                }
            }
        });
        C662690PsG c662690PsG = new C662690PsG();
        C0Q72 c0q72 = this.I;
        Intrinsics.checkNotNull(c0q72);
        c662690PsG.setBackground(c0q72);
        LiveThemeController liveThemeControllerCreate = c662690PsG.create();
        this.H = liveThemeControllerCreate;
        if (liveThemeControllerCreate != null) {
            IRoom iRoom = this.f;
            if (iRoom != null) {
                voiceLiveTheme = iRoom.getVoiceLiveTheme();
            } else {
                voiceLiveTheme = null;
            }
            liveThemeControllerCreate.load(voiceLiveTheme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getContainerHeight() {
        /*
            r2 = this;
            X.0Q8g r0 = r2.f5847J
            if (r0 == 0) goto L1b
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 == 0) goto L1b
            int r0 = r0.height
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L1b
        L16:
            int r0 = r1.intValue()
            return r0
        L1b:
            X.0Q8g r0 = r2.f5847J
            if (r0 == 0) goto L26
            java.lang.Integer r1 = r0.getHeight()
            if (r1 == 0) goto L26
            goto L16
        L26:
            android.view.ViewParent r1 = r2.getParent()
            boolean r0 = r1 instanceof android.widget.FrameLayout
            if (r0 == 0) goto L41
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L41
            int r0 = r1.getMeasuredHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L41
            int r0 = r0.intValue()
            return r0
        L41:
            int r0 = X.C1621630sBy.LJIL()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feed.MultiLinkVoiceChatFeedView.getContainerHeight():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getContainerWidth() {
        /*
            r2 = this;
            X.0Q8g r0 = r2.f5847J
            if (r0 == 0) goto L1b
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 == 0) goto L1b
            int r0 = r0.width
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L1b
        L16:
            int r0 = r1.intValue()
            return r0
        L1b:
            X.0Q8g r0 = r2.f5847J
            if (r0 == 0) goto L26
            java.lang.Integer r1 = r0.getWidth()
            if (r1 == 0) goto L26
            goto L16
        L26:
            android.view.ViewParent r1 = r2.getParent()
            boolean r0 = r1 instanceof android.widget.FrameLayout
            if (r0 == 0) goto L41
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L41
            int r0 = r1.getMeasuredWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L41
            int r0 = r0.intValue()
            return r0
        L41:
            int r0 = X.C1621630sBy.LJJI()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feed.MultiLinkVoiceChatFeedView.getContainerWidth():int");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onViewHolderUnSelected() {
        if (this.b == 24 || C0Q6W.LLIIJI()) {
            LifecycleRegistry lifecycleRegistry = this.T1;
            if (lifecycleRegistry != null) {
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            }
            if (this.P1 > 0) {
                LinkWindowLayoutConfig linkWindowLayoutConfig = this.f5849m;
                if (linkWindowLayoutConfig != null) {
                    this.f5849m = linkWindowLayoutConfig;
                }
                this.P1 = 0;
            }
            C0Q8A c0q8a = this.L1;
            if (c0q8a != null) {
                c0q8a.i2("audiochat_stage");
            }
            C0Q8A c0q8a2 = this.L1;
            if (c0q8a2 != null) {
                c0q8a2.onDestroy();
            }
            ViewModelStore viewModelStore = this.y1;
            if (viewModelStore != null) {
                viewModelStore.clear();
            }
            this.T1 = null;
            this.y1 = null;
            this.C1 = null;
            this.H1 = null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void reset() {
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        C669340Q7d c669340Q7d = this.q;
        if (c669340Q7d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d = null;
        }
        c669340Q7d.LIZIZ();
        this.y.clear();
        C670250QAq.LJII(this.A, this.f5847J, this.c);
        this.z.clear();
        IKtvComponentFeedView iKtvComponentFeedView = this.L;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.reset();
        }
        UtilityKotlinExtentionsKt.LJIJI(getLinkmicSubtitleRootContainer());
        C0Q9F c0q9f = this.N;
        if (c0q9f != null) {
            c0q9f.LIZ();
        }
        HybridCard hybridCard = this.S;
        if (hybridCard != null) {
            hybridCard.release();
            ViewGroup viewGroup = (ViewGroup) LJIILLIIL(R.id.oxn);
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.S);
            }
            this.S = null;
        }
        this.b1 = false;
        LJJJZ();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LIZIZ() {
        C0Q8A multiLinkFeedDynamicWidget;
        C0Q8A c0q8a;
        if (this.b == 24 || C0Q6W.LLIIJI()) {
            LJJJLL();
            if (C670250QAq.LJ(this.c)) {
                if (C307600But.LIZ.getValue().booleanValue()) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    DataCenter dataCenter = this.H1;
                    Intrinsics.checkNotNull(dataCenter);
                    multiLinkFeedDynamicWidget = new MultiLinkFeedDynamicWidgetNew(this, context, dataCenter, this, this, this.c);
                } else {
                    Context context2 = getContext();
                    DataCenter dataCenter2 = this.H1;
                    Intrinsics.checkNotNull(dataCenter2);
                    multiLinkFeedDynamicWidget = new MultiLinkFeedDynamicWidget(this, context2, dataCenter2, this, this, this.c);
                }
            } else {
                multiLinkFeedDynamicWidget = null;
            }
            this.L1 = multiLinkFeedDynamicWidget;
            if (multiLinkFeedDynamicWidget != null) {
                multiLinkFeedDynamicWidget.E8(this.P0);
            }
            IRoom iRoom = this.f;
            if (iRoom != null && (c0q8a = this.L1) != null) {
                c0q8a.updateRoom(iRoom);
            }
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.f5849m;
            if (linkWindowLayoutConfig != null) {
                C664430Pv4 c664430Pv4 = new C664430Pv4("linkmic", new C664440Pv5(linkWindowLayoutConfig.LJIIJ(), linkWindowLayoutConfig.LJIJJ(), -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), null, null, null, null, 96);
                DataCenter dataCenter3 = this.H1;
                if (dataCenter3 != null) {
                    dataCenter3.lambda$put$1("data_multi_lick_dynamic_event_change", c664430Pv4);
                }
            }
            LifecycleRegistry lifecycleRegistry = this.T1;
            if (lifecycleRegistry != null) {
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            }
        }
    }

    public final void LJIIZILJ() {
        int iIntValue;
        int iLJIILLIIL;
        InterfaceC666280Py3 rvLayoutManager;
        Pair<Integer, Integer> pairLJIIIZ;
        int iIntValue2;
        int iLJIILLIIL2;
        InterfaceC666280Py3 rvLayoutManager2;
        Pair<Integer, Integer> pairLJIIIZ2;
        C669340Q7d c669340Q7d = this.q;
        if (c669340Q7d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d = null;
        }
        List<C0CI6> value = c669340Q7d.LIZJ.getValue();
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        int measuredHeight = LJIILLIIL(R.id.rmz).getMeasuredHeight();
        int i = this.a;
        int i2 = 0;
        if (i != 10) {
            if (i != 15) {
                C670250QAq.LIZJ(i, R.id.wmd);
            } else {
                AbstractC665900PxR abstractC665900PxR = this.B;
                if (abstractC665900PxR != null && (rvLayoutManager2 = abstractC665900PxR.getRvLayoutManager()) != null && (pairLJIIIZ2 = rvLayoutManager2.LJIIIZ(1)) != null) {
                    iIntValue2 = pairLJIIIZ2.getFirst().intValue();
                } else {
                    iIntValue2 = 0;
                }
                LinkWindowLayoutConfig linkWindowLayoutConfig = this.f5849m;
                if (linkWindowLayoutConfig != null) {
                    iLJIILLIIL2 = linkWindowLayoutConfig.LJIILLIIL(measuredHeight);
                } else {
                    iLJIILLIIL2 = 0;
                }
                int iLIZJ = iIntValue2 + iLJIILLIIL2 + C1621630sBy.LIZJ(4.0f);
                layoutParams.topToTop = 0;
                layoutParams.rightToRight = 0;
                layoutParams.constrainedWidth = true;
                List<C0CI6> list = value;
                if (list != null && list.size() >= 7) {
                    i2 = iLIZJ;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i2;
            }
        } else {
            AbstractC665900PxR abstractC665900PxR2 = this.B;
            if (abstractC665900PxR2 != null && (rvLayoutManager = abstractC665900PxR2.getRvLayoutManager()) != null && (pairLJIIIZ = rvLayoutManager.LJIIIZ(1)) != null) {
                iIntValue = pairLJIIIZ.getFirst().intValue();
            } else {
                iIntValue = 0;
            }
            LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.f5849m;
            if (linkWindowLayoutConfig2 != null) {
                iLJIILLIIL = linkWindowLayoutConfig2.LJIILLIIL(measuredHeight);
            } else {
                iLJIILLIIL = 0;
            }
            int iLIZJ2 = iIntValue + iLJIILLIIL + C1621630sBy.LIZJ(4.0f);
            layoutParams.topToTop = 0;
            layoutParams.rightToRight = 0;
            layoutParams.constrainedWidth = true;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = iLIZJ2;
        }
        IKtvComponentFeedView iKtvComponentFeedView = this.L;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.LJJII(layoutParams);
        }
    }

    public final void LJJIIZ() {
        AbstractC664820Pvh abstractC664820Pvh;
        LinkMicRecyclerView recyclerView;
        C664570PvI c664570PvI;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        if (!C668970Q5s.LJJLI().LIZLLL()) {
            return;
        }
        C0CID c0cid = InteractiveSongContext.x;
        c0cid.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) != null) {
            interfaceC1162204ZtHl1.getValue();
        }
        FeedViewWindowListHelper feedViewWindowListHelper = this.x;
        C0CI6 c0ci6 = null;
        if (feedViewWindowListHelper != null && (behaviorSubject = feedViewWindowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
            abstractC664820Pvh = (AbstractC664820Pvh) CollectionsKt___CollectionsKt.firstOrNull((List) value);
        } else {
            abstractC664820Pvh = null;
        }
        if ((abstractC664820Pvh instanceof C664570PvI) && (c664570PvI = (C664570PvI) abstractC664820Pvh) != null) {
            c0ci6 = c664570PvI.LJIILLIIL;
        }
        if (C0CID.LJ(this.f, Integer.valueOf(this.b)) && C0CID.LIZLLL(c0cid, c0ci6, this.b, false, 4)) {
            if (!this.U && this.G != null) {
                this.U = true;
                AbstractC665900PxR abstractC665900PxR = this.B;
                if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Q8l
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJJL(0);
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (!this.U) {
            return;
        }
        this.U = false;
        LJJL(-1);
    }

    public final void LJJIJL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        this.Q = true;
        LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus = this.R;
        if (linkmicSubtitleSettingStatus != null) {
            TimonTransmit.android_view_View_post(getLinkmicSubtitleRootContainer(), new RunnableC669380Q7h(linkmicSubtitleSettingStatus, this));
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.N = new C0Q9F(context, this.f, getLinkmicSubtitleRecyclerView(), (TextView) LJIILLIIL(R.id.yrd));
        ViewGroup.LayoutParams layoutParams = LJIILLIIL(R.id.zfs).getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.height = getDragContainerStubHeight();
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.N = new C0Q9F(context2, this.f, getLinkmicSubtitleRecyclerView(), (TextView) LJIILLIIL(R.id.yrd));
        int dragContainerStubHeight = getDragContainerStubHeight() - getLinkmicSubtitleHeight();
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(12);
        ConstraintLayout linkmicSubtitleRootContainer = getLinkmicSubtitleRootContainer();
        linkmicSubtitleRootContainer.setTranslationX(iLJIIJ);
        linkmicSubtitleRootContainer.setTranslationY(dragContainerStubHeight);
    }

    public final void LJJIZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        Boolean bool;
        List<IUserMicrophoneItem> list;
        String idString;
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Pair pairLIZ = C183P.LIZ(MultiLinkVoiceChatFeedView$initOrderSongContext$pair$1.INSTANCE);
        InteractiveSongContext interactiveSongContext = (InteractiveSongContext) pairLIZ.getFirst();
        interactiveSongContext.il1().LIZLLL(Boolean.TRUE);
        C183Q.LIZ("InteractiveSongFeedContext", interactiveSongContext);
        this.e = (Disposable) pairLIZ.getSecond();
        FeedViewInteractSongDataHandler feedViewInteractSongDataHandler = this.u;
        if (feedViewInteractSongDataHandler != null && (list = feedViewInteractSongDataHandler.c) != null) {
            for (IUserMicrophoneItem iUserMicrophoneItem : list) {
                if (iUserMicrophoneItem.isSinging()) {
                    InterfaceC1162204Zt<String> interfaceC1162204ZtHl1 = interactiveSongContext.hl1();
                    IBaseUser orderUser = iUserMicrophoneItem.getOrderUser();
                    if (orderUser == null || (idString = orderUser.getIdString()) == null) {
                        idString = "";
                    }
                    interfaceC1162204ZtHl1.setValue(idString);
                }
            }
        }
        FeedViewInteractSongDataHandler feedViewInteractSongDataHandler2 = this.u;
        if (feedViewInteractSongDataHandler2 != null) {
            Boolean boolValueOf = Boolean.valueOf(feedViewInteractSongDataHandler2.f);
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                InteractiveSongContext.x.getClass();
                C0CID.LJI("19", true, true);
            }
        }
        FeedViewInteractSongDataHandler feedViewInteractSongDataHandler3 = this.u;
        if (feedViewInteractSongDataHandler3 != null && (bool = feedViewInteractSongDataHandler3.g) != null) {
            interactiveSongContext.fl1().setValue(Boolean.valueOf(bool.booleanValue()));
        }
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtKl1 = interactiveSongContextLIZIZ.kl1()) != null) {
            interfaceC1162204ZtKl1.setValue(Boolean.valueOf(this.M));
        }
        if (!this.l) {
            this.l = true;
            InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtFl1 = interactiveSongContextLIZIZ2.fl1()) != null && (observableOnValueChanged = interfaceC1162204ZtFl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 132), 72))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.y);
            }
            FeedViewInteractSongDataHandler feedViewInteractSongDataHandler4 = this.u;
            if (feedViewInteractSongDataHandler4 != null) {
                feedViewInteractSongDataHandler4.LJII(C0CID.LJFF());
            }
        }
        LJJIIZ();
    }

    @Override // X.C0Q2G
    public JsonObject getLinkmicAreaFrameInfo() {
        LinkMicRecyclerView recyclerView;
        int iLJIJJ;
        List<Integer> list;
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.f5849m;
        int i = 0;
        if (linkWindowLayoutConfig != null) {
            boolean z = C668340Q3h.LIZ;
            Integer numValueOf = Integer.valueOf(linkWindowLayoutConfig.LJIJJ());
            IRoom value = null;
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null) {
                value = room.getValue();
            }
            if (C668340Q3h.LJIIIIZZ(numValueOf, 0, value)) {
                Pair pairLIZIZ = C311790C3y.LIZIZ(linkWindowLayoutConfig.LJIILIIL(), linkWindowLayoutConfig.LJIJJ(), getContainerWidth(), getContainerHeight());
                C666080Pxj c666080PxjLIZ = C666200Pxv.LIZ(linkWindowLayoutConfig, ((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue());
                List<Integer> list2 = linkWindowLayoutConfig.LJIILLIIL;
                if (list2 != null) {
                    c666080PxjLIZ.LIZIZ = list2;
                }
                return C666200Pxv.LJI(c666080PxjLIZ);
            }
        }
        AbstractC665900PxR abstractC665900PxR = this.B;
        if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null) {
            if (linkWindowLayoutConfig != null) {
                iLJIJJ = linkWindowLayoutConfig.LJIJJ();
            } else {
                iLJIJJ = 0;
            }
            C666080Pxj c666080PxjLJ = C666200Pxv.LJ(recyclerView, iLJIJJ);
            C666190Pxu c666190Pxu = c666080PxjLJ.LIZJ;
            if (linkWindowLayoutConfig != null) {
                i = linkWindowLayoutConfig.LJIILIIL;
            }
            c666190Pxu.LJ = i;
            if (linkWindowLayoutConfig != null && (list = linkWindowLayoutConfig.LJIILLIIL) != null) {
                c666080PxjLJ.LIZIZ = list;
            }
            return C666200Pxv.LJI(c666080PxjLJ);
        }
        return null;
    }

    @Override // X.C0Q2G
    public final void LJFF(int i) {
        LJIJJ(i);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLIIJLIL(IMultiScenePreviewStatistics iMultiScenePreviewStatistics) {
        this.P0 = iMultiScenePreviewStatistics;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLIIL(Room room) {
        this.f = room;
    }

    public final void setAnimRecyclerView(View view) {
        this.D = view;
    }

    public final void setBaseWindowView(AbstractC665900PxR abstractC665900PxR) {
        this.B = abstractC665900PxR;
    }

    public final void setDynamicWidget(C0Q8A c0q8a) {
        this.L1 = c0q8a;
    }

    public final void setFeedDataCenter(DataCenter dataCenter) {
        this.H1 = dataCenter;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
        this.K = iLivePlayerClient;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
        this.f5847J = interfaceC669630Q8g;
    }

    public final void setMRoom(IRoom iRoom) {
        this.f = iRoom;
    }

    public final void setMViewModelStore(ViewModelStore viewModelStore) {
        this.y1 = viewModelStore;
    }

    public final void setRecyclerView(View view) {
        this.C = view;
    }

    public final void setSeiVer(int i) {
        this.a = i;
    }

    public final void setShowFrom(int i) {
        this.c = i;
    }

    public final void setUiLayout(int i) {
        this.b = i;
    }

    public final void setViewModelProvider(ViewModelProvider viewModelProvider) {
        this.C1 = viewModelProvider;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJI(List<? extends IMessage> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJL(Map<String, ? extends InterfaceC908010Zcy> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void e0(InteractFeedActionCaller caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setInteractPlayView(IInteractPlayView interactPlayView) {
        Intrinsics.checkNotNullParameter(interactPlayView, "interactPlayView");
        this.W = interactPlayView;
    }

    public final void setItemDecoration(C0BRT c0brt) {
        Intrinsics.checkNotNullParameter(c0brt, "<set-?>");
        this.L0 = c0brt;
    }

    @Override // X.InterfaceC908770ZeC
    public final void m0(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        IKtvComponentFeedView iKtvComponentFeedView = this.L;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.LJIILJJIL(sei);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Q8X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJJLIIL(this.a.getContainerWidth(), this.a.getContainerHeight());
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerView(IRenderView iRenderView) {
        this.A = iRenderView;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Q7y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC669630Q8g interfaceC669630Q8g;
                FrameLayout.LayoutParams layoutParams;
                this.a.LJIJ();
                MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView = this.a;
                if (!multiLinkVoiceChatFeedView.LJJJJZI() && C0BP5.LIZ(0, Integer.valueOf(multiLinkVoiceChatFeedView.h)) && (interfaceC669630Q8g = multiLinkVoiceChatFeedView.f5847J) != null) {
                    ViewGroup.LayoutParams layoutParams2 = interfaceC669630Q8g.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null && layoutParams.topMargin != 0) {
                        layoutParams.topMargin = 0;
                    }
                }
                this.a.getContainerWidth();
                MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView2 = this.a;
                AbstractC665900PxR abstractC665900PxR = multiLinkVoiceChatFeedView2.B;
                if (abstractC665900PxR != null) {
                    abstractC665900PxR.setVisibility(0);
                }
                multiLinkVoiceChatFeedView2.LJJIJIIJIL();
                multiLinkVoiceChatFeedView2.LJJLIIIJJI(multiLinkVoiceChatFeedView2.f5849m);
            }
        });
    }

    public final void LJIJJ(int i) {
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.f5849m;
        if (linkWindowLayoutConfig != null) {
            int containerWidth = getContainerWidth();
            int containerHeight = getContainerHeight();
            if (i > 0) {
                LJJ(containerWidth, containerHeight, i, linkWindowLayoutConfig);
            } else {
                LJJ(containerWidth, containerHeight, -this.P1, linkWindowLayoutConfig);
            }
            this.P1 = i;
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJLI(JSONObject sei) {
        C668890Q5k c668890Q5k;
        RadioTextBoardView radioTextBoardView;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (C666900Pz3.LIZ(this.c) && (c668890Q5k = this.i) != null && c668890Q5k.LIZLLL && (radioTextBoardView = c668890Q5k.LIZ) != null) {
            radioTextBoardView.D1(sei);
        }
    }

    @Override // X.InterfaceC668160Q2p
    public final void LIZLLL(boolean z) {
        this.p1 = z;
        if (z) {
            HybridCard hybridCard = this.S;
            if (hybridCard != null) {
                hybridCard.release();
                ViewGroup viewGroup = (ViewGroup) LJIILLIIL(R.id.oxn);
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.S);
                }
                this.S = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(getLinkmicSubtitleRootContainer());
            C0Q9F c0q9f = this.N;
            if (c0q9f != null) {
                c0q9f.LIZ();
            }
        }
        LJJLI();
    }

    public final View LJIILLIIL(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJJI(List<? extends AbstractC664820Pvh> list) {
        C664550PvG c664550PvG;
        C0CI6 c0ci6;
        Map<String, Object> map;
        Object anchorId;
        for (AbstractC664820Pvh abstractC664820Pvh : list) {
            if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null && (c0ci6 = c664550PvG.LJIIJ) != null && (map = c0ci6.LIZLLL) != null) {
                IRoom iRoom = this.f;
                if (iRoom == null || (anchorId = iRoom.getAnchorId()) == null) {
                    anchorId = 0L;
                }
                map.put("EXT_KEY_ANCHOR_ID", anchorId);
            }
        }
    }

    public final void LJJL(int i) {
        Path path;
        Path path2 = new Path();
        C666690Pyi c666690Pyi = this.G;
        if (c666690Pyi != null) {
            path = c666690Pyi.LIZ(0.0f, 0.0f, i);
        } else {
            path = new Path();
        }
        path2.addPath(path);
        if (C668970Q5s.LJJLI().LJFF()) {
            if (i >= 0) {
                C0Q72 c0q72 = this.I;
                if (c0q72 != null) {
                    c0q72.LIZLLL();
                }
            } else {
                C0Q72 c0q722 = this.I;
                if (c0q722 != null) {
                    c0q722.LJI();
                }
            }
        }
        C0Q72 c0q723 = this.I;
        if (c0q723 != null) {
            c0q723.LJII(path2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJLLLL(JSONObject jSONObject) throws JSONException {
        Integer numValueOf;
        JSONObject jSONObject2 = this.H0;
        Integer numValueOf2 = null;
        if (jSONObject != null) {
            numValueOf = Integer.valueOf(jSONObject.optInt("width"));
        } else {
            numValueOf = null;
        }
        jSONObject2.put("width", numValueOf);
        JSONObject jSONObject3 = this.H0;
        if (jSONObject != null) {
            numValueOf2 = Integer.valueOf(jSONObject.optInt("height"));
        }
        jSONObject3.put("height", numValueOf2);
    }

    @Override // X.InterfaceC668160Q2p
    public final void audioStageUpdateSeatLocation(List<C0Q36> seatLocationList) {
        Intrinsics.checkNotNullParameter(seatLocationList, "seatLocationList");
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.f5849m;
        if (linkWindowLayoutConfig != null && C0Q35.LIZ(Integer.valueOf(linkWindowLayoutConfig.LJIJJ()), false)) {
            Pair<Boolean, LinkWindowLayoutConfig> pairLIZIZ = C0Q35.LIZIZ(linkWindowLayoutConfig, seatLocationList, this.n);
            if (pairLIZIZ.getFirst().booleanValue()) {
                LJJLIIIIJ(pairLIZIZ.getSecond());
            }
            this.u1 = null;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.f.mul105", "com_bytedance_android_live_liveinteract_feed_MultiLinkVoiceChatFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void L0(MessageHub hub) {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.p = hub;
        String key = MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        C666890Pz2 c666890Pz2 = this.v;
        if (c666890Pz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cPositionDataHandler");
            c666890Pz2 = null;
        }
        hub.addMessageListener(key, c666890Pz2);
        MessageHub messageHub = this.p;
        if (messageHub != null) {
            String key2 = MessageType.LINK_MIC.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
            C666860Pyz c666860Pyz = this.w;
            if (c666860Pyz == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dynamicSeatDataHandler");
                c666860Pyz = null;
            }
            messageHub.addMessageListener(key2, c666860Pyz);
        }
        LJJJZ();
        MessageHub messageHub2 = this.p;
        if ((messageHub2 instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) messageHub2) != null) {
            iWRDSMessageManager2.addWRDSMessageListener(MessageType.LINK_MIC_PLAYMODE.getIntType(), this.V, "SubtitleStatusSubSyncKey");
        }
        MessageHub messageHub3 = this.p;
        if ((messageHub3 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) messageHub3) != null) {
            iWRDSMessageManager.addWRDSMessageListener(MessageType.ROOM_TEXT_BG_MESSAGE.getIntType(), this.V);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJIIJI(String sei) {
        InterfaceC644870PBa interfaceC644870PBaDl1;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!C0CIC.LIZ.getValue().booleanValue()) {
            return;
        }
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC644870PBaDl1 = interactiveSongContextLIZIZ.dl1()) != null) {
            interfaceC644870PBaDl1.onSei(sei);
        }
        boolean z = true;
        if (LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei).optJSONObject("music_recognition_result").optInt("state") != 1) {
            z = false;
        }
        if (!Intrinsics.areEqual(this.u1, Boolean.valueOf(z))) {
            this.u1 = Boolean.valueOf(z);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("type", Integer.valueOf(SubtitleEventType.SHOW_LYRICS.ordinal()));
            jsonObject.addProperty("show_recognition_lyrics", Boolean.valueOf(z));
            C0Q8A c0q8a = this.L1;
            if (c0q8a != null) {
                c0q8a.X3("audiochat_stage", jsonObject, "subtitle", false);
            }
        }
    }

    public final boolean LJJJ(IRoom iRoom) {
        Integer numValueOf;
        IRoom iRoom2;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        if (!C0Q35.LIZLLL(iRoom)) {
            return false;
        }
        ILinkerDetail linkerDetail2 = iRoom.getLinkerDetail();
        if (linkerDetail2 != null) {
            numValueOf = Integer.valueOf(linkerDetail2.getUiLayout());
        } else {
            numValueOf = null;
        }
        if (!C0Q35.LIZ(numValueOf, false) || (iRoom2 = this.f) == null || (linkerDetail = iRoom2.getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null || !playModes.contains(32L) || !C666900Pz3.LIZ(this.c) || PadConfigUtils.LIZJ() || FoldScreenUtils.LJFF()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJ(String sei) throws JSONException {
        JSONObject jSONObject;
        InteractiveSongMvManager interactiveSongMvManager;
        InteractiveSongMvManager interactiveSongMvManager2;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "audio_mv_sei", false, 2, (Object) null)) {
            FeedViewAudioMVBackgroundDataHandler feedViewAudioMVBackgroundDataHandler = this.f5850t;
            if (feedViewAudioMVBackgroundDataHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedViewAudioMVBackgroundDataHandler");
                feedViewAudioMVBackgroundDataHandler = null;
            }
            feedViewAudioMVBackgroundDataHandler.getClass();
            if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "audio_mv_sei", false, 2, (Object) null)) {
                Object obj = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei).get("audio_mv_sei");
                if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null && (interactiveSongMvManager = feedViewAudioMVBackgroundDataHandler.b) != null && interactiveSongMvManager.LJII(feedViewAudioMVBackgroundDataHandler.c, jSONObject) && (interactiveSongMvManager2 = feedViewAudioMVBackgroundDataHandler.b) != null) {
                    interactiveSongMvManager2.LJ(true, false);
                }
            }
        }
    }

    public final void LJJLIIIJILLIZJL(final int i) {
        if (this.o != i && i >= 0 && i <= 9) {
            this.o = i;
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.f5849m;
            if (linkWindowLayoutConfig != null && linkWindowLayoutConfig.LJIJJ() == 2) {
                LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.f5849m;
                Intrinsics.checkNotNull(linkWindowLayoutConfig2);
                int iLJIILIIL = linkWindowLayoutConfig2.LJIILIIL();
                LinkWindowLayoutConfig linkWindowLayoutConfig3 = this.f5849m;
                Intrinsics.checkNotNull(linkWindowLayoutConfig3);
                Pair pairLIZIZ = C311790C3y.LIZIZ(iLJIILIIL, linkWindowLayoutConfig3.LJIJJ(), getContainerWidth(), getContainerHeight());
                C670840QCx c670840QCx = C668690Q4q.LIZ;
                C0Q5E c0q5e = new C0Q5E() { // from class: X.0Q7w
                    @Override // X.C0Q5E
                    public final void onFailed() {
                    }

                    @Override // X.C0Q5E
                    public final void LIZ(LinkWindowLayoutConfig layoutConfigV1) {
                        int iLJJI;
                        int iLJIL;
                        Integer height;
                        Integer width;
                        Intrinsics.checkNotNullParameter(layoutConfigV1, "layoutConfigV1");
                        AbstractC665900PxR baseWindowView = this.LIZ.getBaseWindowView();
                        if (baseWindowView != null) {
                            baseWindowView.d2(layoutConfigV1, this.LIZ.getContainerWidth(), this.LIZ.getContainerHeight());
                        }
                        C666250Py0 c666250Py0 = new C666250Py0(i);
                        FeedViewWindowListHelper feedViewWindowListHelper = this.LIZ.x;
                        if (feedViewWindowListHelper != null) {
                            feedViewWindowListHelper.LJIJJLI(c666250Py0, layoutConfigV1);
                        }
                        InterfaceC669630Q8g interfaceC669630Q8g = this.LIZ.f5847J;
                        if (interfaceC669630Q8g != null && (width = interfaceC669630Q8g.getWidth()) != null) {
                            iLJJI = width.intValue();
                        } else {
                            iLJJI = C1621630sBy.LJJI();
                        }
                        InterfaceC669630Q8g interfaceC669630Q8g2 = this.LIZ.f5847J;
                        if (interfaceC669630Q8g2 != null && (height = interfaceC669630Q8g2.getHeight()) != null) {
                            iLJIL = height.intValue();
                        } else {
                            iLJIL = C1621630sBy.LJIL();
                        }
                        MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView = this.LIZ;
                        multiLinkVoiceChatFeedView.G = multiLinkVoiceChatFeedView.LJJIFFI(layoutConfigV1, iLJJI, iLJIL);
                    }
                };
                C0CD0 c0cd0 = new C0CD0(false);
                Object first = pairLIZIZ.getFirst();
                Object second = pairLIZIZ.getSecond();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MultiLinkVoiceChatFeedView#updateLinkWindowLayoutConfigForDynamicEqual, with windowCount = ");
                sb.append(i);
                C668690Q4q.LJFF(i, c0q5e, c0cd0, null, null, getLivePlayerVideoSize(), new Triple(first, second, StringBuilderCache.release(sb)), true);
            }
        }
    }

    public final void LJJLIIIJJI(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        if (linkWindowLayoutConfig == null) {
            return;
        }
        boolean z = C668340Q3h.LIZ;
        Integer numValueOf = Integer.valueOf(linkWindowLayoutConfig.LJIJJ());
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        if (C668340Q3h.LJIIIIZZ(numValueOf, 0, value) && C670250QAq.LJ(this.c)) {
            View view = this.C;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
            View view2 = this.D;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view2);
                return;
            }
            return;
        }
        View view3 = this.C;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIL(view3);
        }
        View view4 = this.D;
        if (view4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(view4);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJLL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!C0Q6X.LJI()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSpeechRhythmSei, sei: ");
        sb.append(sei);
        ALogger.i("VoiceChatFeedView", StringBuilderCache.release(sb));
        JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei);
        if (rawSeiJsonObject.has("music_beat_result")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(rawSeiJsonObject, "music_beat_result");
            float fOptDouble = (float) jSONObject.optDouble("beat");
            int iOptInt = jSONObject.optInt("aed");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("type", Integer.valueOf(SpeechEffectEvent.TYPE_DEFAULT.getValue()));
            jsonObject.addProperty("beat", Float.valueOf(fOptDouble));
            jsonObject.addProperty("aed", Integer.valueOf(iOptInt));
            C0Q8A c0q8a = this.L1;
            if (c0q8a != null) {
                c0q8a.X3("audiochat_stage", jsonObject, "speech_effect", false);
            }
        }
    }

    public final void LJJIJ(IRoomTextBgMessage iRoomTextBgMessage) {
        LinkMicRecyclerView recyclerView;
        AbstractC665900PxR abstractC665900PxR;
        InterfaceC666280Py3 rvLayoutManager;
        LinkMicRecyclerView recyclerView2;
        RadioTextBoardView radioTextBoardView;
        C668890Q5k c668890Q5k = this.i;
        if (c668890Q5k == null) {
            AbstractC665900PxR abstractC665900PxR2 = this.B;
            RadioTextBoardView radioTextBoardView2 = null;
            if (abstractC665900PxR2 != null) {
                radioTextBoardView = (RadioTextBoardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC665900PxR2, R.id.vb__res_0x7f0a8c27);
            } else {
                radioTextBoardView = null;
            }
            if (radioTextBoardView instanceof RadioTextBoardView) {
                radioTextBoardView2 = radioTextBoardView;
            }
            c668890Q5k = new C668890Q5k(radioTextBoardView2, this.c, this.H1);
        }
        this.i = c668890Q5k;
        int top = 0;
        if (c668890Q5k.LIZIZ()) {
            if (this.i != null && C668890Q5k.LIZJ(iRoomTextBgMessage)) {
                AbstractC665900PxR abstractC665900PxR3 = this.B;
                if (abstractC665900PxR3 != null && (recyclerView = abstractC665900PxR3.getRecyclerView()) != null && recyclerView.getChildCount() > 0 && (abstractC665900PxR = this.B) != null && (rvLayoutManager = abstractC665900PxR.getRvLayoutManager()) != null) {
                    Pair<Integer, Integer> pairLJIIJ = rvLayoutManager.LJIIJ(0);
                    Pair<Integer, Integer> pairLJIIIZ = rvLayoutManager.LJIIIZ(0);
                    AbstractC665900PxR abstractC665900PxR4 = this.B;
                    if (abstractC665900PxR4 != null && (recyclerView2 = abstractC665900PxR4.getRecyclerView()) != null) {
                        top = recyclerView2.getTop();
                    }
                    C668890Q5k c668890Q5k2 = this.i;
                    if (c668890Q5k2 != null) {
                        c668890Q5k2.LIZ(top + pairLJIIJ.getSecond().intValue() + pairLJIIIZ.getSecond().intValue(), iRoomTextBgMessage);
                        return;
                    }
                    return;
                }
                return;
            }
            C668890Q5k c668890Q5k3 = this.i;
            if (c668890Q5k3 != null) {
                c668890Q5k3.LIZLLL(iRoomTextBgMessage);
            }
        }
    }

    public final void LJJLIIIIJ(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        int size;
        LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.f5849m;
        this.f5849m = linkWindowLayoutConfig;
        if (linkWindowLayoutConfig != null) {
            if (this.p1) {
                LJJJIL();
            }
            this.f5849m = linkWindowLayoutConfig;
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig3 = this.f5849m;
        if (linkWindowLayoutConfig3 == null) {
            return;
        }
        Intrinsics.checkNotNull(linkWindowLayoutConfig3);
        LJJLIIIJ(linkWindowLayoutConfig3, getContainerWidth(), getContainerHeight());
        LinkWindowLayoutConfig linkWindowLayoutConfig4 = this.f5849m;
        Intrinsics.checkNotNull(linkWindowLayoutConfig4);
        List<C666830Pyw> listLJIIIIZZ = linkWindowLayoutConfig4.LJIIIIZZ();
        int size2 = 0;
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig5 = this.f5849m;
        Intrinsics.checkNotNull(linkWindowLayoutConfig5);
        List<C668640Q4l> listLJIIJJI = linkWindowLayoutConfig5.LJIIJJI();
        if (listLJIIJJI != null) {
            size2 = listLJIIJJI.size();
        }
        C666250Py0 c666250Py0 = new C666250Py0(size + size2);
        FeedViewWindowListHelper feedViewWindowListHelper = this.x;
        if (feedViewWindowListHelper != null) {
            LinkWindowLayoutConfig linkWindowLayoutConfig6 = this.f5849m;
            Intrinsics.checkNotNull(linkWindowLayoutConfig6);
            feedViewWindowListHelper.LJIJJLI(c666250Py0, linkWindowLayoutConfig6);
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig7 = this.f5849m;
        Intrinsics.checkNotNull(linkWindowLayoutConfig7);
        int iLJIILIIL = linkWindowLayoutConfig7.LJIILIIL();
        LinkWindowLayoutConfig linkWindowLayoutConfig8 = this.f5849m;
        Intrinsics.checkNotNull(linkWindowLayoutConfig8);
        Pair pairLIZIZ = C311790C3y.LIZIZ(iLJIILIIL, linkWindowLayoutConfig8.LJIJJ(), getContainerWidth(), getContainerHeight());
        AbstractC665900PxR abstractC665900PxR = this.B;
        if (abstractC665900PxR != null) {
            LinkWindowLayoutConfig linkWindowLayoutConfig9 = this.f5849m;
            Intrinsics.checkNotNull(linkWindowLayoutConfig9);
            abstractC665900PxR.d2(linkWindowLayoutConfig9, ((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue());
        }
        AbstractC665900PxR abstractC665900PxR2 = this.B;
        if (abstractC665900PxR2 != null) {
            abstractC665900PxR2.e2();
        }
        int containerWidth = getContainerWidth();
        int containerHeight = getContainerHeight();
        LinkWindowLayoutConfig linkWindowLayoutConfig10 = this.f5849m;
        Intrinsics.checkNotNull(linkWindowLayoutConfig10);
        this.G = LJJIFFI(linkWindowLayoutConfig10, containerWidth, containerHeight);
        LinkWindowLayoutConfig linkWindowLayoutConfig11 = this.f5849m;
        Intrinsics.checkNotNull(linkWindowLayoutConfig11);
        LJJJJLL(linkWindowLayoutConfig2, linkWindowLayoutConfig11);
        LJIJJLI(linkWindowLayoutConfig, getContainerWidth(), getContainerHeight());
    }

    public final void LJJIIZI(C12M5<IPlayModeInfoResponse> c12m5) {
        LinkmicPlayModeInfo linkmicPlayModeInfo;
        IOrderSingInfoV2 orderSingInfo;
        LinkmicPlayModeInfo linkmicPlayModeInfo2;
        IOrderSingInfoV2 orderSingInfo2;
        List<IUserMicrophoneItem> userMicrophoneList;
        String idString;
        int microPhoneNum;
        InteractiveSongContext interactiveSongContextLIZIZ;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        String idString2;
        ConcurrentHashMap<String, C0CIO> concurrentHashMapBl1;
        String idString3;
        LinkmicPlayModeInfo linkmicPlayModeInfo3;
        IOrderSingInfoV2 orderSingInfo3;
        List<IUserMicrophoneItem> userMicrophoneList2;
        FeedViewInteractSongDataHandler feedViewInteractSongDataHandler;
        if (LJJJJIZL()) {
            InteractiveSongContext.x.getClass();
            C0CID.LJI("19", true, true);
            FeedViewInteractSongDataHandler feedViewInteractSongDataHandler2 = this.u;
            if (feedViewInteractSongDataHandler2 != null) {
                feedViewInteractSongDataHandler2.f = true;
            }
            IPlayModeInfoResponse iPlayModeInfoResponse = c12m5.LIZJ;
            if (iPlayModeInfoResponse != null && (linkmicPlayModeInfo3 = iPlayModeInfoResponse.getLinkmicPlayModeInfo()) != null && (orderSingInfo3 = linkmicPlayModeInfo3.getOrderSingInfo()) != null && (userMicrophoneList2 = orderSingInfo3.getUserMicrophoneList()) != null && (feedViewInteractSongDataHandler = this.u) != null && feedViewInteractSongDataHandler.b) {
                feedViewInteractSongDataHandler.c = userMicrophoneList2;
                C0Q85 c0q85LIZJ = feedViewInteractSongDataHandler.LIZJ(feedViewInteractSongDataHandler.LJ().LJJLJ());
                if (c0q85LIZJ.LIZ) {
                    feedViewInteractSongDataHandler.LJ().LJLIIL(c0q85LIZJ);
                }
            }
            IPlayModeInfoResponse iPlayModeInfoResponse2 = c12m5.LIZJ;
            IOrderSingMVInfo mvInfo = null;
            if (iPlayModeInfoResponse2 != null && (linkmicPlayModeInfo2 = iPlayModeInfoResponse2.getLinkmicPlayModeInfo()) != null && (orderSingInfo2 = linkmicPlayModeInfo2.getOrderSingInfo()) != null && (userMicrophoneList = orderSingInfo2.getUserMicrophoneList()) != null) {
                for (IUserMicrophoneItem iUserMicrophoneItem : userMicrophoneList) {
                    IBaseUser orderUser = iUserMicrophoneItem.getOrderUser();
                    if (orderUser != null) {
                        idString = orderUser.getIdString();
                    } else {
                        idString = null;
                    }
                    IMicrophoneItem iMicrophoneItemLIZ = C260980A4n.LIZ(iUserMicrophoneItem.getMicrophoneList());
                    if (iMicrophoneItemLIZ != null) {
                        microPhoneNum = iMicrophoneItemLIZ.getMicroPhoneNum();
                    } else {
                        microPhoneNum = 0;
                    }
                    C0CIO c0cio = new C0CIO(idString, microPhoneNum, null, null, null, 28);
                    InteractiveSongContext.x.getClass();
                    InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
                    String str = "";
                    if (interactiveSongContextLIZIZ2 != null && (concurrentHashMapBl1 = interactiveSongContextLIZIZ2.bl1()) != null) {
                        IBaseUser orderUser2 = iUserMicrophoneItem.getOrderUser();
                        if (orderUser2 == null || (idString3 = orderUser2.getIdString()) == null) {
                            idString3 = "";
                        }
                        concurrentHashMapBl1.put(idString3, c0cio);
                    }
                    if (iUserMicrophoneItem.isSinging() && (interactiveSongContextLIZIZ = C0CID.LIZIZ()) != null && (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) != null) {
                        IBaseUser orderUser3 = iUserMicrophoneItem.getOrderUser();
                        if (orderUser3 != null && (idString2 = orderUser3.getIdString()) != null) {
                            str = idString2;
                        }
                        interfaceC1162204ZtHl1.setValue(str);
                    }
                }
            }
            FeedViewAudioMVBackgroundDataHandler feedViewAudioMVBackgroundDataHandler = this.f5850t;
            if (feedViewAudioMVBackgroundDataHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedViewAudioMVBackgroundDataHandler");
                feedViewAudioMVBackgroundDataHandler = null;
            }
            IPlayModeInfoResponse iPlayModeInfoResponse3 = c12m5.LIZJ;
            if (iPlayModeInfoResponse3 != null && (linkmicPlayModeInfo = iPlayModeInfoResponse3.getLinkmicPlayModeInfo()) != null && (orderSingInfo = linkmicPlayModeInfo.getOrderSingInfo()) != null) {
                mvInfo = orderSingInfo.getMvInfo();
            }
            InteractiveSongMvManager interactiveSongMvManager = feedViewAudioMVBackgroundDataHandler.b;
            if (interactiveSongMvManager != null) {
                interactiveSongMvManager.LJIIIZ(mvInfo, false, false, null, null);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIL(String sei) {
        String string;
        int i;
        Intrinsics.checkNotNullParameter(sei, "sei");
        C669340Q7d c669340Q7d = null;
        if (LJJIII() && this.P && getLinkmicSubtitleRootContainer().getVisibility() == 8 && !this.p1) {
            UtilityKotlinExtentionsKt.LJIL(getLinkmicSubtitleRootContainer());
            LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus = this.R;
            if (linkmicSubtitleSettingStatus != null && linkmicSubtitleSettingStatus.getSubtitleStyle() == LinkmicSubtitleStyle.LONG.ordinal()) {
                i = C0Q9B.w;
            } else {
                i = C0Q9B.x;
            }
            this.T = i;
            if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
                if (this.S == null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    HybridCard hybridCardLJFF = C0Q99.LJFF(this.T, context);
                    this.S = hybridCardLJFF;
                    if (hybridCardLJFF != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCardLJFF, new ConstraintLayout.LayoutParams(this.T, C0Q9B.u));
                        ViewGroup viewGroup = (ViewGroup) LJIILLIIL(R.id.oxn);
                        if (viewGroup != null) {
                            viewGroup.addView(hybridCardLJFF);
                        }
                    }
                }
            } else {
                C0Q9F c0q9f = this.N;
                if (c0q9f != null) {
                    QmiHandler.removeCallbacksAndMessages2(c0q9f.LJII, null);
                    c0q9f.LJII.sendEmptyMessage(1);
                }
            }
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "audio_subtitle", false, 2, (Object) null)) {
            LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
            if (!liveSeiUtil.checkSeiValid(sei) || (C0Q6W.LJIJJLI() && !C0Q99.LIZLLL(sei))) {
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJFF(sei);
                return;
            }
            try {
                String string2 = JSONObjectProtectorUtils.getString(liveSeiUtil.getRawSeiJsonObject(sei), "audio_subtitle");
                if (string2 == null || (string = JSONObjectProtectorUtils.getString(new JSONObject(string2), "subtitles")) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                C669340Q7d c669340Q7d2 = this.q;
                if (c669340Q7d2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
                } else {
                    c669340Q7d = c669340Q7d2;
                }
                List<C0CI6> value = c669340Q7d.LIZJ.getValue();
                if (value != null) {
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C0CI6) it.next()).LIZ);
                    }
                }
                List<C666310Py6> listLJ = C0Q99.LJ(string, arrayList);
                if (!((ArrayList) listLJ).isEmpty()) {
                    C0Q99.LJI(listLJ);
                    if (!C0Q93.LIZ(listLJ, this.p1)) {
                        C0Q93.LIZIZ(listLJ);
                        if (this.p1) {
                            JsonObject jsonObjectLJIIIIZZ = C666200Pxv.LJIIIIZZ(listLJ);
                            jsonObjectLJIIIIZZ.addProperty("type", Integer.valueOf(SubtitleEventType.CONTENT.ordinal()));
                            C0Q8A c0q8a = this.L1;
                            if (c0q8a == null) {
                                return;
                            }
                            c0q8a.X3("audiochat_stage", jsonObjectLJIIIIZZ, "subtitle", false);
                            return;
                        }
                        if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
                            JsonObject jsonObjectLJIIIIZZ2 = C666200Pxv.LJIIIIZZ(listLJ);
                            jsonObjectLJIIIIZZ2.addProperty("type", Integer.valueOf(SubtitleEventType.CONTENT.ordinal()));
                            jsonObjectLJIIIIZZ2.addProperty("biz_id", "audiochat_stage");
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.add("data", jsonObjectLJIIIIZZ2);
                            jsonObject.addProperty("type", "subtitle");
                            HybridCard hybridCard = this.S;
                            if (hybridCard == null) {
                                return;
                            }
                            hybridCard.sendJsEvent("onLinkmicStatusChange", jsonObject);
                            return;
                        }
                        C0Q9F c0q9f2 = this.N;
                        if (c0q9f2 == null) {
                            return;
                        }
                        c0q9f2.LIZJ(listLJ);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.f.mul105", "usub2sei", "java/lang/Exception", ProfileManager.VERSION);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJFF(sei);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onSeiUpdated(SeiAppData seiAppData) throws JSONException {
        boolean z;
        InteractiveSongContext interactiveSongContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        Integer numValueOf;
        Integer numValueOf2;
        Long lValueOf;
        String string;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl12;
        if (!Lists.isEmpty(seiAppData.LJFF())) {
            String strLJI = seiAppData.LJI();
            if (strLJI != null && strLJI.equals("true")) {
                z = true;
            } else {
                z = false;
            }
            this.M = z;
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
            if ((interactiveSongContextLIZIZ2 == null || (interfaceC1162204ZtKl12 = interactiveSongContextLIZIZ2.kl1()) == null || this.M != interfaceC1162204ZtKl12.getValue().booleanValue()) && (interactiveSongContextLIZIZ = C0CID.LIZIZ()) != null && (interfaceC1162204ZtKl1 = interactiveSongContextLIZIZ.kl1()) != null) {
                interfaceC1162204ZtKl1.setValue(Boolean.valueOf(this.M));
            }
            JSONObject jSONObject = this.H0;
            C17G0 c17g0LIZIZ = seiAppData.LIZIZ();
            C0CI6 c0ci6LIZ = null;
            String string2 = null;
            if (c17g0LIZIZ != null) {
                numValueOf = Integer.valueOf(c17g0LIZIZ.LIZJ());
            } else {
                numValueOf = null;
            }
            jSONObject.put("width", numValueOf);
            JSONObject jSONObject2 = this.H0;
            C17G0 c17g0LIZIZ2 = seiAppData.LIZIZ();
            if (c17g0LIZIZ2 != null) {
                numValueOf2 = Integer.valueOf(c17g0LIZIZ2.LIZIZ());
            } else {
                numValueOf2 = null;
            }
            jSONObject2.put("height", numValueOf2);
            C0Q7Y c0q7y = this.r;
            if (c0q7y == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seiDataHandler");
                c0q7y = null;
            }
            c0q7y.LJ().LJL(C666110Pxm.LIZ(c0q7y.LJ().getRoomState(), seiAppData.LJIIL(), seiAppData.LJIIIIZZ(), null, 4));
            this.h = seiAppData.LJIIL();
            AbstractC665900PxR abstractC665900PxR = this.B;
            if (abstractC665900PxR != null) {
                abstractC665900PxR.w = Integer.valueOf(seiAppData.LJIIIZ());
            }
            IRenderView iRenderView = this.A;
            if (iRenderView != null) {
                setLivePlayerView(iRenderView);
            }
            C0Q7Y c0q7y2 = this.r;
            if (c0q7y2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seiDataHandler");
                c0q7y2 = null;
            }
            c0q7y2.LJI(seiAppData);
            FeedViewInteractSongDataHandler feedViewInteractSongDataHandler = this.u;
            if (feedViewInteractSongDataHandler != null) {
                IRoom iRoom = this.f;
                if (iRoom != null) {
                    lValueOf = Long.valueOf(iRoom.getRoomId());
                } else {
                    lValueOf = null;
                }
                String strLIZJ = seiAppData.LIZJ();
                if (lValueOf != null) {
                    string = lValueOf.toString();
                } else {
                    string = null;
                }
                if (!Intrinsics.areEqual(strLIZJ, string)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sei channel id wrong ");
                    sb.append(seiAppData.LIZJ());
                    sb.append(" room ");
                    if (lValueOf != null) {
                        string2 = lValueOf.toString();
                    }
                    sb.append(string2);
                    ALogger.d("FeedViewInteractSongDataHandler", StringBuilderCache.release(sb));
                } else {
                    feedViewInteractSongDataHandler.e = Integer.valueOf(seiAppData.LJIIIZ());
                    List<C0CI6> listLJJLJ = feedViewInteractSongDataHandler.LJ().LJJLJ();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLJ, 10));
                    for (C0CI6 c0ci6 : listLJJLJ) {
                        HashMap map = new HashMap(c0ci6.LIZLLL);
                        map.put("EXT_KEY_UPDATE_FEED_VIEW_INTERACT_SONG_SUB_UI_LAYOUT", Integer.valueOf(seiAppData.LJIIIZ()));
                        c0ci6LIZ = C0CI6.LIZ(c0ci6, null, null, null, map, 7);
                        arrayList.add(c0ci6LIZ);
                    }
                    C0Q85 c0q85 = new C0Q85(true, arrayList, c0ci6LIZ);
                    if (c0q85.LIZ) {
                        feedViewInteractSongDataHandler.LJ().LJLIIL(c0q85);
                    }
                }
            }
            if (this.M && seiAppData.LJIIL() == 28) {
                LJJJJZ();
            } else {
                if (this.H != null && this.I != null) {
                    return;
                }
                LJJJJJL();
                LJJIJIIJIL();
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void updateRoom(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.f = room;
        C0C3V.LIZ.LIZJ(room, true);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Q7k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                List<Long> playModes;
                List<Long> playModes2;
                this.a.LJIJ();
                if (!this.a.LJJJI()) {
                    this.a.LJJJLIIL(this.a.getContainerWidth(), this.a.getContainerHeight());
                }
                this.a.LJJJJJ();
                MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView = this.a;
                IRoom iRoom = multiLinkVoiceChatFeedView.f;
                if (iRoom != null) {
                    ILinkerDetail linkerDetail = iRoom.getLinkerDetail();
                    boolean z = true;
                    if ((linkerDetail == null || (playModes2 = linkerDetail.getPlayModes()) == null || !playModes2.contains(13L)) && (i = multiLinkVoiceChatFeedView.a) != 13 && i != 12 && i != 20 && i != 21) {
                        z = false;
                    }
                    C666890Pz2 c666890Pz2 = multiLinkVoiceChatFeedView.v;
                    C669340Q7d c669340Q7d = null;
                    if (c666890Pz2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cPositionDataHandler");
                        c666890Pz2 = null;
                    }
                    c666890Pz2.LJI(z);
                    ILinkerDetail linkerDetail2 = iRoom.getLinkerDetail();
                    if (linkerDetail2 != null && (playModes = linkerDetail2.getPlayModes()) != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = playModes.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
                        }
                        C669340Q7d c669340Q7d2 = multiLinkVoiceChatFeedView.q;
                        if (c669340Q7d2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
                            c669340Q7d2 = null;
                        }
                        C666110Pxm c666110PxmLIZ = C666110Pxm.LIZ(c669340Q7d2.getRoomState(), 0, 0, arrayList, 3);
                        C669340Q7d c669340Q7d3 = multiLinkVoiceChatFeedView.q;
                        if (c669340Q7d3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
                        } else {
                            c669340Q7d = c669340Q7d3;
                        }
                        c669340Q7d.LJL(c666110PxmLIZ);
                    }
                }
                this.a.LJJIJIIJIL();
            }
        });
        IKtvComponentFeedView iKtvComponentFeedView = this.L;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.updateRoom(room);
        }
        C0Q8A c0q8a = this.L1;
        if (c0q8a != null) {
            c0q8a.updateRoom(room);
        }
        if (LJJIII()) {
            LJJIJL();
        }
        LJJIZ();
        if (!this.b1 && (LJJJJIZL() || LJJJI())) {
            this.b1 = true;
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            IRoom iRoom = this.f;
            Intrinsics.checkNotNull(iRoom);
            Single<C12M5<IPlayModeInfoResponse>> singleFetchPlayModeInfo = linkApi.fetchPlayModeInfo(iRoom.getId(), true);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = singleFetchPlayModeInfo.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 129), 72), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(47), 72));
            if (disposableSubscribe != null) {
                this.y.add(disposableSubscribe);
            }
        }
        LinkApi linkApi2 = (LinkApi) LiveClient.get().getService(LinkApi.class);
        IRoom iRoom2 = this.f;
        Intrinsics.checkNotNull(iRoom2);
        Observable<C12M5<KtvComponentSetting>> audienceSingEnableSetting = linkApi2.getAudienceSingEnableSetting(iRoom2.getId());
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        Disposable disposableSubscribe2 = audienceSingEnableSetting.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 128), 72), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(46), 72));
        if (disposableSubscribe2 != null) {
            this.y.add(disposableSubscribe2);
        }
        FrameLayout frameLayout = this.E;
        if (frameLayout != null) {
            FeedViewAudioMVBackgroundDataHandler feedViewAudioMVBackgroundDataHandler = this.f5850t;
            if (feedViewAudioMVBackgroundDataHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedViewAudioMVBackgroundDataHandler");
                feedViewAudioMVBackgroundDataHandler = null;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            feedViewAudioMVBackgroundDataHandler.getClass();
            InteractiveSongMvManager interactiveSongMvManager = new InteractiveSongMvManager(context, null);
            feedViewAudioMVBackgroundDataHandler.b = interactiveSongMvManager;
            interactiveSongMvManager.LJIIIIZZ(frameLayout);
        }
        LJJJLL();
        this.p1 = LJJJ(room);
        ToastUtil.showDebugToast("Test: CommonFeedView配置 11-08");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLJ(int i, int i2) {
        IInteractFeedView.DefaultImpls.onScreenSizeChange(this, i, i2);
    }

    public final int LJJIIJ(int i, int i2) {
        boolean z;
        IRoom iRoom;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        ILinkerDetail linkerDetail2;
        List<Long> playModes2;
        ILinkerDetail linkerDetail3;
        List<Long> playModes3;
        IRoom iRoom2 = this.f;
        if (iRoom2 != null && (linkerDetail3 = iRoom2.getLinkerDetail()) != null && (playModes3 = linkerDetail3.getPlayModes()) != null && playModes3.contains(7L)) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.g1) {
            return 21;
        }
        if (i > 0) {
            return i;
        }
        IRoom iRoom3 = this.f;
        if ((iRoom3 != null && (linkerDetail2 = iRoom3.getLinkerDetail()) != null && (playModes2 = linkerDetail2.getPlayModes()) != null && playModes2.contains(24L)) || (iRoom = this.f) == null || (linkerDetail = iRoom.getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null || !playModes.contains(26L)) {
            return 21;
        }
        return 22;
    }

    public final void LJJJJLL(LinkWindowLayoutConfig linkWindowLayoutConfig, LinkWindowLayoutConfig linkWindowLayoutConfig2) {
        int iLJIIJ;
        int iLJIJJ;
        if (linkWindowLayoutConfig != null && linkWindowLayoutConfig.LJIIJ() == linkWindowLayoutConfig2.LJIIJ() && linkWindowLayoutConfig.LJIJJ() == linkWindowLayoutConfig2.LJIJJ()) {
            return;
        }
        int iLJIIJ2 = linkWindowLayoutConfig2.LJIIJ();
        int iLJIJJ2 = linkWindowLayoutConfig2.LJIJJ();
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (linkWindowLayoutConfig != null) {
            iLJIIJ = linkWindowLayoutConfig.LJIIJ();
            iLJIJJ = linkWindowLayoutConfig.LJIJJ();
        } else {
            iLJIIJ = -1;
            iLJIJJ = -1;
        }
        C664430Pv4 c664430Pv4 = new C664430Pv4("linkmic", new C664440Pv5(iLJIIJ2, iLJIJJ2, iLJIIJ, iLJIJJ, listEmptyList, CollectionsKt__CollectionsKt.emptyList()), null, null, null, null, 96);
        DataCenter dataCenter = this.H1;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_lick_dynamic_event_change", c664430Pv4);
        }
        LJJLIIIJJI(linkWindowLayoutConfig2);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLL(int i, final int i2) {
        this.a = i;
        this.b = i2;
        int iLJJIIJ = LJJIIJ(i2, i);
        Pair pairLIZIZ = C311790C3y.LIZIZ(i, iLJJIIJ, getContainerWidth(), getContainerHeight());
        Triple triple = new Triple(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), "MultiLinkVoiceChatFeedView#updateSeiVerAndUiLayout");
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        C668690Q4q.LJIIJ(new C668770Q4y(iLJJIIJ, 0, null, false, this.o, false, new C0CD0(false), triple, null, null, 782), new InterfaceC668580Q4f() { // from class: X.0Q7s
            @Override // X.InterfaceC668580Q4f
            public final void LIZ(C668770Q4y request) {
                Intrinsics.checkNotNullParameter(request, "request");
                ToastUtil.showDebugToast("debug: 该版本暂不支持该布局，请升级到最新版本");
                if (C0Q6W.LLIIJLIL() && i2 != 21) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadLayoutConfigFailed try to load 1v8, uiLayout=");
                    sb.append(request.LIZ);
                    sb.append(", traceInfo=");
                    sb.append((Object) request.LIZJ.LIZ);
                    ALogger.i("VoiceChatFeedView", StringBuilderCache.release(sb));
                    this.LIZ.LLLLLLL(21, 3);
                }
            }

            @Override // X.InterfaceC668580Q4f
            public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                this.LIZ.LJJLIIIIJ(response.LIZ);
            }
        });
        IRoom iRoom = this.f;
        if (iRoom != null) {
            this.p1 = LJJJ(iRoom);
        }
    }

    public final void LJJJLIIL(final int i, final int i2) {
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        if (this.k) {
            return;
        }
        this.k = true;
        int iLJJIIJ = LJJIIJ(this.b, this.a);
        ArrayList arrayList = new ArrayList();
        IRoom iRoom = this.f;
        if (iRoom != null && (linkerDetail = iRoom.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null) {
            Iterator<Long> it = playModes.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((int) it.next().longValue()));
            }
        }
        if (this.g1) {
            arrayList.remove((Object) 7);
        }
        Pair pairLIZIZ = C311790C3y.LIZIZ(this.a, iLJJIIJ, i, i2);
        Triple triple = new Triple(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), "MultiLinkVoiceChatFeedView#tryAdjustWindowUI");
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        C668690Q4q.LJIIJ(new C0Q54(iLJJIIJ, arrayList, 0, false, this.o, false, new C0CD0(false), triple, null, 540), new InterfaceC668580Q4f() { // from class: X.0Q7q
            @Override // X.InterfaceC668580Q4f
            public final void LIZ(C668770Q4y request) {
                Intrinsics.checkNotNullParameter(request, "request");
                ToastUtil.showDebugToast("debug: 该版本暂不支持该布局，请升级到最新版本");
                if (C0Q6W.LLIIJLIL() && request.LIZ != 21) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadLayoutConfigFailed try to load 1v8, uiLayout=");
                    sb.append(request.LIZ);
                    sb.append(", traceInfo=");
                    sb.append((Object) request.LIZJ.LIZ);
                    ALogger.i("VoiceChatFeedView", StringBuilderCache.release(sb));
                    this.LIZ.LLLLLLL(21, 3);
                }
            }

            @Override // X.InterfaceC668580Q4f
            public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView = this.LIZ;
                multiLinkVoiceChatFeedView.LJJJJLL(multiLinkVoiceChatFeedView.f5849m, response.LIZ);
                MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView2 = this.LIZ;
                multiLinkVoiceChatFeedView2.LJJ(i, i2, multiLinkVoiceChatFeedView2.P1, response.LIZ);
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLF(Object obj, String syncKey) {
        IRoomLinkMicSyncData iRoomLinkMicSyncData;
        ILinkerBaseInfo linkerBaseInfo;
        List<Long> playModes;
        IOrderSingSyncData iOrderSingSyncData;
        IOrderSingSyncData iOrderSingSyncData2;
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        FeedViewAudioMVBackgroundDataHandler feedViewAudioMVBackgroundDataHandler = this.f5850t;
        if (feedViewAudioMVBackgroundDataHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewAudioMVBackgroundDataHandler");
            feedViewAudioMVBackgroundDataHandler = null;
        }
        feedViewAudioMVBackgroundDataHandler.getClass();
        if (Intrinsics.areEqual(syncKey, "OrderSingSyncData")) {
            if ((obj instanceof IOrderSingSyncData) && (iOrderSingSyncData2 = (IOrderSingSyncData) obj) != null && iOrderSingSyncData2.getMvInfo() != null) {
                IOrderSingMVInfo mvInfo = iOrderSingSyncData2.getMvInfo();
                InteractiveSongMvManager interactiveSongMvManager = feedViewAudioMVBackgroundDataHandler.b;
                if (interactiveSongMvManager != null) {
                    interactiveSongMvManager.LJIIIZ(mvInfo, false, false, null, null);
                }
            } else {
                InteractiveSongMvManager interactiveSongMvManager2 = feedViewAudioMVBackgroundDataHandler.b;
                if (interactiveSongMvManager2 != null) {
                    interactiveSongMvManager2.LIZIZ();
                }
            }
        }
        FeedViewInteractSongDataHandler feedViewInteractSongDataHandler = this.u;
        if (feedViewInteractSongDataHandler != null) {
            if (Intrinsics.areEqual(syncKey, "OrderSingSyncData")) {
                if ((obj instanceof IOrderSingSyncData) && (iOrderSingSyncData = (IOrderSingSyncData) obj) != null && iOrderSingSyncData.getMvInfo() != null) {
                    iOrderSingSyncData.getMvInfo();
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(syncKey, MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA.getSyncKey()) || !(obj instanceof IRoomLinkMicSyncData) || (iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj) == null || (linkerBaseInfo = iRoomLinkMicSyncData.getLinkerBaseInfo()) == null || linkerBaseInfo.getScene() != 5) {
                return;
            }
            ILinkerBaseInfo linkerBaseInfo2 = iRoomLinkMicSyncData.getLinkerBaseInfo();
            if (linkerBaseInfo2 != null && (playModes = linkerBaseInfo2.getPlayModes()) != null && playModes.contains(19L)) {
                InteractiveSongContext.x.getClass();
                C0CID.LJI("19", true, true);
                feedViewInteractSongDataHandler.f = true;
            } else {
                InteractiveSongContext.x.getClass();
                C0CID.LJI("", false, false);
                feedViewInteractSongDataHandler.f = false;
            }
        }
    }

    @Override // X.C0Q2G
    public final void updateViewInLiveBg(String str, JsonObject jsonObject, C0C3W c0c3w) {
        C0Q3Q.LIZ(str, jsonObject, (C645510PDm) c0c3w);
    }

    public final C666690Pyi LJJIFFI(LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        int i3;
        linkWindowLayoutConfig.LJIIZILJ(i2);
        C315230CHe c315230CHe = C0C3A.LIZ;
        if (C0C3A.LJIIJ(this.c, i, i2)) {
            i3 = (int) (i2 * 0.5625f);
        } else {
            i3 = i;
        }
        linkWindowLayoutConfig.LJIJ(i3, i2);
        return C666700Pyj.LIZ(i, i2, linkWindowLayoutConfig);
    }

    public final void LJJLIIIJ(LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        Pair pairLIZIZ = C311790C3y.LIZIZ(linkWindowLayoutConfig.LJIILIIL(), linkWindowLayoutConfig.LJIJJ(), i, i2);
        Triple triple = new Triple(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), "MultiLinkVoiceChatFeedView#updateLayoutConfigResultIfNeed");
        Pair<Integer, Integer> livePlayerVideoSize = getLivePlayerVideoSize();
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        linkWindowLayoutConfig.LJIILL = C668690Q4q.LIZ(linkWindowLayoutConfig, triple, livePlayerVideoSize);
    }

    public final void LJIJJLI(final LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        LinkMicRecyclerView recyclerView;
        Pair<Integer, Integer> pairLJJIIJZLJL = LJJIIJZLJL(linkWindowLayoutConfig.LJIILIIL(), linkWindowLayoutConfig.LJIJJ(), i, i2);
        final int iIntValue = pairLJJIIJZLJL.getFirst().intValue();
        final int iIntValue2 = pairLJJIIJZLJL.getSecond().intValue();
        LJJLIIIJ(linkWindowLayoutConfig, i, i2);
        AbstractC665900PxR abstractC665900PxR = this.B;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.h2(linkWindowLayoutConfig, iIntValue, iIntValue2);
        }
        AbstractC665900PxR abstractC665900PxR2 = this.B;
        if (abstractC665900PxR2 != null) {
            abstractC665900PxR2.f2(linkWindowLayoutConfig, iIntValue, iIntValue2);
        }
        AbstractC665900PxR abstractC665900PxR3 = this.B;
        if (abstractC665900PxR3 != null && (recyclerView = abstractC665900PxR3.getRecyclerView()) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Q8H
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
                    MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView = this.a;
                    multiLinkVoiceChatFeedView.G = multiLinkVoiceChatFeedView.LJJIFFI(linkWindowLayoutConfig, iIntValue, iIntValue2);
                    FeedViewWindowListHelper feedViewWindowListHelper = this.a.x;
                    if (feedViewWindowListHelper != null && (behaviorSubject = feedViewWindowListHelper.LJ) != null) {
                        behaviorSubject.getValue();
                    }
                }
            });
        }
    }

    public final Pair<Integer, Integer> LJJIIJZLJL(int i, int i2, int i3, int i4) {
        return C311790C3y.LIZIZ(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Q7n] */
    public MultiLinkVoiceChatFeedView(Context context, int i, int i2, int i3) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        IInteractService iInteractService;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C669340Q7d c669340Q7d = null;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = new LinkedHashMap();
        this.n = new LinkedHashMap();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.y = compositeDisposable;
        this.z = new CompositeDisposable();
        this.V = new OnMessageListener() { // from class: X.0Q7n
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                LinkMicRecyclerView recyclerView;
                boolean z = false;
                LinkMicRecyclerView recyclerView2 = null;
                if (iMessage instanceof ILinkmicPlaymodeMessage) {
                    MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView = this.a;
                    ILinkmicPlaymodeMessage iLinkmicPlaymodeMessage = (ILinkmicPlaymodeMessage) iMessage;
                    multiLinkVoiceChatFeedView.getClass();
                    if (StringsKt__StringsJVMKt.equals$default(iLinkmicPlaymodeMessage.getWrdsSubKeyFlex(), "SubtitleStatusSubSyncKey", false, 2, null)) {
                        LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus = iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus();
                        if (linkmicSubtitleSettingStatus != null) {
                            multiLinkVoiceChatFeedView.R = linkmicSubtitleSettingStatus;
                            if (!multiLinkVoiceChatFeedView.f5848O) {
                                multiLinkVoiceChatFeedView.f5848O = true;
                                if (!multiLinkVoiceChatFeedView.Q && multiLinkVoiceChatFeedView.f != null) {
                                    multiLinkVoiceChatFeedView.LJJIJL();
                                }
                            }
                            TimonTransmit.android_view_View_post(multiLinkVoiceChatFeedView.getLinkmicSubtitleRootContainer(), new RunnableC669380Q7h(linkmicSubtitleSettingStatus, multiLinkVoiceChatFeedView));
                        }
                        if (iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus() != null) {
                            z = true;
                        }
                        if (multiLinkVoiceChatFeedView.P != z) {
                            multiLinkVoiceChatFeedView.P = z;
                            multiLinkVoiceChatFeedView.LJJLI();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!(iMessage instanceof IRoomTextBgMessage)) {
                    return;
                }
                MultiLinkVoiceChatFeedView multiLinkVoiceChatFeedView2 = this.a;
                IRoomTextBgMessage iRoomTextBgMessage = (IRoomTextBgMessage) iMessage;
                multiLinkVoiceChatFeedView2.getClass();
                if (!C666900Pz3.LIZ(multiLinkVoiceChatFeedView2.c)) {
                    return;
                }
                AbstractC665900PxR abstractC665900PxR = multiLinkVoiceChatFeedView2.B;
                if (abstractC665900PxR != null) {
                    recyclerView2 = abstractC665900PxR.getRecyclerView();
                }
                if (C668910Q5m.LIZ(recyclerView2)) {
                    multiLinkVoiceChatFeedView2.LJJIJ(iRoomTextBgMessage);
                    return;
                }
                AbstractC665900PxR abstractC665900PxR2 = multiLinkVoiceChatFeedView2.B;
                if (abstractC665900PxR2 != null && (recyclerView = abstractC665900PxR2.getRecyclerView()) != null && recyclerView.getChildCount() > 0) {
                    AbstractC665900PxR abstractC665900PxR3 = multiLinkVoiceChatFeedView2.B;
                    if (abstractC665900PxR3 == null) {
                        return;
                    }
                    C2238731Cd2.LIZ(abstractC665900PxR3, new ALambdaS540S0200000_15(multiLinkVoiceChatFeedView2, iRoomTextBgMessage, 15));
                    return;
                }
                multiLinkVoiceChatFeedView2.j = iRoomTextBgMessage;
            }
        };
        this.H0 = new JSONObject();
        KtvComponentSetting ktvComponentSetting = new KtvComponentSetting();
        ktvComponentSetting.e = true;
        this.v1 = ktvComponentSetting;
        this.x1 = new HashMap<>();
        C0C3V.LIZ.LIZ(hashCode(), this.a);
        VerticalNitaInflate.LIZ(getResourceLayout(), context, this, "CommonMultiLinkFeedView_container", true);
        this.k = false;
        AbstractC665900PxR abstractC665900PxR = (AbstractC665900PxR) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.owp);
        this.B = abstractC665900PxR;
        if (abstractC665900PxR != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC665900PxR, R.id.owl);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AbstractC665900PxR abstractC665900PxR2 = this.B;
        if (abstractC665900PxR2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC665900PxR2, R.id.owk);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.D = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.E = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l4t);
        this.F = (RadioDarkMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vbv);
        this.q = new C669340Q7d(this.p, this.c);
        this.r = new C0Q7Y(new InterfaceC669640Q8h() { // from class: X.0Q8Z
            @Override // X.InterfaceC669640Q8h
            public final void LIZIZ() {
                this.LIZ.LJJJJJ();
            }

            @Override // X.InterfaceC669640Q8h
            public final IRoom getRoom() {
                return this.LIZ.getMRoom();
            }

            @Override // X.InterfaceC669640Q8h
            public final void LIZ(int i4) {
                this.LIZ.LJJLIIIJILLIZJL(i4);
            }
        });
        ArrayList arrayList = new ArrayList();
        C0Q7Y c0q7y = this.r;
        if (c0q7y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seiDataHandler");
            c0q7y = null;
        }
        C669340Q7d c669340Q7d2 = this.q;
        if (c669340Q7d2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d2 = null;
        }
        c0q7y.LJFF(c669340Q7d2);
        arrayList.add(c0q7y);
        this.s = new C0Q7Z(arrayList);
        this.f5850t = new FeedViewAudioMVBackgroundDataHandler();
        this.u = new FeedViewInteractSongDataHandler();
        this.v = new C666890Pz2();
        this.w = new C666860Pyz();
        C669340Q7d c669340Q7d3 = this.q;
        if (c669340Q7d3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d3 = null;
        }
        C0Q7Y c0q7y2 = this.r;
        if (c0q7y2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seiDataHandler");
            c0q7y2 = null;
        }
        c669340Q7d3.LIZ(c0q7y2);
        C669340Q7d c669340Q7d4 = this.q;
        if (c669340Q7d4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d4 = null;
        }
        C0Q7Z c0q7z = this.s;
        if (c0q7z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onlineUserListHandler");
            c0q7z = null;
        }
        C669340Q7d c669340Q7d5 = this.q;
        if (c669340Q7d5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d5 = null;
        }
        c0q7z.LJFF(c669340Q7d5);
        c669340Q7d4.LIZ(c0q7z);
        C669340Q7d c669340Q7d6 = this.q;
        if (c669340Q7d6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d6 = null;
        }
        FeedViewAudioMVBackgroundDataHandler feedViewAudioMVBackgroundDataHandler = this.f5850t;
        if (feedViewAudioMVBackgroundDataHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewAudioMVBackgroundDataHandler");
            feedViewAudioMVBackgroundDataHandler = null;
        }
        C669340Q7d c669340Q7d7 = this.q;
        if (c669340Q7d7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d7 = null;
        }
        feedViewAudioMVBackgroundDataHandler.LJFF(c669340Q7d7);
        c669340Q7d6.LIZ(feedViewAudioMVBackgroundDataHandler);
        C669340Q7d c669340Q7d8 = this.q;
        if (c669340Q7d8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d8 = null;
        }
        FeedViewInteractSongDataHandler feedViewInteractSongDataHandler = this.u;
        Intrinsics.checkNotNull(feedViewInteractSongDataHandler);
        C669340Q7d c669340Q7d9 = this.q;
        if (c669340Q7d9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d9 = null;
        }
        feedViewInteractSongDataHandler.LJFF(c669340Q7d9);
        c669340Q7d8.LIZ(feedViewInteractSongDataHandler);
        C669340Q7d c669340Q7d10 = this.q;
        if (c669340Q7d10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d10 = null;
        }
        C666890Pz2 c666890Pz2 = this.v;
        if (c666890Pz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cPositionDataHandler");
            c666890Pz2 = null;
        }
        C669340Q7d c669340Q7d11 = this.q;
        if (c669340Q7d11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d11 = null;
        }
        c666890Pz2.LJFF(c669340Q7d11);
        c669340Q7d10.LIZ(c666890Pz2);
        C669340Q7d c669340Q7d12 = this.q;
        if (c669340Q7d12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d12 = null;
        }
        C666860Pyz c666860Pyz = this.w;
        if (c666860Pyz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dynamicSeatDataHandler");
            c666860Pyz = null;
        }
        C669340Q7d c669340Q7d13 = this.q;
        if (c669340Q7d13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
            c669340Q7d13 = null;
        }
        c666860Pyz.LJFF(c669340Q7d13);
        c669340Q7d12.LIZ(c666860Pyz);
        C669340Q7d c669340Q7d14 = this.q;
        if (c669340Q7d14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
        } else {
            c669340Q7d = c669340Q7d14;
        }
        compositeDisposable.add(c669340Q7d.LIZJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 130), 72)));
        IKtvComponentFeedView ktvComponentFeedView = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvComponentFeedView(context, false);
        this.L = ktvComponentFeedView;
        ConstraintLayout.LayoutParams layoutParamsLIZJ = C670250QAq.LIZJ(this.a, R.id.owp);
        if (ktvComponentFeedView != null) {
            ktvComponentFeedView.LJJLJ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rmz), layoutParamsLIZJ);
        }
        if (C0C6S.LIZIZ() && C668970Q5s.LJI().enablePreLoadDynamicContainerOnFeedView() && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null) {
            iInteractService.preloadDynamicContainer(C1621630sBy.LJI());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(int r45, int r46, int r47, com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r48) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feed.MultiLinkVoiceChatFeedView.LJJ(int, int, int, com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig):void");
    }
}
