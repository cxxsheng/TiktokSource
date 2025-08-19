package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b13, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961380b13 implements InterfaceC961310b0w {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961380b13) {
            return CheckNpe.checkEqual(((C961380b13) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentTopLabelState:%s,%s", LIZ());
    }

    public C961380b13(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
