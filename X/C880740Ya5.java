package X;

import Y.AObjectS159S0100000_21;
import Y.AObjectS501S0100000_21;
import Y.AObserverS251S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.detail.MixSearchReRankAnchorSettings;
import com.ss.android.ugc.aweme.discover.absettings.AutoPlayFlingReduceAB;
import com.ss.android.ugc.aweme.discover.absettings.AutoPlayFlingStrategy;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.SearchAutoPlayContinueWhitelist;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.SearchDetailBackAnchorAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.flowfeed.utils.v;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.partshow.helper.SearchPartShowPlayHelper;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AutoplayInnerRerankOpt;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.GeneralSearchColumnAutoPlayCardWhitelist;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MultiColumnCheckFix;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MultiColumnFindAwemePositionFix;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.RerankEnterPositionFixAB;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayAlgorithmExperiment;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.SearchWeakLiveAladdin;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0Ya5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C880740Ya5 implements a0.c, C0Y11, InterfaceC1206750hOo, InterfaceC880840YaF {
    public final C0Z2H a;
    public final Fragment b;
    public final String c;
    public C880750Ya6 d;
    public SearchScrollStateManager e;
    public final InterfaceC884120YfX f;
    public final TabFeedModel g;
    public final InterfaceC887870Yla<Object> h;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C0YR8 f2608m;
    public final C867740XuD n;
    public MutableLiveData<C1175280ga3> o;
    public SearchIntermediateViewModel p;
    public MusicPlayHelper q;
    public boolean r;
    public int i = -1;
    public final List<InterfaceC880820YaD> s = new ArrayList();

    public int LIZJ(int i) {
        return i;
    }

    public void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0.c
    public boolean LJJZZI() {
        return !(this instanceof C880770Ya8);
    }

    @Override // X.InterfaceC1206750hOo
    public final void pauseVideo() {
        SearchMediaCenter.LIZ.LJIIJJI();
    }

    public void LJI() {
        MutableLiveData<Integer> mutableLiveData = SearchStateViewModel.Yk1(this.b.getActivity()).searchState;
        Fragment fragment = this.b;
        SearchObserver searchObserver = new SearchObserver();
        searchObserver.LIZ(new SearchStateListener() { // from class: X.0Ya7
            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
            public final /* synthetic */ void LIZIZ() {
                SearchStateListener.CC.$default$onPageHidden(this);
            }

            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
            public final /* synthetic */ void onPageResume() {
                SearchStateListener.CC.$default$onPageResume(this);
            }

            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
            public final void LIZ(boolean z) {
                C880740Ya5 c880740Ya5 = this.LIZ;
                if (z) {
                    c880740Ya5.getClass();
                    if (C147300aa.LIZ && c880740Ya5.r) {
                        c880740Ya5.e.LIZIZ();
                    } else {
                        SearchScrollStateManager searchScrollStateManager = c880740Ya5.e;
                        if (searchScrollStateManager != null) {
                            searchScrollStateManager.LJIJ();
                        }
                    }
                    c880740Ya5.r = z;
                } else {
                    Iterator it = ((ArrayList) c880740Ya5.s).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC880820YaD) it.next()).LIZ();
                    }
                    MusicPlayHelper musicPlayHelper = c880740Ya5.q;
                    if (musicPlayHelper != null) {
                        musicPlayHelper.sl1();
                    }
                    c880740Ya5.pauseVideo();
                }
                c880740Ya5.LJIILIIL(z);
            }
        });
        mutableLiveData.observe(fragment, searchObserver);
    }

    @Override // X.C0Y11
    public final void jb() {
        Iterator<InterfaceC880820YaD> it = this.s.iterator();
        while (it.hasNext()) {
            it.next().onVideoPause();
        }
    }

    public void LJFF() {
        FragmentActivity activity = this.b.getActivity();
        if (activity == null) {
            return;
        }
        SearchIntermediateViewModel searchIntermediateViewModelYk1 = SearchIntermediateViewModel.Yk1(activity);
        this.p = searchIntermediateViewModelYk1;
        if (searchIntermediateViewModelYk1.yl1().getValue().intValue() == 0 && this.b.getUserVisibleHint()) {
            LJIILIIL(true);
        }
    }

    public boolean LJIIJ() {
        MutableLiveData<C1175280ga3> mutableLiveData = this.o;
        if (mutableLiveData != null && mutableLiveData.getValue() != null && this.o.getValue().LIZ != null && this.g != null && TextUtils.equals(this.o.getValue().LIZ.tabType, this.g.tabType) && this.o.getValue().LIZIZ == 3) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI() {
        List<Object> listLIZIZ = this.f2608m.LIZIZ();
        if (!CollectionUtils.isEmpty(listLIZIZ)) {
            for (Object obj : listLIZIZ) {
                if (obj instanceof ViewOnAttachStateChangeListenerC868360XvD) {
                    ((ViewOnAttachStateChangeListenerC868360XvD) obj).onPause();
                }
                if (obj instanceof AbstractViewOnAttachStateChangeListenerC872800Y5r) {
                    ((AbstractViewOnAttachStateChangeListenerC872800Y5r) obj).onPause();
                }
                if (obj instanceof C0YJ2) {
                    ((C0YJ2) obj).onPause();
                }
            }
        }
        Iterator it = ((ArrayList) this.s).iterator();
        while (it.hasNext()) {
            ((InterfaceC880820YaD) it.next()).LIZ();
        }
        SearchMediaCenter.LIZ.LIZ();
    }

    public final void LJIIL() {
        List<Object> listLIZIZ = this.f2608m.LIZIZ();
        if (!CollectionUtils.isEmpty(listLIZIZ)) {
            for (Object obj : listLIZIZ) {
                if (obj instanceof ViewOnAttachStateChangeListenerC868360XvD) {
                    ((ViewOnAttachStateChangeListenerC868360XvD) obj).onResume();
                }
                if (obj instanceof AbstractViewOnAttachStateChangeListenerC872800Y5r) {
                    ((AbstractViewOnAttachStateChangeListenerC872800Y5r) obj).onResume();
                }
                if (obj instanceof C0YJ2) {
                    ((C0YJ2) obj).onResume();
                }
            }
        }
        Fragment fragment = this.b;
        boolean z = false;
        if (fragment == null || SearchPartShowPlayHelper.LIZ(fragment.getActivity())) {
            Iterator it = ((ArrayList) this.s).iterator();
            while (it.hasNext()) {
                ((InterfaceC880820YaD) it.next()).LIZIZ();
            }
            SearchMediaCenter.LIZ.LIZIZ();
        }
        if (C860970XjI.LIZ(this.b) != null && !LJIJ(true)) {
            if (((Boolean) AutoplayInnerRerankOpt.LIZ.getValue()).booleanValue()) {
                z = this.l;
            }
            LJIILL(z);
        }
    }

    public final void LJIILL(final boolean z) {
        Runnable runnable = new Runnable() { // from class: X.0YaB
            @Override // java.lang.Runnable
            public final void run() {
                C880740Ya5 c880740Ya5 = this.a;
                if (!z) {
                    c880740Ya5.getClass();
                    EventBusWrapper.post(new C883320YeF(5, "tryPlayWhenOnResume", 0));
                }
                c880740Ya5.e.LJIILL();
            }
        };
        if (LJIIJ()) {
            ThreadUtils.runOnUiThread(runnable);
        }
    }

    @Override // X.InterfaceC880840YaF
    public final void LIZ(C775590UNu c775590UNu) {
        if (((ArrayList) this.s).contains(c775590UNu)) {
            return;
        }
        ((ArrayList) this.s).add(c775590UNu);
    }

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        MusicPlayHelper musicPlayHelper = this.q;
        if (musicPlayHelper != null) {
            musicPlayHelper.sl1();
        }
        C0YZY.LIZ.LIZ(aweme);
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            SearchMediaCenter.LIZ.LJIILIIL();
        } else {
            SearchMediaCenter.LIZ.LJIIL();
        }
        Iterator it = ((ArrayList) this.s).iterator();
        while (it.hasNext()) {
            ((InterfaceC880820YaD) it.next()).LIZJ(aweme);
        }
    }

    public final SearchCardUiInfo LJ(int i) {
        try {
            Object obj = this.h.LJJIIZ().get(i);
            if (obj == null) {
                return null;
            }
            if (obj instanceof SearchMixFeed) {
                return ((SearchMixFeed) obj).getUIInfo();
            }
            if (!(obj instanceof DynamicCardData)) {
                return null;
            }
            return ((DynamicCardData) obj).getUIInfo();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.autoplay.AutoPlayManager", "getUIInfo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public Boolean LJIIIZ(Fragment fragment) {
        Integer value;
        boolean z;
        if (fragment != null && fragment.getActivity() != null && fragment.getUserVisibleHint() && fragment.getActivity() != null && (value = SearchStateViewModel.Yk1(fragment.getActivity()).searchState.getValue()) != null) {
            if (value.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    public void LJIILIIL(boolean z) {
        boolean z2;
        boolean z3;
        Integer value = this.p.tl1().getValue();
        if (value != null && value.intValue() != C1165780gKj.LIZIZ) {
            z2 = false;
        } else {
            z2 = true;
        }
        List<Object> listLIZIZ = this.f2608m.LIZIZ();
        if (listLIZIZ == null) {
            return;
        }
        for (int i = 0; i < listLIZIZ.size(); i++) {
            Object obj = listLIZIZ.get(i);
            if (obj != null && (obj instanceof InterfaceC880830YaE)) {
                InterfaceC880830YaE interfaceC880830YaE = (InterfaceC880830YaE) obj;
                if (z && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                interfaceC880830YaE.LLLII(z3);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
    
        if (r4 >= 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJ(final boolean r7) {
        /*
            r6 = this;
            androidx.fragment.app.Fragment r0 = r6.b
            r5 = 0
            if (r0 == 0) goto L6a
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto L6a
            int r4 = r6.i
            boolean r3 = r6.k
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryScrollToAnchor: position="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", isSameAweme="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", anchorToFeedOffset="
            r1.append(r0)
            int r0 = r6.j
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "AutoPlayManager"
            X.C1181120gjT.LIZ(r0, r1)
            r1 = -1
            r6.i = r1
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.MixSearchReRankAnchorClearAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel.s = r1
        L49:
            r6.k = r5
            int r0 = r6.j
            r2 = 1
            if (r0 <= 0) goto L67
            if (r4 > 0) goto L53
            r4 = 1
        L53:
            androidx.fragment.app.Fragment r0 = r6.b
            X.C860970XjI.LIZ(r0)
            androidx.fragment.app.Fragment r0 = r6.b
            android.view.View r1 = r0.getView()
            X.0YaC r0 = new X.0YaC
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            return r2
        L67:
            if (r4 < 0) goto L6a
            goto L53
        L6a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C880740Ya5.LJIJ(boolean):boolean");
    }

    public void onScrollVideoEvent(C21629419e5 c21629419e5) {
        Fragment fragment = this.b;
        Activity activityByContext = AhaUtil.LIZ().getActivityByContext(this.b.getContext());
        if (fragment.isVisible()) {
            if (C873440Y8d.LIZ && activityByContext != null) {
                int iHashCode = activityByContext.hashCode();
                int i = c21629419e5.LJIJJ;
                if (iHashCode != i && i != -1) {
                    return;
                }
            }
            if (c21629419e5.LIZ != 21) {
                return;
            }
            C878160YQh.LIZ.LIZ(null);
            Object obj = c21629419e5.LIZIZ;
            if (!(obj instanceof Aweme) || !c21629419e5.LJIIJ) {
                return;
            }
            Aweme aweme = (Aweme) obj;
            if (C881070Yac.LIZ(aweme)) {
                return;
            }
            int iLIZLLL = LIZLLL(aweme, c21629419e5);
            int iLJFF = SearchMediaCenter.LJFF(iLIZLLL);
            if (iLIZLLL == -1) {
                return;
            }
            if (((Boolean) SearchDetailBackAnchorAB.LIZ.getValue()).booleanValue() && c21629419e5.LJIILL && this.f.LJI(iLIZLLL) >= 2) {
                EventBusWrapper.post(new C883320YeF(3, "VIDEO_SCROLL_TO", iLIZLLL));
                C1181120gjT.LIZ("AutoPlayManager", "onScrollVideoEvent: isSameAweme");
            } else {
                LJIILLIIL(iLIZLLL, iLJFF);
            }
        }
    }

    public void onVideoEvent(C21629419e5 c21629419e5) {
        boolean z = false;
        if (c21629419e5.LIZ == 21) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            if (SearchMediaCenter.LIZJ != this.b.getActivity().hashCode() && (!C873440Y8d.LIZ || this.b.getActivity() == null || this.b.getActivity().hashCode() != c21629419e5.LJIJJ)) {
                return;
            }
        }
        if (LJIIJ() && c21629419e5.LIZ == 21) {
            Fragment fragment = this.b;
            if (fragment != null && !fragment.isVisible()) {
                return;
            }
            Object obj = c21629419e5.LIZIZ;
            if (obj instanceof Aweme) {
                Aweme aweme = (Aweme) obj;
                int iLIZLLL = LIZLLL(aweme, c21629419e5);
                if (c21629419e5.LJIILLIIL) {
                    EventBusWrapper.post(new C883320YeF(3, "anchor2Feed", this.n.a));
                } else {
                    EventBusWrapper.post(new C883320YeF(3, "anchor2Feed", iLIZLLL));
                }
                if (c21629419e5.LJIIJ) {
                    LIZIZ(aweme, c21629419e5);
                    if (((Boolean) SearchDetailBackAnchorAB.LIZ.getValue()).booleanValue() && c21629419e5.LJIILL && this.f.LJI(iLIZLLL) >= 2) {
                        z = true;
                    }
                    this.k = z;
                }
                LJIILJJIL(c21629419e5.LJFF, aweme, c21629419e5.LIZLLL, !c21629419e5.LJIIIZ);
            }
            this.l = c21629419e5.LJIILLIIL;
        }
    }

    public void LIZIZ(Aweme aweme, C21629419e5 c21629419e5) {
        int iYk1;
        if (aweme == null || !LJIIJ() || C881070Yac.LIZ(aweme)) {
            return;
        }
        int iLIZLLL = LIZLLL(aweme, c21629419e5);
        String aid = aweme.getAid();
        InterfaceC1181330gjo interfaceC1181330gjoLIZ = SearchResultActivityStack.LIZ();
        if (interfaceC1181330gjoLIZ == null) {
            iYk1 = 0;
        } else {
            iYk1 = interfaceC1181330gjoLIZ.C1().Yk1(aid);
        }
        if (iLIZLLL < 0 && iYk1 <= 0) {
            return;
        }
        this.j = iYk1;
        this.i = iLIZLLL;
    }

    public void LJIILLIIL(int i, int i2) {
        EventBusWrapper.post(new C883320YeF(1, "tryScroll", 0));
        this.f.scrollToPositionWithOffset(LIZJ(i), i2);
        EventBusWrapper.post(new C883320YeF(3, "tryScroll", i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryScroll success! position: ");
        sb.append(i);
        sb.append("    offset: ");
        sb.append(i2);
        C1181120gjT.LIZLLL("AutoPlayManager", StringBuilderCache.release(sb));
    }

    public final int LIZLLL(Aweme aweme, C21629419e5 c21629419e5) {
        int i;
        List<Object> listLJJIIZ;
        SearchWeakLiveAladdin searchWeakLiveAladdin;
        Aweme aweme2;
        Integer numLIZ;
        boolean zLLJLILLLLZIIL;
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        int iLJ = SearchMediaCenter.LJ();
        if (iLJ >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findAwemePosition1: return SearchMediaCenter.INSTANCE.getEnterPosition(): ");
            sb.append(iLJ);
            C1181120gjT.LIZLLL("AutoPlayManager", StringBuilderCache.release(sb));
            return iLJ;
        }
        if (iLJ == Integer.MIN_VALUE) {
            C1181120gjT.LIZLLL("AutoPlayManager", "findAwemePosition3: return index == SearchMediaCenter.WITHOUT_SCROLL: -1");
            return -1;
        }
        if (aweme == null) {
            C1181120gjT.LIZLLL("AutoPlayManager", "findAwemePosition4: return awemeInDetailPage == null: -1");
            return -1;
        }
        Fragment fragment = this.b;
        C880790YaA c880790YaA = null;
        if (fragment != null && fragment.getActivity() != null) {
            c880790YaA = (C880790YaA) ViewModelProviders.of(this.b.getActivity()).get(C880790YaA.class);
        }
        if (RerankEnterPositionFixAB.LIZ()) {
            if (c880790YaA != null) {
                i = c880790YaA.a;
            } else {
                i = -1;
            }
        } else {
            i = SearchInnerReRankModel.s;
        }
        if (MixSearchReRankExperiment.LIZ() && i >= 0 && c21629419e5 != null && 21 == c21629419e5.LIZ && c21629419e5.LJIILLIIL && TextUtils.equals("from_search_mix", c21629419e5.LIZJ)) {
            Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
            MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(this.b.getContext());
            if (((Boolean) MultiColumnCheckFix.LIZ.getValue()).booleanValue()) {
                zLLJLILLLLZIIL = C0YQR.LIZIZ(LJ(i), multiColumnViewModelLIZIZ);
            } else {
                zLLJLILLLLZIIL = ISearchService.CC.getOrDefault().LLJLILLLLZIIL();
            }
            if (((Boolean) MixSearchReRankAnchorSettings.LIZ.getValue()).booleanValue() && !zLLJLILLLLZIIL) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("findAwemePosition5-1 single column: return SearchInnerReRankModel.enterPosition: ");
                sb2.append(i);
                C1181120gjT.LIZLLL("AutoPlayManager", StringBuilderCache.release(sb2));
                return i;
            }
            if (((Boolean) MultiColumnFindAwemePositionFix.LIZ.getValue()).booleanValue() && C0YQR.LIZIZ(LJ(i), multiColumnViewModelLIZIZ)) {
                C1181120gjT.LIZLLL("AutoPlayManager", "findAwemePosition5-2 double column: return SearchInnerReRankModel.enterPosition: -1");
                return -1;
            }
        }
        if (GeneralSearchColumnAutoPlayCardWhitelist.LIZ(false) && (numLIZ = this.f2608m.LIZ(aweme)) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("findAwemePosition6: return displayPosition: ");
            sb3.append(numLIZ);
            C1181120gjT.LIZLLL("AutoPlayManager", StringBuilderCache.release(sb3));
            return numLIZ.intValue();
        }
        int searchPosition = aweme.getSearchPosition();
        if (searchPosition >= 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("findAwemePosition7: return awemeInDetailPage.getSearchPosition(): ");
            sb4.append(searchPosition);
            C1181120gjT.LIZLLL("AutoPlayManager", StringBuilderCache.release(sb4));
            return searchPosition;
        }
        String aid = aweme.getAid();
        InterfaceC887870Yla<Object> interfaceC887870Yla = this.h;
        if (interfaceC887870Yla != null && (listLJJIIZ = interfaceC887870Yla.LJJIIZ()) != null) {
            int i2 = 0;
            for (Object obj : listLJJIIZ) {
                if (obj instanceof SearchMixFeed) {
                    SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
                    if (searchMixFeed.isAweme() && searchMixFeed.getAweme() != null && TextUtils.equals(aid, searchMixFeed.getAweme().getAid())) {
                        return i2;
                    }
                    if (searchMixFeed.getFeedType() == 100) {
                        if (searchMixFeed.getAweme() != null && TextUtils.equals(aid, searchMixFeed.getAweme().getAid())) {
                            return i2;
                        }
                    } else {
                        if (searchMixFeed.getMovieInfo() != null && searchMixFeed.getMovieInfo().getAweme() != null && TextUtils.equals(aid, searchMixFeed.getMovieInfo().getAweme().getAid())) {
                            return i2;
                        }
                        if (searchMixFeed.getFeedType() == 16 && searchMixFeed.getFirstEpisodeOfVideoMix() != null && TextUtils.equals(aid, searchMixFeed.getFirstEpisodeOfVideoMix().getAid())) {
                            return i2;
                        }
                        if (searchMixFeed.getFeedType() == 59 && TextUtils.equals(aid, searchMixFeed.getChallengeList().get(0).getAwemes().get(0).getAid())) {
                            return i2;
                        }
                        if (searchMixFeed.getFeedType() == 1048081 && searchMixFeed.getAweme() != null && TextUtils.equals(aid, searchMixFeed.getAweme().getAid())) {
                            return i2;
                        }
                        if (C0YXY.LJ(searchMixFeed)) {
                            Aweme awemeLIZ = C0YXY.LIZ(searchMixFeed);
                            if (awemeLIZ != null && TextUtils.equals(aid, awemeLIZ.getAid())) {
                                return i2;
                            }
                        } else if (searchMixFeed.getFeedType() == 65469 && searchMixFeed.getAdModuleInfo() != null) {
                            Aweme awemeLIZLLL = searchMixFeed.getAdModuleInfo().LIZLLL();
                            if (awemeLIZLLL != null && awemeLIZLLL.isAd() && AwemeRawAdExtensions.LIZIZ(awemeLIZLLL).getAdStyleType() == 8 && TextUtils.equals(aid, awemeLIZLLL.getAid())) {
                                return i2;
                            }
                        } else if (searchMixFeed.getFeedType() == 60 && searchMixFeed.getHotSpot() != null && !CollectionUtils.isEmpty(searchMixFeed.getHotSpot().getAwemeCards())) {
                            Aweme aweme3 = searchMixFeed.getHotSpot().getAwemeCards().get(0);
                            if (aweme3 != null && TextUtils.equals(aid, aweme3.getAid())) {
                                return i2;
                            }
                        } else if ((searchMixFeed.getFeedType() == 67 || searchMixFeed.getFeedType() == 68) && (searchWeakLiveAladdin = searchMixFeed.weakLiveAladdin) != null && !CollectionUtils.isEmpty(searchWeakLiveAladdin.awemeList)) {
                            Aweme aweme4 = searchMixFeed.weakLiveAladdin.awemeList.get(0);
                            if (aweme4 != null && TextUtils.equals(aid, aweme4.getAid())) {
                                return i2;
                            }
                        } else if (searchMixFeed.getFeedType() == 61 && searchMixFeed.getWeakLiveAladdin() != null && !CollectionUtils.isEmpty(searchMixFeed.getWeakLiveAladdin().awemeList)) {
                            Aweme aweme5 = searchMixFeed.getWeakLiveAladdin().awemeList.get(0);
                            if (aweme5 != null && TextUtils.equals(aid, aweme5.getAid())) {
                                return i2;
                            }
                        } else if (searchMixFeed.getFeedType() == 998 && searchMixFeed.getSearchCardInfo() != null) {
                            if (searchMixFeed.getSearchCardInfo().LIZLLL() != null && !CollectionUtils.isEmpty(searchMixFeed.getSearchCardInfo().LIZLLL().getDanmakuVideos()) && (aweme2 = searchMixFeed.getSearchCardInfo().LIZLLL().getDanmakuVideos().get(0)) != null && TextUtils.equals(aid, aweme2.getAid())) {
                                return i2;
                            }
                        } else {
                            if (C0YXY.LIZLLL(aweme, searchMixFeed)) {
                                return i2;
                            }
                            if (C0YXY.LIZJ(aweme, searchMixFeed)) {
                                return i2;
                            }
                        }
                    }
                } else if (obj instanceof DynamicCardData) {
                    DynamicCardData dynamicCardData = (DynamicCardData) obj;
                    if (C0YXY.LJ(dynamicCardData)) {
                        Aweme awemeLIZ2 = C0YXY.LIZ(dynamicCardData);
                        if (awemeLIZ2 != null && TextUtils.equals(aid, awemeLIZ2.getAid())) {
                            return i2;
                        }
                    } else if (C0YXY.LIZLLL(aweme, dynamicCardData)) {
                        return i2;
                    }
                } else {
                    continue;
                }
                i2++;
            }
            C1181120gjT.LIZLLL("AutoPlayManager", "findAwemePosition9: return same aweme no found: -1");
            return -1;
        }
        C1181120gjT.LIZLLL("AutoPlayManager", "findAwemePosition8: return mItems == null: -1");
        return -1;
    }

    public void LJIIZILJ(int i, boolean z, boolean z2) {
        if (this.f == null) {
            return;
        }
        int iLJFF = SearchMediaCenter.LJFF(i) + this.j;
        if (!z2) {
            LJIILLIIL(i, iLJFF);
        } else {
            EventBusWrapper.post(new C883320YeF(3, "tryScrollToAnchor", i));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryScrollToAnchor: isSameAweme, position=");
            sb.append(i);
            sb.append(", offset=");
            sb.append(iLJFF);
            C1181120gjT.LIZ("AutoPlayManager", StringBuilderCache.release(sb));
        }
        this.j = 0;
        C860970XjI.LIZ(this.b);
        if (z) {
            LJIILL(true);
        }
    }

    public void LJIILJJIL(long j, Aweme aweme, String str, boolean z) {
        int i;
        Activity activity;
        boolean z2;
        boolean z3;
        boolean zContains;
        Fragment fragment = this.b;
        if (fragment != null) {
            FragmentActivity activity2 = fragment.getActivity();
            Activity[] activityStack = ActivityStack.getActivityStack();
            int length = activityStack.length;
            while (true) {
                length--;
                if (length >= 0) {
                    activity = activityStack[length];
                    if (activity instanceof SearchResultActivity) {
                        break;
                    }
                } else {
                    activity = null;
                    break;
                }
            }
            if (activity2 == activity) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!C21629219e3.LIZLLL(str) && !TextUtils.equals("playlet", str)) {
                z3 = false;
            } else {
                z3 = true;
            }
            boolean z4 = !TextUtils.equals(str, this.c);
            ArrayList arrayList = (ArrayList) SearchAutoPlayContinueWhitelist.LIZIZ.getValue();
            if (arrayList != null && !TextUtils.isEmpty(this.c)) {
                zContains = arrayList.contains(this.c);
            } else {
                zContains = false;
            }
            if (z2 && !z3 && z4 && !zContains) {
                IPlayerManager iPlayerManagerLIZ = C0Y1L.LIZIZ().LIZ();
                C0Y1L.LIZIZ().LIZLLL(null);
                if (iPlayerManagerLIZ != null) {
                    iPlayerManagerLIZ.release();
                }
                int i2 = C0YVD.LIZJ;
                C0LOC.LIZ.LIZIZ(iPlayerManagerLIZ);
                return;
            }
        }
        if (aweme != null) {
            String strLIZ = p.LIZ(this.d.getIdentifier(), aweme.getAid());
            q qVar = q.a.LIZ;
            p pVarLIZJ = qVar.LIZJ(strLIZ);
            if (pVarLIZJ == null) {
                pVarLIZJ = new p(aweme, new C0Y1C(1), strLIZ);
            }
            pVarLIZJ.LJI = C0Y1L.LIZIZ().LIZ();
            C0Y1L.LIZIZ().LIZLLL(null);
            if (z) {
                i = 3;
            } else {
                i = 4;
            }
            pVarLIZJ.LIZIZ = i;
            pVarLIZJ.LIZLLL = j;
            qVar.LIZLLL(pVarLIZJ, strLIZ);
        }
    }

    public C880740Ya5(C0Z2H c0z2h, Fragment fragment, View view, RecyclerViewAbstract recyclerViewAbstract, InterfaceC884120YfX interfaceC884120YfX, TabFeedModel tabFeedModel, InterfaceC887870Yla interfaceC887870Yla, C0YR8 c0yr8) {
        FragmentActivity activity;
        FragmentActivity activity2;
        ViewModelProvider viewModelProviderOf;
        C880430YZa c880430YZa;
        this.a = c0z2h;
        this.b = fragment;
        this.c = c0z2h.LIZJ;
        this.f = interfaceC884120YfX;
        this.g = tabFeedModel;
        this.h = interfaceC887870Yla;
        this.f2608m = c0yr8;
        if (fragment != null) {
            this.n = C867380Xtd.LIZ(fragment);
        }
        LJII();
        this.e = new SearchScrollStateManager(recyclerViewAbstract, this);
        if (SearchAutoPlayAlgorithmExperiment.LIZ()) {
            this.e.LJII = new SearchHittingArea(view, this.e);
        } else {
            SearchScrollStateManager searchScrollStateManager = this.e;
            searchScrollStateManager.LJII = new v(view, searchScrollStateManager);
        }
        this.e.LJIIIZ = AutoPlayFlingReduceAB.LIZ();
        this.e.LJIIJ = ((Number) AutoPlayFlingStrategy.LIZ.getValue()).intValue();
        if (view != null) {
            Context context = view.getContext();
            AObjectS501S0100000_21 aObjectS501S0100000_21 = new AObjectS501S0100000_21(this, 1);
            C1163530gH6 c1163530gH6LIZ = C880720Ya3.LIZ(context);
            if (c1163530gH6LIZ != null) {
                c1163530gH6LIZ.c = aObjectS501S0100000_21;
            }
        }
        if (this.d == null) {
            this.d = new C880750Ya6(this, fragment);
        }
        if (fragment != null && (activity2 = fragment.getActivity()) != null && (viewModelProviderOf = ViewModelProviders.of(activity2)) != null && (c880430YZa = (C880430YZa) viewModelProviderOf.get(C880430YZa.class)) != null) {
            MutableLiveData<C1175280ga3> mutableLiveDataYk1 = c880430YZa.Yk1();
            this.o = mutableLiveDataYk1;
            if (mutableLiveDataYk1 != null) {
                mutableLiveDataYk1.observe(activity2, new AObserverS251S0100000_21(this, 10));
            }
        }
        LJI();
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            MusicPlayHelper musicPlayHelper = (MusicPlayHelper) ViewModelProviders.of(activity).get(MusicPlayHelper.class);
            this.q = musicPlayHelper;
            musicPlayHelper.Yk1(activity, new AObjectS159S0100000_21(this, 250));
        }
        LJFF();
    }
}
