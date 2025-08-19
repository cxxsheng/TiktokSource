package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556320qUd {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1556320qUd) {
            return CheckNpe.checkEqual(((C1556320qUd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdHalfWebPageHideParams:%s,%s", LIZ());
    }

    public C1556320qUd(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
