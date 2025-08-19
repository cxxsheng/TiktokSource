package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961170b0i {
    public final int LIZ = 1;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961170b0i) {
            return CheckNpe.checkEqual(((C961170b0i) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftVideoEvent:%s,%s,%s", LIZ());
    }

    public C961170b0i(int i, boolean z) {
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
