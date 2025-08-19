package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout;
import com.bytedance.android.shopping.anchorv3.widget.FixedRecyclerView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.headgausee.HeadGaussRecyclerView;
import com.bytedance.android.shopping.anchorv4.widgets.ECCoordinatorRecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Csj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331740Csj {
    public static final int LJIILLIIL = C357840Dtj.LIZ(60);
    public final C331850Csu LIZ;
    public final ViewGroup LIZIZ;
    public final ViewGroup LIZJ;
    public final FrameLayout LIZLLL;
    public final HeadGaussRecyclerView LJ;
    public final FrameLayout LJFF;
    public final UserInteractFrameLayout LJI;
    public final AbstractC331090Crg LJII;
    public C327560Clz LJIIIIZZ;
    public final View LJIIIZ;
    public final LongContentLabelComponentView LJIIJ;
    public final ViewGroup LJIIJJI;
    public final FrameLayout LJIIL;
    public final FrameLayout LJIILIIL;
    public final FrameLayout LJIILJJIL;
    public final ViewGroup LJIILL;

    public final View LIZ() {
        C327560Clz c327560Clz = this.LJIIIIZZ;
        if (c327560Clz == null) {
            return this.LJII;
        }
        return c327560Clz;
    }

    public final C325960CjP LIZIZ() {
        View view = this.LIZJ;
        if (view == null) {
            view = this.LIZ.LIZ;
        }
        return (C325960CjP) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C331740Csj(C331850Csu viewHolder) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        FrameLayout frameLayout;
        HeadGaussRecyclerView headGaussRecyclerView;
        FrameLayout frameLayout2;
        final AbstractC331090Crg fixedRecyclerView;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = viewHolder;
        View view = viewHolder.LIZIZ;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aru);
        } else {
            viewGroup = null;
        }
        this.LIZIZ = viewGroup;
        View view2 = viewHolder.LIZIZ;
        if (view2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.avn);
        } else {
            viewGroup2 = null;
        }
        this.LIZJ = viewGroup2;
        View view3 = viewHolder.LIZIZ;
        if (view3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ava);
        } else {
            frameLayout = null;
        }
        this.LIZLLL = frameLayout;
        View view4 = viewHolder.LIZIZ;
        if (view4 != null) {
            headGaussRecyclerView = (HeadGaussRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.au__res_0x7f0a09e9);
        } else {
            headGaussRecyclerView = null;
        }
        this.LJ = headGaussRecyclerView;
        View view5 = viewHolder.LIZJ;
        if (view5 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.auk);
        } else {
            frameLayout2 = null;
        }
        this.LJFF = frameLayout2;
        UserInteractFrameLayout userInteractFrameLayout = (UserInteractFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.LIZ, R.id.atx);
        this.LJI = userInteractFrameLayout;
        Context context = viewHolder.LIZ.getContext();
        boolean z = C334320Cwt.LJI;
        int i = 6;
        int i2 = 0;
        if (!z && C334320Cwt.LIZLLL) {
            Intrinsics.checkNotNull(context);
            fixedRecyclerView = new ECCoordinatorRecyclerView(context, objArr2 == true ? 1 : 0, i, i2);
        } else {
            Intrinsics.checkNotNull(context);
            fixedRecyclerView = new FixedRecyclerView(context, objArr == true ? 1 : 0, i, i2);
        }
        fixedRecyclerView.setClipToPadding(false);
        fixedRecyclerView.setBackgroundColor(-592135);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fixedRecyclerView, new ViewGroup.LayoutParams(-1, -1));
        if (z) {
            if (userInteractFrameLayout != null) {
                final C327560Clz c327560Clz = new C327560Clz(context);
                c327560Clz.setClipToPadding(true);
                c327560Clz.setBackgroundColor(-592135);
                this.LJIIIIZZ = c327560Clz;
                if (c327560Clz.b == null) {
                    c327560Clz.b = fixedRecyclerView;
                    c327560Clz.a.addView(fixedRecyclerView, 0);
                    fixedRecyclerView.addOnScrollListener(c327560Clz.f);
                }
                fixedRecyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Csl
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view6, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                        if (fixedRecyclerView.getChildCount() != 0 && c327560Clz.LJFF() && c327560Clz.canScrollVertically(-1)) {
                            C327560Clz c327560Clz2 = c327560Clz;
                            c327560Clz2.getClass();
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c327560Clz2) < c327560Clz2.getMainFeedDefaultVisibleHeight()) {
                                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c327560Clz);
                                c327560Clz.scrollBy(0, -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                                fixedRecyclerView.startNestedScroll(2);
                                fixedRecyclerView.scrollBy(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                                fixedRecyclerView.stopNestedScroll();
                                return;
                            }
                            if (!fixedRecyclerView.canScrollVertically(1)) {
                                return;
                            }
                            final C327560Clz c327560Clz3 = c327560Clz;
                            final RecyclerView recyclerView = fixedRecyclerView;
                            TimonTransmit.android_view_View_post(c327560Clz3, new Runnable() { // from class: X.0Csr
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C327560Clz c327560Clz4 = c327560Clz3;
                                    RecyclerView recyclerView2 = recyclerView;
                                    c327560Clz4.getClass();
                                    C331970Ct6.LJ(recyclerView2);
                                }
                            });
                        }
                    }
                });
                userInteractFrameLayout.addView(c327560Clz, 0);
            }
            C327560Clz c327560Clz2 = this.LJIIIIZZ;
            if (c327560Clz2 != null) {
                c327560Clz2.setPadding(0, 0, 0, LJIILLIIL);
            }
        } else {
            if (userInteractFrameLayout != null) {
                userInteractFrameLayout.addView(fixedRecyclerView, 0);
            }
            fixedRecyclerView.setPadding(0, 0, 0, LJIILLIIL);
        }
        this.LJII = fixedRecyclerView;
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.LIZ, R.id.bk4);
        this.LJIIJ = (LongContentLabelComponentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.LIZ, R.id.x8r);
        this.LJIIJJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.LIZ, R.id.u_m_res_0x7f0a8bbd);
        View view6 = viewHolder.LIZIZ;
        this.LJIIL = view6 != null ? (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.auf) : null;
        this.LJIILIIL = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.LIZ, R.id.aue);
        this.LJIILJJIL = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.LIZ, R.id.asx);
        this.LJIILL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.LIZ, R.id.as3);
    }
}
