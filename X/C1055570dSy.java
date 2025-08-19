package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055570dSy {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1055570dSy) {
            return CheckNpe.checkEqual(((C1055570dSy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentGroupShareData:%s,%s,%s,%s", LIZ());
    }

    public C1055570dSy(String conversationId, long j, String conversationCreateType, String groupName) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(conversationCreateType, "conversationCreateType");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.LIZ = conversationId;
        this.LIZIZ = j;
        this.LIZJ = conversationCreateType;
        this.LIZLLL = groupName;
    }
}
