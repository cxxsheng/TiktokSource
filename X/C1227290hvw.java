package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0hvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227290hvw {
    public static final InterpolatorC1227380hw5 LJIILJJIL = new Interpolator() { // from class: X.0hw5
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
    public final RunnableC1227350hw2 LJIILIIL = new Runnable() { // from class: X.0hw2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1227290hvw c1227290hvw = this.a;
            TimonTransmit.android_view_View_removeCallbacks(c1227290hvw.LJFF, c1227290hvw.LJIILIIL);
            this.a.LJIIL = false;
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZIZ(MotionEvent motionEvent, View view) {
        if (view == 0) {
            return false;
        }
        if (view.canScrollHorizontally(-this.LJIIJ) || ((view instanceof InterfaceC1227390hw6) && ((InterfaceC1227390hw6) view).LIZ())) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                return true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (LIZIZ(motionEvent, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0hw2] */
    public C1227290hvw(Context context, ViewGroup viewGroup, AbstractC1227330hw0 abstractC1227330hw0) {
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
