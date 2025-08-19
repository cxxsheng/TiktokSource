package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import com.ss.android.ugc.aweme.discover.ui.episode.ui.SelectEpisodesContainerFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1217580hgH extends AmeBaseFragment implements C0XH9<EpisodeData>, InterfaceC1512505pI, InterfaceC1217870hgk {
    public RecyclerView c;
    public C0Z5Q d;
    public BaseAdapter<EpisodeData> e;
    public DmtStatusView f;
    public int h;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3083m;
    public InterfaceC1217640hgN p;
    public int q;
    public Function1<? super Boolean, Unit> r;
    public C1217600hgJ s;
    public String g = "";
    public String n = "";
    public boolean o = true;

    @Override // X.InterfaceC1217870hgk
    public boolean ZK(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/episode/ui/SelectBaseEpisodesFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SelectBaseEpisodesFragment";
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<EpisodeData> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.InterfaceC1217870hgk
    public RecyclerView al() {
        return this.c;
    }

    @Override // X.C0XH9
    public final void showLoading() {
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.showEmpty(true);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Z54, X.0Z5Q, java.lang.Object] */
    public final void initPresenter() {
        ?? r1 = new C0Z54<C1200830hFG>() { // from class: X.0Z5Q
            @Override // X.C0Z54, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                T t2 = this.mModel;
                if (t2 != 0 && this.mView != 0) {
                    int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
                    boolean z = true;
                    if (listQueryType != 1) {
                        if (listQueryType != 2) {
                            if (listQueryType == 4) {
                                C0XH9 c0xh9 = (C0XH9) this.mView;
                                T t3 = this.mModel;
                                List<EpisodeData> list = ((C1200830hFG) t3).a;
                                if (!((C1200830hFG) t3).b || ((AbstractC1023460cdB) t3).isNewDataEmpty()) {
                                    z = false;
                                }
                                c0xh9.onLoadMoreResult(list, z);
                                return;
                            }
                            return;
                        }
                        C0XH9 c0xh92 = (C0XH9) this.mView;
                        T t4 = this.mModel;
                        c0xh92.onLoadLatestResult(((C1200830hFG) t4).a, true ^ ((AbstractC1023460cdB) t4).isNewDataEmpty());
                        return;
                    }
                    if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                        ((C0XH9) this.mView).showLoadEmpty();
                        return;
                    }
                    C0XH9 c0xh93 = (C0XH9) this.mView;
                    T t5 = this.mModel;
                    c0xh93.onRefreshResult(((C1200830hFG) t5).a, ((C1200830hFG) t5).b);
                }
            }

            @Override // X.C0Z54, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                super.onFailed(exc);
            }
        };
        this.d = r1;
        Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.episode.presenter.SearchEpisodePresenter");
        r1.bindModel(new C1200830hFG());
        C0Z5Q c0z5q = this.d;
        if (c0z5q != null) {
            c0z5q.LJJ(this);
        }
    }

    public final void onRefresh() {
        C0Z5Q c0z5q = this.d;
        if (c0z5q != null) {
            c0z5q.sendRequest(1, this.g, Integer.valueOf(this.q * SelectEpisodesContainerFragment.D), Integer.valueOf(SelectEpisodesContainerFragment.D), Integer.valueOf(this.h), 1, Integer.valueOf(this.j), Integer.valueOf(this.l), Integer.valueOf(this.k), Boolean.valueOf(this.f3083m), this.n);
            BaseAdapter<EpisodeData> baseAdapter = this.e;
            if (baseAdapter != null) {
                baseAdapter.showLoadMoreLoading();
            }
        }
    }

    @Override // X.InterfaceC1217870hgk
    public final void rg(InterfaceC1217640hgN interfaceC1217640hgN) {
        this.p = interfaceC1217640hgN;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.showError(false);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.showError(false);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<EpisodeData> list, boolean z) {
        BaseAdapter<EpisodeData> baseAdapter = this.e;
        if (baseAdapter != null) {
            baseAdapter.setData(list);
        }
        BaseAdapter<EpisodeData> baseAdapter2 = this.e;
        if (baseAdapter2 != null) {
            baseAdapter2.resetLoadMoreState();
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<EpisodeData> list, boolean z) {
        BaseAdapter<EpisodeData> baseAdapter = this.e;
        if (baseAdapter != null) {
            baseAdapter.setData(list);
        }
        BaseAdapter<EpisodeData> baseAdapter2 = this.e;
        if (baseAdapter2 != null) {
            baseAdapter2.resetLoadMoreState();
        }
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0hgJ] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rlm);
        if (this.s == null) {
            this.s = new RecyclerView.OnFlingListener() { // from class: X.0hgJ
                @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
                public final boolean onFling(int i, int i2) {
                    InterfaceC1217640hgN interfaceC1217640hgN;
                    RecyclerView recyclerView = this.LIZ.c;
                    if (recyclerView != null && recyclerView.computeVerticalScrollOffset() == 0 && (interfaceC1217640hgN = this.LIZ.p) != null) {
                        ((C1217620hgL) interfaceC1217640hgN).LIZ.dispatchNestedPreFling(i, i2);
                    }
                    return true;
                }
            };
        }
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(this.s);
        }
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uiz);
        this.f = dmtStatusView;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.LIZIZ("加载结果为空", "");
            builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 1873));
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }
}
