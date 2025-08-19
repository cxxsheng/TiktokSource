package X;

import android.animation.TypeEvaluator;
import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;

/* renamed from: X.1HtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376351HtW implements InterfaceC2376261HtN {
    public static final ArrayList<AbstractC2376471Hti> c = new ArrayList<>();
    public final PointF a;
    public final float[] b;

    public static float LJIIIIZZ(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * f);
    }

    public void LJI() {
    }

    @Override // X.InterfaceC2376261HtN
    public void setEvaluator(TypeEvaluator typeEvaluator) {
    }

    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public ArrayList<AbstractC2376471Hti> LIZLLL() {
        return c;
    }

    public Class getType() {
        return PointF.class;
    }

    public InterfaceC2376271HtO LIZ() {
        return new AbstractC2376391Hta() { // from class: X.1Htc
            {
                super();
            }

            @Override // X.AbstractC2376391Hta, X.InterfaceC2376271HtO
            public float LJIIJ(float f) {
                return ((PointF) this.a.LJ(f)).x;
            }
        };
    }

    public InterfaceC2376281HtP LIZIZ() {
        return new AbstractC2376381HtZ() { // from class: X.1HtX
            {
                super(null);
            }

            @Override // X.AbstractC2376381HtZ, X.InterfaceC2376281HtP
            public int LJIILLIIL(float f) {
                return Math.round(((PointF) this.a.LJ(f)).x);
            }
        };
    }

    public InterfaceC2376271HtO LIZJ() {
        return new AbstractC2376391Hta() { // from class: X.1Htb
            {
                super();
            }

            @Override // X.AbstractC2376391Hta, X.InterfaceC2376271HtO
            public float LJIIJ(float f) {
                return ((PointF) this.a.LJ(f)).y;
            }
        };
    }

    public InterfaceC2376281HtP LJFF() {
        return new AbstractC2376381HtZ() { // from class: X.1HtY
            {
                super(null);
            }

            @Override // X.AbstractC2376381HtZ, X.InterfaceC2376281HtP
            public int LJIILLIIL(float f) {
                return Math.round(((PointF) this.a.LJ(f)).y);
            }
        };
    }

    @Override // X.InterfaceC2376261HtN
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InterfaceC2376261HtN m31clone() {
        try {
            return (InterfaceC2376261HtN) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.gl.ani.glp3", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            return null;
        }
    }

    public C2376351HtW(Path path) {
        this(path, 0.5f);
    }

    private PointF LJIIJJI(int i) {
        int i2 = i * 3;
        int i3 = i2 + 1;
        int i4 = i2 + 2;
        PointF pointF = this.a;
        float[] fArr = this.b;
        pointF.set(fArr[i3], fArr[i4]);
        return this.a;
    }

    @Override // X.InterfaceC2376261HtN
    public Object LJ(float f) {
        int length = this.b.length / 3;
        if (f < 0.0f) {
            return LJIIIZ(f, 0, 1);
        }
        if (f > 1.0f) {
            return LJIIIZ(f, length - 2, length - 1);
        }
        if (f == 0.0f) {
            return LJIIJJI(0);
        }
        if (f == 1.0f) {
            return LJIIJJI(length - 1);
        }
        int i = length - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) / 2;
            float f2 = this.b[i3 * 3];
            if (f < f2) {
                i = i3 - 1;
            } else if (f > f2) {
                i2 = i3 + 1;
            } else {
                return LJIIJJI(i3);
            }
        }
        return LJIIIZ(f, i, i2);
    }

    public C2376351HtW(Path path, float f) {
        this.a = new PointF();
        if (path != null && !path.isEmpty()) {
            this.b = path.approximate(f);
            return;
        }
        throw new IllegalArgumentException("The path must not be null or empty");
    }

    private PointF LJIIIZ(float f, int i, int i2) {
        int i3 = i * 3;
        int i4 = i2 * 3;
        float[] fArr = this.b;
        float f2 = fArr[i3];
        float f3 = (f - f2) / (fArr[i4] - f2);
        float f4 = fArr[i3 + 1];
        float f5 = fArr[i4 + 1];
        float f6 = fArr[i3 + 2];
        float f7 = fArr[i4 + 2];
        this.a.set(LJIIIIZZ(f3, f4, f5), LJIIIIZZ(f3, f6, f7));
        return this.a;
    }
}
