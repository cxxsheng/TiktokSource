package X;

import Y.ARunnableS171S0200000_40;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.e;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.13yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20229213yp extends Fragment implements C0XH9<LandingPageMiniAppInfo>, InterfaceC1017920cUF, SceneInterface {
    public e c;
    public C19922212qP d;
    public BaseListPresenter<C19922212qP> e;
    public LoadMoreAdapter f;
    public DmtLoadingLayout g;
    public LinearLayout h;
    public LinearLayout j;
    public RecyclerView k;
    public GridLayoutManager l;
    public HomePageLandingParam p;

    /* renamed from: m, reason: collision with root package name */
    public int f4120m = 1;
    public int n = 1;
    public String o = "";
    public Boolean q = Boolean.FALSE;
    public String r = "";

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp_impl/landingpage/second_page/fragment/SearchMiniAppFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchMiniAppFragment";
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
        this.f.LLLLJI(1);
    }

    @Override // X.C0XH9
    public final void showLoading() {
        this.g.setVisibility(0);
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        BaseListPresenter<C19922212qP> baseListPresenter = this.e;
        if (baseListPresenter == null) {
            return false;
        }
        return baseListPresenter.getModel().c;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        BaseListPresenter<C19922212qP> baseListPresenter = this.e;
        if (baseListPresenter != null) {
            baseListPresenter.unBindModel();
            this.e.unBindView();
        }
        C20229713yu.LJI.LIZLLL = null;
        super.onDestroy();
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        BaseListPresenter<C19922212qP> baseListPresenter = this.e;
        if (baseListPresenter == null) {
            return;
        }
        baseListPresenter.sendRequest(4, C20229713yu.LJI.LIZIZ);
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        this.h.setVisibility(0);
        DmtLoadingLayout dmtLoadingLayout = this.g;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setVisibility(8);
        }
        this.k.setVisibility(8);
        if (this.q.booleanValue()) {
            C20231413zB.LJJIII(this.n, 0, this.f4120m, this.r);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.f.LLLLJI(z ? 1 : 0);
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        this.f.LLLLJI(2);
    }

    public final <T extends View> T findViewById(int i) {
        View view = getView();
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            ((ArrayList) this.c.b).clear();
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        this.h.setVisibility(0);
        this.g.setVisibility(8);
        this.k.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f4120m = getArguments().getInt("search_range", 1);
            this.n = getArguments().getInt("enter_from", 1);
            String string = getArguments().getString("log_extra");
            if (string != null) {
                this.o = string;
            }
            this.p = (HomePageLandingParam) getArguments().getSerializable("homepage_param_dict");
            this.q = Boolean.valueOf(getArguments().getBoolean("is_v2", false));
        }
        this.d = new C19922212qP(this.f4120m, this.n, this.q);
        this.c = new e(this.n, this.o, this.q, this.p);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        BaseListPresenter<C19922212qP> baseListPresenter = new BaseListPresenter<>();
        this.e = baseListPresenter;
        baseListPresenter.bindModel(this.d);
        this.e.LJJ(this);
        this.j = (LinearLayout) findViewById(R.id.q_q_res_0x7f0a7295);
        if (this.q.booleanValue()) {
            this.j.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061392));
        }
        this.g = (DmtLoadingLayout) findViewById(R.id.pyb);
        if (this.q.booleanValue()) {
            this.h = (LinearLayout) findViewById(R.id.xdb);
        } else {
            this.h = (LinearLayout) findViewById(R.id.xda);
        }
        this.k = (RecyclerView) findViewById(R.id.vqn);
        this.f = LoadMoreAdapter.LLLLIL(this.c, new InterfaceC20287414Jp() { // from class: X.14Ji
            @Override // X.InterfaceC20287414Jp
            public final AbstractC20287314Jo LIZ(ViewGroup viewGroup) {
                return new C20287014Jl(new C04AU(this.LIZ.getContext()));
            }
        });
        final int dimension = (int) getResources().getDimension(R.dimen.__res_0x7f070821);
        final int dimension2 = (int) getResources().getDimension(R.dimen.__res_0x7f070822);
        final int iDip2Px = (int) UIUtils.dip2Px(getContext(), 24.0f);
        final int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 4.0f);
        if (this.q.booleanValue()) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 1);
            this.l = gridLayoutManager;
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.13yv
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    return 1;
                }
            });
            this.k.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.13yq
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                    if (this.e.c.getItemViewType(childAdapterPosition) == 1) {
                        int i = dimension2;
                        rect.left = i;
                        rect.right = i;
                        rect.top = dimension;
                        return;
                    }
                    if (this.e.c.getItemViewType(childAdapterPosition) != 2) {
                        return;
                    }
                    rect.left = dimension2;
                    rect.top = iDip2Px;
                    rect.bottom = iDip2Px2;
                }
            });
        } else {
            GridLayoutManager gridLayoutManager2 = new GridLayoutManager(getContext(), 2);
            this.l = gridLayoutManager2;
            gridLayoutManager2.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.13ys
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    LoadMoreAdapter loadMoreAdapter = this.LIZ.f;
                    if (loadMoreAdapter == null || loadMoreAdapter.getItemViewType(i) != 1) {
                        return 2;
                    }
                    return 1;
                }
            });
            this.k.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.13yr
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                    if (this.e.c.getItemViewType(childAdapterPosition) == 1) {
                        if ((childAdapterPosition - 1) % 2 == 0) {
                            rect.left = dimension2;
                        } else {
                            rect.left = dimension;
                            rect.right = dimension2;
                        }
                        rect.top = dimension;
                        return;
                    }
                    if (this.e.c.getItemViewType(childAdapterPosition) != 2) {
                        return;
                    }
                    rect.left = dimension2;
                    rect.top = iDip2Px;
                    rect.bottom = iDip2Px2;
                }
            });
        }
        this.k.setLayoutManager(this.l);
        RecyclerView recyclerView = this.k;
        recyclerView.setOnFlingListener(new C1017930cUG(recyclerView, this));
        this.k.setAdapter(this.f);
        this.g.setVisibility(8);
        this.k.setVisibility(4);
        C20229713yu.LJI.LIZLLL = new C20229613yt(this);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<LandingPageMiniAppInfo> list, boolean z) {
        if (!CollectionUtils.isEmpty(list)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C20230213yz(2, null));
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(new C20230213yz(1, list.get(i)));
            }
            if (!z) {
                arrayList.add(new C20230213yz(3, null));
            }
            this.c.setData(this.d.d, arrayList);
        }
        this.f.LLLLJI(z ? 1 : 0);
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<LandingPageMiniAppInfo> list, boolean z) {
        if (list == null) {
            this.h.setVisibility(0);
            this.g.setVisibility(8);
            this.k.setVisibility(8);
            return;
        }
        this.h.setVisibility(8);
        this.g.setVisibility(8);
        this.k.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C20230213yz(2, null));
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(new C20230213yz(1, list.get(i)));
        }
        this.c.setData(this.d.d, arrayList);
        if (!z) {
            TimonTransmit.android_view_View_post(this.k, new ARunnableS171S0200000_40(this, arrayList, 5));
        }
        if (this.q.booleanValue()) {
            C20231413zB.LJJIII(this.n, this.d.d, this.f4120m, this.r);
        }
        this.f.LLLLJI(z ? 1 : 0);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), R.layout.__res_0x7f0d12ba, viewGroup, false);
    }
}
