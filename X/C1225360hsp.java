package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225360hsp {
    public int LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1225360hsp) {
            return CheckNpe.checkEqual(((C1225360hsp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchBadgeReplaceSpan$UnderlineParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1225360hsp(int i, int i2, int i3, float f, int i4) {
        float fRoundToInt;
        float fRoundToInt2;
        float fRoundToInt3;
        float fRoundToInt4;
        float fRoundToInt5 = f;
        if ((i4 & 2) != 0) {
            fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + 0.0f;
        } else {
            fRoundToInt = 0.0f;
        }
        if ((i4 & 4) != 0) {
            fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + 0.0f;
        } else {
            fRoundToInt2 = 0.0f;
        }
        if ((i4 & 32) != 0) {
            fRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + 0.0f;
        } else {
            fRoundToInt3 = 0.0f;
        }
        fRoundToInt5 = (i4 & 128) != 0 ? MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + 0.0f : fRoundToInt5;
        if ((i4 & 256) != 0) {
            fRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + 0.0f;
        } else {
            fRoundToInt4 = 0.0f;
        }
        this(fRoundToInt, fRoundToInt2, i, i2, fRoundToInt3, 0.0f, fRoundToInt5, fRoundToInt4, (i4 & 512) != 0 ? 0.0f + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) : 0.0f, i3);
    }

    public C1225360hsp(float f, float f2, int i, int i2, float f3, float f4, float f5, float f6, float f7, int i3) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = f3;
        this.LJI = f4;
        this.LJII = f5;
        this.LJIIIIZZ = f6;
        this.LJIIIZ = f7;
    }
}
