package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237871Cbe {
    public final float LIZ;
    public final float LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final Map<String, Integer> LJI;
    public final Map<String, Integer> LJII;
    public final boolean LJIIIIZZ;

    public C2237871Cbe() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, this.LJII, Boolean.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2237871Cbe) {
            return CheckNpe.checkEqual(((C2237871Cbe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlankViewRegionChecker$CheckResult:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C2237871Cbe(int i) {
        this(0.0f, 0.0f, "", 0, 0, 0, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), false);
    }

    public C2237871Cbe(float f, float f2, String blankBitmap, int i, int i2, int i3, Map<String, Integer> elements, Map<String, Integer> validElements, boolean z) {
        Intrinsics.checkNotNullParameter(blankBitmap, "blankBitmap");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(validElements, "validElements");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = blankBitmap;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = elements;
        this.LJII = validElements;
        this.LJIIIIZZ = z;
    }
}
