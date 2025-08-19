package com.bytedance.android.live.liveinteract.feed;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C0BRT;
import X.C0C3V;
import X.C0C3W;
import X.C0C6S;
import X.C0CD0;
import X.C0CI6;
import X.C0PZC;
import X.C0Q2G;
import X.C0Q3Q;
import X.C0Q5E;
import X.C0Q6W;
import X.C0Q72;
import X.C0Q7C;
import X.C0Q7X;
import X.C0Q7Y;
import X.C0Q7Z;
import X.C0Q8A;
import X.C0XNL;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C17G0;
import X.C307600But;
import X.C309430Bxq;
import X.C311750C3u;
import X.C311790C3y;
import X.C645510PDm;
import X.C664400Pv1;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C664550PvG;
import X.C665940PxV;
import X.C666080Pxj;
import X.C666110Pxm;
import X.C666190Pxu;
import X.C666200Pxv;
import X.C666250Py0;
import X.C666690Pyi;
import X.C666700Pyj;
import X.C666830Pyw;
import X.C666860Pyz;
import X.C666890Pz2;
import X.C667990Q1y;
import X.C668000Q1z;
import X.C668630Q4k;
import X.C668640Q4l;
import X.C668690Q4q;
import X.C668770Q4y;
import X.C668970Q5s;
import X.C669340Q7d;
import X.C669370Q7g;
import X.C670250QAq;
import X.C670840QCx;
import X.C945080aal;
import X.InterfaceC1429805bx;
import X.InterfaceC668580Q4f;
import X.InterfaceC669630Q8g;
import X.InterfaceC669640Q8h;
import X.InterfaceC669760Q8t;
import X.InterfaceC904270ZSs;
import X.InterfaceC908010Zcy;
import X.InterfaceC908770ZeC;
import X.InterfaceC908870ZeM;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewInteractSongDataHandler;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidget;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidgetNew;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.LivePreviewPlayerContainerAbility;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.service.InteractFeedActionCaller;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class CommonMultiLinkFeedView extends FrameLayout implements IInteractFeedView, InterfaceC908770ZeC, InterfaceC1429805bx, ViewModelStoreOwner, C0Q2G {
    public final CompositeDisposable A;
    public IRenderView B;
    public AbstractC665900PxR C;
    public C0Q7C D;
    public LiveThemeController E;
    public C0Q72 F;
    public InterfaceC669630Q8g G;
    public ILivePlayerClient H;
    public final IKtvComponentFeedView I;

    /* renamed from: J, reason: collision with root package name */
    public ViewModelStore f5843J;
    public ViewModelProvider K;
    public DataCenter L;
    public C0Q8A M;
    public IInteractPlayView N;

    /* renamed from: O, reason: collision with root package name */
    public final JSONObject f5844O;
    public boolean P;
    public C0BRT Q;
    public IMultiScenePreviewStatistics R;
    public boolean S;
    public FeedViewRoomInfoStore T;
    public LifecycleRegistry U;
    public int a;
    public int b;
    public int c;
    public Map<Integer, View> d;
    public int e;
    public int f;
    public IRoom g;
    public int h;
    public boolean i;
    public LinkWindowLayoutConfig j;
    public int k;
    public MessageHub l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5845m;
    public Disposable n;
    public final Map<String, Object> o;
    public C669340Q7d p;
    public C0Q7Y q;
    public C0Q7X r;
    public C0Q7Z s;

    /* renamed from: t, reason: collision with root package name */
    public C669370Q7g f5846t;
    public FeedViewInteractSongDataHandler u;
    public C666890Pz2 v;
    public C666860Pyz w;
    public FeedViewWindowListHelper x;
    public final CompositeDisposable y;
    public SeiAppData z;

    private final int getResourceLayout() {
        return R.layout.__res_0x7f0d382e;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void A0(String str, String str2) {
    }

    @Override // X.C0Q2G
    public final boolean LIZ() {
        return false;
    }

    @Override // X.C0Q2G
    public final boolean LJI() {
        return false;
    }

    @Override // X.C0Q2G
    public final void LJII() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIIIZ() {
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

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        return null;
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

    @Override // X.C0Q2G
    public final MessageHub LJIILIIL() {
        return this.l;
    }

    @Override // X.C0Q2G
    public final IRoom LJIILL() {
        return this.g;
    }

    public final AbstractC665900PxR getBaseWindowView() {
        return this.C;
    }

    public final C0Q8A getDynamicWidget() {
        return this.M;
    }

    public final DataCenter getFeedDataCenter() {
        return this.L;
    }

    public final boolean getHasAdjustWindowUI() {
        return this.i;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public IKtvComponentFeedView getKtvComponentFeedView() {
        return this.I;
    }

    public final LinkWindowLayoutConfig getLayoutConfig() {
        return this.j;
    }

    public final IRoom getMRoom() {
        return this.g;
    }

    public final ViewModelStore getMViewModelStore() {
        return this.f5843J;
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
        return this.K;
    }

    public final FeedViewWindowListHelper getWindowListHepler() {
        return this.x;
    }

    private final C0CD0 getLayoutConfigRequestExtra() {
        return new C0CD0(false);
    }

    @Override // X.InterfaceC908770ZeC
    public final void LJIIIIZZ() {
        IKtvComponentFeedView iKtvComponentFeedView = this.I;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.LJIIIIZZ();
        }
    }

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

    public ViewModelStore getViewModelStore() {
        return LJJIJL();
    }

    @Override // X.C0Q2G
    public final Integer LJ() {
        int iLJ = this.b;
        int i = this.a;
        if (iLJ <= 0) {
            iLJ = C668690Q4q.LJ(i);
        }
        return Integer.valueOf(iLJ);
    }

    @Override // X.C0Q2G
    public final int LJIIL() {
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.j;
        if (linkWindowLayoutConfig != null) {
            return linkWindowLayoutConfig.LJIIJ();
        }
        return 0;
    }

    public final ViewModelStore LJJIJL() {
        ViewModelStore viewModelStore = this.f5843J;
        if (viewModelStore == null) {
            return new ViewModelStore();
        }
        return viewModelStore;
    }

    @Override // X.InterfaceC908770ZeC
    public String getCurrentSingUserId() {
        String currentSingUserIdString;
        IKtvComponentFeedView iKtvComponentFeedView = this.I;
        if (iKtvComponentFeedView == null || (currentSingUserIdString = iKtvComponentFeedView.getCurrentSingUserIdString()) == null) {
            return "";
        }
        return currentSingUserIdString;
    }

    public String getCurrentSingUserIdString() {
        String currentSingUserIdString;
        IKtvComponentFeedView iKtvComponentFeedView = this.I;
        if (iKtvComponentFeedView == null || (currentSingUserIdString = iKtvComponentFeedView.getCurrentSingUserIdString()) == null) {
            return "";
        }
        return currentSingUserIdString;
    }

    public final C669340Q7d getFeedViewDataMergeCenter() {
        C669340Q7d c669340Q7d = this.p;
        if (c669340Q7d != null) {
            return c669340Q7d;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedViewDataMergeCenter");
        return null;
    }

    public final C0BRT getItemDecoration() {
        C0BRT c0brt = this.Q;
        if (c0brt != null) {
            return c0brt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemDecoration");
        return null;
    }

    @Override // X.InterfaceC908770ZeC
    public Object getKtvSeiModelObject() {
        IKtvComponentFeedView iKtvComponentFeedView = this.I;
        if (iKtvComponentFeedView != null) {
            return iKtvComponentFeedView.getKtvSeiModelObject();
        }
        return null;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        LifecycleRegistry lifecycleRegistry = this.U;
        if (lifecycleRegistry == null) {
            return new LifecycleRegistry(this);
        }
        return lifecycleRegistry;
    }

    private final IInteractPlayView getMInteractPlayView() {
        if (this.N != null && C670250QAq.LJ(this.c)) {
            return this.N;
        }
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null) {
            return liveService.getInteractPlayView(getContext());
        }
        return null;
    }

    public final boolean LJJIIJ() {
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

    public FeedViewRoomInfoStore getFeedViewRoomInfoStore() {
        FeedViewRoomInfoStore feedViewRoomInfoStore;
        if (this.T == null) {
            IMiddlewareBaseInteractService iMiddlewareBaseInteractService = (IMiddlewareBaseInteractService) ServiceManager.getService(IInteractService.class);
            if (iMiddlewareBaseInteractService != null) {
                feedViewRoomInfoStore = iMiddlewareBaseInteractService.getFeedViewRoomInfoStore();
            } else {
                feedViewRoomInfoStore = null;
            }
            this.T = feedViewRoomInfoStore;
        }
        return this.T;
    }

    private final Pair<Integer, Integer> getLivePlayerVideoSize() {
        IRoomEventHub eventHub;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        Pair<Integer, Integer> value;
        ILivePlayerClient iLivePlayerClient = this.H;
        if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (videoSizeChanged = eventHub.getVideoSizeChanged()) != null && (value = videoSizeChanged.getValue()) != null) {
            return new Pair<>(value.getFirst(), value.getSecond());
        }
        return new Pair<>(0, 0);
    }

    public final int getContainerHeight() {
        Integer height;
        ViewGroup.LayoutParams layoutParams;
        InterfaceC669630Q8g interfaceC669630Q8g = this.G;
        if (interfaceC669630Q8g != null && (layoutParams = interfaceC669630Q8g.getLayoutParams()) != null) {
            Integer numValueOf = Integer.valueOf(layoutParams.height);
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
        }
        InterfaceC669630Q8g interfaceC669630Q8g2 = this.G;
        if (interfaceC669630Q8g2 != null && (height = interfaceC669630Q8g2.getHeight()) != null && height.intValue() > 0) {
            return height.intValue();
        }
        return C1621630sBy.LJIL();
    }

    public final int getContainerWidth() {
        Integer width;
        ViewGroup.LayoutParams layoutParams;
        InterfaceC669630Q8g interfaceC669630Q8g = this.G;
        if (interfaceC669630Q8g != null && (layoutParams = interfaceC669630Q8g.getLayoutParams()) != null) {
            Integer numValueOf = Integer.valueOf(layoutParams.width);
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
        }
        InterfaceC669630Q8g interfaceC669630Q8g2 = this.G;
        if (interfaceC669630Q8g2 != null && (width = interfaceC669630Q8g2.getWidth()) != null && width.intValue() > 0) {
            return width.intValue();
        }
        return C1621630sBy.LJJI();
    }

    @Override // X.C0Q2G
    public JsonObject getLinkmicAreaFrameInfo() {
        LinkMicRecyclerView recyclerView;
        int i;
        List<Integer> list;
        AbstractC665900PxR abstractC665900PxR = this.C;
        if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null) {
            C666080Pxj c666080PxjLIZLLL = C666200Pxv.LIZLLL(recyclerView);
            C666190Pxu c666190Pxu = c666080PxjLIZLLL.LIZJ;
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.j;
            if (linkWindowLayoutConfig != null) {
                i = linkWindowLayoutConfig.LJIILIIL;
            } else {
                i = 0;
            }
            c666190Pxu.LJ = i;
            if (linkWindowLayoutConfig != null && (list = linkWindowLayoutConfig.LJIILLIIL) != null) {
                c666080PxjLIZLLL.LIZIZ = list;
            }
            return C666200Pxv.LJI(c666080PxjLIZLLL);
        }
        return null;
    }

    @Override // X.C0Q2G
    public JsonObject getLinkmicSeatListInfo() {
        List<? extends AbstractC664820Pvh> listEmptyList;
        C664400Pv1 multiAdapterWrapper;
        AbstractC665900PxR abstractC665900PxR = this.C;
        if (abstractC665900PxR == null || (multiAdapterWrapper = abstractC665900PxR.getMultiAdapterWrapper()) == null || (listEmptyList = multiAdapterWrapper.LIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C664430Pv4("seat", null, listEmptyList, null, null, null, 118).LIZIZ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onDetachedFromWindow();
        if (!LJJIIJ()) {
            InterfaceC669630Q8g interfaceC669630Q8g = this.G;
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
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onViewHolderUnSelected() {
        C664400Pv1 multiAdapterWrapper;
        AbstractC665900PxR abstractC665900PxR = this.C;
        if (abstractC665900PxR != null && (multiAdapterWrapper = abstractC665900PxR.getMultiAdapterWrapper()) != null) {
            multiAdapterWrapper.LIZ = new ArrayList();
        }
        if (C0Q6W.LLIIIZ()) {
            LifecycleRegistry lifecycleRegistry = this.U;
            if (lifecycleRegistry != null) {
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            }
            C0Q8A c0q8a = this.M;
            if (c0q8a != null) {
                c0q8a.onDestroy();
            }
            ViewModelStore viewModelStore = this.f5843J;
            if (viewModelStore != null) {
                viewModelStore.clear();
            }
            this.U = null;
            this.f5843J = null;
            this.K = null;
            this.L = null;
        }
    }

    public final void LJIIZILJ() {
        if (LJJIIJ()) {
            return;
        }
        if (C670250QAq.LJ(this.c)) {
            InterfaceC669630Q8g interfaceC669630Q8g = this.G;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C670250QAq.LIZ(interfaceC669630Q8g, context, this.g);
            IRenderView iRenderView = this.B;
            IInteractPlayView mInteractPlayView = getMInteractPlayView();
            int i = this.a;
            int i2 = this.b;
            JSONObject jSONObject = this.f5844O;
            int i3 = this.c;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C670250QAq.LJIIIIZZ(iRenderView, mInteractPlayView, i, i2, jSONObject, i3, context2, this.g, this.o);
            return;
        }
        C670250QAq.LIZIZ(this.G);
        int containerWidth = getContainerWidth();
        int containerHeight = getContainerHeight();
        int i4 = this.c;
        int i5 = this.a;
        int i6 = this.b;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C670250QAq.LJIIIZ(containerWidth, containerHeight, i4, i5, i6, context3, this.B, getMInteractPlayView(), this.g, this.f5844O, this.o, null);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIJI() {
        if (C0Q6W.LLIIIZ()) {
            C0Q8A c0q8a = this.M;
            if (c0q8a != null) {
                c0q8a.pe();
            }
            C0Q8A c0q8a2 = this.M;
            if (c0q8a2 != null) {
                c0q8a2.initDataContext();
            }
            if (((Boolean) C668970Q5s.E1.getValue(null, C668970Q5s.LIZ[367])).booleanValue() && C670250QAq.LJ(this.c)) {
                C667990Q1y.h.getClass();
                C667990Q1y c667990Q1yLIZ = C668000Q1z.LIZ(null);
                if (c667990Q1yLIZ != null) {
                    c667990Q1yLIZ.f = 0;
                }
                LJIIZILJ();
                if (LJJIIJ()) {
                    IInteractService.playModeParams.postValue(this.o);
                }
            }
        }
    }

    public final void LJJI() {
        IRoom iRoom;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        if (!this.f5845m && (iRoom = this.g) != null && (linkerDetail = iRoom.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(7L)) {
            this.f5845m = true;
            Disposable disposable = this.n;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            IRoom iRoom2 = this.g;
            Intrinsics.checkNotNull(iRoom2);
            Single<C12M5<IPlayModeInfoResponse>> singleFetchPlayModeInfo = linkApi.fetchPlayModeInfo(iRoom2.getId(), true);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.n = singleFetchPlayModeInfo.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 124), 71), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 125), 71));
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJJ() {
        IRoom iRoom = this.g;
        if (iRoom != null) {
            LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
            long id = iRoom.getId();
            long j = KtExtFunsKt.parseLong(iRoom.getAnchorId());
            String anchorId = iRoom.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            Disposable disposableSubscribe = linkAnchorApi.getLinkListV2(id, j, anchorId, true, iRoom.isOfficialChannelRoom()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(iRoom, this, 33), 71), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(56), 71));
            if (disposableSubscribe != null) {
                this.A.add(disposableSubscribe);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void reset() {
        getFeedViewDataMergeCenter().LIZIZ();
        this.y.clear();
        if (!LJJIIJ()) {
            C670250QAq.LJII(this.B, this.G, this.c);
        }
        this.A.clear();
        Disposable disposable = this.n;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        IKtvComponentFeedView iKtvComponentFeedView = this.I;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.reset();
        }
        this.B = null;
        this.f5845m = false;
        ((LinkedHashMap) this.o).clear();
        if (LJJIIJ()) {
            IInteractService.playModeParams.postValue(this.o);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LIZIZ() {
        C664400Pv1 multiAdapterWrapper;
        C0Q8A multiLinkFeedDynamicWidget;
        C0Q8A c0q8a;
        if (C0Q6W.LLIIIZ() && C670250QAq.LJ(this.c)) {
            if (this.U == null) {
                this.U = new LifecycleRegistry(this);
            }
            if (this.f5843J == null) {
                this.f5843J = new ViewModelStore();
            }
            if (this.K == null) {
                this.K = new ViewModelProvider(this);
            }
            if (this.L == null) {
                this.L = DataCenter.create(this.K, this);
            }
            if (C307600But.LIZ.getValue().booleanValue()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DataCenter dataCenter = this.L;
                Intrinsics.checkNotNull(dataCenter);
                multiLinkFeedDynamicWidget = new MultiLinkFeedDynamicWidgetNew(this, context, dataCenter, this, null, this.c);
            } else {
                Context context2 = getContext();
                DataCenter dataCenter2 = this.L;
                Intrinsics.checkNotNull(dataCenter2);
                multiLinkFeedDynamicWidget = new MultiLinkFeedDynamicWidget(this, context2, dataCenter2, this, null, this.c);
            }
            this.M = multiLinkFeedDynamicWidget;
            multiLinkFeedDynamicWidget.E8(this.R);
            IRoom iRoom = this.g;
            if (iRoom != null && (c0q8a = this.M) != null) {
                c0q8a.updateRoom(iRoom);
            }
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.j;
            if (linkWindowLayoutConfig != null) {
                C664430Pv4 c664430Pv4 = new C664430Pv4("linkmic", new C664440Pv5(linkWindowLayoutConfig.LJIIJ(), linkWindowLayoutConfig.LJIJJ(), -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), null, null, null, null, 96);
                DataCenter dataCenter3 = this.L;
                if (dataCenter3 != null) {
                    dataCenter3.lambda$put$1("data_multi_lick_dynamic_event_change", c664430Pv4);
                }
            }
            LifecycleRegistry lifecycleRegistry = this.U;
            if (lifecycleRegistry != null) {
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            }
        }
        if (LJJIIJ()) {
            IInteractService.playModeParams.postValue(new LinkedHashMap());
            LJJI();
        }
        AbstractC665900PxR abstractC665900PxR = this.C;
        if (abstractC665900PxR != null && (multiAdapterWrapper = abstractC665900PxR.getMultiAdapterWrapper()) != null) {
            Iterator it = ((ArrayList) multiAdapterWrapper.LIZIZ).iterator();
            while (it.hasNext()) {
                RecyclerView.Adapter adapter = (RecyclerView.Adapter) it.next();
                adapter.notifyDataSetChanged();
                adapter.getItemCount();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            r9 = this;
            X.0Q7d r0 = r9.getFeedViewDataMergeCenter()
            io.reactivex.subjects.BehaviorSubject<java.util.List<X.0CI6>> r0 = r0.LIZJ
            java.lang.Object r7 = r0.getValue()
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r3 = new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams
            r1 = -1
            r0 = -2
            r3.<init>(r1, r0)
            r0 = 2131391649(0x7f0a74a1, float:1.8403904E38)
            android.view.View r0 = r9.LIZLLL(r0)
            int r6 = r0.getMeasuredHeight()
            int r1 = r9.a
            r0 = 10
            r8 = 1082130432(0x40800000, float:4.0)
            r4 = 1
            r2 = 0
            if (r1 == r0) goto L89
            r0 = 15
            if (r1 == r0) goto L3b
            switch(r1) {
                case 25: goto L3b;
                case 26: goto L3b;
                case 27: goto L3b;
                case 28: goto L89;
                default: goto L2d;
            }
        L2d:
            r0 = 2131399696(0x7f0a9410, float:1.8420225E38)
            X.C670250QAq.LIZJ(r1, r0)
        L33:
            com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView r0 = r9.I
            if (r0 == 0) goto L3a
            r0.LJJII(r3)
        L3a:
            return
        L3b:
            X.0PxR r0 = r9.C
            if (r0 == 0) goto L87
            X.0Py3 r0 = r0.getRvLayoutManager()
            if (r0 == 0) goto L87
            kotlin.Pair r0 = r0.LJIIIZ(r4)
            if (r0 == 0) goto L87
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r5 = r0.intValue()
        L55:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r9.j
            if (r0 == 0) goto L85
            int r0 = r0.LJIILLIIL(r6)
        L5d:
            int r5 = r5 + r0
            int r0 = X.C1621630sBy.LIZJ(r8)
            int r5 = r5 + r0
            int r1 = r9.a
            r0 = 25
            if (r1 == r0) goto L82
            r0 = 27
            if (r1 == r0) goto L82
            r1 = 7
        L6e:
            r3.topToTop = r2
            r3.rightToRight = r2
            r3.constrainedWidth = r4
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L7f
            int r0 = r7.size()
            if (r0 < r1) goto L7f
            r2 = r5
        L7f:
            r3.rightMargin = r2
            goto L33
        L82:
            r1 = 9
            goto L6e
        L85:
            r0 = 0
            goto L5d
        L87:
            r5 = 0
            goto L55
        L89:
            X.0PxR r0 = r9.C
            if (r0 == 0) goto Lbd
            X.0Py3 r0 = r0.getRvLayoutManager()
            if (r0 == 0) goto Lbd
            kotlin.Pair r0 = r0.LJIIIZ(r4)
            if (r0 == 0) goto Lbd
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
        La3:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r9.j
            if (r0 == 0) goto Lbb
            int r0 = r0.LJIILLIIL(r6)
        Lab:
            int r1 = r1 + r0
            int r0 = X.C1621630sBy.LIZJ(r8)
            int r1 = r1 + r0
            r3.topToTop = r2
            r3.rightToRight = r2
            r3.constrainedWidth = r4
            r3.rightMargin = r1
            goto L33
        Lbb:
            r0 = 0
            goto Lab
        Lbd:
            r1 = 0
            goto La3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView.LJIILLIIL():void");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJLI(JSONObject jSONObject) {
        IInteractFeedView.DefaultImpls.updateRadioTextSei(this, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLIIJLIL(IMultiScenePreviewStatistics iMultiScenePreviewStatistics) {
        this.R = iMultiScenePreviewStatistics;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLIIL(Room room) {
        this.g = room;
    }

    public final void setBaseWindowView(AbstractC665900PxR abstractC665900PxR) {
        this.C = abstractC665900PxR;
    }

    public final void setDynamicWidget(C0Q8A c0q8a) {
        this.M = c0q8a;
    }

    public final void setFeedDataCenter(DataCenter dataCenter) {
        this.L = dataCenter;
    }

    public final void setHasAdjustWindowUI(boolean z) {
        this.i = z;
    }

    public final void setLayoutConfig(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        this.j = linkWindowLayoutConfig;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
        this.H = iLivePlayerClient;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
        this.G = interfaceC669630Q8g;
    }

    public final void setMRoom(IRoom iRoom) {
        this.g = iRoom;
    }

    public final void setMViewModelStore(ViewModelStore viewModelStore) {
        this.f5843J = viewModelStore;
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
        this.K = viewModelProvider;
    }

    public final void setWindowListHepler(FeedViewWindowListHelper feedViewWindowListHelper) {
        this.x = feedViewWindowListHelper;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJIIJI(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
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
    public final void LJJLL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void e0(InteractFeedActionCaller caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
    }

    public final void setFeedViewDataMergeCenter(C669340Q7d c669340Q7d) {
        Intrinsics.checkNotNullParameter(c669340Q7d, "<set-?>");
        this.p = c669340Q7d;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setInteractPlayView(IInteractPlayView interactPlayView) {
        Intrinsics.checkNotNullParameter(interactPlayView, "interactPlayView");
        this.N = interactPlayView;
    }

    public final void setItemDecoration(C0BRT c0brt) {
        Intrinsics.checkNotNullParameter(c0brt, "<set-?>");
        this.Q = c0brt;
    }

    @Override // X.InterfaceC908770ZeC
    public final void m0(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        IKtvComponentFeedView iKtvComponentFeedView = this.I;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.LJIILJJIL(sei);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Q8W
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIIJZLJL(this.a.getContainerWidth(), this.a.getContainerHeight());
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void L0(MessageHub hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.l = hub;
        C666860Pyz c666860Pyz = null;
        String key = MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        C666890Pz2 c666890Pz2 = this.v;
        if (c666890Pz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cPositionDataHandler");
            c666890Pz2 = null;
        }
        hub.addMessageListener(key, c666890Pz2);
        MessageHub messageHub = this.l;
        if (messageHub != null) {
            String key2 = MessageType.LINK_MIC.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
            C666860Pyz c666860Pyz2 = this.w;
            if (c666860Pyz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dynamicSeatDataHandler");
            } else {
                c666860Pyz = c666860Pyz2;
            }
            messageHub.addMessageListener(key2, c666860Pyz);
        }
    }

    public final View LIZLLL(int i) {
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

    @Override // X.C0Q2G
    public final void LJFF(int i) {
        if (Intrinsics.areEqual(((LinkedHashMap) this.o).get("team_fight_flexible"), Boolean.TRUE) || i == 0) {
            return;
        }
        LJIJ(i);
        LJIIZILJ();
        if (LJJIIJ()) {
            IInteractService.playModeParams.postValue(this.o);
        }
    }

    public final void LJIJ(int i) {
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.j;
        if (linkWindowLayoutConfig != null) {
            C668770Q4y c668770Q4y = new C668770Q4y(linkWindowLayoutConfig.LJIJJ(), 0, null, false, 0, false, getLayoutConfigRequestExtra(), new Triple(Integer.valueOf(getContainerWidth()), Integer.valueOf(getContainerHeight()), ""), null, null, 830);
            C670840QCx c670840QCx = C668690Q4q.LIZ;
            C668690Q4q.LJIIJ(c668770Q4y, new InterfaceC668580Q4f() { // from class: X.0Q81
                @Override // X.InterfaceC668580Q4f
                public final void LIZ(C668770Q4y request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("adjustMicSeat loadLayoutConfig failed, ");
                    sb.append((Object) request.LIZJ.LIZ);
                    ALogger.e("CommonMultiLinkFeedView", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC668580Q4f
                public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    CommonMultiLinkFeedView commonMultiLinkFeedView = this.LIZ;
                    commonMultiLinkFeedView.LJIJJ(commonMultiLinkFeedView.getContainerWidth(), this.LIZ.getContainerHeight(), 0, response.LIZ);
                }
            });
        }
    }

    public final void LJIJJLI(List<? extends AbstractC664820Pvh> list) {
        C664550PvG c664550PvG;
        C0CI6 c0ci6;
        Map<String, Object> map;
        String ownerUserIdString;
        for (AbstractC664820Pvh abstractC664820Pvh : list) {
            if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null && (c0ci6 = c664550PvG.LJIIJ) != null && (map = c0ci6.LIZLLL) != null) {
                IRoom iRoom = this.g;
                if (iRoom == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                map.put("EXT_KEY_ANCHOR_ID", ownerUserIdString);
            }
        }
    }

    public FeedViewWindowListHelper LJJIZ(LinkWindowLayoutConfig layoutConfig) {
        int size;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        List<C666830Pyw> listLJIIIIZZ = layoutConfig.LJIIIIZZ();
        int size2 = 0;
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        List<C668640Q4l> listLJIIJJI = layoutConfig.LJIIJJI();
        if (listLJIIJJI != null) {
            size2 = listLJIIJJI.size();
        }
        return new FeedViewWindowListHelper(this.g, layoutConfig, new C666250Py0(size + size2), getFeedViewDataMergeCenter());
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJLLLL(JSONObject jSONObject) throws JSONException {
        Integer numValueOf;
        JSONObject jSONObject2 = this.f5844O;
        Integer numValueOf2 = null;
        if (jSONObject != null) {
            numValueOf = Integer.valueOf(jSONObject.optInt("width"));
        } else {
            numValueOf = null;
        }
        jSONObject2.put("width", numValueOf);
        JSONObject jSONObject3 = this.f5844O;
        if (jSONObject != null) {
            numValueOf2 = Integer.valueOf(jSONObject.optInt("height"));
        }
        jSONObject3.put("height", numValueOf2);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.f.CommonMultiLinkFeedView", "com_bytedance_android_live_liveinteract_feed_CommonMultiLinkFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.f.CommonMultiLinkFeedView", "com_bytedance_android_live_liveinteract_feed_CommonMultiLinkFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerView(IRenderView iRenderView) {
        if (((Boolean) C0Q6W.a4.getValue(null, C0Q6W.LIZ[491])).booleanValue() && Intrinsics.areEqual(this.B, iRenderView) && iRenderView != null) {
            return;
        }
        this.B = iRenderView;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Q7p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IVoiceLiveTheme voiceLiveTheme;
                LiveThemeController liveThemeController;
                InterfaceC669630Q8g interfaceC669630Q8g;
                FrameLayout.LayoutParams layoutParams;
                Object obj;
                ViewGroup viewGroup;
                this.a.LJIIZILJ();
                CommonMultiLinkFeedView commonMultiLinkFeedView = this.a;
                if (commonMultiLinkFeedView.G == null && (obj = commonMultiLinkFeedView.B) != null && (obj instanceof View)) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
                    ViewParent parent = ((View) obj).getParent();
                    if (parent instanceof ViewGroup) {
                        viewGroup = (ViewGroup) parent;
                    } else {
                        viewGroup = null;
                    }
                    commonMultiLinkFeedView.G = new LivePreviewPlayerContainerAbility(viewGroup);
                    this.a.LJJIIJZLJL(this.a.getContainerWidth(), this.a.getContainerHeight());
                }
                CommonMultiLinkFeedView commonMultiLinkFeedView2 = this.a;
                if (!commonMultiLinkFeedView2.LJJIIJ() && C0BP5.LIZ(0, Integer.valueOf(commonMultiLinkFeedView2.h)) && (interfaceC669630Q8g = commonMultiLinkFeedView2.G) != null) {
                    ViewGroup.LayoutParams layoutParams2 = interfaceC669630Q8g.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null && layoutParams.topMargin != 0) {
                        layoutParams.topMargin = 0;
                    }
                }
                this.a.getContainerWidth();
                CommonMultiLinkFeedView commonMultiLinkFeedView3 = this.a;
                AbstractC665900PxR abstractC665900PxR = commonMultiLinkFeedView3.C;
                if (abstractC665900PxR != null) {
                    abstractC665900PxR.setVisibility(0);
                }
                IRoom iRoom = commonMultiLinkFeedView3.g;
                if (iRoom != null && (voiceLiveTheme = iRoom.getVoiceLiveTheme()) != null && (liveThemeController = commonMultiLinkFeedView3.E) != null) {
                    liveThemeController.changeTheme(voiceLiveTheme);
                }
            }
        });
    }

    public final void LJJIIZ(List<? extends AbstractC664820Pvh> list) {
        C664550PvG c664550PvG;
        int iL1;
        Path path;
        if (!(!(this instanceof MultiLinkGameFeedView))) {
            return;
        }
        Path path2 = new Path();
        for (AbstractC664820Pvh abstractC664820Pvh : list) {
            if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c664550PvG.LJIIJ.LIZ;
                if (iLinkPlayerInfoBridge.getUser() != null && C309430Bxq.LJIJ(Integer.valueOf(iLinkPlayerInfoBridge.getLinkType()))) {
                    AbstractC665900PxR abstractC665900PxR = this.C;
                    if (abstractC665900PxR != null) {
                        iL1 = abstractC665900PxR.L1(iLinkPlayerInfoBridge.getInteractId());
                    } else {
                        iL1 = -1;
                    }
                    C0Q7C c0q7c = this.D;
                    if (c0q7c != null) {
                        path = c0q7c.LIZ(0.0f, 0.0f, iL1);
                    } else {
                        path = new Path();
                    }
                    path2.addPath(path);
                }
            }
        }
        C0Q72 c0q72 = this.F;
        if (c0q72 != null) {
            c0q72.LJII(path2);
        }
    }

    public final void LJJIIZI(LinkWindowLayoutConfig newLayoutConfig) {
        int size;
        Intrinsics.checkNotNullParameter(newLayoutConfig, "newLayoutConfig");
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.j;
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).needAdjustBottomDpForSearchFeed(this.c, newLayoutConfig.LJIILIIL(), newLayoutConfig.LJIJJ())) {
            List<String> list = C665940PxV.LIZ;
            C668630Q4k c668630Q4kLJIJI = newLayoutConfig.LJIJI();
            if (c668630Q4kLJIJI != null) {
                c668630Q4kLJIJI.LJFF(80);
            }
            this.j = newLayoutConfig;
        } else {
            this.j = newLayoutConfig;
        }
        AbstractC665900PxR abstractC665900PxR = this.C;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.d2(newLayoutConfig, getContainerWidth(), getContainerHeight());
        }
        List<C666830Pyw> listLJIIIIZZ = newLayoutConfig.LJIIIIZZ();
        int size2 = 0;
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        List<C668640Q4l> listLJIIJJI = newLayoutConfig.LJIIJJI();
        if (listLJIIJJI != null) {
            size2 = listLJIIJJI.size();
        }
        C666250Py0 c666250Py0 = new C666250Py0(size + size2);
        FeedViewWindowListHelper feedViewWindowListHelper = this.x;
        if (feedViewWindowListHelper != null) {
            feedViewWindowListHelper.LJIJJLI(c666250Py0, newLayoutConfig);
        }
        this.D = LJJ(newLayoutConfig, getContainerWidth(), getContainerHeight());
        LJJIFFI(linkWindowLayoutConfig, newLayoutConfig);
    }

    public final void LJJIJIIJIL(final int i) {
        if (this.k != i && i >= 0 && i <= 9) {
            this.k = i;
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.j;
            if (linkWindowLayoutConfig != null && linkWindowLayoutConfig.LJIJJ() == 2) {
                LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.j;
                Intrinsics.checkNotNull(linkWindowLayoutConfig2);
                int iLJIILIIL = linkWindowLayoutConfig2.LJIILIIL();
                LinkWindowLayoutConfig linkWindowLayoutConfig3 = this.j;
                Intrinsics.checkNotNull(linkWindowLayoutConfig3);
                Pair pairLIZIZ = C311790C3y.LIZIZ(iLJIILIIL, linkWindowLayoutConfig3.LJIJJ(), getContainerWidth(), getContainerHeight());
                C670840QCx c670840QCx = C668690Q4q.LIZ;
                C0Q5E c0q5e = new C0Q5E() { // from class: X.0Q7v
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
                        this.LIZ.getClass();
                        AbstractC665900PxR baseWindowView = this.LIZ.getBaseWindowView();
                        if (baseWindowView != null) {
                            baseWindowView.d2(layoutConfigV1, this.LIZ.getContainerWidth(), this.LIZ.getContainerHeight());
                        }
                        C666250Py0 c666250Py0 = new C666250Py0(i);
                        FeedViewWindowListHelper windowListHepler = this.LIZ.getWindowListHepler();
                        if (windowListHepler != null) {
                            windowListHepler.LJIJJLI(c666250Py0, layoutConfigV1);
                        }
                        InterfaceC669630Q8g interfaceC669630Q8g = this.LIZ.G;
                        if (interfaceC669630Q8g != null && (width = interfaceC669630Q8g.getWidth()) != null) {
                            iLJJI = width.intValue();
                        } else {
                            iLJJI = C1621630sBy.LJJI();
                        }
                        InterfaceC669630Q8g interfaceC669630Q8g2 = this.LIZ.G;
                        if (interfaceC669630Q8g2 != null && (height = interfaceC669630Q8g2.getHeight()) != null) {
                            iLJIL = height.intValue();
                        } else {
                            iLJIL = C1621630sBy.LJIL();
                        }
                        CommonMultiLinkFeedView commonMultiLinkFeedView = this.LIZ;
                        commonMultiLinkFeedView.D = commonMultiLinkFeedView.LJJ(layoutConfigV1, iLJJI, iLJIL);
                    }
                };
                C0CD0 layoutConfigRequestExtra = getLayoutConfigRequestExtra();
                Object first = pairLIZIZ.getFirst();
                Object second = pairLIZIZ.getSecond();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommonMultiLinkFeedView#updateLinkWindowLayoutConfigForDynamicEqual, with windowCount = ");
                sb.append(i);
                C668690Q4q.LJFF(i, c0q5e, layoutConfigRequestExtra, null, null, getLivePlayerVideoSize(), new Triple(first, second, StringBuilderCache.release(sb)), true);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void updateRoom(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.g = room;
        C0Q8A c0q8a = this.M;
        if (c0q8a != null) {
            c0q8a.updateRoom(room);
        }
        C0C3V.LIZ.LIZJ(this.g, true);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Q7j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IVoiceLiveTheme voiceLiveTheme;
                LiveThemeController liveThemeController;
                int i;
                List<Long> playModes;
                List<Long> playModes2;
                this.a.LJIIZILJ();
                this.a.LJJIIJZLJL(this.a.getContainerWidth(), this.a.getContainerHeight());
                this.a.LJJJJJ();
                CommonMultiLinkFeedView commonMultiLinkFeedView = this.a;
                IRoom iRoom = commonMultiLinkFeedView.g;
                if (iRoom != null) {
                    ILinkerDetail linkerDetail = iRoom.getLinkerDetail();
                    boolean z = true;
                    if ((linkerDetail == null || (playModes2 = linkerDetail.getPlayModes()) == null || !playModes2.contains(13L)) && (i = commonMultiLinkFeedView.a) != 13 && i != 12 && i != 20 && i != 21) {
                        z = false;
                    }
                    C666890Pz2 c666890Pz2 = commonMultiLinkFeedView.v;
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
                        commonMultiLinkFeedView.getFeedViewDataMergeCenter().LJL(C666110Pxm.LIZ(commonMultiLinkFeedView.getFeedViewDataMergeCenter().getRoomState(), 0, 0, arrayList, 3));
                    }
                }
                CommonMultiLinkFeedView commonMultiLinkFeedView2 = this.a;
                IRoom iRoom2 = commonMultiLinkFeedView2.g;
                if (iRoom2 != null && (voiceLiveTheme = iRoom2.getVoiceLiveTheme()) != null && (liveThemeController = commonMultiLinkFeedView2.E) != null) {
                    liveThemeController.changeTheme(voiceLiveTheme);
                }
            }
        });
        IKtvComponentFeedView iKtvComponentFeedView = this.I;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.updateRoom(room);
        }
        if (C0Q6W.LLI() && C0Q6W.LJLJJI().LJII()) {
            UtilityKotlinExtentionsKt.LJIJJ(this);
        }
        ToastUtil.showDebugToast("Test: CommonMultiLinkFeedView配置");
        LJJI();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void onSeiUpdated(SeiAppData seiAppData) throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        C669340Q7d feedViewDataMergeCenter = getFeedViewDataMergeCenter();
        feedViewDataMergeCenter.getClass();
        Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
        feedViewDataMergeCenter.LJIIJJI.onNext(seiAppData);
        if (!Lists.isEmpty(seiAppData.LJFF())) {
            JSONObject jSONObject = this.f5844O;
            C17G0 c17g0LIZIZ = seiAppData.LIZIZ();
            C0Q7Y c0q7y = null;
            if (c17g0LIZIZ != null) {
                numValueOf = Integer.valueOf(c17g0LIZIZ.LIZJ());
            } else {
                numValueOf = null;
            }
            jSONObject.put("width", numValueOf);
            JSONObject jSONObject2 = this.f5844O;
            C17G0 c17g0LIZIZ2 = seiAppData.LIZIZ();
            if (c17g0LIZIZ2 != null) {
                numValueOf2 = Integer.valueOf(c17g0LIZIZ2.LIZIZ());
            } else {
                numValueOf2 = null;
            }
            jSONObject2.put("height", numValueOf2);
            C0Q7Y c0q7y2 = this.q;
            if (c0q7y2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seiDataHandler");
                c0q7y2 = null;
            }
            c0q7y2.LJ().LJL(C666110Pxm.LIZ(c0q7y2.LJ().getRoomState(), seiAppData.LJIIL(), seiAppData.LJIIIIZZ(), null, 4));
            this.h = seiAppData.LJIIL();
            IRenderView iRenderView = this.B;
            if (iRenderView != null) {
                setLivePlayerView(iRenderView);
            }
            this.z = seiAppData;
            C0Q7Y c0q7y3 = this.q;
            if (c0q7y3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seiDataHandler");
            } else {
                c0q7y = c0q7y3;
            }
            c0q7y.LJI(seiAppData);
            C0Q7X c0q7x = this.r;
            if (c0q7x != null) {
                c0q7x.LJI(seiAppData);
            }
            if ((!(this instanceof MultiLinkGameFeedView)) && !this.P) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Q7o
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r13 = this;
                            com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView r0 = r13.a
                            int r5 = r0.getContainerWidth()
                            com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView r0 = r13.a
                            int r4 = r0.getContainerHeight()
                            com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView r3 = r13.a
                            r3.getClass()
                            boolean r0 = r3 instanceof com.bytedance.android.live.liveinteract.feed.MultiLinkGameFeedView
                            r2 = 1
                            r0 = r0 ^ 1
                            if (r0 == 0) goto L7a
                            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r3.j
                            if (r0 == 0) goto L81
                            int r6 = r0.LJIIZILJ(r4)
                        L20:
                            X.0CHe r0 = X.C0C3A.LIZ
                            int r0 = r3.c
                            boolean r0 = X.C0C3A.LJIIJ(r0, r5, r4)
                            if (r0 == 0) goto L7f
                            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r3.j
                            r7 = 0
                            if (r0 == 0) goto L7d
                            int r0 = r0.LJIILIIL()
                            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                        L37:
                            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r3.j
                            if (r0 == 0) goto L43
                            int r0 = r0.LJIJJ()
                            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
                        L43:
                            boolean r0 = X.C0BP5.LIZ(r1, r7)
                            if (r0 != 0) goto L7f
                            float r1 = (float) r4
                            r0 = 1058013184(0x3f100000, float:0.5625)
                            float r1 = r1 * r0
                            int r1 = (int) r1
                        L4e:
                            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r3.j
                            if (r0 == 0) goto L7b
                            float r0 = r0.LJIJ(r1, r4)
                        L56:
                            android.graphics.Path r7 = new android.graphics.Path
                            r7.<init>()
                            r8 = 0
                            float r9 = (float) r6
                            float r10 = (float) r1
                            float r11 = r9 + r0
                            android.graphics.Path$Direction r12 = android.graphics.Path.Direction.CW
                            r7.addRect(r8, r9, r10, r11, r12)
                            X.0Q72 r0 = r3.F
                            if (r0 == 0) goto L6c
                            r0.LJII(r7)
                        L6c:
                            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r3.j
                            if (r0 == 0) goto L76
                            X.0Pyi r0 = r3.LJJ(r0, r5, r4)
                            r3.D = r0
                        L76:
                            if (r1 <= 0) goto L7a
                            r3.P = r2
                        L7a:
                            return
                        L7b:
                            r0 = 0
                            goto L56
                        L7d:
                            r1 = r7
                            goto L37
                        L7f:
                            r1 = r5
                            goto L4e
                        L81:
                            r6 = 0
                            goto L20
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC669450Q7o.run():void");
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLF(Object obj, String syncKey) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLJ(int i, int i2) {
        if (this.f != i || this.e != i2) {
            this.f = i;
            this.e = i2;
            this.i = false;
            LJJIIJZLJL(i, i2);
        }
    }

    public final void LJJIFFI(LinkWindowLayoutConfig linkWindowLayoutConfig, LinkWindowLayoutConfig linkWindowLayoutConfig2) {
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
        DataCenter dataCenter = this.L;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_lick_dynamic_event_change", c664430Pv4);
        }
    }

    public void LJJIIJZLJL(final int i, final int i2) {
        if (this.i) {
            return;
        }
        this.i = true;
        int iLJ = this.b;
        int i3 = this.a;
        if (iLJ <= 0) {
            iLJ = C668690Q4q.LJ(i3);
        }
        Pair pairLIZIZ = C311790C3y.LIZIZ(this.a, iLJ, i, i2);
        Triple triple = new Triple(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), "CommonMultiLinkFeedView#tryAdjustWindowUI");
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        C668690Q4q.LJIIJ(new C668770Q4y(iLJ, C668690Q4q.LJII(this.a, iLJ, true), null, false, this.k, false, getLayoutConfigRequestExtra(), triple, null, null, 780), new InterfaceC668580Q4f() { // from class: X.0Q8G
            @Override // X.InterfaceC668580Q4f
            public final void LIZ(C668770Q4y request) {
                Intrinsics.checkNotNullParameter(request, "request");
                ToastUtil.showDebugToast("debug: 该版本暂不支持该布局，请升级到最新版本");
            }

            @Override // X.InterfaceC668580Q4f
            public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                CommonMultiLinkFeedView commonMultiLinkFeedView = this.LIZ;
                commonMultiLinkFeedView.LJJIFFI(commonMultiLinkFeedView.getLayoutConfig(), response.LIZ);
                CommonMultiLinkFeedView commonMultiLinkFeedView2 = this.LIZ;
                int i4 = i;
                int i5 = i2;
                LinkWindowLayoutConfig linkWindowLayoutConfig = response.LIZ;
                commonMultiLinkFeedView2.getClass();
                commonMultiLinkFeedView2.LJIJJ(i4, i5, 0, linkWindowLayoutConfig);
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLL(int i, int i2) {
        int iLJ;
        this.a = i;
        this.b = i2;
        if (i2 > 0) {
            iLJ = i2;
        } else {
            iLJ = C668690Q4q.LJ(i);
        }
        Pair pairLIZIZ = C311790C3y.LIZIZ(i, iLJ, getContainerWidth(), getContainerHeight());
        Triple triple = new Triple(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), "CommonMultiLinkFeedView#updateSeiVerAndUiLayout");
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        C668690Q4q.LJIIJ(new C668770Q4y(iLJ, C668690Q4q.LJII(i, i2, true), null, false, this.k, false, getLayoutConfigRequestExtra(), triple, null, null, 780), new InterfaceC668580Q4f() { // from class: X.0Q8N
            @Override // X.InterfaceC668580Q4f
            public final void LIZ(C668770Q4y request) {
                Intrinsics.checkNotNullParameter(request, "request");
                ToastUtil.showDebugToast("debug: 该版本暂不支持该布局，请升级到最新版本");
            }

            @Override // X.InterfaceC668580Q4f
            public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                this.LIZ.LJJIIZI(response.LIZ);
            }
        });
    }

    @Override // X.C0Q2G
    public final void updateViewInLiveBg(String str, JsonObject jsonObject, C0C3W c0c3w) {
        C0Q3Q.LIZ(str, jsonObject, (C645510PDm) c0c3w);
    }

    public C666690Pyi LJJ(LinkWindowLayoutConfig config, int i, int i2) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIJJ() == 16) {
            C1621630sBy.LIZJ(14.0f);
        }
        config.LJIIZILJ(i2);
        int iIntValue = ((Number) C311790C3y.LIZIZ(config.LJIILIIL(), config.LJIJJ(), i, i2).getFirst()).intValue();
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.j;
        if (linkWindowLayoutConfig != null) {
            linkWindowLayoutConfig.LJIJ(iIntValue, i2);
        }
        return C666700Pyj.LIZ(i, i2, config);
    }

    public final void LJJIJ(LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        Pair pairLIZIZ = C311790C3y.LIZIZ(linkWindowLayoutConfig.LJIILIIL(), linkWindowLayoutConfig.LJIJJ(), i, i2);
        Triple triple = new Triple(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), "CommonMultiLinkFeedView#updateLayoutConfigResultIfNeed");
        Pair<Integer, Integer> livePlayerVideoSize = getLivePlayerVideoSize();
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        linkWindowLayoutConfig.LJIILL = C668690Q4q.LIZ(linkWindowLayoutConfig, triple, livePlayerVideoSize);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(int r15, int r16, com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r17) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feed.CommonMultiLinkFeedView.LJJIII(int, int, com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig):void");
    }

    public final void LJIJJ(final int i, final int i2, final int i3, final LinkWindowLayoutConfig realLayoutConfig) {
        Intrinsics.checkNotNullParameter(realLayoutConfig, "realLayoutConfig");
        if (realLayoutConfig.LJIJJ() == 2 && this.k != 0) {
            Pair pairLIZIZ = C311790C3y.LIZIZ(realLayoutConfig.LJIILIIL(), realLayoutConfig.LJIJJ(), i, i2);
            C670840QCx c670840QCx = C668690Q4q.LIZ;
            int i4 = this.k;
            C0Q5E c0q5e = new C0Q5E(i, i2, i3, realLayoutConfig) { // from class: X.0Q8i
                public final /* synthetic */ int LIZIZ;
                public final /* synthetic */ int LIZJ;
                public final /* synthetic */ LinkWindowLayoutConfig LIZLLL;

                @Override // X.C0Q5E
                public final void onFailed() {
                    this.LIZ.LJJIII(this.LIZIZ, this.LIZJ, this.LIZLLL);
                }

                @Override // X.C0Q5E
                public final void LIZ(LinkWindowLayoutConfig layoutConfigV1) {
                    Intrinsics.checkNotNullParameter(layoutConfigV1, "layoutConfigV1");
                    this.LIZ.LJJIII(this.LIZIZ, this.LIZJ, layoutConfigV1);
                }

                {
                    this.LIZLLL = realLayoutConfig;
                }
            };
            C0CD0 layoutConfigRequestExtra = getLayoutConfigRequestExtra();
            Object first = pairLIZIZ.getFirst();
            Object second = pairLIZIZ.getSecond();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommonMultiLinkFeedView#adjustWindowUI#getDynamicEqualLayoutConfig, with currWindowCount = ");
            sb.append(this.k);
            C668690Q4q.LJFF(i4, c0q5e, layoutConfigRequestExtra, null, null, getLivePlayerVideoSize(), new Triple(first, second, StringBuilderCache.release(sb)), true);
            return;
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).needAdjustBottomDpForSearchFeed(this.c, realLayoutConfig.LJIILIIL(), realLayoutConfig.LJIJJ())) {
            LJJIII(i, i2, realLayoutConfig);
        } else {
            LJJIII(i, i2, realLayoutConfig);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonMultiLinkFeedView(Context context, int i, int i2, int i3, AttributeSet attributeSet, int i4) throws Throwable {
        IInteractService iInteractService;
        super(context, attributeSet, i4);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = new LinkedHashMap();
        this.e = -1;
        this.f = -1;
        this.o = new LinkedHashMap();
        this.y = new CompositeDisposable();
        this.A = new CompositeDisposable();
        this.f5844O = new JSONObject();
        C0C3V.LIZ.LIZ(hashCode(), this.a);
        VerticalNitaInflate.LIZ(getResourceLayout(), context, this, "CommonMultiLinkFeedView_container", true);
        setImportantForAccessibility(4);
        this.i = false;
        this.C = (AbstractC665900PxR) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.owp);
        setFeedViewDataMergeCenter(new C669340Q7d(this.l, this.c));
        getFeedViewDataMergeCenter().getClass();
        this.q = new C0Q7Y(new InterfaceC669640Q8h() { // from class: X.0Q8Y
            @Override // X.InterfaceC669640Q8h
            public final void LIZIZ() {
                this.LIZ.LJJJJJ();
            }

            @Override // X.InterfaceC669640Q8h
            public final IRoom getRoom() {
                return this.LIZ.getMRoom();
            }

            @Override // X.InterfaceC669640Q8h
            public final void LIZ(int i5) {
                this.LIZ.LJJIJIIJIL(i5);
            }
        });
        ArrayList arrayList = new ArrayList();
        C0Q7Y c0q7y = this.q;
        C666860Pyz c666860Pyz = null;
        if (c0q7y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seiDataHandler");
            c0q7y = null;
        }
        c0q7y.LJFF(getFeedViewDataMergeCenter());
        arrayList.add(c0q7y);
        this.s = new C0Q7Z(arrayList);
        this.u = new FeedViewInteractSongDataHandler();
        this.v = new C666890Pz2();
        this.w = new C666860Pyz();
        C669340Q7d feedViewDataMergeCenter = getFeedViewDataMergeCenter();
        C0Q7Y c0q7y2 = this.q;
        if (c0q7y2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seiDataHandler");
            c0q7y2 = null;
        }
        feedViewDataMergeCenter.LIZ(c0q7y2);
        C669340Q7d feedViewDataMergeCenter2 = getFeedViewDataMergeCenter();
        C0Q7Z c0q7z = this.s;
        if (c0q7z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onlineUserListHandler");
            c0q7z = null;
        }
        c0q7z.LJFF(getFeedViewDataMergeCenter());
        feedViewDataMergeCenter2.LIZ(c0q7z);
        C669340Q7d feedViewDataMergeCenter3 = getFeedViewDataMergeCenter();
        FeedViewInteractSongDataHandler feedViewInteractSongDataHandler = this.u;
        if (feedViewInteractSongDataHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedViewInteractSongDataHandler");
            feedViewInteractSongDataHandler = null;
        }
        feedViewInteractSongDataHandler.LJFF(getFeedViewDataMergeCenter());
        feedViewDataMergeCenter3.LIZ(feedViewInteractSongDataHandler);
        C669340Q7d feedViewDataMergeCenter4 = getFeedViewDataMergeCenter();
        C666890Pz2 c666890Pz2 = this.v;
        if (c666890Pz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cPositionDataHandler");
            c666890Pz2 = null;
        }
        c666890Pz2.LJFF(getFeedViewDataMergeCenter());
        feedViewDataMergeCenter4.LIZ(c666890Pz2);
        C669340Q7d feedViewDataMergeCenter5 = getFeedViewDataMergeCenter();
        C666860Pyz c666860Pyz2 = this.w;
        if (c666860Pyz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dynamicSeatDataHandler");
        } else {
            c666860Pyz = c666860Pyz2;
        }
        c666860Pyz.LJFF(getFeedViewDataMergeCenter());
        feedViewDataMergeCenter5.LIZ(c666860Pyz);
        if ((this instanceof C311750C3u) || (this instanceof MultiLinkGameFeedView)) {
            this.r = new C0Q7X(this.g, new InterfaceC669760Q8t() { // from class: X.0Q8q
                @Override // X.InterfaceC669760Q8t
                public final IRoom getRoom() {
                    return this.LIZ.getMRoom();
                }
            });
            ArrayList arrayList2 = new ArrayList();
            C0Q7X c0q7x = this.r;
            Intrinsics.checkNotNull(c0q7x);
            c0q7x.LJFF(getFeedViewDataMergeCenter());
            arrayList2.add(c0q7x);
            this.f5846t = new C669370Q7g(arrayList2);
            C669340Q7d feedViewDataMergeCenter6 = getFeedViewDataMergeCenter();
            C0Q7X c0q7x2 = this.r;
            Intrinsics.checkNotNull(c0q7x2);
            feedViewDataMergeCenter6.LIZ(c0q7x2);
            C669340Q7d feedViewDataMergeCenter7 = getFeedViewDataMergeCenter();
            C669370Q7g c669370Q7g = this.f5846t;
            Intrinsics.checkNotNull(c669370Q7g);
            c669370Q7g.LJFF(getFeedViewDataMergeCenter());
            feedViewDataMergeCenter7.LIZ(c669370Q7g);
        }
        IKtvComponentFeedView ktvComponentFeedView = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvComponentFeedView(context, false);
        this.I = ktvComponentFeedView;
        ConstraintLayout.LayoutParams layoutParamsLIZJ = C670250QAq.LIZJ(this.a, R.id.owp);
        if (ktvComponentFeedView != null) {
            ktvComponentFeedView.LJJLJ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rmz), layoutParamsLIZJ);
        }
        if (C0C6S.LIZIZ() && C668970Q5s.LJI().enablePreLoadDynamicContainerOnFeedView() && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null) {
            iInteractService.preloadDynamicContainer(C1621630sBy.LJI());
        }
    }
}
