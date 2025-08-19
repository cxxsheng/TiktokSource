package X;

import android.graphics.PointF;
import android.view.MotionEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.139P, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C139P {
    public InterfaceC200056139f LIZ;
    public List<C139U> LIZIZ;
    public C139Z LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public long LJI;
    public C19908012o7 LJII;
    public long LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public float LJIILJJIL;
    public float[] LJIILL;
    public final int LJIILLIIL;

    public abstract float[] LIZIZ(long j, List list);

    public abstract C962240b2R LIZJ(C139E c139e);

    public abstract void LIZLLL(PointF pointF, int i);

    public boolean LJ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return true;
    }

    public abstract int LJI();

    public final float[] LJFF() {
        float[] fArr = this.LJIILL;
        if (fArr != null && fArr.length == LJI()) {
            return fArr;
        }
        float[] fArr2 = new float[LJI()];
        this.LJIILL = fArr2;
        return fArr2;
    }

    public C139P(int i) {
        this.LJIILLIIL = i;
    }

    public void LJII(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int historySize = ev.getHistorySize();
        for (int i = 0; i < historySize; i++) {
            LIZ(ev.getHistoricalX(i), ev.getHistoricalY(i), ev.getHistoricalEventTime(i));
        }
        LIZ(ev.getX(), ev.getY(), ev.getEventTime());
    }

    public final void LIZ(float f, float f2, long j) {
        List<C139U> list = this.LIZIZ;
        if (list != null) {
            list.add(new C139U(f, f2, j, -1, -1.0f, -1.0f, -1, -1.0f, -1.0f, -1));
        }
    }
}
