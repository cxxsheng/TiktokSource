package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970290bFQ {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C970290bFQ) {
            return CheckNpe.checkEqual(((C970290bFQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnHiddenChangedEvent:%s,%s", LIZ());
    }

    public C970290bFQ(boolean z, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = z;
        this.LIZIZ = conversationId;
    }
}
