package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203440hJT {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1203440hJT) {
            return CheckNpe.checkEqual(((C1203440hJT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeleteHistoryParams:%s,%s", LIZ());
    }

    public C1203440hJT(String conversationId, String searchId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        this.LIZ = conversationId;
        this.LIZIZ = searchId;
    }
}
