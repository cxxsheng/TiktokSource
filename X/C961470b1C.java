package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961470b1C {
    public final long LIZ = 0;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961470b1C) {
            return CheckNpe.checkEqual(((C961470b1C) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayInfo:%s,%s", LIZ());
    }

    public C961470b1C(int i) {
        this.LIZIZ = i;
    }
}
