package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Yjc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886650Yjc {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C886650Yjc) {
            return CheckNpe.checkEqual(((C886650Yjc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WaterfallCardInsertResult:%s,%s", LIZ());
    }

    public C886650Yjc() {
        this(false, -1);
    }

    public C886650Yjc(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
