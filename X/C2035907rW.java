package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07rW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2035907rW {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2035907rW) {
            return CheckNpe.checkEqual(((C2035907rW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentReplyConfig:%s", LIZ());
    }

    public C2035907rW(long j) {
        this.LIZ = j;
    }
}
