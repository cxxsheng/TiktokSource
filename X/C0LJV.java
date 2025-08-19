package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LJV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LJV {
    public final boolean LIZ;
    public final C0LJW LIZIZ;
    public final C0LJY LIZJ;

    public C0LJV() {
        this(false, null, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LJV) {
            return CheckNpe.checkEqual(((C0LJV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AuthorizeResponseState:%s,%s,%s", LIZ());
    }

    public C0LJV(boolean z, C0LJW c0ljw, C0LJY c0ljy, int i) {
        z = (i & 1) != 0 ? false : z;
        c0ljw = (i & 2) != 0 ? null : c0ljw;
        c0ljy = (i & 4) != 0 ? null : c0ljy;
        this.LIZ = z;
        this.LIZIZ = c0ljw;
        this.LIZJ = c0ljy;
    }
}
