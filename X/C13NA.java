package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13NA, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13NA {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C13NA() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13NA) {
            return CheckNpe.checkEqual(((C13NA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectConfig:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C13NA(int i) {
        this(2, 0, 0);
    }

    public C13NA(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
