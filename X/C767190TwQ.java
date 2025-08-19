package X;

import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.preview.ScaleFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767190TwQ {
    public final boolean LIZ;
    public final float LIZIZ;
    public float LIZJ;
    public final long LIZLLL;
    public final UIAreaManagerReason LJ;
    public final boolean LJFF;
    public final float LJI;
    public final int LJII;
    public final float LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final int LJIILIIL;
    public final boolean LJIILJJIL;
    public boolean LJIILL;
    public final ScaleFrom LJIILLIIL;
    public final boolean LJIIZILJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF), Float.valueOf(this.LJI), Integer.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Boolean.valueOf(this.LJIILJJIL), Boolean.valueOf(this.LJIILL), this.LJIILLIIL, Boolean.valueOf(this.LJIIZILJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C767190TwQ) {
            return CheckNpe.checkEqual(((C767190TwQ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScaleParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C767190TwQ LIZ(C767190TwQ c767190TwQ, boolean z, float f, long j, int i) {
        float f2;
        UIAreaManagerReason reason;
        boolean z2;
        float f3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i3;
        boolean z7;
        boolean z8;
        boolean z9;
        long j2 = j;
        float f4 = f;
        boolean z10 = z;
        if ((i & 1) != 0) {
            z10 = c767190TwQ.LIZ;
        }
        float f5 = 0.0f;
        if ((i & 2) != 0) {
            f2 = c767190TwQ.LIZIZ;
        } else {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f4 = c767190TwQ.LIZJ;
        }
        if ((i & 8) != 0) {
            j2 = c767190TwQ.LIZLLL;
        }
        ScaleFrom from = null;
        if ((i & 16) != 0) {
            reason = c767190TwQ.LJ;
        } else {
            reason = null;
        }
        if ((i & 32) != 0) {
            z2 = c767190TwQ.LJFF;
        } else {
            z2 = false;
        }
        if ((i & 64) != 0) {
            f3 = c767190TwQ.LJI;
        } else {
            f3 = 0.0f;
        }
        if ((i & 128) != 0) {
            i2 = c767190TwQ.LJII;
        } else {
            i2 = 0;
        }
        if ((i & 256) != 0) {
            f5 = c767190TwQ.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            z3 = c767190TwQ.LJIIIZ;
        } else {
            z3 = false;
        }
        if ((i & 1024) != 0) {
            z4 = c767190TwQ.LJIIJ;
        } else {
            z4 = false;
        }
        if ((i & 2048) != 0) {
            z5 = c767190TwQ.LJIIJJI;
        } else {
            z5 = false;
        }
        if ((i & 4096) != 0) {
            z6 = c767190TwQ.LJIIL;
        } else {
            z6 = false;
        }
        if ((i & 8192) != 0) {
            i3 = c767190TwQ.LJIILIIL;
        } else {
            i3 = 0;
        }
        if ((i & 16384) != 0) {
            z7 = c767190TwQ.LJIILJJIL;
        } else {
            z7 = false;
        }
        if ((32768 & i) != 0) {
            z8 = c767190TwQ.LJIILL;
        } else {
            z8 = false;
        }
        if ((65536 & i) != 0) {
            from = c767190TwQ.LJIILLIIL;
        }
        if ((i & 131072) != 0) {
            z9 = c767190TwQ.LJIIZILJ;
        } else {
            z9 = false;
        }
        c767190TwQ.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(from, "from");
        return new C767190TwQ(z10, f2, f4, j2, reason, z2, f3, i2, f5, z3, z4, z5, z6, i3, z7, z8, from, z9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C767190TwQ(boolean z, float f, float f2, long j, UIAreaManagerReason uIAreaManagerReason, boolean z2, float f3, int i, float f4, boolean z3, boolean z4, boolean z5, int i2, boolean z6, boolean z7, ScaleFrom scaleFrom, int i3) {
        boolean z8;
        boolean z9 = z7;
        boolean z10 = z6;
        int i4 = i2;
        boolean z11 = z4;
        boolean z12 = z3;
        float f5 = f4;
        int i5 = i;
        ScaleFrom scaleFrom2 = scaleFrom;
        float f6 = f3;
        UIAreaManagerReason uIAreaManagerReason2 = uIAreaManagerReason;
        long j2 = j;
        float f7 = f2;
        boolean z13 = z2;
        boolean z14 = z5;
        float f8 = (i3 & 2) != 0 ? 0.0f : f;
        f7 = (i3 & 4) != 0 ? 0.0f : f7;
        j2 = (i3 & 8) != 0 ? 300L : j2;
        uIAreaManagerReason2 = (i3 & 16) != 0 ? UIAreaManagerReason.PreviewScale : uIAreaManagerReason2;
        z13 = (i3 & 32) != 0 ? false : z13;
        f6 = (i3 & 64) != 0 ? 0.0f : f6;
        i5 = (i3 & 128) != 0 ? 0 : i5;
        f5 = (i3 & 256) != 0 ? 0.0f : f5;
        if ((i3 & 512) != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this(z, f8, f7, j2, uIAreaManagerReason2, z13, f6, i5, f5, z8, (i3 & 1024) != 0 ? false : z12, (i3 & 2048) != 0 ? false : z11, (i3 & 4096) != 0 ? false : z14, (i3 & 8192) != 0 ? 0 : i4, (i3 & 16384) != 0 ? false : z10, (32768 & i3) != 0 ? true : z9, (i3 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0 ? ScaleFrom.DEFAULT : scaleFrom2, false);
    }

    public C767190TwQ(boolean z, float f, float f2, long j, UIAreaManagerReason reason, boolean z2, float f3, int i, float f4, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, boolean z8, ScaleFrom from, boolean z9) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = j;
        this.LJ = reason;
        this.LJFF = z2;
        this.LJI = f3;
        this.LJII = i;
        this.LJIIIIZZ = f4;
        this.LJIIIZ = z3;
        this.LJIIJ = z4;
        this.LJIIJJI = z5;
        this.LJIIL = z6;
        this.LJIILIIL = i2;
        this.LJIILJJIL = z7;
        this.LJIILL = z8;
        this.LJIILLIIL = from;
        this.LJIIZILJ = z9;
    }
}
