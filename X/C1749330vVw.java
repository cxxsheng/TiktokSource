package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749330vVw {
    public final long LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1749330vVw) {
            return CheckNpe.checkEqual(((C1749330vVw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupMemberTagRequestParams$MemberId:%s,%s", LIZ());
    }

    public C1749330vVw() {
        this(0L, "");
    }

    public C1749330vVw(long j, String memberSecUid) {
        Intrinsics.checkNotNullParameter(memberSecUid, "memberSecUid");
        this.LIZ = j;
        this.LIZIZ = memberSecUid;
    }
}
