package X;

import Y.ASListenerS13S0200000_40;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.13tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20199013tx implements ViewPager2.PageTransformer {
    public final C0WI4 LIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0WI4] */
    public C20199013tx(final ViewPager2 viewPager2) {
        final RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager2");
        this.LIZ = new Runnable() { // from class: X.0WI4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView2;
                ViewPager2 viewPager22 = viewPager2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                if (viewPager22.isAttachedToWindow()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager22, 0);
                }
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) && (recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    Iterator<View> it = new C0WI3(recyclerView2).iterator();
                    while (true) {
                        C0WI2 c0wi2 = (C0WI2) it;
                        if (c0wi2.hasNext()) {
                            ((View) c0wi2.next()).setTranslationX(0.0f);
                        } else {
                            recyclerView2.requestLayout();
                            return;
                        }
                    }
                }
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager2, 0);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) && (recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            recyclerView.addOnScrollListener(new ASListenerS13S0200000_40(recyclerView, this, 1));
            recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.13ty
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    TimonTransmit.android_view_View_removeCallbacks(recyclerView, this.LIZ);
                }
            });
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public final void transformPage(View page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.setAlpha(1.0f - Math.min(Math.abs(f), 1.0f));
        page.setTranslationX(page.getWidth() * (-f));
    }
}
