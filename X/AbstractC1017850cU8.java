package X;

import Y.ASListenerS14S0100000_23;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.panel.AbsSearchFragmentPanel_ViewBinding;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0cU8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1017850cU8 extends AbstractC1979207iN {
    public static int j;
    public final InterfaceC1477705jg a;
    public final InterfaceC1017920cUF b;
    public C1332540kfh c;
    public int d;
    public DmtStatusView e;
    public RecyclerView f;
    public InterfaceC1017870cUA g;
    public C1020100cXl h;
    public boolean i;

    public abstract InterfaceC1017870cUA LLI();

    public abstract RecyclerView.ItemDecoration LLIFFJFJJ();

    public abstract RecyclerView.LayoutManager getLayoutManager();

    @Override // X.AbstractC1979207iN, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public RecyclerView LLFZ() {
        RecyclerView recyclerView = this.f;
        C1315180kDh.LIZIZ(recyclerView, this.b, 2, true);
        return recyclerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLIIII(String str) {
        int iLJIJ;
        if (!TextUtils.isEmpty(str) && (iLJIJ = this.g.LJIJ(str)) >= 0 && !CollectionUtils.isEmpty(this.g.LLJZ())) {
            InterfaceC1017870cUA interfaceC1017870cUA = this.g;
            if (((AbstractC1331840keZ) interfaceC1017870cUA).x != null) {
                interfaceC1017870cUA.LLJZ().remove(iLJIJ - 1);
            } else {
                interfaceC1017870cUA.LLJZ().remove(iLJIJ);
            }
            this.g.notifyItemRemoved(iLJIJ);
            if (((RecyclerView.Adapter) this.g).getItemCount() == 0) {
                this.e.setVisibility(0);
                this.e.showEmpty();
                ((AbstractC1334170kiK) this.g).LLLLLLLLLL();
            }
        }
    }

    @Subscribe
    public void onVideoEvent(C21629419e5 c21629419e5) {
        if (!isViewValid()) {
            return;
        }
        int i = c21629419e5.LIZ;
        if (i != 2) {
            if (i != 13) {
                if (i != 21) {
                    if (i == 22) {
                        this.g.notifyDataSetChanged();
                        if (((RecyclerView.Adapter) this.g).getItemCount() == 0) {
                            this.e.setVisibility(0);
                            this.e.showEmpty();
                            ((AbstractC1334170kiK) this.g).LLLLLLLLLL();
                            return;
                        }
                        return;
                    }
                    return;
                }
                C878160YQh.LIZ.LIZ(null);
                Aweme aweme = (Aweme) c21629419e5.LIZIZ;
                if (aweme == null) {
                    return;
                }
                LLII(this.g.LJIJ(aweme.getAid()), c21629419e5);
                return;
            }
            int childCount = this.f.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                RecyclerView.ViewHolder childViewHolder = this.f.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.f, i2));
                if (childViewHolder.getItemViewType() == 0) {
                    ((AbstractC874350YBq) childViewHolder).w2();
                }
            }
            return;
        }
        LLIIII((String) c21629419e5.LIZIZ);
    }

    public void LLII(int i, C21629419e5 c21629419e5) {
        RecyclerView recyclerView;
        if (j == 0) {
            j = getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07070d);
        }
        if (i != -1 && (this.f.getLayoutManager() instanceof C0M4D)) {
            if (this.f.getLayoutManager() instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f.getLayoutManager();
                if (this.d == 0 && (recyclerView = this.f) != null) {
                    this.d = recyclerView.getHeight();
                }
                staggeredGridLayoutManager.scrollToPositionWithOffset(i, (this.d - UnitUtils.dp2px(200.0d)) / 2);
            } else if (this.f.getLayoutManager() instanceof GridLayoutManager) {
                this.f.getLayoutManager();
                ((C0M4D) this.f.getLayoutManager()).scrollToPositionWithOffset(i, 0);
            }
            this.i = true;
        }
    }

    @Override // X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        C1332570kfk c1332570kfk;
        super.onViewCreated(view, bundle);
        new AbsSearchFragmentPanel_ViewBinding(this, view);
        this.f.setLayoutManager(getLayoutManager());
        this.f.addItemDecoration(LLIFFJFJJ());
        this.f.setItemAnimator(new DefaultItemAnimator());
        this.g = LLI();
        C1020100cXl c1020100cXl = new C1020100cXl((RecyclerView.Adapter) this.g);
        this.h = c1020100cXl;
        this.f.setAdapter(c1020100cXl);
        this.g.LJJIJ();
        if (!C464000I1j.LIZIZ()) {
            c1332570kfk = new C1332570kfk();
            this.f.addOnScrollListener(c1332570kfk);
        } else {
            c1332570kfk = null;
        }
        RecyclerView recyclerViewLLFZ = LLFZ();
        this.f = recyclerViewLLFZ;
        this.c = new C1332540kfh(recyclerViewLLFZ, c1332570kfk);
        recyclerViewLLFZ.addOnScrollListener(new ASListenerS14S0100000_23(this, 23));
    }

    public AbstractC1017850cU8(InterfaceC1477705jg interfaceC1477705jg, C0YWK c0ywk, InterfaceC1017920cUF interfaceC1017920cUF) {
        this.a = interfaceC1477705jg;
        this.b = interfaceC1017920cUF;
    }
}
