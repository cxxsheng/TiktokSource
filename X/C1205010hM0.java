package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hM0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205010hM0 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1205010hM0) {
            return CheckNpe.checkEqual(((C1205010hM0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectConversationInfo:%s,%s", LIZ());
    }

    public C1205010hM0(String conversationId, String searchId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        this.LIZ = conversationId;
        this.LIZIZ = searchId;
    }
}
