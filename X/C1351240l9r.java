package X;

import Y.ACListenerS49S0100000_12;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS63S0100000_26;
import Y.ACListenerS66S0100000_29;
import Y.ACallableS5S0000100_13;
import Y.ADListenerS713S0100000_29;
import Y.ATListenerS632S0100000_26;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.android.ec.host.api.player.ECVideoPlayState;
import com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.ug.VideoCutDiversionTraceUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.common.FamiliarFeedServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.continueplay.DetailRebuildContinueService;
import com.ss.android.ugc.aweme.detail.experiment.DetailRebuildOptAB;
import com.ss.android.ugc.aweme.detail.experiment.DetailRebuildOptScene;
import com.ss.android.ugc.aweme.detail.extensions.DetailBaseDeleteAb;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.enterprise.settings.EnterpriseAnchorRangeSetting;
import com.ss.android.ugc.aweme.experiment.DetailPageFragmentGetCurrentAwemeSetting;
import com.ss.android.ugc.aweme.experiment.VideoDetailNitaPreloadV4;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelCleanModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchHubbleVideoDetailSearchIconBlacklist;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarSetting;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0l9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1351240l9r extends CommonPageFragment implements InterfaceC928370a9o, InterfaceC1968107ga, InterfaceC546050LMy, InterfaceC1964307fy, InterfaceC21013084y<Aweme>, InterfaceC21617819cD, InterfaceC2396681IlD, InterfaceC1688750twE, Observer<C09BC>, InterfaceC1853410yDo, InterfaceC1079350e5K {
    public static final /* synthetic */ int S = 0;
    public C1681980tlJ C;
    public C1681980tlJ D;

    /* renamed from: O, reason: collision with root package name */
    public C0LNK f3258O;
    public AnimatorSet Q;
    public DmtStatusView c;
    public DisLikeAwemeLayout d;
    public View e;
    public ViewStub f;
    public View g;
    public ImageView h;
    public View j;
    public LoadMoreFrameLayout k;
    public FeedSwipeRefreshLayout l;

    /* renamed from: m, reason: collision with root package name */
    public View f3259m;
    public View n;
    public View o;
    public View p;
    public C0LMC u;
    public InterfaceC1296730jjw w;
    public boolean x;
    public FeedParam q = new FeedParam();
    public long r = 0;
    public boolean s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3260t = false;
    public boolean v = true;
    public int y = 0;
    public boolean z = false;
    public boolean A = false;
    public InterfaceC1351250l9s B = null;
    public boolean E = false;
    public int F = -1;
    public ECVideoPlayState G = null;
    public C1221050hls H = null;
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public final ViewTreeObserverOnDrawListenerC556240Lkx f3257J = new ViewTreeObserver.OnDrawListener() { // from class: X.0Lkx
        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            TimonTransmit.android_view_View_post(this.a.u.getViewPager(), new Runnable() { // from class: X.0Lkw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (C556250Lky.LIZ > 0) {
                        Task.callInBackground(new ACallableS5S0000100_13(System.currentTimeMillis() - C556250Lky.LIZ, 1));
                        C556250Lky.LIZ = 0L;
                    }
                }
            });
        }
    };
    public final ACListenerS49S0100000_12 K = new ACListenerS49S0100000_12(this, 16);
    public final ACListenerS63S0100000_26 L = new ACListenerS63S0100000_26(this, 3);
    public final ATListenerS632S0100000_26 M = new ATListenerS632S0100000_26(this, 1);
    public final ACListenerS66S0100000_29 N = new ACListenerS66S0100000_29(this, 16);
    public final C1351400lA7 P = new C1289640jYV() { // from class: X.0lA7
        public int LIZ;

        @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
        public final void onStop(String type) {
            int i;
            Intrinsics.checkNotNullParameter(type, "type");
            VerticalViewPager viewPager = this.LIZIZ.u.getViewPager();
            InterfaceC202373140i adapter = this.LIZIZ.u.getAdapter();
            if (viewPager != null && adapter != null) {
                int currentItem = viewPager.getCurrentItem();
                C1289590jYQ.LIZ(type, 0, currentItem, adapter.getItem(currentItem));
                if (currentItem > this.LIZ) {
                    i = currentItem + 1;
                } else {
                    i = currentItem - 1;
                }
                C1289590jYQ.LIZ(type, 1, i, adapter.getItem(i));
            }
        }

        @Override // X.C1289640jYV, com.ss.android.ugc.aweme.utils.IFpsMonitorListener
        public final void onStart(String type) {
            String eventType;
            Intrinsics.checkNotNullParameter(type, "type");
            VerticalViewPager viewPager = this.LIZIZ.u.getViewPager();
            InterfaceC202373140i adapter = this.LIZIZ.u.getAdapter();
            if (viewPager != null && adapter != null) {
                int currentItem = viewPager.getCurrentItem();
                this.LIZ = currentItem;
                C1289590jYQ.LIZ(type, -1, this.LIZ, adapter.getItem(currentItem));
                FpsMonitorFactory.Companion.getClass();
                FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("detail_page");
                if (fpsMonitorLIZ != null) {
                    if (this.LIZIZ.q.getEventType() != null) {
                        eventType = this.LIZIZ.q.getEventType();
                    } else {
                        eventType = "";
                    }
                    fpsMonitorLIZ.putExtra("video_scene", eventType);
                }
            }
        }
    };
    public boolean R = true;

    @Override // X.InterfaceC928370a9o
    public final /* synthetic */ void Cc() {
    }

    public String NV(String str) {
        return str;
    }

    @Override // X.InterfaceC1964307fy
    public final C083V Q7(DeleteParams deleteParams) {
        return null;
    }

    public void UV() {
    }

    public boolean fW() {
        return true;
    }

    public String getEnterFrom() {
        return "video_detail";
    }

    @Override // X.InterfaceC1853410yDo
    public final Fragment getFragmentByName(String str) {
        return null;
    }

    @Override // X.InterfaceC21617819cD
    public final /* synthetic */ String getPlayListId() {
        return "";
    }

    @Override // X.InterfaceC21617819cD
    public final /* synthetic */ String getPlayListIdKey() {
        return "";
    }

    @Override // X.InterfaceC21617819cD
    public final /* synthetic */ String getPlayListType() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/ui/DetailPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DetailPageFragment";
    }

    @Override // X.InterfaceC1853410yDo
    public final String getTetrisPageName() {
        return "page_feed";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1688750twE
    public final DmtStatusView getStatusView() {
        return this.c;
    }

    @Override // X.InterfaceC1688750twE
    public final IBaseListFragmentPanel r2() {
        return this.u;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0895 A[Catch: Exception -> 0x08ed, TRY_ENTER, TryCatch #1 {Exception -> 0x08ed, blocks: (B:245:0x088d, B:248:0x0895, B:249:0x089d, B:251:0x08a3, B:253:0x08a9, B:254:0x08b5, B:256:0x08bb, B:258:0x08c1, B:259:0x08c5, B:261:0x08cb, B:263:0x08da), top: B:283:0x088d }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x08cb A[Catch: Exception -> 0x08ed, TryCatch #1 {Exception -> 0x08ed, blocks: (B:245:0x088d, B:248:0x0895, B:249:0x089d, B:251:0x08a3, B:253:0x08a9, B:254:0x08b5, B:256:0x08bb, B:258:0x08c1, B:259:0x08c5, B:261:0x08cb, B:263:0x08da), top: B:283:0x088d }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x092e  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 2461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1351240l9r.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public HashMap JV() {
        return new HashMap();
    }

    public LifecycleOwner MV() {
        return getActivity();
    }

    public final Aweme getAweme() {
        return this.u.getAweme();
    }

    public final String getFrom() {
        return this.q.getFrom();
    }

    @Override // X.InterfaceC928370a9o
    public void onLoadMore() {
        aW(4);
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(C1351240l9r.class, "a1128.b7947", true);
    }

    private boolean gW() {
        return KV().LJJJLIIL();
    }

    public DmtStatusView AV() {
        return new DmtStatusView(getContext());
    }

    public final int IV() {
        C0LMC c0lmc = this.u;
        if (c0lmc != null) {
            return c0lmc.getCurrentIndex();
        }
        return 0;
    }

    public final C1221050hls OV() {
        if (this.H == null) {
            this.H = new C1221050hls();
        }
        return this.H;
    }

    @Override // X.InterfaceC2396681IlD
    public final View TL() {
        C0LMC c0lmc = this.u;
        if (c0lmc != null) {
            return c0lmc.getPlayButton();
        }
        return null;
    }

    @Override // X.InterfaceC21617819cD
    public final String getLastUserId() {
        return C16EO.LJJIJIL(getCurrentAweme());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.s = true;
        this.r = SystemClock.elapsedRealtime();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.s = false;
        if (this.A) {
            WV();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        BV();
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, this.u);
        return sparseArrayRegisterComponents;
    }

    public final void BV() {
        if (this.u == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                initArguments(arguments);
            } else {
                this.q.setEventType("");
            }
            this.u = xV();
        }
    }

    public final boolean RV() {
        if (getArguments() == null || !getArguments().getBoolean("hide_top_bar", false)) {
            return false;
        }
        return true;
    }

    public final boolean TV() {
        FeedParam feedParam = this.q;
        if (feedParam != null) {
            return TextUtils.equals(feedParam.getNearbyInnerPageSearchType(), "from_nearby_inner_page");
        }
        return false;
    }

    public void dW() {
        this.c.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getActivity()));
        this.c.setBackgroundColor(0);
    }

    public final C0LNK KV() {
        if (this.f3258O == null) {
            C0LNK c0lnk = (C0LNK) C551480LdH.LIZIZ(this, "DetailActivityExtHelper");
            this.f3258O = c0lnk;
            if (c0lnk == null && getActivity() != null) {
                this.f3258O = (C0LNK) C551480LdH.LIZJ(getActivity(), "DetailActivityExtHelper");
            }
        }
        return this.f3258O;
    }

    public final Aweme getCurrentAweme() {
        Lazy lazy = DetailPageFragmentGetCurrentAwemeSetting.LIZ;
        if (!((Boolean) DetailPageFragmentGetCurrentAwemeSetting.LIZ.getValue()).booleanValue()) {
            return C2002107m4.al1(getActivity());
        }
        try {
            return C2002107m4.al1(getActivity());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det1", "gcuaw", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getContext() != null) {
            int iHashCode = getContext().hashCode();
            String eventType = this.q.getEventType();
            if (iHashCode == C1289590jYQ.LJIILLIIL && C1289590jYQ.LJIIZILJ) {
                FpsMonitorFactory.Companion.getClass();
                FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("activity_switch");
                if (fpsMonitorLIZ != null) {
                    fpsMonitorLIZ.LIZ(eventType, "to_event_type");
                }
            }
        }
    }

    private String HV() {
        try {
            String strOptString = new JSONObject(this.q.getTracker()).optString("ecom_scene_id");
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.addAll(Arrays.asList(strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
                arrayList.remove("1002");
            }
            arrayList.add("1002");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < arrayList.size(); i++) {
                sb.append((String) arrayList.get(i));
                if (i < arrayList.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det1", "geecsceidifexi2", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.InterfaceC1968107ga
    public final boolean VE() {
        if (!gW()) {
            InterfaceC1351250l9s interfaceC1351250l9s = this.B;
            if (interfaceC1351250l9s == null || interfaceC1351250l9s.isLoading() || this.B.cannotLoadMore()) {
                return false;
            }
            InterfaceC1351250l9s interfaceC1351250l9s2 = this.B;
            if (interfaceC1351250l9s2 instanceof InterfaceC1351280l9v) {
                ((InterfaceC1351280l9v) interfaceC1351250l9s2).setPreLoad(true);
            } else {
                this.u.f1650t = true;
            }
        } else {
            if (KV().LJIJJLI(7) || !KV().hasMore()) {
                return false;
            }
            this.u.f1650t = true;
        }
        return aW(7);
    }

    public void YV() {
        String aid;
        String authorUid;
        String string;
        if (VideoCutDiversionTraceUtil.isBackToMiddlePage()) {
            VideoCutDiversionTraceUtil.needContinueRecodeOnExitMiddlePage();
            return;
        }
        String str = VideoCutDiversionTraceUtil.EXIT_TYPE_EXIT;
        if (getCurrentAweme() == null) {
            aid = "";
        } else {
            aid = getCurrentAweme().getAid();
        }
        if (getCurrentAweme() == null) {
            authorUid = "";
        } else {
            authorUid = getCurrentAweme().getAuthorUid();
        }
        if (getCurrentAweme() == null) {
            string = "";
        } else {
            string = getCurrentAweme().getTemplateInfoId().toString();
        }
        VideoCutDiversionTraceUtil.endRecodeOnExitMiddlePage(str, "", aid, authorUid, string);
    }

    public final void eW() {
        ACListenerS50S0100000_13 aCListenerS50S0100000_13 = new ACListenerS50S0100000_13(this, 82);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS50S0100000_13);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getActivity());
        builder2.title(R.string.__res_0x7f1150e1);
        builder2.desc(R.string.__res_0x7f115412);
        builder2.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS50S0100000_13);
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        DmtStatusView dmtStatusView = this.c;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        this.c.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextReverse));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ECVideoPlayState eCVideoPlayState;
        super.onDestroyView();
        if (this.u.getViewPager() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(this.u.getViewPager().getViewTreeObserver(), this.f3257J);
        }
        this.u.onDestroyView();
        InterfaceC1351250l9s interfaceC1351250l9s = this.B;
        if (interfaceC1351250l9s != null) {
            interfaceC1351250l9s.unInit();
        }
        if (gW()) {
            KV().LJJIJL();
        }
        int i = C20048913Pw.LIZ;
        IVideoPlayStateUpdateService iVideoPlayStateUpdateService = (IVideoPlayStateUpdateService) ECSdk.INSTANCE.getService(IVideoPlayStateUpdateService.class);
        if (iVideoPlayStateUpdateService != null && (eCVideoPlayState = this.G) != null) {
            iVideoPlayStateUpdateService.updateVideoPlayState(eCVideoPlayState);
        }
    }

    public final boolean wV() {
        if (!gW()) {
            InterfaceC1351250l9s interfaceC1351250l9s = this.B;
            if (interfaceC1351250l9s == null || interfaceC1351250l9s.isLoading() || this.B.cannotLoadLatest() || !fW()) {
                return false;
            }
            InterfaceC1351250l9s interfaceC1351250l9s2 = this.B;
            if (!(interfaceC1351250l9s2 instanceof InterfaceC1351320l9z)) {
                return false;
            }
            if (interfaceC1351250l9s2 instanceof InterfaceC1351280l9v) {
                ((InterfaceC1351280l9v) interfaceC1351250l9s2).setPreLoad(true);
            } else {
                this.u.f1650t = true;
            }
        } else {
            if (KV().LJIJJLI(2) || !KV().LIZJ()) {
                return false;
            }
            this.u.f1650t = true;
        }
        return aW(2);
    }

    public final void WV() {
        String str;
        if (!"challenge".equals(this.q.getEventType()) && !"general_search".equals(this.q.getEventType())) {
            return;
        }
        String structureEnterMethod = this.q.getStructureEnterMethod();
        if (structureEnterMethod == null || structureEnterMethod.isEmpty()) {
            structureEnterMethod = "default";
        }
        if ("challenge".equals(this.q.getEventType())) {
            str = MiPushMessage.KEY_TOPIC;
        } else if ("comment_named_entity".equals(structureEnterMethod)) {
            str = "entity_word";
        } else {
            str = "";
        }
        if (str.isEmpty()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.q.getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_method", structureEnterMethod);
        eventMapBuilderNewBuilder.appendParam("previous_page", this.q.getEventType());
        eventMapBuilderNewBuilder.appendParam("duration", SystemClock.elapsedRealtime() - this.r);
        eventMapBuilderNewBuilder.appendParam("function_modules", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("structure_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "mocStructureStayTime", "()V", "0");
    }

    public void back() {
        AwemeRawAd awemeRawAdLIZIZ;
        Boolean boolValueOf;
        boolean z;
        if (KV().LJJII(true)) {
            return;
        }
        C0LMC c0lmc = this.u;
        C0LML c0lml = c0lmc.s;
        if (c0lml != null) {
            c0lml.hideIme();
        }
        if (c0lmc.LLLFFI()) {
            c0lmc.r.f9334m.hideIme();
        }
        XV();
        if (this.q.isShowVideoRank()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_video_leaderboard");
            eventMapBuilderNewBuilder.appendParam("previous_page", this.q.getEventType());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("back", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "back", "()V", "0");
        }
        Aweme aweme = getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            List<AdLynxContainerModel> adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
            if (adLynxContainerModel != null) {
                if ((adLynxContainerModel instanceof Collection) && adLynxContainerModel.isEmpty()) {
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    Iterator<T> it = adLynxContainerModel.iterator();
                    while (it.hasNext()) {
                        if (((AdLynxContainerModel) it.next()).getLynxRawData() != null) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                }
            } else {
                boolValueOf = null;
            }
            if (awemeRawAdLIZIZ.getAdStyleType() == 10 || awemeRawAdLIZIZ.getAdStyleType() == 26) {
                if ((awemeRawAdLIZIZ.getLynxRawData() != null || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) && getAweme() != null && AwemeRawAdExtensions.LIZIZ(getAweme()) != null) {
                    C19818012Zb.LIZ(AwemeRawAdExtensions.LIZIZ(getAweme()), "draw_ad", "back").LJIIIZ();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        PlayProgressStruct playProgressStruct;
        super.onDestroy();
        String eventType = this.q.getEventType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("详情页 onDestroy，eventType=");
        sb.append(eventType);
        CrashlyticsWrapper.log(4, "DetailPageFragment", StringBuilderCache.release(sb));
        DetailRebuildContinueService.LIZ = null;
        String[] strArr = DetailRebuildOptScene.LIZ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (DetailRebuildOptAB.LIZ() && ArraysKt___ArraysKt.contains((String[]) DetailRebuildOptScene.LIZIZ.getValue(), eventType)) {
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isFinishing()) {
                if (!gW()) {
                    InterfaceC1351250l9s interfaceC1351250l9s = this.B;
                    if (interfaceC1351250l9s != null) {
                        Object viewModel = interfaceC1351250l9s.getViewModel();
                        if (viewModel instanceof AbstractC1023460cdB) {
                            C562600LvD.LIZIZ = Pair.create(this.I, viewModel);
                        } else {
                            C562600LvD.LIZIZ = null;
                        }
                    } else {
                        C562600LvD.LIZIZ = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("详情页被后台销毁，非正常关闭，eventType=");
                    sb2.append(eventType);
                    sb2.append("，model=");
                    sb2.append(C562600LvD.LIZ(this.I));
                    sb2.append("，UUID=");
                    sb2.append(this.I);
                    CrashlyticsWrapper.log(4, "DetailPageFragment", StringBuilderCache.release(sb2));
                    return;
                }
                Aweme aweme = getAweme();
                if (aweme != null && (playProgressStruct = aweme.playProgress) != null) {
                    long j = playProgressStruct.playProgress;
                    String aid = aweme.getAid();
                    if (aid != null && j >= 0) {
                        DetailRebuildContinueService.LIZ = new C813602zr(aid, j);
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("详情页被后台销毁，非正常关闭，eventType=");
                sb3.append(this.q.getEventType());
                CrashlyticsWrapper.log(4, "DetailPageFragment", StringBuilderCache.release(sb3));
                return;
            }
            C562600LvD.LIZIZ = null;
            String uuid = this.I;
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            C410150Fvu.LIZ.put(uuid, CollectionsKt__CollectionsKt.emptyList());
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("详情页正常关闭，eventType=");
            sb4.append(eventType);
            CrashlyticsWrapper.log(4, "DetailPageFragment", StringBuilderCache.release(sb4));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        if (r4.containsKey(com.bytedance.memoryx.StringBuilderCache.release(r1)) != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void PV() {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1351240l9r.PV():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void XV() {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1351240l9r.XV():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01d5, code lost:
    
        if (r10.equals("music_similar_music") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01df, code lost:
    
        if (r10.equals("prop_as_templage_page") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0211, code lost:
    
        if (r10.equals("flash_mob_detail_fullscreen") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0219, code lost:
    
        if (r10.equals("h5_aigc_activity") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0223, code lost:
    
        if (r10.equals("single_song") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x028d, code lost:
    
        if (r13.LJIILIIL(r6) == false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x028f, code lost:
    
        r1 = r13.LJIIJ(r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0295, code lost:
    
        if ((r1 instanceof X.C0LMC) == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0297, code lost:
    
        r1 = (X.C0LMC) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0299, code lost:
    
        if (r1 != null) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02a0, code lost:
    
        return new X.C0LMC(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02a7, code lost:
    
        if (com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE.LJII() == false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02af, code lost:
    
        if (X.C1BTL.LIZIZ.LJ() == false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02b6, code lost:
    
        return new X.C1671060tTh(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02b7, code lost:
    
        r1 = r7.logExtra;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "logExtra");
        r1.put("chat_type", r6.getString("extra_key_im_chat_type", ""));
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02c8, code lost:
    
        return new X.C0LMC(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02cd, code lost:
    
        return X.C1337760ko7.LIZ(r7, r6, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02ce, code lost:
    
        r1 = r7.logExtra;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02d0, code lost:
    
        if (r1 == null) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02d2, code lost:
    
        r1 = r1.get("activity_mob_json");
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02da, code lost:
    
        r1 = X.C1338160kol.LIZIZ.LJ(r7, r1);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel");
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02e5, code lost:
    
        return (X.C0LMC) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02e6, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02ec, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r10, "prop_card") != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02f2, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r10, "h5_aigc_activity") == false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02f4, code lost:
    
        r6.putString("enter_from", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02f7, code lost:
    
        r1 = r6.getSerializable("feed_data_sticker_model");
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02ff, code lost:
    
        if ((r1 instanceof java.util.List) == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0301, code lost:
    
        r1 = (java.util.List) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0303, code lost:
    
        if (r1 == null) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0305, code lost:
    
        r0 = (com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean) kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x030b, code lost:
    
        if (r0 == null) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x030d, code lost:
    
        r2 = r0.extra;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0313, code lost:
    
        if (android.text.TextUtils.isEmpty(r2) != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x031b, code lost:
    
        if (android.text.TextUtils.equals(r2, "{}") != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0328, code lost:
    
        if (new org.json.JSONObject(r2).optBoolean("isAI", false) == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0336, code lost:
    
        if (com.ss.android.ugc.aweme.AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable() == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0338, code lost:
    
        r1 = com.ss.android.ugc.aweme.ToolsDetailServiceImpl.LJJIJIIJI().LJI(r6);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel");
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0345, code lost:
    
        return (X.C0LMC) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0346, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0347, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.de.ui.det35", "isexhafie", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0360, code lost:
    
        r1 = r7.getMusicFeedEnterFrom();
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0364, code lost:
    
        if (r1 == null) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x036a, code lost:
    
        switch(r1.hashCode()) {
            case -1349359874: goto L218;
            case -780419208: goto L214;
            case 958212782: goto L210;
            case 2031299448: goto L204;
            default: goto L202;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x036d, code lost:
    
        r1 = X.C1337670kny.LIZIZ.LIZJ(r7, r6);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel");
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0378, code lost:
    
        return (X.C0LMC) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x037f, code lost:
    
        if (r1.equals("mv_try_feed") == false) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0389, code lost:
    
        if (com.ss.android.ugc.aweme.ToolsDetailServiceImpl.LJJIJIIJI().LJIJJ() == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x038b, code lost:
    
        r1 = com.ss.android.ugc.aweme.ToolsDetailServiceImpl.LJJIJIIJI().LJIILL(r6);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel");
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0398, code lost:
    
        return (X.C0LMC) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x039f, code lost:
    
        if (r1.equals("jianying_mv_try_feed") == false) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x03a6, code lost:
    
        return new X.C0LMC(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x03ad, code lost:
    
        if (r1.equals("music_feed") == false) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03b3, code lost:
    
        return X.C1337760ko7.LIZ(r7, r6, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x03ba, code lost:
    
        if (r1.equals("prop_try_feed") == false) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x03bc, code lost:
    
        r1 = com.ss.android.ugc.aweme.ToolsDetailServiceImpl.LJJIJIIJI().LJI(r6);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel");
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03c9, code lost:
    
        return (X.C0LMC) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x03cf, code lost:
    
        return new X.C0LMC(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0115, code lost:
    
        if (r10.equals("video_shoot_page") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0150, code lost:
    
        if (r10.equals("diary_prop_shoot") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0159, code lost:
    
        if (r10.equals("search_result") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0178, code lost:
    
        if (r10.equals("flash_mob_detail") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0181, code lost:
    
        if (r10.equals("general_search") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x018b, code lost:
    
        if (r10.equals("single_song_loadmore_feed") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a3, code lost:
    
        if (r10.equals("prop_page") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01ab, code lost:
    
        if (r10.equals("prop_card") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b5, code lost:
    
        if (r10.equals("music_card") == false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C0LMC xV() {
        /*
            Method dump skipped, instructions count: 1128
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1351240l9r.xV():X.0LMC");
    }

    @Override // X.InterfaceC1968107ga
    public final boolean Bq(InterfaceC1021000cZD interfaceC1021000cZD) {
        return VE();
    }

    @Override // X.InterfaceC1688750twE
    public final void xq(InterfaceC1700900uFp interfaceC1700900uFp) {
        this.k.LIZ(interfaceC1700900uFp);
    }

    @Override // X.InterfaceC1964307fy
    public final boolean PU(Aweme aweme) {
        return deleteItem(aweme.getAid());
    }

    @Subscribe
    public void onFeedFetchEvent(C1351430lAA c1351430lAA) {
        if (TextUtils.equals(c1351430lAA.LIZ, "from_cell_recommend")) {
            aW(4);
        }
    }

    public void EV(boolean z) {
        DisLikeAwemeLayout disLikeAwemeLayout = this.d;
        if (disLikeAwemeLayout == null) {
            return;
        }
        disLikeAwemeLayout.LIZ();
        this.d.setInDislikeMode(false);
        FV(z);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        KV().iU(this);
        BV();
        KV().Vm0(this.u);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.I = UUID.randomUUID().toString();
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, "a1128.b7947", this.q.getSourceBtmToken());
    }

    @Subscribe
    public void onEventBulletScreen(C1353540lDZ c1353540lDZ) {
        if (C19452010wl.LIZIZ.LIZLLL().LJ()) {
            ((C1348190l4w) ViewModelProviders.of(this).get(C1348190l4w.class)).a.postValue(c1353540lDZ);
        }
    }

    @Subscribe
    public void onMobEnterFromEvent(C1351600lAR c1351600lAR) {
        if (c1351600lAR != null && this.w != null && getActivity() != null) {
            C21626919dg.Yk1(getActivity()).Zk1(c1351600lAR.LIZ);
        }
    }

    @Subscribe
    public void onMobRequestIdEvent(C1968607gf c1968607gf) {
        if (c1968607gf != null && this.w != null && getActivity() != null) {
            C21626919dg.Yk1(getActivity()).h = c1968607gf.LIZ;
        }
    }

    @Subscribe
    public void onScrollToDetailEvent(C1404830mYI c1404830mYI) {
        if (c1404830mYI != null && this.w != null && getActivity() != null) {
            C21626919dg.Yk1(getActivity()).Zk1(c1404830mYI.LIZ);
        }
    }

    public void GV(boolean z) {
        String aid;
        if (getCurrentAweme() != null) {
            aid = getCurrentAweme().getAid();
        } else {
            aid = null;
        }
        this.G = new ECVideoPlayState(C1690670tzK.LJII().isPlaying(), C1690670tzK.LJII().getCurrentPosition(), aid);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InsertResult Ja(InsertParam<Aweme> insertParam) {
        boolean zSV;
        InsertResult insertResult = new InsertResult();
        List<Aweme> list = insertParam.toInsertList;
        int i = insertParam.position;
        if (list == null) {
            insertResult.LIZ = 1;
            return insertResult;
        }
        if (!gW()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertItemWithResult failure");
            sb.append(getEnterFrom());
            ALog.i("DetailPageFragment", StringBuilderCache.release(sb));
            zSV = 0;
        } else {
            zSV = SV(i, "", list);
        }
        insertResult.LIZ = !zSV;
        return insertResult;
    }

    public void LLZZLLIL(InsertParam<Aweme> insertParam) {
        List<Aweme> list = insertParam.toInsertList;
        int i = insertParam.position;
        if (list == null) {
            return;
        }
        if (!gW()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertItem failure");
            sb.append(getEnterFrom());
            ALog.i("DetailPageFragment", StringBuilderCache.release(sb));
            return;
        }
        SV(i, "", list);
    }

    @Override // X.InterfaceC1964307fy
    public final C083V N6(String str) {
        boolean zLJJJJLL;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C083V c083v = new C083V();
        int i = 0;
        if (!gW()) {
            zLJJJJLL = this.B.deleteItemByUid(str);
        } else {
            if (KV().LJIIL().LIZJ && str != null) {
                zLJJJJLL = KV().LJJJJLL(new C0LO5(str));
            }
            i = -1;
            c083v.LIZ(i);
            return c083v;
        }
        if (!zLJJJJLL) {
            i = -1;
        }
        c083v.LIZ(i);
        return c083v;
    }

    public final void back(boolean z) {
        if (getActivity() instanceof DetailActivity) {
            ((DetailActivity) getActivity()).X4("click");
            ((DetailActivity) getActivity()).W4(VideoCutDiversionTraceUtil.EXIT_TYPE_EXIT);
        }
        back();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        List<Aweme> listLLLJL;
        super.onSaveInstanceState(bundle);
        bundle.putString("rebuild_uuid", this.I);
        C0LMC c0lmc = this.u;
        if (c0lmc != null) {
            listLLLJL = c0lmc.LLLJL();
        } else {
            listLLLJL = null;
        }
        String uuid = this.I;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (listLLLJL != null) {
            C410150Fvu.LIZ.put(uuid, listLLLJL);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveInstanceState 保存内流数据，eventType=");
        sb.append(this.q.getEventType());
        CrashlyticsWrapper.log(4, "DetailPageFragment", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1964307fy
    public final C083V FR(String str) {
        if (((Boolean) DetailBaseDeleteAb.LIZ.getValue()).booleanValue()) {
            boolean zDeleteItem = deleteItem(str);
            C083V c083v = new C083V();
            c083v.LIZ(zDeleteItem ? 1 : 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteByAidP() called with: aid = [");
            sb.append(str);
            sb.append("] deleteResult = ");
            sb.append(zDeleteItem);
            ALog.i("DetailPageFragment", StringBuilderCache.release(sb));
            return c083v;
        }
        if (KV().LJIIL().LIZJ && str != null) {
            boolean zLJJJJLL = KV().LJJJJLL(C0LO8.LIZ(Collections.singletonList(str)));
            C083V c083v2 = new C083V();
            c083v2.LIZ(zLJJJJLL ? 1 : 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("deleteByAidP()2 called with: aid = [");
            sb2.append(str);
            sb2.append("] deleteResult = ");
            sb2.append(zLJJJJLL);
            ALog.i("DetailPageFragment", StringBuilderCache.release(sb2));
            return c083v2;
        }
        return null;
    }

    public void ZV(float f) {
        String eventType = this.q.getEventType();
        int i = 0;
        if (!C912950Zkw.LIZ(eventType)) {
            if (!LiveOuterService.LLLLLLIL().LJJII(eventType)) {
                if (eventType != null && eventType.equals("homepage_square")) {
                    return;
                }
            } else {
                return;
            }
        }
        CleanModeCommand lastCommand = CleanModeServiceImpl.LJJIIJ().getLastCommand(this, this.q.getEventType());
        if ((lastCommand == null || !lastCommand.LIZ || !lastCommand.LJII()) && this.e != null && !RV()) {
            this.e.setAlpha(f);
            View view = this.e;
            if (f <= 0.0f) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // X.InterfaceC1964307fy
    public final boolean deleteItem(String str) {
        boolean z;
        InterfaceC1351250l9s interfaceC1351250l9s;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        boolean zLJJJJLL = false;
        if (awemeById != null && awemeById.isAd()) {
            z = true;
        } else {
            z = false;
        }
        if (!gW()) {
            InterfaceC1351250l9s interfaceC1351250l9s2 = this.B;
            if (interfaceC1351250l9s2 != null && interfaceC1351250l9s2.deleteItem(str)) {
                zLJJJJLL = true;
                interfaceC1351250l9s = this.B;
                if (interfaceC1351250l9s != null && interfaceC1351250l9s.isLoadMoreWhileDelete() && SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerIn()) {
                    this.u.checkLoadMore();
                }
            }
        } else if ((z || KV().LJIIL().LIZJ) && str != null && (zLJJJJLL = KV().LJJJJLL(C0LO8.LIZ(Collections.singletonList(str))))) {
            interfaceC1351250l9s = this.B;
            if (interfaceC1351250l9s != null) {
                this.u.checkLoadMore();
            }
        }
        return zLJJJJLL;
    }

    @Subscribe
    public void onBlockUserBaseEvent(C1232420i4D c1232420i4D) {
        int i = c1232420i4D.LIZIZ;
        if (i != 2 && i != 4) {
            return;
        }
        String from = getFrom();
        if (!TextUtils.equals("following_recent_update", from) && !TextUtils.equals("following_list_unread_feed", from) && !TextUtils.equals("from_comment_feed", from)) {
            if (TextUtils.equals(this.q.getEnterFrom(), "face_to_face")) {
                N6(c1232420i4D.LIZ);
            } else {
                if (TextUtils.equals(this.q.getEventType(), "homepage_familiar") && FamiliarTabService.INSTANCE.getLastReadDataManager().LIZ()) {
                    return;
                }
                aW(1);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        Object obj2;
        int i;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            String str = c09bc.LIZ;
            str.getClass();
            if (!str.equals("onBack")) {
                if (str.equals("action_remove_recommend_user_card") && (obj2 = c09bc.LIZIZ) != null) {
                    String str2 = (String) obj2;
                    List<Aweme> items = this.u.getAdapter().getItems();
                    if (items != null && items.size() > 0) {
                        i = 0;
                        while (i < items.size()) {
                            if (items.get(i) != null && TextUtils.equals(items.get(i).getAid(), str2)) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        i = -1;
                    } else {
                        i = -1;
                    }
                    this.u.onItemDeleted(i);
                    return;
                }
                return;
            }
            InterfaceC555720Lk7 interfaceC555720Lk7 = this.u.f1648Y;
            if (interfaceC555720Lk7 != null) {
                interfaceC555720Lk7.onBackPressed();
            }
            XV();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) throws JSONException {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("from", this.q.getFrom());
                jSONObject.put("enterFrom", this.q.getEnterFrom());
                jSONObject.put("previousPage", this.q.getPreviousPage());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det1", "ovsta1res17", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("detail_page_restore", jSONObject, "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "onViewStateRestored", "(Landroid/os/Bundle;)V", "0");
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        this.A = z;
        BV();
        super.setUserVisibleHint(z);
        this.u.setUserVisibleHint(z);
        KV().setUserVisibleHint(z);
        KV().LJJJLZIJ(z);
        if (z) {
            this.r = SystemClock.elapsedRealtime();
            this.u.LLZLLIL(true);
            C0LMC c0lmc = this.u;
            c0lmc.x = true;
            c0lmc.tryResumePlay();
            C2265801Dfb.LIZ("detail_page");
            if (getActivity() != null) {
                BtmViewPagerUtils.INSTANCE.setUserVisibleHint(this, true);
                return;
            }
            return;
        }
        this.u.LLZLLIL(false);
        this.u.x = false;
        if (!this.s) {
            return;
        }
        WV();
    }

    private void FV(boolean z) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if ((this.u != null && !FeedPinchService.INSTANCE.isPinchStableView(getContext(), this.u.getEventType())) || z) {
            ImageView imageView = this.h;
            C2128408Fj.LIZ(imageView.getAlpha(), 1.0f, imageView);
            View view = this.n;
            C2128408Fj.LIZ(view.getAlpha(), 1.0f, view);
            if (OV().a) {
                C2128408Fj.LIZ(OV().d.getAlpha(), 1.0f, OV().d);
            } else {
                C2128408Fj.LIZ(OV().c.getAlpha(), 1.0f, OV().c);
            }
        }
        C1278390jGM.LIZJ("DislikeAwemeEvent", "DetailPageFragment post Event from exitFullScreenCleanMode");
        C1351460lAD c1351460lAD = new C1351460lAD(false, 2, 1, activity.hashCode());
        if (z && ((Number) LongPressPanelCleanModeExp.LIZ.getValue()).intValue() != 0) {
            c1351460lAD.LJII = true;
        }
        EventBusWrapper.post(c1351460lAD);
    }

    public static /* synthetic */ void uV(C1351240l9r c1351240l9r) throws JSONException {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1351240l9r.getActivity(), "//aweme/scan");
        smartRouteBuildRoute.withParam("enter_from", "search_order_center_ecom_video_detail");
        smartRouteBuildRoute.withParam("enable_goods_scan", 1);
        smartRouteBuildRoute.withParam("scan_type", 2);
        smartRouteBuildRoute.withParam("scan_fragment_tags", 2);
        smartRouteBuildRoute.withParam("enable_photo_search", 1);
        smartRouteBuildRoute.withParam("previous_page", "search_order_center_ecom_video_detail");
        smartRouteBuildRoute.withParam("search_entrance", "ecom_photo_search_video_detail_search_bar");
        smartRouteBuildRoute.withParam("send_pull_search_success", true);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from_second", c1351240l9r.q.getPreviousPage());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det1", "lambda$new$9", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        smartRouteBuildRoute.withParam("search_scan_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        String strHV = c1351240l9r.HV();
        if (!TextUtils.isEmpty(strHV)) {
            smartRouteBuildRoute.withParam("ecom_scene_id", strHV);
        }
        smartRouteBuildRoute.open();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("enter_from", "search_order_center_ecom_video_detail");
            jSONObject2.put("enter_from_second", c1351240l9r.q.getPreviousPage());
            jSONObject2.put("current_page", "ecom_video_detail");
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.de.ui.det1", "lambda$new$9", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("photo_search_icon_click", jSONObject2, "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "lambda$new$9", "(Landroid/view/View;)V", "0");
    }

    public boolean aW(int i) {
        Aweme awemeById;
        C0LMC c0lmc;
        Aweme awemeById2;
        C0LMC c0lmc2;
        if (!gW()) {
            InterfaceC1351250l9s interfaceC1351250l9s = this.B;
            if (interfaceC1351250l9s == null || interfaceC1351250l9s.isLoading()) {
                return false;
            }
        } else if (KV().LJIJJLI(i)) {
            return false;
        }
        if (this.q.isFromChatRoomPlaying()) {
            this.q.setIsFromChatRoomPlaying(false);
            FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.l;
            if (feedSwipeRefreshLayout != null) {
                TimonTransmit.android_view_View_postDelayed(feedSwipeRefreshLayout, new Runnable() { // from class: X.0M1S
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.VE();
                    }
                }, 200L);
            }
        }
        if (TextUtils.equals("from_push_cache", this.q.getQueryAwemeMode()) && (((awemeById2 = FamiliarFeedServiceImpl.LIZ().getFamiliarStoryService().LJJIFFI().getAwemeById(this.q.getAid())) != null || (awemeById2 = AwemeService.LJIJI().getAwemeById(this.q.getAid())) != null) && (c0lmc2 = this.u) != null)) {
            c0lmc2.onDetailSuccess(awemeById2);
            return true;
        }
        if (TextUtils.equals("from_local", this.q.getQueryAwemeMode()) && (awemeById = AwemeService.LJIJI().getAwemeById(this.q.getAid())) != null && (c0lmc = this.u) != null) {
            c0lmc.onDetailSuccess(awemeById);
            return true;
        }
        this.q.setListQueryType(i);
        if (i == 7) {
            i = 4;
        }
        if (!gW()) {
            InterfaceC1351250l9s interfaceC1351250l9s2 = this.B;
            FeedParam feedParam = this.q;
            interfaceC1351250l9s2.request(i, feedParam, feedParam.getVideoType(), this.f3260t);
        } else if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    KV().loadMore();
                    return true;
                }
            } else {
                KV().LJ();
                return true;
            }
        } else {
            KV().refresh();
            return true;
        }
        return true;
    }

    public final void cW(Aweme aweme) {
        if (aweme != null) {
            try {
                BcmParams bcmParams = new BcmParams();
                if (aweme.getLiveRoom() != null) {
                    bcmParams.put("room_id", aweme.getLiveRoom().getRoomId());
                }
                bcmParams.put("group_id", aweme.getAid());
                bcmParams.put("author_id", aweme.getAuthorUid());
                if (aweme.getAid() != null) {
                    bcmParams.put("video_id", aweme.getAid());
                }
                if (aweme.getAnchor() != null) {
                    bcmParams.put("anchor_id", aweme.getAnchor().getAnchorId());
                }
                bcmParams.put("is_ad", Boolean.valueOf(aweme.isAd()));
                bcmParams.put("aweme_type", aweme.getAwemeType());
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    bcmParams.put("cid", awemeRawAdLIZIZ.getCreativeId());
                    bcmParams.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
                }
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo != null) {
                    int[] iArr = EnterpriseAnchorRangeSetting.LIZ;
                    if (EnterpriseAnchorRangeSetting.LIZ(anchorInfo.getType().intValue())) {
                        bcmParams.put("component_id", anchorInfo.getId());
                    }
                }
                JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(aweme, getActivity());
                SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
                if (searchParamsFromPipeline != null) {
                    bcmParams.put("search_params", searchParamsFromPipeline);
                }
                if (searchBcmServiceLIZJ != null) {
                    searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, searchParamsFromPipeline);
                }
                InterfaceC2303361Ez5 interfaceC2303361Ez5 = BcmSDK.LIZ;
                BcmSDK.setPageParams(PageFinder.via((Fragment) this), "page_show", bcmParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det1", "sebcmpagp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void onBlockUserEvent(C1050920dLT c1050920dLT) {
        if (c1050920dLT.LIZJ == 1 && TextUtils.equals(C16EO.LIZJ(getAweme()), c1050920dLT.LIZ)) {
            String from = getFrom();
            if (!TextUtils.equals("from_follow_often_watch", from) && !TextUtils.equals("from_recent_update", from) && !TextUtils.equals("from_rec_large_card", from) && !TextUtils.equals("from_relation_list_card", from) && !TextUtils.equals("following_recent_update", from) && !TextUtils.equals("following_list_unread_feed", from) && !TextUtils.equals("from_comment_feed", from)) {
                HashMap<String, String> map = this.q.extra;
                if (map == null || !map.containsKey("from_collection_detail")) {
                    if (TextUtils.equals(this.q.getEnterFrom(), "face_to_face")) {
                        N6(c1050920dLT.LIZ);
                    } else {
                        if (TextUtils.equals(this.q.getEventType(), "homepage_familiar") && FamiliarTabService.INSTANCE.getLastReadDataManager().LIZ()) {
                            return;
                        }
                        aW(1);
                    }
                }
            }
        }
    }

    @Subscribe
    public void onDislikeAwemeEvent(C1351460lAD c1351460lAD) {
        int i;
        if (getActivity() != null && c1351460lAD.LJ == getActivity().hashCode() && !C2026907q4.LIZIZ(getCurrentAweme())) {
            Aweme aweme = getAweme();
            if ((aweme == null || !aweme.isPaidLiveVideo()) && c1351460lAD.LIZIZ == 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DetailPageFragment event:enterFrom = ");
                sb.append(c1351460lAD.LIZIZ);
                sb.append(" isEnter = ");
                sb.append(c1351460lAD.LIZ);
                sb.append(" type = ");
                sb.append(c1351460lAD.LJFF);
                C1278390jGM.LIZJ("DislikeAwemeEvent", StringBuilderCache.release(sb));
                boolean z = c1351460lAD.LIZ;
                if (z) {
                    i = c1351460lAD.LJFF;
                } else {
                    i = -1;
                }
                this.F = i;
                AbstractC21647719h2.Ql1(getActivity()).Ol1("DetailPageFragment#onDislikeAwemeEvent", !z);
                if (!z) {
                    int i2 = c1351460lAD.LJFF;
                    if (i2 == 5 || i2 == 9 || i2 == 6 || i2 == 7 || i2 == 8) {
                        EV(false);
                        return;
                    }
                    return;
                }
                if (!c1351460lAD.LJII) {
                    ImageView imageView = this.h;
                    C2128408Fj.LIZ(imageView.getAlpha(), 0.0f, imageView);
                    View view = this.n;
                    C2128408Fj.LIZ(view.getAlpha(), 0.0f, view);
                    if (OV().a) {
                        C2128408Fj.LIZ(OV().d.getAlpha(), 0.0f, OV().d);
                    } else {
                        C2128408Fj.LIZ(OV().c.getAlpha(), 0.0f, OV().c);
                    }
                }
                CV(c1351460lAD, c1351460lAD.LIZJ, c1351460lAD.LIZLLL, c1351460lAD.LJIIJ);
            }
        }
    }

    @Subscribe
    public void onUpdateChargeSeriesEvent(C0G0Z c0g0z) {
        C0LMC c0lmc;
        List<Aweme> list = c0g0z.LJ;
        if (list != null && list.size() > 0 && (c0lmc = this.u) != null && c0lmc.LLLJL() != null && this.u.LLLJL().size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(toString());
            sb.append(" awemeList not null or empty");
            ALog.i("UpdateChargeSeriesEvent", StringBuilderCache.release(sb));
            int i = -1;
            for (Aweme aweme : this.u.LLLJL()) {
                i++;
                if (aweme != null && !TextUtils.isEmpty(aweme.getSeriesId()) && TextUtils.equals(aweme.getSeriesId(), c0g0z.LIZ) && aweme.isNotFreeSeriesAweme()) {
                    Iterator<Aweme> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Aweme next = it.next();
                        if (next != null && TextUtils.equals(next.getAid(), aweme.getAid()) && i < this.u.LLLJL().size()) {
                            this.u.LLLJL().set(i, next);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(toString());
                            sb2.append("   set aweme");
                            ALog.i("UpdateChargeSeriesEvent", StringBuilderCache.release(sb2));
                            if (isResumed()) {
                                AwemeService.LJIJI().LLIIIZ(next);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(toString());
                                sb3.append("  update aweme ");
                                sb3.append(next.getAid());
                                ALog.i("UpdateChargeSeriesEvent", StringBuilderCache.release(sb3));
                            }
                        }
                    }
                }
            }
            this.u.getAdapter().notifyDataSetChanged();
        }
    }

    public InterfaceC1351250l9s zV(AbstractC1023460cdB abstractC1023460cdB) {
        FeedParam feedParam = this.q;
        String from = feedParam.getFrom();
        C1222830hok.LIZ.clear();
        ServiceManager.get();
        Iterator it = MonsterSingleTon.com_ss_android_ugc_aweme_IDetailPageOperatorService(true).iterator();
        while (it.hasNext()) {
            HashMap<String, InterfaceC553750Lgw> mapLIZ = ((IDetailPageOperatorService) it.next()).LIZ();
            if (mapLIZ != null) {
                C1222830hok.LIZ.putAll(mapLIZ);
            }
        }
        if (!TextUtils.isEmpty(from)) {
            HashMap<String, InterfaceC553750Lgw> map = C1222830hok.LIZ;
            if (map.containsKey(from)) {
                InterfaceC553750Lgw interfaceC553750Lgw = map.get(from);
                if (interfaceC553750Lgw != null) {
                    InterfaceC1351250l9s interfaceC1351250l9sLIZ = interfaceC553750Lgw.LIZ(feedParam, abstractC1023460cdB, null);
                    if (interfaceC1351250l9sLIZ == null) {
                        return new C1405110mYk();
                    }
                    return interfaceC1351250l9sLIZ;
                }
            } else {
                InterfaceC1351250l9s detailPageOperator = BusinessComponentServiceUtils.getDetailPageOperatorProvider().getDetailPageOperator(from, feedParam, abstractC1023460cdB, null);
                if (detailPageOperator != null) {
                    return detailPageOperator;
                }
            }
        }
        if (TextUtils.isEmpty(feedParam.getIds()) && TextUtils.isEmpty(feedParam.getPushParams())) {
            return new C1405110mYk();
        }
        return new C1405020mYb(feedParam.getIds(), feedParam.getCids());
    }

    public void initArguments(Bundle bundle) {
        boolean z;
        FeedParam feedParam = (FeedParam) C551480LdH.LIZIZ(this, DetailFeedParam.NAME);
        this.q = feedParam;
        if (feedParam == null) {
            this.q = (FeedParam) bundle.getSerializable("feed_param");
            KV().U11(this.q);
        }
        if (C16EO.LJJJ(this.q.getEventType())) {
            this.z = true;
        }
        this.f3260t = bundle.getBoolean("extra_challenge_is_hashtag", false);
        if (this.q != null) {
            if (KV().LJIL() != null) {
                OV().a = KV().LJIL().booleanValue();
            } else if (C21588319Ty.LIZIZ.LIZ(bundle)) {
                OV().a = true;
            } else {
                C1221050hls c1221050hlsOV = OV();
                List<String> list = FeedSearchBarSetting.LIZ;
                c1221050hlsOV.a = FeedSearchBarSetting.LIZ(this.q.getEventType());
            }
            if (KV().LJJIJIL() != null) {
                this.z = !KV().LJJIJIL().booleanValue();
            } else if (bundle.getBoolean("is_hide_search_menu", false)) {
                this.z = true;
            }
            if (!C1BKR.LIZIZ.LJJIII(this.q)) {
                FeedParam feedParam2 = this.q;
                if (feedParam2 != null && feedParam2.getFrom() != null && this.q.getTabName() != null && (("from_profile_self".equals(this.q.getFrom()) || "forward_merge_page".equals(this.q.getFrom())) && ("output".equals(this.q.getTabName()) || "privacy_album".equals(this.q.getTabName())))) {
                    z = true;
                } else {
                    z = false;
                }
                if ((!this.z || OV().a) && z) {
                    this.z = false;
                    OV().a = false;
                }
            }
            if (NewHubbleHomePageSearchPlan.LIZ()) {
                OV().a = false;
                this.z = false;
                FeedParam feedParam3 = this.q;
                if (feedParam3 != null) {
                    String eventType = feedParam3.getEventType();
                    if (eventType == null) {
                        SearchHubbleVideoDetailSearchIconBlacklist.Config config = SearchHubbleVideoDetailSearchIconBlacklist.LIZ;
                    } else {
                        List<String> eventTypeBlacklist = ((SearchHubbleVideoDetailSearchIconBlacklist.Config) SearchHubbleVideoDetailSearchIconBlacklist.LIZIZ.getValue()).getEventTypeBlacklist();
                        if (eventTypeBlacklist == null) {
                            eventTypeBlacklist = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (eventTypeBlacklist.contains(eventType)) {
                            this.z = true;
                        }
                    }
                }
            }
            if (this.q.isKolVideoListPage()) {
                this.z = true;
            }
        }
    }

    @Subscribe
    public void onDismissTitleTabEvent(C2209551BTa c2209551BTa) {
        boolean z;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        if (this.R == c2209551BTa.LIZ || this.e == null) {
            return;
        }
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.Q.cancel();
        }
        this.R = c2209551BTa.LIZ;
        this.Q = new AnimatorSet();
        if (!c2209551BTa.LIZ) {
            if (c2209551BTa.LIZIZ == 0) {
                View view = this.e;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), -this.e.getHeight());
                View view2 = this.p;
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "translationY", view2.getTranslationY(), -this.p.getHeight());
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.p, "alpha", 1.0f, 0.0f);
            }
        } else {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && currentAweme.isLive() && C215200lX.LIZ == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                UIUtils.setViewVisibility(this.p, 8);
            } else {
                UIUtils.setViewVisibility(this.p, 0);
            }
            if (RV()) {
                this.e.setVisibility(8);
            } else {
                this.e.setVisibility(0);
            }
            if (c2209551BTa.LIZIZ == 0) {
                View view3 = this.e;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "translationY", view3.getTranslationY(), 0.0f);
                View view4 = this.p;
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view4, "translationY", view4.getTranslationY(), 0.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.p, "alpha", 0.0f, 1.0f);
            }
        }
        if (c2209551BTa.LIZIZ == 0) {
            this.Q.setDuration(300L);
        } else {
            this.Q.setDuration(150L);
        }
        this.Q.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        this.Q.start();
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        IFeedViewHolder viewHolderByAwemeId;
        if (!TextUtils.equals(this.q.getEventType(), str) || (viewHolderByAwemeId = this.u.getViewHolderByAwemeId(str2)) == null) {
            return null;
        }
        return viewHolderByAwemeId.getTrackNode();
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void vV(X.C1351240l9r r26, android.view.View r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1351240l9r.vV(X.0l9r, android.view.View):void");
    }

    public final boolean SV(int i, String str, List list) {
        if (KV().LJIIL().LIZLLL) {
            return KV().LJIILIIL(i, str, list);
        }
        return false;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String eventType;
        this.q.setIsBasicSeekBar(true);
        if (VideoDetailNitaPreloadV4.LIZ()) {
            C546350LOc c546350LOcLIZIZ = NitaOptInflate.LIZIZ(R.layout.__res_0x7f0d0b27, getActivity());
            FeedParam feedParam = this.q;
            if (feedParam != null) {
                eventType = feedParam.getEventType();
            } else {
                eventType = "";
            }
            C20123413hl.LIZIZ(Boolean.valueOf(c546350LOcLIZIZ.LIZIZ), eventType, "detail_page_xml_cache");
            return c546350LOcLIZIZ.LIZ;
        }
        if (C554210Lhg.LIZ && (getActivity() instanceof DetailActivity)) {
            return Nita.INSTANCE.getNitaView("DetailActOtherNitaView").getView(R.layout.__res_0x7f0d0b27, getActivity(), true);
        }
        return C19281310Oq.LIZJ(getActivity(), R.layout.__res_0x7f0d0b27, layoutInflater, viewGroup);
    }

    private void VV(String str, String str2, String str3) {
        if (!TV() && !C1217830hgg.LIZ(this.q.getEventType())) {
            return;
        }
        if (str3 == null || TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        String strLIZLLL = C1217830hgg.LIZLLL(this.q);
        String strLJ = C1217830hgg.LJ(this.q);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (C1217830hgg.LIZ(this.q.getEventType())) {
            eventMapBuilderNewBuilder.appendParam("page_name", "ecom_video_detail");
            if (getAweme() != null && getAweme().getPromotion() != null) {
                eventMapBuilderNewBuilder.appendParam("product_id", getAweme().getPromotion().getProductId());
                eventMapBuilderNewBuilder.appendParam("from_gid", getAweme().getPromotion().getProductId());
            }
            eventMapBuilderNewBuilder.appendParam("enter_group_id", getAweme().getAid());
            strLJ = this.q.getPreviousPage();
            strLIZLLL = "search_order_center_ecom_video_detail";
        }
        eventMapBuilderNewBuilder.appendParam("words_source", "search_bar_outer");
        eventMapBuilderNewBuilder.appendParam("words_position", "0");
        eventMapBuilderNewBuilder.appendParam("words_content", str);
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("impr_id", str3);
        eventMapBuilderNewBuilder.appendParam("enter_from", strLIZLLL);
        eventMapBuilderNewBuilder.appendParam("enter_from_second", strLJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "mobTrendingWordsClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public void CV(C1351460lAD c1351460lAD, float f, float f2, String str) {
        String uid;
        float screenWidth;
        String pinchContentType;
        String str2;
        int iRound;
        LongPressPanelSubSceneEnum longPressPanelSubSceneEnum;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int i;
        String str3;
        List<Long> productIdList;
        Object spuCardTag;
        Object productMode;
        Object cardType;
        String poiId;
        String sortId;
        String reqId;
        int length;
        if (this.d == null) {
            return;
        }
        int i2 = this.F;
        if (i2 != 0 && i2 != 3) {
            return;
        }
        Aweme currentAweme = c1351460lAD.LJIIJJI;
        if (currentAweme == null && (currentAweme = getCurrentAweme()) == null) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("group_id", currentAweme.getAid());
        String str4 = "";
        if (currentAweme.getAuthor() == null) {
            uid = "";
        } else {
            uid = currentAweme.getAuthor().getUid();
        }
        eventMapBuilder.appendParam("author_id", uid);
        eventMapBuilder.appendParam("content_type", C16EO.LJIIIIZZ(currentAweme));
        eventMapBuilder.appendParam("aweme_type", currentAweme.getAwemeType());
        eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(currentAweme)));
        eventMapBuilder.appendParam("enter_from", this.u.getEventType());
        float screenHeight = 0.0f;
        if (getContext() != null) {
            screenWidth = f / ScreenUtils.getScreenWidth(getContext());
        } else {
            screenWidth = 0.0f;
        }
        eventMapBuilder.appendParam("long_press_x", Float.valueOf(screenWidth));
        if (getContext() != null) {
            screenHeight = f2 / ScreenUtils.getScreenHeight(getContext());
        }
        eventMapBuilder.appendParam("long_press_y", Float.valueOf(screenHeight));
        eventMapBuilder.appendParam("is_prop_creator_self", C19512111Fk.LIZIZ.isEffectArtist(C10W6.LIZJ()) ? 1 : 0);
        eventMapBuilder.appendParam("enter_method", "detail");
        if (currentAweme.isLifeSpuCard()) {
            pinchContentType = "product_card";
        } else {
            pinchContentType = FeedPinchService.INSTANCE.getPinchContentType(currentAweme);
        }
        eventMapBuilder.appendParam("content_type", pinchContentType);
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        eventMapBuilder.appendParam("pinch_zoom", feedPinchService.isFromPinchStableView(getActivity(), this.u.getEventType(), currentAweme));
        eventMapBuilder.appendParam("trigger_duration", C0UMS.LIZ());
        String str5 = "0";
        if (!currentAweme.isStory()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_story", str2);
        if (C21629519e6.LJJL(currentAweme)) {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_new_story", str5);
        eventMapBuilder.appendParam("category_da", currentAweme.categoryDa);
        if (C21629519e6.LJJJIL(currentAweme)) {
            eventMapBuilder.appendParam("pic_cnt", currentAweme.images.size());
            if (TextUtils.isEmpty(currentAweme.getDesc())) {
                length = 0;
            } else {
                length = currentAweme.getDesc().length();
            }
            eventMapBuilder.appendParam("text_length", length);
        }
        if (currentAweme.isLifeSpuCard()) {
            if (currentAweme.getLifeSpuCard() != null) {
                productIdList = currentAweme.getLifeSpuCard().getProductIdList();
            } else {
                productIdList = null;
            }
            eventMapBuilder.appendParam("product_id_list", productIdList);
            if (currentAweme.getLifeSpuCard() == null) {
                spuCardTag = "";
            } else {
                spuCardTag = currentAweme.getLifeSpuCard().getSpuCardTag();
            }
            eventMapBuilder.appendParam("product_tag", spuCardTag);
            if (currentAweme.getLifeSpuCard() == null) {
                productMode = "";
            } else {
                productMode = currentAweme.getLifeSpuCard().getProductMode();
            }
            eventMapBuilder.appendParam("product_mode", productMode);
            if (currentAweme.getLifeSpuCard() == null) {
                cardType = "";
            } else {
                cardType = currentAweme.getLifeSpuCard().getCardType();
            }
            eventMapBuilder.appendParam("product_card_type", cardType);
            if (currentAweme.getLifeSpuCard() == null) {
                poiId = "";
            } else {
                poiId = currentAweme.getLifeSpuCard().getPoiId();
            }
            eventMapBuilder.appendParam("poi_id", poiId);
            eventMapBuilder.appendParam("product_card_id", currentAweme.getAid());
            if (currentAweme.getLifeSpuCard() == null) {
                sortId = "";
            } else {
                sortId = currentAweme.getLifeSpuCard().getSortId();
            }
            eventMapBuilder.appendParam("product_card_sort_id", sortId);
            if (currentAweme.getLifeSpuCard() == null) {
                reqId = "";
            } else {
                reqId = currentAweme.getLifeSpuCard().getReqId();
            }
            eventMapBuilder.appendParam("product_card_req_id", reqId);
        }
        if ("recommend_page".equals(this.u.getEventType())) {
            eventMapBuilder.appendParam("rec_from_group_id", this.q.getFromGroupId());
            eventMapBuilder.appendParam("process_id", this.q.getProcessId());
            if (this.q.getAid() != null && this.q.getAid().equals(currentAweme.getAid())) {
                if (this.q.getExtra() == null) {
                    str3 = "";
                } else {
                    str3 = this.q.getExtra().get("recommend_rank");
                }
                eventMapBuilder.appendParam("recommend_rank", str3);
                i = 1;
            } else {
                eventMapBuilder.appendParam("from_gid", this.q.getAid());
                i = 0;
            }
            eventMapBuilder.appendParam("is_outer", i);
            eventMapBuilder.appendParam("from_gid", this.q.getAid());
            eventMapBuilder.appendParam("item_rank", IV() + 1);
            eventMapBuilder.appendParam("flow_type", ProfileManager.VERSION);
            eventMapBuilder.appendParam("previous_page", this.u.getPreviousPage());
        }
        long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
        long duration = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration();
        if (duration > 0) {
            iRound = Math.round(((currentPosition * 1.0f) / duration) * 100.0f);
        } else {
            iRound = 0;
        }
        eventMapBuilder.appendParam("click_trans_video_time", currentPosition);
        eventMapBuilder.appendParam("click_trans_video_pct", iRound);
        PoiMobServiceImpl.LJJIJIL().LJJIJIIJIL(eventMapBuilder, currentAweme.getPoiStruct());
        IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
        if (iPadCommonServiceLIZJ != null && iPadCommonServiceLIZJ.isPad()) {
            eventMapBuilder.appendParam("hotzone_dismiss", iPadCommonServiceLIZJ.LJJII());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_trans_layer", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "enterDislikeMode", "(Lcom/ss/android/ugc/aweme/feed/event/DislikeAwemeEvent;FFLjava/lang/String;)V", "0");
        HashMap map = new HashMap();
        if (("general_search".equals(this.u.getEventType()) || "search_result".equals(this.u.getEventType()) || "search_experience".equals(this.u.getEventType())) && (SearchLongPressPanelExp.LIZ() || LPPFunctionConfig.LIZIZ())) {
            longPressPanelSubSceneEnum = LongPressPanelSubSceneEnum.SEARCH_INNER;
            JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(getAweme(), getActivity());
            map.put("is_inner", ProfileManager.VERSION);
            if (searchParamsFromPipeline != null) {
                map.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(searchParamsFromPipeline));
            }
        } else {
            longPressPanelSubSceneEnum = null;
        }
        if ("general_search".equals(this.u.getEventType())) {
            str4 = "search_result_all_video";
        } else if ("search_result".equals(this.u.getEventType()) || ("search_experience".equals(this.u.getEventType()) && SearchLongPressPanelExp.LIZ())) {
            str4 = "search_result_video_video";
        }
        LongPressDialogMobBean longPressDialogMobBean = new LongPressDialogMobBean();
        longPressDialogMobBean.LJII(this.q.getSearchId());
        longPressDialogMobBean.LJI(this.q.getFromGroupId());
        longPressDialogMobBean.LJIIIIZZ(this.q.getSearchKeyword());
        longPressDialogMobBean.LJIIIZ(this.q.getSearchResultId());
        if (currentAweme.getOtherParam("extra_key_im_filter_group_chat") != null) {
            zBooleanValue = ((Boolean) currentAweme.getOtherParam("extra_key_im_filter_group_chat")).booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (currentAweme.getOtherParam("extra_key_filter_im_share") != null) {
            zBooleanValue2 = ((Boolean) currentAweme.getOtherParam("extra_key_filter_im_share")).booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("chat_type", this.q.getImChatType());
        map.put("pinch_zoom", Integer.valueOf(feedPinchService.isFromPinchStableView(getContext(), this.u.getEventType(), currentAweme)));
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LIZJ(currentAweme);
        builder.LJIIIIZZ(str);
        builder.LJII(this.u.getEventType());
        builder.LJJLIIIJL(this.u.getPreviousPage());
        builder.LJJLIIIJLJLI(this.u.getScene());
        builder.LIZ(str4);
        builder.LJJJJZI(c1351460lAD.LJIILL);
        builder.LJIIJJI(map);
        builder.LJJLIIJ(this.q.getTabName());
        builder.LJJJLIIL(longPressDialogMobBean);
        builder.LIZIZ(c1351460lAD.LJIIL);
        builder.LJJLIIIJJI(new Function3() { // from class: X.0a26
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                String secUid;
                C1351240l9r c1351240l9r = this.a;
                Room room = (Room) obj;
                String str6 = (String) obj2;
                String str7 = (String) obj3;
                int i3 = C1351240l9r.S;
                c1351240l9r.getClass();
                int iIntValue = ((Integer) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("anchor_ab_type", 0)).intValue();
                Bundle bundle2 = new Bundle();
                if (room.getOwner() != null) {
                    secUid = room.getOwner().getSecUid();
                } else {
                    secUid = "";
                }
                bundle2.putString("sec_target_anchor_id", secUid);
                bundle2.putLong("room_id", room.getId());
                bundle2.putString("enter_from_merge", str6);
                bundle2.putString("enter_method", "live_cell");
                bundle2.putString("anchor_id", room.getOwnerUserIdString());
                bundle2.putString("request_id", str7);
                bundle2.putString("action_type", "draw");
                bundle2.putInt("anchor_ab_type", iIntValue);
                bundle2.putString("report_type", "report_anchor");
                bundle2.putString("request_page", "keep_press_out");
                LiveOuterService.LLLLLLIL().getLive().liveRoomReport(c1351240l9r.getContext(), bundle2);
                return null;
            }
        });
        builder.LJIILIIL(zBooleanValue2);
        builder.LJIIJ(bundle);
        builder.LJIIL(zBooleanValue);
        LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
        LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
        LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, null);
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        longPressPanelParamsLIZ.P = str;
        longPressPanelParamsLIZ.w = f;
        longPressPanelParamsLIZ.x = f2;
        longPressPanelParamsLIZ.f9890O = c1351460lAD.LJIIIIZZ;
        longPressPanelParamsLIZ.e = c1351460lAD.LJIILIIL;
        if (longPressPanelSubSceneEnum != null) {
            longPressPanelParamsLIZ.LJIIJ(longPressPanelSubSceneEnum);
        }
        if (!c1351460lAD.LJIILJJIL && LongPressPanelLauncher.LIZ(longPressPanelParamsLIZ.getAweme(), longPressPanelParamsLIZ.b)) {
            return;
        }
        longPressPanelParamsLIZ.l = new ADListenerS713S0100000_29(this, 1);
        if (LongPressPanelLauncher.launch(this, longPressPanelParamsLIZ, this.u)) {
            return;
        }
        Dialog dialogNewOptionsDialog = BusinessComponentServiceUtils.newOptionsDialog(getContext(), longPressDialogConfig);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogNewOptionsDialog, new ADListenerS713S0100000_29(this, 2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogNewOptionsDialog);
    }
}
