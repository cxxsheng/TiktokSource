package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;

/* renamed from: X.0k0H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306860k0H {
    public final View LIZ;
    public int LIZIZ;
    public final ViewGroup.LayoutParams LIZJ;

    public C1306860k0H(View view) {
        if (view != null) {
            this.LIZ = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0k0I
                public final /* synthetic */ boolean a = false;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int navigationBarHeight;
                    C1306860k0H c1306860k0H = this.b;
                    boolean z = this.a;
                    c1306860k0H.getClass();
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(c1306860k0H.LIZ, rect);
                    if (z) {
                        navigationBarHeight = rect.bottom + ScreenUtils.getNavigationBarHeight(c1306860k0H.LIZ.getContext());
                    } else {
                        navigationBarHeight = rect.bottom;
                    }
                    if (navigationBarHeight != c1306860k0H.LIZIZ) {
                        c1306860k0H.LIZJ.height = navigationBarHeight;
                        c1306860k0H.LIZ.requestLayout();
                        c1306860k0H.LIZIZ = navigationBarHeight;
                    }
                }
            });
            this.LIZJ = view.getLayoutParams();
        }
    }
}
