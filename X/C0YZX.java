package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveVerticalDualAutoPlayExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YZX, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YZX implements a0.c, C0Y11 {
    public final C0Z2H a;
    public final InterfaceC884120YfX b;
    public final TabFeedModel c;
    public final InterfaceC887870Yla<Object> d;
    public C880240YYh e;
    public SearchScrollStateManager f;
    public SearchIntermediateViewModel g;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0.c
    public final boolean LJJZZI() {
        return true;
    }

    @Override // X.C0Y11
    public final void jb() {
        if (!SearchLiveVerticalDualAutoPlayExp.LIZ()) {
            return;
        }
        SearchMediaCenter.LIZ.LJIIJJI();
    }

    public final void LIZ() {
        SearchIntermediateViewModel searchIntermediateViewModel;
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        SearchIntermediateViewModel searchIntermediateViewModel2 = this.g;
        if (searchIntermediateViewModel2 != null && searchIntermediateViewModel2.yl1() != null && (searchIntermediateViewModel = this.g) != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
            SearchMediaCenter.LIZ.LIZIZ();
            SearchScrollStateManager searchScrollStateManager = this.f;
            if (searchScrollStateManager != null) {
                Intrinsics.checkNotNull(searchScrollStateManager);
                searchScrollStateManager.LJIJ();
            }
        }
    }

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!SearchLiveVerticalDualAutoPlayExp.LIZ()) {
            return;
        }
        C0YZY.LIZ.LIZ(aweme);
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            SearchMediaCenter.LIZ.LJIILIIL();
        } else {
            SearchMediaCenter.LIZ.LJIIL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C21629419e5 r12) {
        /*
            r11 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.Object r1 = r12.LIZIZ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            r10 = 0
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            if (r1 == 0) goto Lc2
            java.lang.String r6 = r1.getAid()
        L14:
            X.0Yla<java.lang.Object> r0 = r11.d
            if (r0 == 0) goto Lc5
            java.util.List r0 = r0.LJJIIZ()
            if (r0 == 0) goto Lc5
            java.util.Iterator r9 = r0.iterator()
            r5 = 0
            r4 = 0
        L24:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lc5
            java.lang.Object r7 = r9.next()
            int r8 = r4 + 1
            if (r4 >= 0) goto L35
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L35:
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.discover.model.SearchLiveStruct
            java.lang.String r3 = "anchor2Feed"
            r2 = 3
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.discover.model.SearchLiveStruct r7 = (com.ss.android.ugc.aweme.discover.model.SearchLiveStruct) r7
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getLiveAweme()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getLiveAweme()
            if (r0 == 0) goto L7c
            java.lang.String r0 = r0.getAid()
        L4e:
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            if (r0 != 0) goto L6a
        L54:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getReplayAweme()
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getReplayAweme()
            if (r0 == 0) goto L7a
            java.lang.String r0 = r0.getAid()
        L64:
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            if (r0 == 0) goto Lbf
        L6a:
            X.0YfX r0 = r11.b
            if (r0 == 0) goto L71
            r0.LIZ(r4, r5)
        L71:
            X.0YeF r0 = new X.0YeF
            r0.<init>(r2, r3, r4)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            return
        L7a:
            r0 = r10
            goto L64
        L7c:
            r0 = r10
            goto L4e
        L7e:
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.search.model.SearchDynamicPatch
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r7 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r7
            java.util.List r0 = r7.getAwemeList()
            if (r0 == 0) goto Lbf
            java.util.List r1 = r7.getAwemeList()
            java.lang.String r0 = "getAwemeList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lbf
            java.util.List r0 = r7.getAwemeList()
            java.lang.Object r0 = r0.get(r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            if (r0 == 0) goto Lbf
            X.0YfX r0 = r11.b
            if (r0 == 0) goto Lb6
            r0.LIZ(r4, r5)
        Lb6:
            X.0YeF r0 = new X.0YeF
            r0.<init>(r2, r3, r4)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            return
        Lbf:
            r4 = r8
            goto L24
        Lc2:
            r6 = r10
            goto L14
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YZX.onVideoEvent(X.19e5):void");
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0YYh] */
    public C0YZX(C0Z2H c0z2h, final Fragment fragment, View view, InterfaceC884120YfX interfaceC884120YfX, RecyclerViewAbstract recyclerViewAbstract, TabFeedModel tabFeedModel, InterfaceC887870Yla<Object> interfaceC887870Yla) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<C1175280ga3> mutableLiveDataYk1;
        this.a = c0z2h;
        this.b = interfaceC884120YfX;
        this.c = tabFeedModel;
        this.d = interfaceC887870Yla;
        SearchScrollStateManager searchScrollStateManager = new SearchScrollStateManager(recyclerViewAbstract, this);
        this.f = searchScrollStateManager;
        if (view != null) {
            SearchScrollStateManager searchScrollStateManager2 = this.f;
            Intrinsics.checkNotNull(searchScrollStateManager2);
            searchScrollStateManager.LJII = new SearchHittingArea(view, searchScrollStateManager2);
        }
        if (this.e == null) {
            this.e = new InterfaceC872300Y3t() { // from class: X.0YYh
                @Override // X.InterfaceC872300Y3t
                public final /* synthetic */ Object getAdapter() {
                    return null;
                }

                @Override // X.InterfaceC872300Y3t
                public final Fragment getContainerFragment() {
                    return fragment;
                }

                @Override // X.InterfaceC872300Y3t
                public final Context getContext() {
                    Fragment fragment2 = fragment;
                    if (fragment2 != null) {
                        return fragment2.getActivity();
                    }
                    return null;
                }

                @Override // X.InterfaceC872300Y3t
                public final boolean M() {
                    Fragment fragment2 = fragment;
                    if (fragment2 != null && fragment2.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && fragment.getUserVisibleHint()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC872300Y3t
                public final String getIdentifier() {
                    String str;
                    StringBuilder sb = StringBuilderCache.get();
                    C0Z2H c0z2h2 = this.a;
                    if (c0z2h2 != null) {
                        str = c0z2h2.LIZ;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append(hashCode());
                    return StringBuilderCache.release(sb);
                }

                @Override // X.InterfaceC872300Y3t
                public final boolean isActive() {
                    Fragment fragment2 = fragment;
                    if (fragment2 == null || fragment2.getActivity() == null || !fragment.getUserVisibleHint() || fragment.getActivity() == null) {
                        return false;
                    }
                    FragmentActivity activity = fragment.getActivity();
                    Intrinsics.checkNotNull(activity);
                    Integer value = SearchStateViewModel.Yk1(activity).searchState.getValue();
                    if (value == null || value.intValue() != 2) {
                        return false;
                    }
                    return true;
                }
            };
        }
        if (fragment != null) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                ViewModelProvider viewModelProviderOf = ViewModelProviders.of(activity);
                Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
                C880430YZa c880430YZa = (C880430YZa) viewModelProviderOf.get(C880430YZa.class);
                if (c880430YZa != null && (mutableLiveDataYk1 = c880430YZa.Yk1()) != null) {
                    Intrinsics.checkNotNull(mutableLiveDataYk1);
                    mutableLiveDataYk1.observe(activity, new AObjectS159S0100000_21(this, 253));
                }
            }
            if (fragment.getActivity() != null) {
                SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
                Intrinsics.checkNotNull(fragment);
                FragmentActivity activity2 = fragment.getActivity();
                Intrinsics.checkNotNull(activity2);
                companion.getClass();
                this.g = SearchIntermediateViewModel.Companion.LIZIZ(activity2);
                Intrinsics.checkNotNull(fragment);
                FragmentActivity activity3 = fragment.getActivity();
                Intrinsics.checkNotNull(activity3);
                SearchStateViewModel searchStateViewModelYk1 = SearchStateViewModel.Yk1(activity3);
                if (searchStateViewModelYk1 != null && (mutableLiveData = searchStateViewModelYk1.searchState) != null) {
                    Intrinsics.checkNotNull(fragment);
                    SearchObserver searchObserver = new SearchObserver();
                    searchObserver.LIZ(new SearchStateListener() { // from class: X.0YZW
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
                            if (z) {
                                SearchScrollStateManager searchScrollStateManager3 = this.LIZ.f;
                                if (searchScrollStateManager3 != null) {
                                    Intrinsics.checkNotNull(searchScrollStateManager3);
                                    searchScrollStateManager3.LJIJ();
                                    return;
                                }
                                return;
                            }
                            this.LIZ.getClass();
                            SearchMediaCenter.LIZ.LJIIJJI();
                        }
                    });
                    mutableLiveData.observe(fragment, searchObserver);
                }
            }
        }
    }
}
