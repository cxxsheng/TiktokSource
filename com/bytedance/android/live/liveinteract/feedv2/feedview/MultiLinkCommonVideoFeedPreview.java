package com.bytedance.android.live.liveinteract.feedv2.feedview;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C0C3V;
import X.C0C3W;
import X.C0C5I;
import X.C0CD0;
import X.C0CI6;
import X.C0Q2G;
import X.C0Q3Q;
import X.C0Q5E;
import X.C0Q6W;
import X.C0Q72;
import X.C0Q80;
import X.C0Q8A;
import X.C0Q8P;
import X.C0XNL;
import X.C1503405np;
import X.C1621630sBy;
import X.C17G0;
import X.C307600But;
import X.C309430Bxq;
import X.C311790C3y;
import X.C314080CCt;
import X.C645510PDm;
import X.C651750Pac;
import X.C664350Puw;
import X.C664400Pv1;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C664550PvG;
import X.C666000Pxb;
import X.C666080Pxj;
import X.C666190Pxu;
import X.C666200Pxv;
import X.C666250Py0;
import X.C666690Pyi;
import X.C666700Pyj;
import X.C666830Pyw;
import X.C667990Q1y;
import X.C668000Q1z;
import X.C668270Q3a;
import X.C668640Q4l;
import X.C668690Q4q;
import X.C668770Q4y;
import X.C668970Q5s;
import X.C670070Q9y;
import X.C670250QAq;
import X.C670840QCx;
import X.InterfaceC1429805bx;
import X.InterfaceC314270CDm;
import X.InterfaceC664060PuT;
import X.InterfaceC666280Py3;
import X.InterfaceC668580Q4f;
import X.InterfaceC669510Q7u;
import X.InterfaceC669620Q8f;
import X.InterfaceC669630Q8g;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidget;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidgetNew;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS119S0101000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class MultiLinkCommonVideoFeedPreview extends FrameLayout implements InterfaceC669510Q7u, InterfaceC1429805bx, ViewModelStoreOwner, C0Q2G {
    public boolean A;
    public boolean B;
    public ClientUIInfo C;
    public boolean D;
    public int a;
    public int b;
    public final int c;
    public Map<Integer, View> d;
    public C0Q80 e;
    public C0Q8P f;
    public int g;
    public LinkWindowLayoutConfig h;
    public FeedViewWindowListHelper i;
    public AbstractC665900PxR j;
    public C666690Pyi k;
    public LiveThemeController l;

    /* renamed from: m, reason: collision with root package name */
    public C0Q72 f5851m;
    public final Map<String, Object> n;
    public final CompositeDisposable o;
    public int p;
    public final JSONObject q;
    public SeiAppData r;
    public ILinkerBaseInfo s;

    /* renamed from: t, reason: collision with root package name */
    public ViewModelStore f5852t;
    public ViewModelProvider u;
    public DataCenter v;
    public C0Q8A w;
    public InterfaceC669620Q8f x;
    public InterfaceC669620Q8f y;
    public LifecycleRegistry z;

    public /* synthetic */ MultiLinkCommonVideoFeedPreview() {
        throw null;
    }

    @Override // X.C0Q2G
    public final boolean LIZ() {
        return false;
    }

    @Override // X.C0Q2G
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJIIIZ() {
    }

    public void LJLIL() {
    }

    public HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        return null;
    }

    @Override // X.InterfaceC669510Q7u
    public String getFeedViewName() {
        return "CommonVideoFeedPreview";
    }

    public int getMicSeatRvViewId() {
        return R.id.owl;
    }

    @Override // X.InterfaceC669510Q7u
    public View getViewCompat() {
        return this;
    }

    public final AbstractC665900PxR getBaseWindowView() {
        return this.j;
    }

    public final C0Q8A getDynamicWidget() {
        return this.w;
    }

    public final DataCenter getFeedDataCenter() {
        return this.v;
    }

    public final LinkWindowLayoutConfig getLayoutConfig() {
        return this.h;
    }

    public final SeiAppData getMLastSeiAppData() {
        return this.r;
    }

    public final ViewModelStore getMViewModelStore() {
        return this.f5852t;
    }

    public final ViewModelProvider getViewModelProvider() {
        return this.u;
    }

    public final FeedViewWindowListHelper getWindowListHelper() {
        return this.i;
    }

    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    public ViewModelStore getViewModelStore() {
        return LJJIJLIJ();
    }

    private final C0CD0 getLayoutConfigRequestExtra() {
        getConfigOuterProvider().LJJLIIIJLJLI();
        return new C0CD0(false);
    }

    @Override // X.C0Q2G
    public final int LJIIL() {
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.h;
        if (linkWindowLayoutConfig != null) {
            return linkWindowLayoutConfig.LJIIJ();
        }
        return 0;
    }

    @Override // X.C0Q2G
    public final MessageHub LJIILIIL() {
        return getConfigOuterProvider().getMessageHub();
    }

    @Override // X.C0Q2G
    public final IRoom LJIILL() {
        return getConfigOuterProvider().getRoom();
    }

    public boolean LJJII() {
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.h;
        if (linkWindowLayoutConfig == null || linkWindowLayoutConfig.LJIJJ() != 7) {
            return true;
        }
        return false;
    }

    public final ViewModelStore LJJIJLIJ() {
        ViewModelStore viewModelStore = this.f5852t;
        if (viewModelStore == null) {
            return new ViewModelStore();
        }
        return viewModelStore;
    }

    public final C0Q8P getConfigInnerProvider() {
        C0Q8P c0q8p = this.f;
        if (c0q8p != null) {
            return c0q8p;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
        return null;
    }

    public final C0Q80 getConfigOuterProvider() {
        C0Q80 c0q80 = this.e;
        if (c0q80 != null) {
            return c0q80;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
        return null;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        LifecycleRegistry lifecycleRegistry = this.z;
        if (lifecycleRegistry == null) {
            return new LifecycleRegistry(this);
        }
        return lifecycleRegistry;
    }

    @Override // X.C0Q2G
    public final Integer LJ() {
        int iLJ = this.a;
        int i = this.b;
        if (iLJ <= 0) {
            C670840QCx c670840QCx = C668690Q4q.LIZ;
            iLJ = C668690Q4q.LJ(i);
        }
        return Integer.valueOf(iLJ);
    }

    @Override // X.C0Q2G
    public final void LJII() {
        LJIIJ();
        LIZLLL();
        if (getConfigInnerProvider().shouldUseNewLivePlayerLayout()) {
            IInteractService.playModeParams.postValue(this.n);
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJZZI() {
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.h;
        if (linkWindowLayoutConfig != null) {
            LJIILJJIL(linkWindowLayoutConfig, getConfigInnerProvider().LJIJJLI(), getConfigInnerProvider().getContainerHeight());
        }
    }

    @Override // X.C0Q2G
    public JsonObject getLinkmicSeatListInfo() {
        List<AbstractC664820Pvh> listEmptyList;
        AbstractC665900PxR abstractC665900PxR = this.j;
        if (abstractC665900PxR == null || (listEmptyList = abstractC665900PxR.getDataList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C664430Pv4("seat", null, listEmptyList, null, null, null, 118).LIZIZ();
    }

    private final List<Long> getPlayModes() {
        IRoom room;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        List<Long> playModes2;
        ILinkerBaseInfo iLinkerBaseInfo = this.s;
        if (iLinkerBaseInfo == null || (playModes2 = iLinkerBaseInfo.getPlayModes()) == null) {
            C0Q80 configOuterProvider = getConfigOuterProvider();
            if (configOuterProvider == null || (room = configOuterProvider.getRoom()) == null || (linkerDetail = room.getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return playModes;
        }
        return playModes2;
    }

    public final void LJJIIZ() {
        if (this.z == null) {
            this.z = new LifecycleRegistry(this);
        }
        if (this.f5852t == null) {
            this.f5852t = new ViewModelStore();
        }
        if (this.u == null) {
            this.u = new ViewModelProvider(this);
        }
        if (this.v == null) {
            this.v = DataCenter.create(this.u, this);
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLJI() {
        C664350Puw linkSeatAbilityProvider;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        AbstractC665900PxR abstractC665900PxR;
        this.B = false;
        C668270Q3a.LIZ("MultiLinkCommonVideoFeedPreview", "recoverLinkSeatWindowView");
        FeedViewWindowListHelper feedViewWindowListHelper = this.i;
        if (feedViewWindowListHelper != null) {
            feedViewWindowListHelper.LJIILLIIL();
        }
        FeedViewWindowListHelper feedViewWindowListHelper2 = this.i;
        if (feedViewWindowListHelper2 != null && (behaviorSubject = feedViewWindowListHelper2.LJ) != null && (value = behaviorSubject.getValue()) != null && (abstractC665900PxR = this.j) != null) {
            abstractC665900PxR.g2(value);
        }
        AbstractC665900PxR abstractC665900PxR2 = this.j;
        if ((abstractC665900PxR2 instanceof InterfaceC664060PuT) && abstractC665900PxR2 != null && abstractC665900PxR2 != null && (linkSeatAbilityProvider = abstractC665900PxR2.getLinkSeatAbilityProvider()) != null) {
            linkSeatAbilityProvider.LIZIZ(abstractC665900PxR2);
        }
    }

    @Override // X.C0Q2G
    public JsonObject getLinkmicAreaFrameInfo() {
        LinkMicRecyclerView recyclerView;
        int i;
        List<Integer> list;
        AbstractC665900PxR abstractC665900PxR = this.j;
        if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null) {
            C666080Pxj c666080PxjLIZLLL = C666200Pxv.LIZLLL(recyclerView);
            C666190Pxu c666190Pxu = c666080PxjLIZLLL.LIZJ;
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.h;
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

    private final Pair<Integer, Integer> getLivePlayerVideoSize() {
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        Pair<Integer, Integer> value;
        LivePlayerView livePlayerView = getConfigOuterProvider().getLivePlayerView();
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null && (eventHub = client.getEventHub()) != null && (videoSizeChanged = eventHub.getVideoSizeChanged()) != null && (value = videoSizeChanged.getValue()) != null) {
            return new Pair<>(value.getFirst(), value.getSecond());
        }
        return new Pair<>(0, 0);
    }

    @Override // X.InterfaceC669510Q7u
    public final void LIZIZ() {
        DataCenter dataCenter;
        getConfigOuterProvider().a8(hashCode(), "CommonVideoFeedPreview", "call onViewHolderSelected", false);
        LIZLLL();
        if (C0Q6W.LLIIIZ()) {
            LJJIIZ();
            AbstractC665900PxR abstractC665900PxR = this.j;
            if (abstractC665900PxR != null && (dataCenter = this.v) != null) {
                abstractC665900PxR.r = dataCenter;
            }
            if (!((Boolean) C668970Q5s.f2.getValue(null, C668970Q5s.LIZ[394])).booleanValue()) {
                LJJ();
                LinkWindowLayoutConfig linkWindowLayoutConfig = this.h;
                if (linkWindowLayoutConfig != null) {
                    LJJIIJZLJL(null, linkWindowLayoutConfig);
                }
                C0Q8A c0q8a = this.w;
                if (c0q8a != null) {
                    c0q8a.LIZIZ();
                }
                LifecycleRegistry lifecycleRegistry = this.z;
                if (lifecycleRegistry != null) {
                    lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
                }
            }
            InterfaceC669620Q8f interfaceC669620Q8f = this.x;
            if (interfaceC669620Q8f != null) {
                interfaceC669620Q8f.LIZ();
            }
            InterfaceC669620Q8f interfaceC669620Q8f2 = this.y;
            if (interfaceC669620Q8f2 != null) {
                interfaceC669620Q8f2.LIZ();
            }
        }
        IInteractService.playModeParams.postValue(new LinkedHashMap());
        getPlayModes().contains(7L);
        this.A = true;
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJIJI() {
        if (C0Q6W.LLIIIZ()) {
            C0Q8A c0q8a = this.w;
            if (c0q8a != null) {
                c0q8a.pe();
            }
            C0Q8A c0q8a2 = this.w;
            if (c0q8a2 != null) {
                c0q8a2.initDataContext();
            }
            if (((Boolean) C668970Q5s.E1.getValue(null, C668970Q5s.LIZ[367])).booleanValue() && C670250QAq.LJ(getConfigOuterProvider().LJJLIIIJLJLI())) {
                C667990Q1y.h.getClass();
                C667990Q1y c667990Q1yLIZ = C668000Q1z.LIZ(null);
                if (c667990Q1yLIZ != null) {
                    c667990Q1yLIZ.f = 0;
                }
                LIZLLL();
                if (getConfigInnerProvider().shouldUseNewLivePlayerLayout()) {
                    IInteractService.playModeParams.postValue(this.n);
                }
            }
        }
    }

    @Override // X.InterfaceC669510Q7u
    public HashMap<String, Object> getLinkSeatReuseUIProperty() {
        int iLJIJJ;
        LinkMicRecyclerView recyclerView;
        C664400Pv1 multiAdapterWrapper;
        HashMap<String, Object> map = new HashMap<>();
        if (C668970Q5s.LJJJJ().LJFF()) {
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.h;
            if (linkWindowLayoutConfig != null) {
                iLJIJJ = linkWindowLayoutConfig.LJIJJ();
            } else {
                iLJIJJ = 0;
            }
            if (!C668970Q5s.LJJJJ().LIZIZ().contains(String.valueOf(iLJIJJ))) {
                AbstractC665900PxR abstractC665900PxR = this.j;
                C664350Puw linkSeatAbilityProvider = null;
                if (abstractC665900PxR != null) {
                    recyclerView = abstractC665900PxR.getRecyclerView();
                } else {
                    recyclerView = null;
                }
                Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type kotlin.Any");
                map.put("recyclerview", recyclerView);
                AbstractC665900PxR abstractC665900PxR2 = this.j;
                if (abstractC665900PxR2 != null) {
                    multiAdapterWrapper = abstractC665900PxR2.getMultiAdapterWrapper();
                } else {
                    multiAdapterWrapper = null;
                }
                Intrinsics.checkNotNull(multiAdapterWrapper, "null cannot be cast to non-null type kotlin.Any");
                map.put("adapterWrapper", multiAdapterWrapper);
                AbstractC665900PxR abstractC665900PxR3 = this.j;
                if (abstractC665900PxR3 != null) {
                    linkSeatAbilityProvider = abstractC665900PxR3.getLinkSeatAbilityProvider();
                }
                Intrinsics.checkNotNull(linkSeatAbilityProvider, "null cannot be cast to non-null type kotlin.Any");
                map.put("abilityProvider", linkSeatAbilityProvider);
                this.B = true;
            }
        }
        return map;
    }

    @Override // X.InterfaceC669510Q7u
    public final void onViewHolderUnSelected() {
        Lifecycle.State currentState;
        LifecycleRegistry lifecycleRegistry;
        getConfigOuterProvider().a8(hashCode(), "CommonVideoFeedPreview", "call onViewHolderUnSelected", false);
        if (C0Q6W.LLIIIZ()) {
            InterfaceC669620Q8f interfaceC669620Q8f = this.x;
            if (interfaceC669620Q8f != null) {
                interfaceC669620Q8f.LJ();
            }
            InterfaceC669620Q8f interfaceC669620Q8f2 = this.y;
            if (interfaceC669620Q8f2 != null) {
                interfaceC669620Q8f2.LJ();
            }
            if (!C668970Q5s.LJJJJIZL()) {
                C0Q8A c0q8a = this.w;
                if (c0q8a != null) {
                    c0q8a.onDestroy();
                }
                ViewModelStore viewModelStore = this.f5852t;
                if (viewModelStore != null) {
                    viewModelStore.clear();
                }
                this.f5852t = null;
                LifecycleRegistry lifecycleRegistry2 = this.z;
                if (lifecycleRegistry2 != null && (currentState = lifecycleRegistry2.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.CREATED) && (lifecycleRegistry = this.z) != null) {
                    lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
                }
                this.z = null;
                this.u = null;
                this.v = null;
            }
        }
        this.A = true;
        this.B = false;
    }

    public final void LIZLLL() {
        if (getConfigInnerProvider().shouldUseNewLivePlayerLayout()) {
            return;
        }
        IRenderView renderView = null;
        if (C670250QAq.LJ(getConfigOuterProvider().LJJLIIIJLJLI())) {
            C670250QAq.LIZ(getConfigOuterProvider().LJJIIJZLJL(), getConfigOuterProvider().getContext(), getConfigOuterProvider().getRoom());
            LivePlayerView livePlayerView = getConfigOuterProvider().getLivePlayerView();
            if (livePlayerView != null) {
                renderView = livePlayerView.getRenderView();
            }
            C670250QAq.LJIIIIZZ(renderView, getConfigInnerProvider().LJFF(), this.b, this.a, this.q, this.g, getConfigOuterProvider().getContext(), getConfigOuterProvider().getRoom(), this.n);
            return;
        }
        C670250QAq.LIZIZ(getConfigOuterProvider().LJJIIJZLJL());
        int iLJIJJLI = getConfigInnerProvider().LJIJJLI();
        int containerHeight = getConfigInnerProvider().getContainerHeight();
        int i = this.g;
        int i2 = this.b;
        int i3 = this.a;
        Context context = getConfigOuterProvider().getContext();
        LivePlayerView livePlayerView2 = getConfigOuterProvider().getLivePlayerView();
        if (livePlayerView2 != null) {
            renderView = livePlayerView2.getRenderView();
        }
        C670250QAq.LJIIIZ(iLJIJJLI, containerHeight, i, i2, i3, context, renderView, getConfigInnerProvider().LJFF(), getConfigOuterProvider().getRoom(), this.q, this.n, this.C);
    }

    public final void LJIIJ() {
        boolean z;
        List<Integer> uiFeatureList;
        if (C314080CCt.LIZ.getValue().booleanValue() && C670250QAq.LJ(getConfigOuterProvider().LJJLIIIJLJLI()) && C1503405np.LIZJ()) {
            z = false;
        } else {
            z = true;
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.h;
        if (linkWindowLayoutConfig != null) {
            int iLJIJJ = linkWindowLayoutConfig.LJIJJ();
            int iLJIJJ2 = LJIJJ(this.a);
            C0CD0 layoutConfigRequestExtra = getLayoutConfigRequestExtra();
            Triple triple = new Triple(Integer.valueOf(getConfigInnerProvider().LJIJJLI()), Integer.valueOf(getConfigInnerProvider().getContainerHeight()), "");
            ClientUIInfo clientUIInfo = this.C;
            if (clientUIInfo != null) {
                uiFeatureList = clientUIInfo.getUiFeatureList();
            } else {
                uiFeatureList = null;
            }
            C668770Q4y c668770Q4y = new C668770Q4y(iLJIJJ, 0, null, z, iLJIJJ2, false, layoutConfigRequestExtra, triple, uiFeatureList, Long.valueOf(getConfigOuterProvider().getRoom().getRoomId()), 38);
            C670840QCx c670840QCx = C668690Q4q.LIZ;
            C668690Q4q.LJIIJ(c668770Q4y, new InterfaceC668580Q4f() { // from class: X.0Q82
                @Override // X.InterfaceC668580Q4f
                public final void LIZ(C668770Q4y request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("adjustMicSeat loadLayoutConfig failed, ");
                    sb.append((Object) request.LIZJ.LIZ);
                    ALogger.e("CommonVideoFeedPreview", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC668580Q4f
                public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.LIZ.LJJIIJ(response.LIZ, 0);
                }
            });
        }
    }

    public final void LJJ() {
        C0Q8A multiLinkFeedDynamicWidget;
        JsonObject jsonObject;
        if (!((Boolean) C668970Q5s.d2.getValue(null, C668970Q5s.LIZ[392])).booleanValue() && !C670250QAq.LJ(this.g)) {
            return;
        }
        if (!C668970Q5s.LJJJJIZL() || this.w == null) {
            if (C307600But.LIZ.getValue().booleanValue()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DataCenter dataCenter = this.v;
                Intrinsics.checkNotNull(dataCenter);
                multiLinkFeedDynamicWidget = new MultiLinkFeedDynamicWidgetNew(this, context, dataCenter, this, null, this.g, getConfigInnerProvider().LIZ(), getConfigOuterProvider().getEnterFromMerge());
            } else {
                Context context2 = getContext();
                DataCenter dataCenter2 = this.v;
                Intrinsics.checkNotNull(dataCenter2);
                multiLinkFeedDynamicWidget = new MultiLinkFeedDynamicWidget(this, context2, dataCenter2, this, null, this.g, getConfigInnerProvider().LIZ(), getConfigOuterProvider().getEnterFromMerge());
            }
            this.w = multiLinkFeedDynamicWidget;
            multiLinkFeedDynamicWidget.E8(getConfigInnerProvider().LIZIZ());
        }
        C0Q8A c0q8a = this.w;
        if (c0q8a != null) {
            c0q8a.he(this.i);
        }
        IRoom room = getConfigOuterProvider().getRoom();
        if (room != null) {
            C0Q8A c0q8a2 = this.w;
            if (c0q8a2 != null) {
                c0q8a2.updateRoom(room);
            }
            IVoiceLiveTheme voiceLiveTheme = room.getVoiceLiveTheme();
            if (voiceLiveTheme == null || (jsonObject = GsonProtectorUtils.toJsonTree(GsonHelper.get(), voiceLiveTheme).getAsJsonObject()) == null) {
                jsonObject = new JsonObject();
            }
            C0Q8A c0q8a3 = this.w;
            if (c0q8a3 != null) {
                c0q8a3.X3("seat", jsonObject, "bg_theme", false);
            }
        }
    }

    public void release() {
        Lifecycle.State currentState;
        LifecycleRegistry lifecycleRegistry;
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FrameLayout.LayoutParams layoutParams3;
        getConfigOuterProvider().a8(hashCode(), "CommonVideoFeedPreview", "call release", true);
        this.o.clear();
        if (!getConfigInnerProvider().shouldUseNewLivePlayerLayout()) {
            InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL = getConfigOuterProvider().LJJIIJZLJL();
            if (interfaceC669630Q8gLJJIIJZLJL != null) {
                layoutParams = interfaceC669630Q8gLJJIIJZLJL.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams3.topMargin = 0;
            }
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = 0;
            }
            if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.topMargin = 0;
            }
        }
        ((LinkedHashMap) this.n).clear();
        this.f5851m = null;
        if (getConfigInnerProvider().shouldUseNewLivePlayerLayout()) {
            IInteractService.playModeParams.postValue(this.n);
        }
        if (this.A) {
            onViewHolderUnSelected();
        }
        if (C668970Q5s.LJJJJIZL()) {
            C0Q8A c0q8a = this.w;
            if (c0q8a != null) {
                c0q8a.onDestroy();
            }
            this.w = null;
            ViewModelStore viewModelStore = this.f5852t;
            if (viewModelStore != null) {
                viewModelStore.clear();
            }
            this.f5852t = null;
            LifecycleRegistry lifecycleRegistry2 = this.z;
            if (lifecycleRegistry2 != null && (currentState = lifecycleRegistry2.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.CREATED) && (lifecycleRegistry = this.z) != null) {
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            }
            this.z = null;
            this.u = null;
            this.v = null;
        }
        InterfaceC669620Q8f interfaceC669620Q8f = this.x;
        if (interfaceC669620Q8f != null) {
            interfaceC669620Q8f.unload();
        }
        InterfaceC669620Q8f interfaceC669620Q8f2 = this.y;
        if (interfaceC669620Q8f2 != null) {
            interfaceC669620Q8f2.unload();
        }
    }

    @Override // X.InterfaceC669510Q7u
    public FrameLayout.LayoutParams getKtvComponentLayoutParams() {
        int iIntValue;
        InterfaceC666280Py3 rvLayoutManager;
        Pair<Integer, Integer> pairLJIIIZ;
        int iIntValue2;
        int iLJIILLIIL;
        int i;
        InterfaceC666280Py3 rvLayoutManager2;
        Pair<Integer, Integer> pairLJIIIZ2;
        List<C0CI6> value = getConfigInnerProvider().LIZ().LJ.getValue();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(R.id.rmz));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rmz);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.d.put(Integer.valueOf(R.id.rmz), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        int i2 = this.b;
        int iLJIILLIIL2 = 0;
        if (i2 != 10) {
            if (i2 != 15) {
                switch (i2) {
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                    case 26:
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        break;
                    case 28:
                        break;
                    default:
                        C670250QAq.LIZJ(i2, R.id.wmd);
                        break;
                }
                return layoutParams;
            }
            AbstractC665900PxR abstractC665900PxR = this.j;
            if (abstractC665900PxR != null && (rvLayoutManager2 = abstractC665900PxR.getRvLayoutManager()) != null && (pairLJIIIZ2 = rvLayoutManager2.LJIIIZ(1)) != null) {
                iIntValue2 = pairLJIIIZ2.getFirst().intValue();
            } else {
                AbstractC665900PxR abstractC665900PxR2 = this.j;
                if (abstractC665900PxR2 != null) {
                    iIntValue2 = abstractC665900PxR2.H1(1, null).getFirst().intValue();
                } else {
                    iIntValue2 = 0;
                }
            }
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.h;
            if (linkWindowLayoutConfig != null) {
                iLJIILLIIL = linkWindowLayoutConfig.LJIILLIIL(measuredHeight);
            } else {
                iLJIILLIIL = 0;
            }
            int iLIZJ = iIntValue2 + iLJIILLIIL + C1621630sBy.LIZJ(4.0f);
            int i3 = this.b;
            if (i3 != 25 && i3 != 27) {
                i = 7;
            } else {
                i = 9;
            }
            List<C0CI6> list = value;
            if (list != null && list.size() >= i) {
                iLJIILLIIL2 = iLIZJ;
            }
            layoutParams.rightMargin = iLJIILLIIL2;
            return layoutParams;
        }
        AbstractC665900PxR abstractC665900PxR3 = this.j;
        if (abstractC665900PxR3 != null && (rvLayoutManager = abstractC665900PxR3.getRvLayoutManager()) != null && (pairLJIIIZ = rvLayoutManager.LJIIIZ(1)) != null) {
            iIntValue = pairLJIIIZ.getFirst().intValue();
        } else {
            AbstractC665900PxR abstractC665900PxR4 = this.j;
            if (abstractC665900PxR4 != null) {
                iIntValue = abstractC665900PxR4.H1(1, null).getFirst().intValue();
            } else {
                iIntValue = 0;
            }
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.h;
        if (linkWindowLayoutConfig2 != null) {
            iLJIILLIIL2 = linkWindowLayoutConfig2.LJIILLIIL(measuredHeight);
        }
        layoutParams.rightMargin = iIntValue + iLJIILLIIL2 + C1621630sBy.LIZJ(4.0f);
        return layoutParams;
    }

    public final void setBaseWindowView(AbstractC665900PxR abstractC665900PxR) {
        this.j = abstractC665900PxR;
    }

    public final void setDynamicWidget(C0Q8A c0q8a) {
        this.w = c0q8a;
    }

    public final void setFeedDataCenter(DataCenter dataCenter) {
        this.v = dataCenter;
    }

    public final void setLayoutConfig(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        this.h = linkWindowLayoutConfig;
    }

    public final void setMLastSeiAppData(SeiAppData seiAppData) {
        this.r = seiAppData;
    }

    public final void setMViewModelStore(ViewModelStore viewModelStore) {
        this.f5852t = viewModelStore;
    }

    public final void setViewModelProvider(ViewModelProvider viewModelProvider) {
        this.u = viewModelProvider;
    }

    public final void setWindowListHelper(FeedViewWindowListHelper feedViewWindowListHelper) {
        this.i = feedViewWindowListHelper;
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJIJIIJI(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJIL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJJJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJJJLI(JSONObject sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJLL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    public final void setConfigInnerProvider(C0Q8P c0q8p) {
        Intrinsics.checkNotNullParameter(c0q8p, "<set-?>");
        this.f = c0q8p;
    }

    public final void setConfigOuterProvider(C0Q80 c0q80) {
        Intrinsics.checkNotNullParameter(c0q80, "<set-?>");
        this.e = c0q80;
    }

    public final int LJIJJ(int i) {
        if (i == 2 && C0C5I.LIZ.getValue().booleanValue()) {
            return this.c;
        }
        return 0;
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJZ(String seiString) {
        InterfaceC314270CDm interfaceC314270CDm;
        Intrinsics.checkNotNullParameter(seiString, "seiString");
        InterfaceC669620Q8f interfaceC669620Q8f = this.y;
        if ((interfaceC669620Q8f instanceof InterfaceC314270CDm) && (interfaceC314270CDm = (InterfaceC314270CDm) interfaceC669620Q8f) != null) {
            interfaceC314270CDm.onSei(seiString, null);
        }
    }

    @Override // X.C0Q2G
    public final void LJFF(int i) {
        if (Intrinsics.areEqual(((LinkedHashMap) this.n).get("team_fight_flexible"), Boolean.TRUE) || i == 0) {
            return;
        }
        LJIIJ();
        LIZLLL();
        if (getConfigInnerProvider().shouldUseNewLivePlayerLayout()) {
            IInteractService.playModeParams.postValue(this.n);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fee91.fee36.MultiLinkCommonVideoFeedPreview", "com_bytedance_android_live_liveinteract_feedv2_feedview_MultiLinkCommonVideoFeedPreview_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LJJIFFI(LinkWindowLayoutConfig layoutConfig) {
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
        FeedViewWindowListHelper feedViewWindowListHelper = new FeedViewWindowListHelper(getConfigOuterProvider().getRoom(), layoutConfig, new C666250Py0(size + size2), getConfigInnerProvider().LIZ());
        this.i = feedViewWindowListHelper;
        feedViewWindowListHelper.LJIIZILJ(getConfigOuterProvider().getRoom());
        AbstractC665900PxR abstractC665900PxR = this.j;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.z = this.i;
        }
        C0Q8A c0q8a = this.w;
        if (c0q8a != null) {
            c0q8a.he(this.i);
        }
    }

    public final void LJJIIZI(ClientUIInfo clientUIInfo) {
        List listSorted;
        List<Integer> uiFeatureList;
        List<Integer> uiFeatureList2;
        if (!C0C5I.LIZ.getValue().booleanValue()) {
            return;
        }
        List listSorted2 = null;
        if (clientUIInfo != null && (uiFeatureList2 = clientUIInfo.getUiFeatureList()) != null) {
            listSorted = CollectionsKt___CollectionsKt.sorted(uiFeatureList2);
        } else {
            listSorted = null;
        }
        ClientUIInfo clientUIInfo2 = this.C;
        if (clientUIInfo2 != null && (uiFeatureList = clientUIInfo2.getUiFeatureList()) != null) {
            listSorted2 = CollectionsKt___CollectionsKt.sorted(uiFeatureList);
        }
        if (!Intrinsics.areEqual(listSorted, listSorted2)) {
            this.C = clientUIInfo;
            this.D = false;
            LJLILLLLZI(this.b, this.a);
            LJIIJ();
            RxBus.LIZJ().LIZ(new C670070Q9y(getConfigOuterProvider().getRoom().getId(), this.a, clientUIInfo));
        }
    }

    public final void LJJIJ(List<? extends AbstractC664820Pvh> list) {
        Path path;
        C664550PvG c664550PvG;
        int iL1;
        Path path2;
        if (!LJJII()) {
            return;
        }
        Path path3 = new Path();
        for (AbstractC664820Pvh abstractC664820Pvh : list) {
            if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c664550PvG.LJIIJ.LIZ;
                if (iLinkPlayerInfoBridge.getUser() != null && C309430Bxq.LJIJ(Integer.valueOf(iLinkPlayerInfoBridge.getLinkType()))) {
                    AbstractC665900PxR abstractC665900PxR = this.j;
                    if (abstractC665900PxR != null) {
                        iL1 = abstractC665900PxR.L1(iLinkPlayerInfoBridge.getInteractId());
                    } else {
                        iL1 = -1;
                    }
                    C666690Pyi c666690Pyi = this.k;
                    if (c666690Pyi != null) {
                        path2 = c666690Pyi.LIZ(0.0f, 0.0f, iL1);
                    } else {
                        path2 = new Path();
                    }
                    path3.addPath(path2);
                }
            }
        }
        if (this.a == 16) {
            C666690Pyi c666690Pyi2 = this.k;
            if (c666690Pyi2 != null) {
                path = c666690Pyi2.LIZ(0.0f, 0.0f, C651750Pac.LIZ(16));
            } else {
                path = new Path();
            }
            path3.addPath(path);
        }
        C0Q72 c0q72 = this.f5851m;
        if (c0q72 != null) {
            c0q72.LJII(path3);
        }
    }

    public final void LJJIJIIJIL(LinkWindowLayoutConfig newLayoutConfig) {
        int size;
        Intrinsics.checkNotNullParameter(newLayoutConfig, "newLayoutConfig");
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.h;
        AbstractC665900PxR abstractC665900PxR = this.j;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.d2(newLayoutConfig, getConfigInnerProvider().LJIJJLI(), getConfigInnerProvider().getContainerHeight());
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
        FeedViewWindowListHelper feedViewWindowListHelper = this.i;
        if (feedViewWindowListHelper != null) {
            feedViewWindowListHelper.LJIJJLI(c666250Py0, newLayoutConfig);
        }
        this.k = LJIILLIIL(newLayoutConfig, getConfigInnerProvider().LJIJJLI(), getConfigInnerProvider().getContainerHeight());
        LJJIII(linkWindowLayoutConfig, newLayoutConfig);
    }

    public final void LJJIJIL(int i) {
        boolean z;
        if (this.p != i && i >= 0 && i <= 9) {
            this.p = i;
            if (C314080CCt.LIZ.getValue().booleanValue() && C670250QAq.LJ(getConfigOuterProvider().LJJLIIIJLJLI()) && C1503405np.LIZJ()) {
                z = false;
            } else {
                z = true;
            }
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.h;
            if (linkWindowLayoutConfig != null && linkWindowLayoutConfig.LJIJJ() == 2) {
                LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.h;
                Intrinsics.checkNotNull(linkWindowLayoutConfig2);
                int iLJIJJ = linkWindowLayoutConfig2.LJIJJ();
                LinkWindowLayoutConfig linkWindowLayoutConfig3 = this.h;
                Intrinsics.checkNotNull(linkWindowLayoutConfig3);
                LJIIZILJ(iLJIJJ, z, linkWindowLayoutConfig3, new ALambdaS119S0101000_15(this, i, 7));
            }
        }
    }

    public void LJJZZIII(SeiAppData seiAppData) throws JSONException {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
        if (Lists.isEmpty(seiAppData.LJFF())) {
            return;
        }
        JSONObject jSONObject = this.q;
        C17G0 c17g0LIZIZ = seiAppData.LIZIZ();
        Integer numValueOf2 = null;
        if (c17g0LIZIZ != null) {
            numValueOf = Integer.valueOf(c17g0LIZIZ.LIZJ());
        } else {
            numValueOf = null;
        }
        jSONObject.put("width", numValueOf);
        JSONObject jSONObject2 = this.q;
        C17G0 c17g0LIZIZ2 = seiAppData.LIZIZ();
        if (c17g0LIZIZ2 != null) {
            numValueOf2 = Integer.valueOf(c17g0LIZIZ2.LIZIZ());
        }
        jSONObject2.put("height", numValueOf2);
        this.r = seiAppData;
        if (this.C == null && this.D && C0C5I.LIZ.getValue().booleanValue()) {
            this.D = false;
            JSONArray jSONArrayLJIIJJI = seiAppData.LJIIJJI();
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ui_feature_list", jSONArrayLJIIJJI);
                Object objFromJson = GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3), new TypeToken<ClientUIInfo>() { // from class: X.0Q8r
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                ALogger.d("CommonVideoFeedPreview", "onSeiAppDataUpdated, use sei ui_feature_list data: " + jSONArrayLJIIJJI);
                LJJIIZI((ClientUIInfo) objFromJson);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fee91.fee36.MultiLinkCommonVideoFeedPreview", "onSeiAppDataUpdated", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("CommonVideoFeedPreview", "parse ui_feature_list error, ", e);
            }
        }
        if (getConfigOuterProvider().S6() == 5) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Q8m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL();
                }
            });
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLIIL(Object obj, String syncKey) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
    }

    public final void LJJIII(LinkWindowLayoutConfig linkWindowLayoutConfig, LinkWindowLayoutConfig linkWindowLayoutConfig2) {
        if (linkWindowLayoutConfig != null && linkWindowLayoutConfig.LJIIJ() == linkWindowLayoutConfig2.LJIIJ() && linkWindowLayoutConfig.LJIJJ() == linkWindowLayoutConfig2.LJIJJ()) {
            return;
        }
        LJJIIJZLJL(linkWindowLayoutConfig, linkWindowLayoutConfig2);
    }

    public final void LJJIIJZLJL(LinkWindowLayoutConfig linkWindowLayoutConfig, LinkWindowLayoutConfig toLayoutConfig) {
        int iLJIIJ;
        int iLJIJJ;
        Intrinsics.checkNotNullParameter(toLayoutConfig, "toLayoutConfig");
        int iLJIIJ2 = toLayoutConfig.LJIIJ();
        int iLJIJJ2 = toLayoutConfig.LJIJJ();
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (linkWindowLayoutConfig != null) {
            iLJIIJ = linkWindowLayoutConfig.LJIIJ();
            iLJIJJ = linkWindowLayoutConfig.LJIJJ();
        } else {
            iLJIIJ = -1;
            iLJIJJ = -1;
        }
        C664430Pv4 c664430Pv4 = new C664430Pv4("linkmic", new C664440Pv5(iLJIIJ2, iLJIJJ2, iLJIIJ, iLJIJJ, listEmptyList, CollectionsKt__CollectionsKt.emptyList()), null, null, null, null, 96);
        DataCenter dataCenter = this.v;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_lick_dynamic_event_change", c664430Pv4);
        }
    }

    public void LJJI(int i, final int i2) {
        boolean z;
        List<Integer> uiFeatureList;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Pair pairLIZIZ = C311790C3y.LIZIZ(i, i2, getConfigInnerProvider().LJIJJLI(), getConfigInnerProvider().getContainerHeight());
        Triple triple = new Triple(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), "MultiLinkCommonVideoFeedPreview#initLoadLayoutConfig");
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        int iLJII = C668690Q4q.LJII(i, i2, true);
        if (C314080CCt.LIZ.getValue().booleanValue() && C670250QAq.LJ(getConfigOuterProvider().LJJLIIIJLJLI()) && C1503405np.LIZJ()) {
            z = false;
        } else {
            z = true;
        }
        int iLJIJJ = LJIJJ(this.a);
        C0CD0 layoutConfigRequestExtra = getLayoutConfigRequestExtra();
        ClientUIInfo clientUIInfo = this.C;
        if (clientUIInfo != null) {
            uiFeatureList = clientUIInfo.getUiFeatureList();
        } else {
            uiFeatureList = null;
        }
        C668690Q4q.LJIIJ(new C668770Q4y(i2, iLJII, null, z, iLJIJJ, false, layoutConfigRequestExtra, triple, uiFeatureList, Long.valueOf(getConfigOuterProvider().getRoom().getRoomId()), 4), new InterfaceC668580Q4f() { // from class: X.0Q7b
            @Override // X.InterfaceC668580Q4f
            public final void LIZ(C668770Q4y request) {
                Intrinsics.checkNotNullParameter(request, "request");
                C0Q80 configOuterProvider = this.LIZ.getConfigOuterProvider();
                int iHashCode = this.LIZ.hashCode();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call getLayoutConfigFailed, targetUILayout = ");
                sb.append(i2);
                sb.append(", trace = ");
                sb.append((Object) request.LIZJ.LIZ);
                configOuterProvider.a8(iHashCode, "CommonVideoFeedPreview", StringBuilderCache.release(sb), true);
                ToastUtil.showDebugToast("debug: 该版本暂不支持该布局，请升级到最新版本");
            }

            @Override // X.InterfaceC668580Q4f
            public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                InterfaceC669620Q8f interfaceC669620Q8fCreateConcertFeedWidget;
                String idStr;
                String ownerUserIdString;
                String idStr2;
                String ownerUserIdString2;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                C0Q80 configOuterProvider = this.LIZ.getConfigOuterProvider();
                int iHashCode = this.LIZ.hashCode();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call getLayoutConfigSuccess, spendTime = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(", targetUILayout = ");
                sb.append(i2);
                sb.append(", trace = ");
                sb.append((Object) request.LIZJ.LIZ);
                configOuterProvider.a8(iHashCode, "CommonVideoFeedPreview", StringBuilderCache.release(sb), false);
                MultiLinkCommonVideoFeedPreview multiLinkCommonVideoFeedPreview = this.LIZ;
                multiLinkCommonVideoFeedPreview.LJJIII(multiLinkCommonVideoFeedPreview.getLayoutConfig(), response.LIZ);
                MultiLinkCommonVideoFeedPreview multiLinkCommonVideoFeedPreview2 = this.LIZ;
                LinkWindowLayoutConfig linkWindowLayoutConfig = response.LIZ;
                multiLinkCommonVideoFeedPreview2.getClass();
                multiLinkCommonVideoFeedPreview2.LJJIIJ(linkWindowLayoutConfig, 0);
                InterfaceC669620Q8f interfaceC669620Q8fCreateVideoChorusFeedWidget = null;
                if (((Boolean) C668970Q5s.f2.getValue(null, C668970Q5s.LIZ[394])).booleanValue()) {
                    this.LIZ.LJJ();
                    LinkWindowLayoutConfig layoutConfig = this.LIZ.getLayoutConfig();
                    if (layoutConfig != null) {
                        this.LIZ.LJJIIJZLJL(null, layoutConfig);
                    }
                    C0Q8A dynamicWidget = this.LIZ.getDynamicWidget();
                    if (dynamicWidget != null) {
                        dynamicWidget.LIZIZ();
                    }
                    MultiLinkCommonVideoFeedPreview multiLinkCommonVideoFeedPreview3 = this.LIZ;
                    multiLinkCommonVideoFeedPreview3.getClass();
                    Lazy lazy = KtvCommonSettingHelper.LIZ;
                    String str = "";
                    if (((Boolean) KtvCommonSettingHelper.LIZ.getValue()).booleanValue() && multiLinkCommonVideoFeedPreview3.a == 63 && multiLinkCommonVideoFeedPreview3.y == null) {
                        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                        if (iKtvService != null) {
                            interfaceC669620Q8fCreateVideoChorusFeedWidget = iKtvService.createVideoChorusFeedWidget();
                        }
                        multiLinkCommonVideoFeedPreview3.y = interfaceC669620Q8fCreateVideoChorusFeedWidget;
                        if (interfaceC669620Q8fCreateVideoChorusFeedWidget != null) {
                            Context context = multiLinkCommonVideoFeedPreview3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            IRoom iRoomLJIILL = multiLinkCommonVideoFeedPreview3.LJIILL();
                            if (iRoomLJIILL == null || (idStr2 = iRoomLJIILL.getIdStr()) == null) {
                                idStr2 = "";
                            }
                            IRoom iRoomLJIILL2 = multiLinkCommonVideoFeedPreview3.LJIILL();
                            if (iRoomLJIILL2 == null || (ownerUserIdString2 = iRoomLJIILL2.getOwnerUserIdString()) == null) {
                                ownerUserIdString2 = "";
                            }
                            String enterFromMerge = multiLinkCommonVideoFeedPreview3.getConfigOuterProvider().getEnterFromMerge();
                            if (enterFromMerge == null) {
                                enterFromMerge = "";
                            }
                            interfaceC669620Q8fCreateVideoChorusFeedWidget.LIZIZ(new C648310POg(context, idStr2, ownerUserIdString2, true, true, enterFromMerge, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(multiLinkCommonVideoFeedPreview3, R.id._4dj_res_0x7f0ac538), (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(multiLinkCommonVideoFeedPreview3, R.id.qbg), (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(multiLinkCommonVideoFeedPreview3, R.id._4dh_res_0x7f0ac536)));
                        }
                        InterfaceC669620Q8f interfaceC669620Q8f = multiLinkCommonVideoFeedPreview3.y;
                        if (interfaceC669620Q8f != null) {
                            interfaceC669620Q8f.LIZ();
                        }
                    }
                    MultiLinkCommonVideoFeedPreview multiLinkCommonVideoFeedPreview4 = this.LIZ;
                    if (multiLinkCommonVideoFeedPreview4.a == 62 && multiLinkCommonVideoFeedPreview4.x == null && C313620CAz.LIZ.getValue().booleanValue()) {
                        IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
                        if (iKtvService2 != null) {
                            String enterFromMerge2 = multiLinkCommonVideoFeedPreview4.getConfigOuterProvider().getEnterFromMerge();
                            if (enterFromMerge2 == null) {
                                enterFromMerge2 = "";
                            }
                            interfaceC669620Q8fCreateConcertFeedWidget = iKtvService2.createConcertFeedWidget(enterFromMerge2);
                        } else {
                            interfaceC669620Q8fCreateConcertFeedWidget = null;
                        }
                        multiLinkCommonVideoFeedPreview4.x = interfaceC669620Q8fCreateConcertFeedWidget;
                        if (interfaceC669620Q8fCreateConcertFeedWidget != null) {
                            Context context2 = multiLinkCommonVideoFeedPreview4.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            IRoom iRoomLJIILL3 = multiLinkCommonVideoFeedPreview4.LJIILL();
                            if (iRoomLJIILL3 == null || (idStr = iRoomLJIILL3.getIdStr()) == null) {
                                idStr = "";
                            }
                            IRoom iRoomLJIILL4 = multiLinkCommonVideoFeedPreview4.LJIILL();
                            if (iRoomLJIILL4 == null || (ownerUserIdString = iRoomLJIILL4.getOwnerUserIdString()) == null) {
                                ownerUserIdString = "";
                            }
                            String enterFromMerge3 = multiLinkCommonVideoFeedPreview4.getConfigOuterProvider().getEnterFromMerge();
                            if (enterFromMerge3 != null) {
                                str = enterFromMerge3;
                            }
                            interfaceC669620Q8fCreateConcertFeedWidget.LIZIZ(new C648310POg(context2, idStr, ownerUserIdString, true, false, str, null, null, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(multiLinkCommonVideoFeedPreview4, R.id.nyt)));
                        }
                        InterfaceC669620Q8f interfaceC669620Q8f2 = multiLinkCommonVideoFeedPreview4.x;
                        if (interfaceC669620Q8f2 != null) {
                            interfaceC669620Q8f2.LIZ();
                        }
                    }
                }
            }
        });
    }

    public final void LJJIIJ(LinkWindowLayoutConfig tempLayoutConfig, int i) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(tempLayoutConfig, "tempLayoutConfig");
        C0Q80 configOuterProvider = getConfigOuterProvider();
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call realInt, uiLayout = ");
        sb.append(this.a);
        sb.append(", layoutConfig#uiLayout = ");
        sb.append(tempLayoutConfig.LJIJJ());
        sb.append(", seiStyle = ");
        sb.append(getConfigInnerProvider().LIZJ());
        boolean z = true;
        configOuterProvider.a8(iHashCode, "CommonVideoFeedPreview", StringBuilderCache.release(sb), true);
        if (getConfigInnerProvider().LIZJ() == 0 && C0C5I.LIZ.getValue().booleanValue()) {
            iLIZJ = LJIJJ(this.a);
        } else {
            iLIZJ = getConfigInnerProvider().LIZJ();
        }
        this.p = iLIZJ;
        if (C314080CCt.LIZ.getValue().booleanValue() && C670250QAq.LJ(getConfigOuterProvider().LJJLIIIJLJLI()) && C1503405np.LIZJ()) {
            z = false;
        }
        LJIIZILJ(this.a, z, tempLayoutConfig, new ALambdaS119S0101000_15(this, i, 6));
    }

    public void LJL(C0Q80 configOuterProvider, C0Q8P configInnerProvider) {
        String clientUiInfo;
        LifecycleRegistry lifecycleRegistry;
        Intrinsics.checkNotNullParameter(configOuterProvider, "configOuterProvider");
        Intrinsics.checkNotNullParameter(configInnerProvider, "configInnerProvider");
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call init: uiLayout = ");
        sb.append(this.a);
        configOuterProvider.a8(iHashCode, "CommonVideoFeedPreview", StringBuilderCache.release(sb), true);
        setConfigOuterProvider(configOuterProvider);
        setConfigInnerProvider(configInnerProvider);
        this.g = configOuterProvider.LJJLIIIJLJLI();
        ILinkerDetail linkerDetail = configOuterProvider.getRoom().getLinkerDetail();
        List<Integer> uiFeatureList = null;
        if (linkerDetail != null) {
            clientUiInfo = linkerDetail.getClientUiInfo();
        } else {
            clientUiInfo = null;
        }
        this.C = C666000Pxb.LIZ(clientUiInfo);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init, use room clientUiInfo#uiFeatureList data: ");
        ClientUIInfo clientUIInfo = this.C;
        if (clientUIInfo != null) {
            uiFeatureList = clientUIInfo.getUiFeatureList();
        }
        sb2.append(uiFeatureList);
        ALogger.d("CommonVideoFeedPreview", StringBuilderCache.release(sb2));
        RxBus.LIZJ().LIZ(new C670070Q9y(configOuterProvider.getRoom().getRoomId(), this.a, this.C));
        this.j = (AbstractC665900PxR) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.owp);
        if (C0Q6W.LLIIIZ()) {
            LJJIIZ();
        }
        if (C668970Q5s.LJJJJIZL() && (lifecycleRegistry = this.z) != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
        LJJI(this.b, this.a);
        this.o.add(RxUtilKt.LJ(getConfigInnerProvider().LIZ().LIZLLL).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 145), 75)));
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLILLLLZI(int i, int i2) {
        boolean z;
        List<Integer> uiFeatureList;
        this.b = i;
        this.a = i2;
        Pair pairLIZIZ = C311790C3y.LIZIZ(i, i2, getConfigInnerProvider().LJIJJLI(), getConfigInnerProvider().getContainerHeight());
        Triple triple = new Triple(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), "MultiLinkCommonVideoFeedPreview#updateSeiVerAndUILayout");
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        int iLJII = C668690Q4q.LJII(i, i2, true);
        if (C314080CCt.LIZ.getValue().booleanValue() && C670250QAq.LJ(getConfigOuterProvider().LJJLIIIJLJLI()) && C1503405np.LIZJ()) {
            z = false;
        } else {
            z = true;
        }
        int iLJIJJ = LJIJJ(i2);
        C0CD0 layoutConfigRequestExtra = getLayoutConfigRequestExtra();
        ClientUIInfo clientUIInfo = this.C;
        if (clientUIInfo != null) {
            uiFeatureList = clientUIInfo.getUiFeatureList();
        } else {
            uiFeatureList = null;
        }
        C668690Q4q.LJIIJ(new C668770Q4y(i2, iLJII, null, z, iLJIJJ, false, layoutConfigRequestExtra, triple, uiFeatureList, Long.valueOf(getConfigOuterProvider().getRoom().getRoomId()), 4), new InterfaceC668580Q4f() { // from class: X.0Q8O
            @Override // X.InterfaceC668580Q4f
            public final void LIZ(C668770Q4y request) {
                Intrinsics.checkNotNullParameter(request, "request");
                ToastUtil.showDebugToast("debug: 该版本暂不支持该布局，请升级到最新版本");
            }

            @Override // X.InterfaceC668580Q4f
            public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                this.LIZ.LJJIJIIJIL(response.LIZ);
            }
        });
    }

    public void updateViewInLiveBg(String str, JsonObject jsonObject, C0C3W c0c3w) {
        C0Q3Q.LIZ(str, jsonObject, (C645510PDm) c0c3w);
    }

    public final void LJIJJLI(LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        this.k = LJIILLIIL(linkWindowLayoutConfig, i, i2);
        FeedViewWindowListHelper feedViewWindowListHelper = this.i;
        if (feedViewWindowListHelper != null && (behaviorSubject = feedViewWindowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
            LJJIJ(value);
        }
    }

    public final C666690Pyi LJIILLIIL(LinkWindowLayoutConfig layoutConfig, int i, int i2) {
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        layoutConfig.LJIIZILJ(i2);
        layoutConfig.LJIJ(((Number) C311790C3y.LIZIZ(layoutConfig.LJIILIIL(), layoutConfig.LJIJJ(), i, i2).getFirst()).intValue(), i2);
        return C666700Pyj.LIZ(i, i2, layoutConfig);
    }

    public final void LJJIJL(LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        Pair pairLIZIZ = C311790C3y.LIZIZ(linkWindowLayoutConfig.LJIILIIL(), linkWindowLayoutConfig.LJIJJ(), i, i2);
        Triple triple = new Triple(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), "MultiLinkCommonVideoFeedPreview#updateLayoutConfigResultIfNeed");
        Pair<Integer, Integer> livePlayerVideoSize = getLivePlayerVideoSize();
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        linkWindowLayoutConfig.LJIILL = C668690Q4q.LIZ(linkWindowLayoutConfig, triple, livePlayerVideoSize);
    }

    public final void LJIILJJIL(final LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        LinkMicRecyclerView recyclerView;
        Pair pairLIZIZ = C311790C3y.LIZIZ(linkWindowLayoutConfig.LJIILIIL(), linkWindowLayoutConfig.LJIJJ(), i, i2);
        final int iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
        final int iIntValue2 = ((Number) pairLIZIZ.getSecond()).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonMultiLinkFeedView# call adjustUIForXScreen, layoutConfig[uiLayout = ");
        sb.append(linkWindowLayoutConfig.LJIJJ());
        sb.append(", seiVersion = ");
        sb.append(linkWindowLayoutConfig.LJIILIIL());
        sb.append("] containerSize[");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append("], adjustSize[");
        sb.append(iIntValue);
        sb.append(", ");
        sb.append(iIntValue2);
        sb.append(']');
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        LJJIJL(linkWindowLayoutConfig, i, i2);
        AbstractC665900PxR abstractC665900PxR = this.j;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.h2(linkWindowLayoutConfig, iIntValue, iIntValue2);
        }
        AbstractC665900PxR abstractC665900PxR2 = this.j;
        if (abstractC665900PxR2 != null) {
            abstractC665900PxR2.d2(linkWindowLayoutConfig, iIntValue, iIntValue2);
        }
        AbstractC665900PxR abstractC665900PxR3 = this.j;
        if (abstractC665900PxR3 != null && (recyclerView = abstractC665900PxR3.getRecyclerView()) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Q8c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIJJLI(linkWindowLayoutConfig, iIntValue, iIntValue2);
                }
            });
        } else {
            LJIJJLI(linkWindowLayoutConfig, iIntValue, iIntValue2);
        }
        InterfaceC669620Q8f interfaceC669620Q8f = this.y;
        if (interfaceC669620Q8f != null) {
            interfaceC669620Q8f.LIZLLL();
        }
    }

    public final Pair<Integer, Integer> LJIJ(int i, int i2, int i3, int i4) {
        return C311790C3y.LIZIZ(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkCommonVideoFeedPreview(Context context, int i, int i2, int i3) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.o = new CompositeDisposable();
        this.q = new JSONObject();
        this.D = true;
        C0C3V.LIZ.LIZ(hashCode(), this.b);
        VerticalNitaInflate.LIZ(R.layout.__res_0x7f0d382e, context, this, "CommonMultiLinkFeedView_container", true);
    }

    public final void LJIIZILJ(int i, boolean z, LinkWindowLayoutConfig linkWindowLayoutConfig, final Function1<? super LinkWindowLayoutConfig, Unit> function1) {
        if (i == 2) {
            Pair pairLIZIZ = C311790C3y.LIZIZ(linkWindowLayoutConfig.LJIILIIL(), linkWindowLayoutConfig.LJIJJ(), getConfigInnerProvider().LJIJJLI(), getConfigInnerProvider().getContainerHeight());
            C670840QCx c670840QCx = C668690Q4q.LIZ;
            int i2 = this.p;
            C0Q5E c0q5e = new C0Q5E() { // from class: X.0Q8R
                @Override // X.C0Q5E
                public final void onFailed() {
                }

                @Override // X.C0Q5E
                public final void LIZ(LinkWindowLayoutConfig layoutConfigV1) {
                    Intrinsics.checkNotNullParameter(layoutConfigV1, "layoutConfigV1");
                    function1.invoke(layoutConfigV1);
                }
            };
            C0CD0 layoutConfigRequestExtra = getLayoutConfigRequestExtra();
            Object first = pairLIZIZ.getFirst();
            Object second = pairLIZIZ.getSecond();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiLinkCommonVideoFeedPreview#getDynamicEqualLayoutConfig, with windowCount = ");
            sb.append(this.p);
            Triple triple = new Triple(first, second, StringBuilderCache.release(sb));
            C668690Q4q.LJFF(i2, c0q5e, layoutConfigRequestExtra, this.C, Long.valueOf(getConfigOuterProvider().getRoom().getRoomId()), getLivePlayerVideoSize(), triple, z);
            return;
        }
        function1.invoke(linkWindowLayoutConfig);
    }
}
