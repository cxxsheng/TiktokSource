package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04DA, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04DA {
    public final String LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04DA) {
            return CheckNpe.checkEqual(((C04DA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdsPreviewWaterMarkConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C04DA(float f, int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = -15.0f;
        this.LJ = 3;
        this.LJFF = 10;
    }
}
