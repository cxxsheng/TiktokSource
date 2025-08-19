package X;

import Y.ARunnableS38S0101000_23;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.presenter.SearchUserProfileFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0cU6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017830cU6 extends AbstractC1017850cU8 implements C0XH9<Aweme>, InterfaceC869940Xxl<AbstractC874350YBq>, InterfaceC1023630cdS, C0Z31 {
    public C1017860cU9 k;
    public InterfaceC1017820cU5 l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC872300Y3t f2806m;
    public final String n;
    public boolean o;
    public int p;
    public SearchResultParam q;
    public C882630Yd8 r;
    public final C0YWK s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2807t;

    @Override // X.AbstractC1979207iN
    public final void initPanel() {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List list, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    @Override // X.AbstractC1017850cU8
    public final RecyclerView.LayoutManager getLayoutManager() {
        return new WrapGridLayoutManager(getContext(), 2, 0);
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            LLIIIL(true);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        this.r.showLoadMoreLoading();
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onStop() {
        C1332540kfh c1332540kfh;
        super.onStop();
        if (getUserVisibleHint() && (c1332540kfh = this.c) != null) {
            c1332540kfh.LIZIZ();
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        this.k.setRefreshing(false);
        this.e.setVisibility(0);
        this.e.showEmpty();
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
        if (isViewValid() && !this.o) {
            this.k.setRefreshing(true);
        }
    }

    @Override // X.AbstractC1017850cU8
    public final InterfaceC1017870cUA LLI() {
        C882630Yd8 c882630Yd8 = this.r;
        if (c882630Yd8 != null) {
            return c882630Yd8;
        }
        C882630Yd8 c882630Yd82 = new C882630Yd8(this, this.n, this.a, this, this.p, this.f2806m, this.q);
        if (this.s != null) {
            c882630Yd82.N = new C884720YgV(SearchLoadMoreRemainsAB.LIZ(UGCMonitor.TYPE_VIDEO), this.s, c882630Yd82);
        }
        return c882630Yd82;
    }

    @Override // X.C0XH9
    public final void showLoading() {
        if (!isViewValid()) {
            return;
        }
        if (this.r.getItemCount() == 0) {
            this.k.setRefreshing(false);
            DmtStatusView dmtStatusView = this.e;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(0);
                this.e.showLoading();
                return;
            }
            return;
        }
        this.k.setRefreshing(true);
    }

    @Override // X.AbstractC1017850cU8
    public final RecyclerView.ItemDecoration LLIFFJFJJ() {
        int i = this.p;
        if (i == 9) {
            if (ABManager.getInstance().getIntValue(true, "video_search_show_style", 31744, 0) == 5) {
                return new C1017810cU4(8);
            }
            if (ABManager.getInstance().getIntValue(true, "video_search_show_style", 31744, 0) != 3) {
                return new C1017810cU4(1);
            }
        } else if (i == 28) {
            final int iDip2Px = (int) UIUtils.dip2Px(getContext(), 1.0f);
            return new RecyclerView.ItemDecoration(iDip2Px) { // from class: X.0YlQ
                public final int a;
                public final int b = 2;

                {
                    this.a = iDip2Px;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    AbstractC1331840keZ abstractC1331840keZ;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter instanceof C1020100cXl) {
                        C1020100cXl c1020100cXl = (C1020100cXl) adapter;
                        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = c1020100cXl.a;
                        int size = 0;
                        if (adapter2 instanceof AbstractC1331840keZ) {
                            if ((adapter2 instanceof AbstractC1331840keZ) && (abstractC1331840keZ = (AbstractC1331840keZ) adapter2) != null && abstractC1331840keZ.x != null) {
                                size = 1;
                            }
                        } else {
                            size = ((ArrayList) c1020100cXl.LLLLIL()).size();
                        }
                        if (childAdapterPosition < size) {
                            return;
                        } else {
                            childAdapterPosition += size;
                        }
                    }
                    int i2 = this.b;
                    int i3 = childAdapterPosition % i2;
                    int i4 = this.a;
                    outRect.left = (i3 * i4) / i2;
                    outRect.right = i4 - (((i3 + 1) * i4) / i2);
                    if (childAdapterPosition >= i2) {
                        outRect.top = i4;
                    }
                }
            };
        }
        return new C1017890cUC((int) UIUtils.dip2Px(getContext(), 1.0f));
    }

    @Override // X.C0Z31
    public final void Sn(boolean z) {
        this.o = z;
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    public final void LLIIIL(boolean z) {
        C882630Yd8 c882630Yd8 = this.r;
        if (c882630Yd8 != null) {
            c882630Yd8.getClass();
        }
        C1332540kfh c1332540kfh = this.c;
        if (c1332540kfh != null) {
            c1332540kfh.LIZ(false, z);
        }
    }

    @Override // X.AbstractC1979207iN
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C882630Yd8 c882630Yd8 = this.r;
        if (c882630Yd8 != null) {
            c882630Yd8.LLLZL(z);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.r.showLoadMoreError();
    }

    @Subscribe
    public void onDynamicEvent(C10T4 c10t4) {
        if (c10t4.LIZ == 0) {
            LLIIIL(true);
            return;
        }
        C1332540kfh c1332540kfh = this.c;
        if (c1332540kfh == null) {
            return;
        }
        c1332540kfh.LIZIZ();
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.k.setRefreshing(false);
        if (!this.o) {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f11540b).show();
        }
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
        if (isViewValid()) {
            this.r.notifyItemRemoved(i);
            if (i != 0) {
                C882630Yd8 c882630Yd8 = this.r;
                Boolean bool = Boolean.FALSE;
                c882630Yd8.notifyItemChanged(i, bool);
                this.r.notifyItemChanged(i + 1, bool);
                this.r.notifyItemChanged(i + 2, bool);
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.k.setRefreshing(false);
        if (!this.f2807t) {
            this.e.setVisibility(0);
            this.e.showError();
        } else {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8 A[Catch: JSONException -> 0x010d, TryCatch #5 {JSONException -> 0x010d, blocks: (B:32:0x0085, B:34:0x00c8, B:35:0x00d5, B:37:0x00db, B:38:0x00ff, B:31:0x0082), top: B:74:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00db A[Catch: JSONException -> 0x010d, TryCatch #5 {JSONException -> 0x010d, blocks: (B:32:0x0085, B:34:0x00c8, B:35:0x00d5, B:37:0x00db, B:38:0x00ff, B:31:0x0082), top: B:74:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0208  */
    @Override // X.InterfaceC869940Xxl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(androidx.recyclerview.widget.RecyclerView.ViewHolder r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1017830cU6.LJFF(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    @Override // X.AbstractC1017850cU8, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.k = new C1017860cU9((DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73));
        this.r = (C882630Yd8) this.g;
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.k.setRefreshing(false);
        this.r.LLLLZI(list);
        LLIIIL(true);
        if (z) {
            this.r.resetLoadMoreState();
        } else {
            this.r.LLLLLLLLLL();
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.e.reset();
        this.e.setVisibility(8);
        this.k.setRefreshing(false);
        this.f2807t = true;
        this.r.setShowFooter(true);
        this.r.setData(list);
        if (z) {
            this.r.resetLoadMoreState();
        } else {
            this.r.LLLLLLLLLL();
        }
        InterfaceC1017820cU5 interfaceC1017820cU5 = this.l;
        if (interfaceC1017820cU5 != null) {
            interfaceC1017820cU5.LJJIIZ();
        }
        LLIIIL(true);
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        if (!z && !this.o) {
            if (getUserVisibleHint() && getActivity() != null) {
                if (MainActivityTabServiceImpl.LJI().isUnderMainTab(getActivity())) {
                    DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f11226e).show();
                    TimonTransmit.android_view_View_post(this.f, new ARunnableS38S0101000_23(this, 1));
                }
            }
        } else {
            this.r.LLLLZ(list);
            if (!this.o && isActive()) {
                TimonTransmit.android_view_View_post(this.f, new ARunnableS38S0101000_23(this, 1));
                LLIIIL(true);
            }
        }
        this.k.setRefreshing(false);
    }

    public C1017830cU6(SearchResultParam searchResultParam, SearchUserProfileFragment searchUserProfileFragment, SearchUserProfileFragment searchUserProfileFragment2, SearchUserProfileFragment searchUserProfileFragment3, int i, C898220Z5l c898220Z5l) {
        super(searchUserProfileFragment, searchUserProfileFragment3, searchUserProfileFragment2);
        this.n = "others_homepage";
        this.p = i;
        this.f2806m = c898220Z5l;
        this.q = searchResultParam;
        this.s = searchUserProfileFragment3;
    }
}
