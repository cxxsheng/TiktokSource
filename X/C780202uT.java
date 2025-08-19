package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02uT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C780202uT {
    public final boolean LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780202uT) {
            return CheckNpe.checkEqual(((C780202uT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FastPlayMode:%s,%s", LIZ());
    }

    public C780202uT(boolean z, float f) {
        this.LIZ = z;
        this.LIZIZ = f;
    }
}
