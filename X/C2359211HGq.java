package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;

/* renamed from: X.1HGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359211HGq {
    public final View LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public final ViewGroup.LayoutParams LJ;

    public C2359211HGq(View view, int i) {
        this.LIZ = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1HGp
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C2359211HGq c2359211HGq = this.a;
                c2359211HGq.getClass();
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(c2359211HGq.LIZ, rect);
                int i2 = rect.bottom - rect.top;
                if (c2359211HGq.LIZJ == 0) {
                    c2359211HGq.LIZJ = c2359211HGq.LIZ.getHeight();
                }
                if (i2 != c2359211HGq.LIZIZ) {
                    int height = c2359211HGq.LIZ.getRootView().getHeight();
                    int i3 = height - i2;
                    if (i3 > height / 4) {
                        ViewGroup.LayoutParams layoutParams = c2359211HGq.LJ;
                        int i4 = height - i3;
                        int i5 = c2359211HGq.LIZLLL;
                        if (i5 <= 0) {
                            i5 = 0;
                        }
                        layoutParams.height = i4 + i5;
                    } else {
                        c2359211HGq.LJ.height = c2359211HGq.LIZJ;
                    }
                    c2359211HGq.LIZ.requestLayout();
                    c2359211HGq.LIZIZ = i2;
                }
            }
        });
        this.LJ = view.getLayoutParams();
        this.LIZLLL = i;
    }
}
