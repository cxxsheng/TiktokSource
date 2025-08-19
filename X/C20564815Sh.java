package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15Sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20564815Sh extends C20564715Sg {
    public final long LJIILJJIL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LJIILJJIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20564815Sh) {
            return CheckNpe.checkEqual(((C20564815Sh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShopCommentRequestParams:%s", LIZ());
    }

    public C20564815Sh() {
        this(0L);
    }

    public C20564815Sh(long j) {
        super(null);
        this.LJIILJJIL = j;
    }
}
