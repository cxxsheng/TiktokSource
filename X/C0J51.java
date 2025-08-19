package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.base.log.BdpLogger;

/* renamed from: X.0J51, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J51 implements View.OnLayoutChangeListener {
    public final ViewGroup a;
    public final float b;
    public final float c;
    public final /* synthetic */ C0J50 d;

    public final void LIZ(int i) {
        BdpLogger.d("MiniAppContainerView", "before refreshHeight mContainerHeight:", Integer.valueOf(this.d.j), "containerHeight:", Integer.valueOf(i), "mInitHeight:", Integer.valueOf(this.d.k), "mMaxHeight:", Integer.valueOf(this.d.l));
        C0J50 c0j50 = this.d;
        c0j50.j = i;
        if (!c0j50.u.isContainerViewEnableFullScreen()) {
            this.d.l = (int) (r3.j * this.c);
        } else {
            C0J50 c0j502 = this.d;
            c0j502.l = c0j502.j;
        }
        C0J50 c0j503 = this.d;
        int i2 = c0j503.j;
        c0j503.k = (int) (i2 * this.b);
        BdpLogger.d("MiniAppContainerView", "after refreshHeight mContainerHeight:", Integer.valueOf(i2), "mInitHeight:", Integer.valueOf(this.d.k), "mMaxHeight:", Integer.valueOf(this.d.l));
    }

    public C0J51(C0J50 c0j50, ViewGroup viewGroup, float f, float f2) {
        this.d = c0j50;
        this.a = viewGroup;
        this.b = f;
        this.c = f2;
        int i = c0j50.j;
        if (i != 0) {
            LIZ(i);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        if (this.d.j != i9) {
            LIZ(i9);
            this.d.LIZJ(false);
        }
    }
}
