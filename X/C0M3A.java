package X;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouterKt;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimAbility;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentAbility;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFinishType;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataAbility;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailMobAbility;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIAbility;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentsRoot;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M3A, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M3A implements C0LNK, C0LMD, InterfaceC546070LNa, C0LMG, InterfaceC1351270l9u, InterfaceC546320LNz {
    public static final /* synthetic */ int j = 0;
    public final /* synthetic */ DetailFeedUIAbility a;
    public final /* synthetic */ DetailFeedComponentAbility b;
    public final /* synthetic */ DetailFeedDataAbility c;
    public final /* synthetic */ DetailMobAbility d;
    public final /* synthetic */ C0M3B e;
    public final /* synthetic */ DetailFeedAnimAbility f;
    public final FragmentActivity g;
    public final DetailFeedContext h;
    public final Lazy i;

    @Override // X.C0LMD
    public final void LIZ(boolean z) {
        this.a.LIZ(z);
    }

    @Override // X.C0LMD
    public final AbstractFeedAdapter LIZIZ(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        return this.a.LIZIZ(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
    }

    @Override // X.C0LMG
    public final boolean LIZJ() {
        return this.c.LIZJ();
    }

    @Override // X.C0LMD
    public final void LIZLLL(boolean z) {
        this.a.LIZLLL(z);
    }

    @Override // X.C0LMG
    public final void LJ() {
        this.c.LJ();
    }

    @Override // X.C0LMD
    public final boolean LJI() {
        return this.a.LJI();
    }

    @Override // X.C0LMG
    public final boolean LJIIIIZZ(C0LO6 detailDeleteParam, String sourceKey) {
        Intrinsics.checkNotNullParameter(detailDeleteParam, "detailDeleteParam");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        return this.c.LJIIIIZZ(detailDeleteParam, sourceKey);
    }

    @Override // X.C0LMD
    public final void LJIIIZ(Aweme aweme, Aweme aweme2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a.LJIIIZ(aweme, aweme2);
    }

    @Override // X.InterfaceC546320LNz
    public final void LJIIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.e.LJIIJ(aweme);
    }

    @Override // X.C0LMG
    public final C0M0H LJIIL() {
        return this.c.LJIIL();
    }

    @Override // X.C0LMG
    public final boolean LJIILIIL(int i, String sourceKey, List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        return this.c.LJIILIIL(i, sourceKey, awemeList);
    }

    @Override // X.C0LMG
    public final void LJIILJJIL(List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.LJIILJJIL(data);
    }

    @Override // X.C0LMG
    public final void LJIILL() {
        this.c.LJIILL();
    }

    @Override // X.C0LMD
    public final void LJIIZILJ(boolean z) {
        this.a.LJIIZILJ(z);
    }

    @Override // X.C0LMD
    public final boolean LJIJ() {
        return this.a.LJIJ();
    }

    @Override // X.C0LMG
    public final boolean LJIJJLI(int i) {
        return this.c.LJIJJLI(i);
    }

    @Override // X.C0LMD
    public final Boolean LJIL() {
        return this.a.LJIL();
    }

    @Override // X.C0LMD
    public final boolean LJJ() {
        return this.a.LJJ();
    }

    @Override // X.C0LMD
    public final Integer LJJIFFI() {
        return this.a.LJJIFFI();
    }

    @Override // X.C0LMD
    public final boolean LJJII(boolean z) {
        return this.a.LJJII(z);
    }

    @Override // X.C0LMG
    public final boolean LJJIII(int i, String sourceKey, List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        return this.c.LJJIII(i, sourceKey, awemeList);
    }

    @Override // X.C0LMD
    public final void LJJIIJ(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a.LJJIIJ(view, bundle);
    }

    @Override // X.C0LMD
    public final void LJJIIJZLJL(boolean z) {
        this.a.LJJIIJZLJL(z);
    }

    @Override // X.InterfaceC1351270l9u
    public final void LJJIIZI() {
        this.d.LJJIIZI();
    }

    @Override // X.C0LMG
    public final boolean LJJIJ() {
        return this.c.LJJIJ();
    }

    @Override // X.C0LMD
    public final Boolean LJJIJIL() {
        return this.a.LJJIJIL();
    }

    @Override // X.C0LMG
    public final void LJJIJL() {
        this.c.LJJIJL();
    }

    @Override // X.C0LMD
    public final boolean LJJIJLIJ() {
        return this.a.LJJIJLIJ();
    }

    @Override // X.C0LMD
    public final Boolean LJJIL() {
        return this.a.LJJIL();
    }

    @Override // X.C0LMD
    public final Boolean LJJIZ() {
        return this.a.LJJIZ();
    }

    @Override // X.C0LMD
    public final Boolean LJJJIL() {
        return this.a.LJJJIL();
    }

    @Override // X.C0LMD
    public final Boolean LJJJJI() {
        return this.a.LJJJJI();
    }

    @Override // X.C0LMD
    public final String LJJJJIZL() {
        return this.a.LJJJJIZL();
    }

    @Override // X.C0LMD
    public final void LJJJJJ() {
        this.a.LJJJJJ();
    }

    @Override // X.C0LMD
    public final boolean LJJJJL() {
        return this.a.LJJJJL();
    }

    @Override // X.C0LMD
    public final String LJJJJLI() {
        return this.a.LJJJJLI();
    }

    @Override // X.C0LMG
    public final boolean LJJJJLL(C0LO6 detailDeleteParam) {
        Intrinsics.checkNotNullParameter(detailDeleteParam, "detailDeleteParam");
        return this.c.LJJJJLL(detailDeleteParam);
    }

    @Override // X.C0LMG
    public final boolean LJJJJZ(C0LMC view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.c.LJJJJZ(view);
    }

    @Override // X.C0LMD
    public final Boolean LJJJJZI() {
        return this.a.LJJJJZI();
    }

    @Override // X.C0LMG
    public final boolean LJJJLIIL() {
        return this.c.LJJJLIIL();
    }

    @Override // X.C0LMG
    public final void LJJJLL() {
        this.c.LJJJLL();
    }

    @Override // X.InterfaceC1351270l9u
    public final void LJJJLZIJ(boolean z) {
        this.d.LJJJLZIJ(z);
    }

    @Override // X.C0LMD
    public final Float LJJJZ() {
        return this.a.LJJJZ();
    }

    @Override // X.InterfaceC1351270l9u
    public final void LJJLI(Fragment detailPageFragment) {
        Intrinsics.checkNotNullParameter(detailPageFragment, "detailPageFragment");
        this.d.LJJLI(detailPageFragment);
    }

    @Override // X.C0LMG
    public final List<Aweme> LJJLIIIIJ(List<? extends Aweme> list) {
        return this.c.LJJLIIIIJ(list);
    }

    @Override // X.InterfaceC1351270l9u
    public final boolean LJJLIIIJ(Object obj, String panelEventName) {
        Intrinsics.checkNotNullParameter(panelEventName, "panelEventName");
        return this.d.LJJLIIIJ(obj, panelEventName);
    }

    public final void LJJLIIIJJI(boolean z) {
        this.a.LIZJ(z);
    }

    @Override // X.InterfaceC546320LNz
    public final void LJLIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.e.LJLIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterCreateFeedPagerAdapter(PagerAdapter pagerAdapter) {
        this.b.afterCreateFeedPagerAdapter(pagerAdapter);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b.afterOnViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        this.b.afterSaveInstanceState(outState);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterSetAdapterData(C2002307m6 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.afterSetAdapterData(params);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void beforeOnViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b.beforeOnViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void eK() {
        this.b.eK();
    }

    @Override // X.C0LMG
    public final List<Aweme> getInitData() {
        return this.c.getInitData();
    }

    @Override // X.InterfaceC546070LNa
    public final void gt(FeedComponentsRoot root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.b.gt(root);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void handleAfterDetailItemDeletion() {
        this.b.handleAfterDetailItemDeletion();
    }

    @Override // X.C0LMG
    public final boolean hasMore() {
        return this.c.hasMore();
    }

    @Override // X.C0LMD
    public final void initStatusView(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        this.a.initStatusView(statusView);
    }

    @Override // X.C0LMG
    public final void loadMore() {
        this.c.loadMore();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityCreate(Bundle bundle) {
        this.b.onActivityCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityDestroy() {
        this.b.onActivityDestroy();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityPause() {
        this.b.onActivityPause();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityReStart() {
        this.b.onActivityReStart();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityResume() {
        this.b.onActivityResume();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityStart() {
        this.b.onActivityStart();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityStop() {
        this.b.onActivityStop();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailFailed(Exception exc) {
        this.b.onBatchDetailFailed(exc);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailLoading() {
        this.b.onBatchDetailLoading();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onBatchDetailSuccess(List<Aweme> list) {
        this.b.onBatchDetailSuccess(list);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.b.onConfigurationChanged(newConfig);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailFailed(Exception exc) {
        this.b.onDetailFailed(exc);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailFinish(DetailFinishType finishType) {
        Intrinsics.checkNotNullParameter(finishType, "finishType");
        this.b.onDetailFinish(finishType);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailSuccess(Aweme aweme) {
        this.b.onDetailSuccess(aweme);
    }

    @Override // X.C0LNK, X.C0LMD
    public void onDislikeAwemeEvent(C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.onDislikeAwemeEvent(event);
    }

    @Override // X.InterfaceC546320LNz
    public final void onExit() {
        this.e.onExit();
    }

    @Override // X.C0LNK, X.InterfaceC546070LNa, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent, X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        this.b.onInternalEvent(c21629419e5);
    }

    @Override // X.C0LMG
    public final void onLoadMoreResult(List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.onLoadMoreResult(data);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onPull2Leave() {
        this.b.onPull2Leave();
    }

    @Override // X.C0LMG
    public final void onRefreshResult(List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.onRefreshResult(data);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        this.b.onSaveInstanceState(outState);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onWindowFocusChanged(boolean z) {
        this.b.onWindowFocusChanged(z);
    }

    @Override // X.C0LMG
    public final void refresh() {
        this.c.refresh();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void setUserVisibleHint(boolean z) {
        this.b.setUserVisibleHint(z);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final boolean shouldHideComment(Aweme aweme) {
        return this.b.shouldHideComment(aweme);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final boolean shouldInterceptPull2Leave() {
        return this.b.shouldInterceptPull2Leave();
    }

    @Override // X.C0LMD
    public final Boolean showProfile() {
        return this.a.showProfile();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final IDetailFeedContext getDetailFeedContext() {
        return this.h;
    }

    @Override // X.C0LMD
    public final boolean LJJIJIIJI() {
        this.a.LJ();
        return false;
    }

    @Override // X.C0LMD
    public final Integer LJJIJIIJIL() {
        this.a.LJ();
        return null;
    }

    @Override // X.C0LNK
    public final void U11(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        DetailFeedContext detailFeedContext = this.h;
        detailFeedContext.getClass();
        detailFeedContext.b = feedParam;
    }

    @Override // X.C0LNK
    public final void Vm0(C0LMC panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        DetailFeedContext detailFeedContext = this.h;
        detailFeedContext.getClass();
        detailFeedContext.e = panel;
    }

    @Override // X.C0LNK
    public final void iU(C1351240l9r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        DetailFeedContext detailFeedContext = this.h;
        detailFeedContext.getClass();
        detailFeedContext.f = fragment;
    }

    @Override // X.C0LNK
    public final void qw(DetailFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        DetailFeedContext detailFeedContext = this.h;
        detailFeedContext.getClass();
        detailFeedContext.d = fragment;
    }

    @Override // X.C0LNK
    public final void zI0(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        DetailFeedContext detailFeedContext = this.h;
        detailFeedContext.getClass();
        detailFeedContext.a = feedContext;
    }

    public C0M3A(FragmentActivity detailActivity) {
        Intrinsics.checkNotNullParameter(detailActivity, "detailActivity");
        DetailFeedContext detailFeedContext = new DetailFeedContext();
        this.a = new DetailFeedUIAbility(detailActivity, detailFeedContext);
        this.b = new DetailFeedComponentAbility(detailActivity, detailFeedContext);
        this.c = new DetailFeedDataAbility(detailActivity, detailFeedContext);
        this.d = new DetailMobAbility(detailActivity, detailFeedContext);
        this.e = new C0M3B(detailActivity, detailFeedContext);
        this.f = new DetailFeedAnimAbility(detailActivity, detailFeedContext);
        this.g = detailActivity;
        this.h = detailFeedContext;
        this.i = DetailFeedRouterKt.LIZ(detailActivity);
        detailFeedContext.c = detailActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJILLIZJL(boolean r21) {
        /*
            Method dump skipped, instructions count: 973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0M3A.LJJLIIIJILLIZJL(boolean):void");
    }
}
