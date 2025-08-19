package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;

/* renamed from: X.0xYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827980xYn {
    public final View LIZ;
    public int LIZIZ;
    public final ViewGroup.LayoutParams LIZJ;

    public C1827980xYn(View view) {
        if (view != null) {
            this.LIZ = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0xYo
                public final /* synthetic */ boolean a = false;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int navigationBarHeight;
                    C1827980xYn c1827980xYn = this.b;
                    boolean z = this.a;
                    c1827980xYn.getClass();
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(c1827980xYn.LIZ, rect);
                    if (z) {
                        navigationBarHeight = rect.bottom + ScreenUtils.getNavigationBarHeight(c1827980xYn.LIZ.getContext());
                    } else {
                        navigationBarHeight = rect.bottom;
                    }
                    if (navigationBarHeight != c1827980xYn.LIZIZ) {
                        c1827980xYn.LIZJ.height = navigationBarHeight;
                        c1827980xYn.LIZ.requestLayout();
                        c1827980xYn.LIZIZ = navigationBarHeight;
                    }
                }
            });
            this.LIZJ = view.getLayoutParams();
        }
    }
}
