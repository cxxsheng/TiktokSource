package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1993607kh {
    public final float LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1993607kh) {
            return CheckNpe.checkEqual(((C1993607kh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NowPreviewFpsAndLagCountParams:%s,%s,%s", LIZ());
    }

    public C1993607kh() {
        this(0.0f, 0, false);
    }

    public C1993607kh(float f, int i, boolean z) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
