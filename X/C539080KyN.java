package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0KyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539080KyN {
    public final float LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;

    public C539080KyN() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C539080KyN) {
            return CheckNpe.checkEqual(((C539080KyN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JSBImageOptions:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C539080KyN(int i) {
        this(0, 0, 1.0f, 0L);
    }

    public C539080KyN(int i, int i2, float f, long j) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
    }
}
