package X;

import android.content.Context;
import android.view.animation.ScaleAnimation;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.vesdk.VESize;

/* renamed from: X.0SWL, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0SWL implements C0SX0 {
    public final /* synthetic */ C0SXI LIZ;

    public C0SWL(C0SXI c0sxi) {
        this.LIZ = c0sxi;
    }

    public final void LIZ(boolean z) {
        C0S1H c0s1h;
        C0S1H c0s1h2;
        float f = 1.0f;
        if (z) {
            this.LIZ.LJIIIZ(false, false);
            C0SZP c0szp = this.LIZ.LJIIJ;
            if (c0szp != null) {
                if (c0szp.n != null) {
                    Context context = c0szp.d.getContext();
                    int width = c0szp.d.getWidth();
                    int height = c0szp.d.getHeight();
                    int iLIZJ = (int) (C706770RhA.LIZJ(context) - UIUtils.dip2Px(context, 250.0f));
                    float fDip2Px = UIUtils.dip2Px(context, 50.0f);
                    float fDip2Px2 = UIUtils.dip2Px(context, 250.0f);
                    VESize vESizeLJJ = c0szp.n.LJJ();
                    int i = vESizeLJJ.height;
                    int i2 = vESizeLJJ.width;
                    int i3 = width / 2;
                    if (i > i2) {
                        int i4 = (i3 * i) / i2;
                        if (i4 < iLIZJ) {
                            iLIZJ = i4;
                        }
                        float f2 = i;
                        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, (i3 * 1.0f) / i2, 1.0f, (iLIZJ * 1.0f) / f2, 1, 0.5f, 1, 0.5f - (fDip2Px2 / f2));
                        scaleAnimation.setDuration(300L);
                        scaleAnimation.setFillAfter(true);
                        c0szp.c.startAnimation(scaleAnimation);
                    } else {
                        float f3 = (iLIZJ - (fDip2Px / 2.0f)) / height;
                        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, f3, 1.0f, f3, 1, 0.5f, 1, -1.0f);
                        scaleAnimation2.setDuration(300L);
                        scaleAnimation2.setFillAfter(true);
                        c0szp.c.startAnimation(scaleAnimation2);
                    }
                }
                this.LIZ.LJIIJ.LJII(false);
            }
            C0SXL c0sxl = this.LIZ.LJIIJJI;
            if (c0sxl != null && (c0s1h2 = c0sxl.LIZIZ) != null) {
                c0s1h2.LJLJLJ(0.3137255f);
                return;
            }
            return;
        }
        this.LIZ.LJIIIZ(true, false);
        C0SZP c0szp2 = this.LIZ.LJIIJ;
        if (c0szp2 != null) {
            if (c0szp2.n != null) {
                Context context2 = c0szp2.d.getContext();
                int height2 = c0szp2.d.getHeight();
                int width2 = c0szp2.d.getWidth();
                int iLIZJ2 = (int) (C706770RhA.LIZJ(context2) - UIUtils.dip2Px(context2, 250.0f));
                float fDip2Px3 = UIUtils.dip2Px(context2, 50.0f);
                float fDip2Px4 = UIUtils.dip2Px(context2, 250.0f);
                VESize vESizeLJJ2 = c0szp2.n.LJJ();
                int i5 = vESizeLJJ2.height;
                int i6 = vESizeLJJ2.width;
                if (i5 > i6) {
                    int i7 = width2 / 2;
                    if ((height2 * i7) / width2 < iLIZJ2) {
                        iLIZJ2 = (i7 * i5) / i6;
                    }
                    float f4 = (i7 * 1.0f) / i6;
                    float f5 = i5;
                    f = 1.0f;
                    ScaleAnimation scaleAnimation3 = new ScaleAnimation(f4, 1.0f, (iLIZJ2 * 1.0f) / f5, 1.0f, 1, 0.5f, 1, 0.5f - (fDip2Px4 / f5));
                    scaleAnimation3.setDuration(300L);
                    scaleAnimation3.setFillAfter(true);
                    c0szp2.c.startAnimation(scaleAnimation3);
                } else {
                    float f6 = (iLIZJ2 - (fDip2Px3 / 2.0f)) / height2;
                    f = 1.0f;
                    ScaleAnimation scaleAnimation4 = new ScaleAnimation(f6, 1.0f, f6, 1.0f, 1, 0.5f, 1, -1.0f);
                    scaleAnimation4.setDuration(300L);
                    scaleAnimation4.setFillAfter(true);
                    c0szp2.c.startAnimation(scaleAnimation4);
                }
            }
            this.LIZ.LJIIJ.LJII(true);
        }
        C0SXL c0sxl2 = this.LIZ.LJIIJJI;
        if (c0sxl2 == null || (c0s1h = c0sxl2.LIZIZ) == null) {
            return;
        }
        c0s1h.LJLJLJ(f);
    }
}
