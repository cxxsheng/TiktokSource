package X;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.h;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.13ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20228113ye extends Fragment implements C0XH9<LandingPageMiniAppInfo>, InterfaceC1017920cUF, SceneInterface {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4118m = 0;
    public h c;
    public C19922112qO d;
    public BaseListPresenter<C19922112qO> e;
    public LoadMoreAdapter<RecyclerView.ViewHolder> f;
    public DmtLoadingLayout g;
    public GridLayoutManager h;
    public RecyclerView j;
    public boolean k;
    public boolean l;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp_impl/landingpage/second_page/fragment/TabMiniAppFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TabMiniAppFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<LandingPageMiniAppInfo> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.f;
        if (loadMoreAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
            loadMoreAdapter = null;
        }
        loadMoreAdapter.LLLLJI(1);
    }

    @Override // X.C0XH9
    public final void showLoading() {
        DmtLoadingLayout dmtLoadingLayout = this.g;
        if (dmtLoadingLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoading");
            dmtLoadingLayout = null;
        }
        dmtLoadingLayout.setVisibility(0);
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        BaseListPresenter<C19922112qO> baseListPresenter = this.e;
        if (baseListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            baseListPresenter = null;
        }
        return baseListPresenter.getModel().c;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        BaseListPresenter<C19922112qO> baseListPresenter = this.e;
        BaseListPresenter<C19922112qO> baseListPresenter2 = null;
        if (baseListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            baseListPresenter = null;
        }
        baseListPresenter.unBindModel();
        BaseListPresenter<C19922112qO> baseListPresenter3 = this.e;
        if (baseListPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        } else {
            baseListPresenter2 = baseListPresenter3;
        }
        baseListPresenter2.unBindView();
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        BaseListPresenter<C19922112qO> baseListPresenter = this.e;
        if (baseListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            baseListPresenter = null;
        }
        baseListPresenter.sendRequest(4);
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        DmtLoadingLayout dmtLoadingLayout = this.g;
        RecyclerView recyclerView = null;
        if (dmtLoadingLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoading");
            dmtLoadingLayout = null;
        }
        dmtLoadingLayout.setVisibility(8);
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
        } else {
            recyclerView = recyclerView2;
        }
        recyclerView.setVisibility(8);
    }

    public final void uV() {
        if (getUserVisibleHint() && this.k && !this.l) {
            BaseListPresenter<C19922112qO> baseListPresenter = this.e;
            if (baseListPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                baseListPresenter = null;
            }
            baseListPresenter.sendRequest(1);
            this.l = true;
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.f;
        if (loadMoreAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
            loadMoreAdapter = null;
        }
        loadMoreAdapter.LLLLJI(z ? 1 : 0);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            uV();
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.f;
        if (loadMoreAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
            loadMoreAdapter = null;
        }
        loadMoreAdapter.LLLLJI(2);
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        DmtLoadingLayout dmtLoadingLayout = this.g;
        RecyclerView recyclerView = null;
        if (dmtLoadingLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoading");
            dmtLoadingLayout = null;
        }
        dmtLoadingLayout.setVisibility(8);
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
        } else {
            recyclerView = recyclerView2;
        }
        recyclerView.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i = 1;
        if (arguments != null) {
            i = arguments.getInt("from_source", 1);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("tab_tag")) == null) {
            string = "all";
        }
        Bundle arguments3 = getArguments();
        int i2 = 3;
        if (arguments3 != null) {
            i2 = arguments3.getInt("model_code", 3);
        }
        Bundle arguments4 = getArguments();
        HomePageLandingParam homePageLandingParam = null;
        if (arguments4 != null) {
            string2 = arguments4.getString("log_extra");
        } else {
            string2 = null;
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            serializable = arguments5.getSerializable("homepage_param_dict");
        } else {
            serializable = null;
        }
        if (serializable instanceof HomePageLandingParam) {
            homePageLandingParam = (HomePageLandingParam) serializable;
        }
        this.d = new C19922112qO(i2, i);
        this.c = new h(i, string, string2, homePageLandingParam);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<LandingPageMiniAppInfo> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C20228613yj(1, (LandingPageMiniAppInfo) it.next()));
            }
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = null;
        if (!z) {
            arrayList.add(new C20228613yj(2, null));
        }
        h hVar = this.c;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabMiniAppAdapter");
            hVar = null;
        }
        hVar.setData(arrayList);
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter2 = this.f;
        if (loadMoreAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
        } else {
            loadMoreAdapter = loadMoreAdapter2;
        }
        loadMoreAdapter.LLLLJI(z ? 1 : 0);
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<LandingPageMiniAppInfo> list, boolean z) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = null;
        RecyclerView recyclerView = null;
        if (list == null) {
            DmtLoadingLayout dmtLoadingLayout = this.g;
            if (dmtLoadingLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoading");
                dmtLoadingLayout = null;
            }
            dmtLoadingLayout.setVisibility(8);
            RecyclerView recyclerView2 = this.j;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setVisibility(8);
            return;
        }
        DmtLoadingLayout dmtLoadingLayout2 = this.g;
        if (dmtLoadingLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoading");
            dmtLoadingLayout2 = null;
        }
        dmtLoadingLayout2.setVisibility(8);
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
            recyclerView3 = null;
        }
        recyclerView3.setVisibility(0);
        final ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C20228613yj(1, (LandingPageMiniAppInfo) it.next()));
        }
        h hVar = this.c;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabMiniAppAdapter");
            hVar = null;
        }
        hVar.setData(arrayList);
        if (!z) {
            RecyclerView recyclerView4 = this.j;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
                recyclerView4 = null;
            }
            TimonTransmit.android_view_View_post(recyclerView4, new Runnable() { // from class: X.13yf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView recyclerView5 = this.a.j;
                    h hVar2 = null;
                    if (recyclerView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
                        recyclerView5 = null;
                    }
                    int iComputeVerticalScrollRange = recyclerView5.computeVerticalScrollRange();
                    RecyclerView recyclerView6 = this.a.j;
                    if (recyclerView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
                        recyclerView6 = null;
                    }
                    if (iComputeVerticalScrollRange >= recyclerView6.getHeight()) {
                        arrayList.add(new C20228613yj(2, null));
                        h hVar3 = this.a.c;
                        if (hVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mTabMiniAppAdapter");
                        } else {
                            hVar2 = hVar3;
                        }
                        hVar2.setData(arrayList);
                    }
                }
            });
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter2 = this.f;
        if (loadMoreAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
        } else {
            loadMoreAdapter = loadMoreAdapter2;
        }
        loadMoreAdapter.LLLLJI(z ? 1 : 0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BaseListPresenter<C19922112qO> baseListPresenter = new BaseListPresenter<>();
        this.e = baseListPresenter;
        C19922112qO c19922112qO = this.d;
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = null;
        if (c19922112qO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            c19922112qO = null;
        }
        baseListPresenter.bindModel(c19922112qO);
        BaseListPresenter<C19922112qO> baseListPresenter2 = this.e;
        if (baseListPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            baseListPresenter2 = null;
        }
        baseListPresenter2.LJJ(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pyb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (DmtLoadingLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vq4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DmtLoadingLayout dmtLoadingLayout = this.g;
        if (dmtLoadingLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoading");
            dmtLoadingLayout = null;
        }
        dmtLoadingLayout.setVisibility(8);
        RecyclerView recyclerView = this.j;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
            recyclerView = null;
        }
        recyclerView.setVisibility(4);
        this.h = new GridLayoutManager(view.getContext(), 2);
        h hVar = this.c;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabMiniAppAdapter");
            hVar = null;
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapterLLLLIL = LoadMoreAdapter.LLLLIL(hVar, new InterfaceC20287414Jp() { // from class: X.14Jk
            @Override // X.InterfaceC20287414Jp
            public final AbstractC20287314Jo LIZ(ViewGroup viewGroup) {
                return new C20287014Jl(new C04AU(view.getContext()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(loadMoreAdapterLLLLIL, "create(...)");
        this.f = loadMoreAdapterLLLLIL;
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
            recyclerView2 = null;
        }
        GridLayoutManager gridLayoutManager = this.h;
        if (gridLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridLayoutManager");
            gridLayoutManager = null;
        }
        recyclerView2.setLayoutManager(gridLayoutManager);
        GridLayoutManager gridLayoutManager2 = this.h;
        if (gridLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridLayoutManager");
            gridLayoutManager2 = null;
        }
        gridLayoutManager2.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.13yh
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter2 = this.LIZ.f;
                if (loadMoreAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
                    loadMoreAdapter2 = null;
                }
                if (loadMoreAdapter2.getItemViewType(i) == 1) {
                    return 1;
                }
                return 2;
            }
        });
        final int dimension = (int) getResources().getDimension(R.dimen.__res_0x7f070821);
        final int dimension2 = (int) getResources().getDimension(R.dimen.__res_0x7f070822);
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
            recyclerView3 = null;
        }
        recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.13yg
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view2);
                h hVar2 = this.a.c;
                if (hVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTabMiniAppAdapter");
                    hVar2 = null;
                }
                if (hVar2.getItemViewType(childAdapterPosition) == 1) {
                    if (childAdapterPosition % 2 == 0) {
                        outRect.left = dimension2;
                    } else {
                        outRect.left = dimension;
                        outRect.right = dimension2;
                    }
                    outRect.top = dimension;
                }
            }
        });
        RecyclerView recyclerView4 = this.j;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
            recyclerView4 = null;
        }
        RecyclerView recyclerView5 = this.j;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
            recyclerView5 = null;
        }
        recyclerView4.setOnFlingListener(new C1017930cUG(recyclerView5, this));
        RecyclerView recyclerView6 = this.j;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerResult");
            recyclerView6 = null;
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter2 = this.f;
        if (loadMoreAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
        } else {
            loadMoreAdapter = loadMoreAdapter2;
        }
        recyclerView6.setAdapter(loadMoreAdapter);
        this.k = true;
        uV();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12ab, viewGroup, false);
    }
}
