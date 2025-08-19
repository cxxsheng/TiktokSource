package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20299114Oc {
    public final long LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20299114Oc) {
            return CheckNpe.checkEqual(((C20299114Oc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractVoteStartDialog$VoteSelectData:%s,%s", LIZ());
    }

    public C20299114Oc() {
        this(0L, "");
    }

    public C20299114Oc(long j, String voteDes) {
        Intrinsics.checkNotNullParameter(voteDes, "voteDes");
        this.LIZ = j;
        this.LIZIZ = voteDes;
    }
}
