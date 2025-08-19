package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0F1O, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F1O {
    public static final C0F1S LJIIIZ;
    public static final C0F1S LJIIJ;
    public static final C0F1S LJIIJJI;
    public static final /* synthetic */ C0F1O LIZ = new C0F1O();
    public static final C0F1P LIZIZ = new C0F1P(-1.0f, -1.0f);
    public static final C0F1P LIZJ = new C0F1P(0.0f, -1.0f);
    public static final C0F1P LIZLLL = new C0F1P(1.0f, -1.0f);
    public static final C0F1P LJ = new C0F1P(-1.0f, 0.0f);
    public static final C0F1P LJFF = new C0F1P(0.0f, 0.0f);
    public static final C0F1P LJI = new C0F1P(1.0f, 0.0f);
    public static final C0F1P LJII = new C0F1P(-1.0f, 1.0f);
    public static final C0F1P LJIIIIZZ = new C0F1P(0.0f, 1.0f);
    public static final C0F1R LJIIL = new C0F1R(-1.0f);
    public static final C0F1R LJIILIIL = new C0F1R(0.0f);

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0F1S] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0F1S] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0F1S] */
    static {
        final float f = -1.0f;
        final float f2 = 0.0f;
        final float f3 = 1.0f;
        LJIIIZ = new InterfaceC387330F0m(f) { // from class: X.0F1S
            public final float LIZ;

            public final Object[] LIZIZ() {
                return new Object[]{Float.valueOf(this.LIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C0F1S) {
                    return CheckNpe.checkEqual(((C0F1S) obj).LIZIZ(), LIZIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("BiasAlignment$Vertical:%s", LIZIZ());
            }

            {
                this.LIZ = f;
            }

            @Override // X.InterfaceC387330F0m
            public final int LIZ(int i, int i2) {
                return MathKt__MathJVMKt.roundToInt(((i2 - i) / 2.0f) * (1 + this.LIZ));
            }
        };
        LJIIJ = new InterfaceC387330F0m(f2) { // from class: X.0F1S
            public final float LIZ;

            public final Object[] LIZIZ() {
                return new Object[]{Float.valueOf(this.LIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C0F1S) {
                    return CheckNpe.checkEqual(((C0F1S) obj).LIZIZ(), LIZIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("BiasAlignment$Vertical:%s", LIZIZ());
            }

            {
                this.LIZ = f2;
            }

            @Override // X.InterfaceC387330F0m
            public final int LIZ(int i, int i2) {
                return MathKt__MathJVMKt.roundToInt(((i2 - i) / 2.0f) * (1 + this.LIZ));
            }
        };
        LJIIJJI = new InterfaceC387330F0m(f3) { // from class: X.0F1S
            public final float LIZ;

            public final Object[] LIZIZ() {
                return new Object[]{Float.valueOf(this.LIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C0F1S) {
                    return CheckNpe.checkEqual(((C0F1S) obj).LIZIZ(), LIZIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("BiasAlignment$Vertical:%s", LIZIZ());
            }

            {
                this.LIZ = f3;
            }

            @Override // X.InterfaceC387330F0m
            public final int LIZ(int i, int i2) {
                return MathKt__MathJVMKt.roundToInt(((i2 - i) / 2.0f) * (1 + this.LIZ));
            }
        };
    }
}
