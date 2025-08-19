package X;

import Y.ASListenerS14S0100000_23;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.NearbyJankOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.panel.AbsCellFeedFragmentPanel_ViewBinding;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0cU0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1017770cU0 extends AbstractC1979207iN {
    public static int i;
    public final InterfaceC1477705jg a;
    public final InterfaceC1017920cUF b;
    public C1332540kfh c;
    public DmtStatusView d;
    public RecyclerView e;
    public AbstractC1017700cTt f;
    public C1020100cXl g;
    public boolean h;

    public abstract AbstractC1017700cTt LLI();

    public abstract RecyclerView.ItemDecoration LLIFFJFJJ();

    public boolean LLII() {
        return false;
    }

    public abstract RecyclerView.LayoutManager getLayoutManager();

    @Override // X.AbstractC1979207iN, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return true;
    }

    public void LLFZ(RecyclerView.OnScrollListener onScrollListener) {
        RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            return;
        }
        recyclerView.addOnScrollListener(onScrollListener);
    }

    public final void LLIIIL(String str) {
        int iLJIJ;
        if (!TextUtils.isEmpty(str) && (iLJIJ = this.f.LJIJ(str)) >= 0 && !CollectionUtils.isEmpty(this.f.mItems)) {
            AbstractC1017700cTt abstractC1017700cTt = this.f;
            if (abstractC1017700cTt.x != null) {
                abstractC1017700cTt.mItems.remove(iLJIJ - 1);
            } else {
                abstractC1017700cTt.mItems.remove(iLJIJ);
            }
            this.f.notifyItemRemoved(iLJIJ);
            AbstractC1017700cTt abstractC1017700cTt2 = this.f;
            if (abstractC1017700cTt2.x != null) {
                abstractC1017700cTt2.notifyItemRangeChanged(iLJIJ, abstractC1017700cTt2.getItemCount() + 1);
            } else {
                abstractC1017700cTt2.notifyItemRangeChanged(iLJIJ, abstractC1017700cTt2.getItemCount());
            }
            if (this.f.getItemCount() == 0) {
                this.d.setVisibility(0);
                this.d.showEmpty();
                this.f.LLLLLLLLLL();
            }
        }
    }

    @Subscribe
    public void onVideoEvent(C21629419e5 c21629419e5) {
        if (!isViewValid()) {
            return;
        }
        int i2 = c21629419e5.LIZ;
        if (i2 != 2) {
            if (i2 != 13) {
                if (i2 != 21) {
                    if (i2 == 22) {
                        this.f.notifyDataSetChanged();
                        if (this.f.getItemCount() == 0) {
                            this.d.setVisibility(0);
                            this.d.showEmpty();
                            this.f.LLLLLLLLLL();
                            return;
                        }
                        return;
                    }
                    return;
                }
                Aweme aweme = (Aweme) c21629419e5.LIZIZ;
                if (aweme == null) {
                    return;
                }
                LLIIII(this.f.LJIJ(aweme.getAid()));
                return;
            }
            int childCount = this.e.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                RecyclerView.ViewHolder childViewHolder = this.e.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, i3));
                if (childViewHolder instanceof InterfaceC926540a6r) {
                    ((AbstractC874350YBq) childViewHolder).w2();
                }
            }
            return;
        }
        LLIIIL((String) c21629419e5.LIZIZ);
    }

    public void LLIIII(int i2) {
        int i3;
        if (i == 0) {
            i = getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07070d);
        }
        if (i2 != -1 && (this.e.getLayoutManager() instanceof C0M4D)) {
            if (this.e.getLayoutManager() instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.e.getLayoutManager();
                int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
                int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                if ((i2 >= iArrFindFirstVisibleItemPositions[0] || i2 >= iArrFindFirstVisibleItemPositions[1]) && (i2 <= iArrFindLastVisibleItemPositions[0] || i2 <= iArrFindLastVisibleItemPositions[1])) {
                    View viewFindViewByPosition = staggeredGridLayoutManager.findViewByPosition(i2);
                    Rect rect = new Rect();
                    viewFindViewByPosition.getGlobalVisibleRect(rect);
                    int i4 = rect.top;
                    int i5 = rect.bottom;
                    if (LLII()) {
                        i3 = i;
                    } else {
                        i3 = 0;
                    }
                    if (i4 <= i5 - i3) {
                        return;
                    }
                }
            } else if (this.e.getLayoutManager() instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.e.getLayoutManager();
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (i2 >= iFindFirstVisibleItemPosition && i2 <= iFindLastVisibleItemPosition) {
                    return;
                }
            }
            ((C0M4D) this.e.getLayoutManager()).scrollToPositionWithOffset(i2, 0);
            this.h = true;
        }
    }

    public AbstractC1017770cU0(InterfaceC1477705jg interfaceC1477705jg, InterfaceC1017920cUF interfaceC1017920cUF) {
        this.a = interfaceC1477705jg;
        this.b = interfaceC1017920cUF;
    }

    @Override // X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        C1332570kfk c1332570kfk;
        new AbsCellFeedFragmentPanel_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        this.e.setLayoutManager(getLayoutManager());
        this.e.addItemDecoration(LLIFFJFJJ());
        if (NearbyJankOptAB.LJFF && (this instanceof C1006000cB1) && !C464000I1j.LIZIZ()) {
            this.e.setItemAnimator(new DefaultItemAnimator());
        }
        this.f = LLI();
        if (NearbyJankOptAB.LJ && (this instanceof C1006000cB1)) {
            this.g = new C1020100cXl(this.f, true);
        } else {
            this.g = new C1020100cXl(this.f);
        }
        this.e.setAdapter(this.g);
        if (!C464000I1j.LIZIZ()) {
            c1332570kfk = new C1332570kfk();
            this.e.addOnScrollListener(c1332570kfk);
        } else {
            c1332570kfk = null;
        }
        RecyclerView recyclerView = this.e;
        InterfaceC1017920cUF onHasMoreListener = this.b;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onHasMoreListener, "onHasMoreListener");
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0aUP
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i2) {
                super.onScrollStateChanged(recyclerView2, i2);
                if (i2 == 0) {
                    Fresco.getImagePipeline().resume();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i2, int i3) {
                super.onScrolled(recyclerView2, i2, i3);
                if (recyclerView2.getScrollState() == 1) {
                    Fresco.getImagePipeline().resume();
                }
                if (recyclerView2.getScrollState() == 2) {
                    Fresco.getImagePipeline().pause();
                }
            }
        });
        C1017910cUE c1017910cUE = new C1017910cUE(recyclerView, onHasMoreListener);
        c1017910cUE.LJI = 2;
        recyclerView.setOnFlingListener(c1017910cUE);
        this.e = recyclerView;
        this.c = new C1332540kfh(recyclerView, c1332570kfk);
        recyclerView.addOnScrollListener(new ASListenerS14S0100000_23(this, 20));
    }
}
