package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ay8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959570ay8 {
    public final float LIZ;
    public final float LIZIZ;

    public C959570ay8() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959570ay8) {
            return CheckNpe.checkEqual(((C959570ay8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverScale:%s,%s", LIZ());
    }

    public /* synthetic */ C959570ay8(int i) {
        this(0.75f, 1.3333334f);
    }

    public C959570ay8(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
