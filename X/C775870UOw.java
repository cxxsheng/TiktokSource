package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775870UOw {
    public final int LIZ;
    public final float LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775870UOw) {
            return CheckNpe.checkEqual(((C775870UOw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterceptInternalContext:%s,%s,%s", LIZ());
    }

    public C775870UOw(int i, float f, int i2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = i2;
    }
}
