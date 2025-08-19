package X;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1ED5, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ED5 {
    public static final C1EDH LJIILJJIL = new Interpolator() { // from class: X.1EDH
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public final OverScroller LIZ;
    public final AbstractC1227330hw0 LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final ViewGroup LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public final C1EDD LJIILIIL = new Runnable() { // from class: X.1EDD
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1ED5 c1ed5 = this.a;
            TimonTransmit.android_view_View_removeCallbacks(c1ed5.LJFF, c1ed5.LJIILIIL);
            this.a.LJIIL = false;
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public final View LIZIZ(View view) {
        if (view == 0) {
            return null;
        }
        if (view.canScrollHorizontally(-this.LJIIJ) || ((view instanceof InterfaceC1227390hw6) && ((InterfaceC1227390hw6) view).LIZ())) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewLIZIZ = LIZIZ(viewGroup.getChildAt(i));
                if (viewLIZIZ != null) {
                    return viewLIZIZ;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EDD] */
    public C1ED5(Context context, ViewGroup viewGroup, AbstractC1227330hw0 abstractC1227330hw0) {
        this.LIZ = new OverScroller(context, LJIILJJIL);
        this.LJFF = viewGroup;
        this.LIZIZ = abstractC1227330hw0;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.LJ = viewConfiguration.getScaledTouchSlop();
        this.LIZJ = viewConfiguration.getScaledMaximumFlingVelocity();
        this.LIZLLL = viewConfiguration.getScaledMinimumFlingVelocity();
    }

    public final int LIZ(int i, int i2, int i3) {
        int iAbs;
        if (i == 0) {
            return 0;
        }
        int width = this.LJFF.getWidth();
        float fMin = Math.min(1.0f, Math.abs(i) / width);
        float f = width / 2;
        float fSin = f + (((float) Math.sin((fMin - 0.5f) * 0.47123894f)) * f);
        int iAbs2 = Math.abs(i2);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(iAbs, 600);
    }
}
