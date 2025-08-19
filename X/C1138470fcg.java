package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0fcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138470fcg {
    public final int LIZ;
    public final int LIZIZ;

    public C1138470fcg() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1138470fcg) {
            return CheckNpe.checkEqual(((C1138470fcg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToastUtils$CustomConfig:%s,%s", LIZ());
    }

    public /* synthetic */ C1138470fcg(int i) {
        this(16, 20);
    }

    public C1138470fcg(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
