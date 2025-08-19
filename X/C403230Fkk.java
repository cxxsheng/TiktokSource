package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fkk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403230Fkk {
    public final long LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C403230Fkk) {
            return CheckNpe.checkEqual(((C403230Fkk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PushRefreshActionBarEvent:%s,%s", LIZ());
    }

    public C403230Fkk(long j, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = j;
        this.LIZIZ = conversationId;
    }
}
