package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403220Fkj {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C403220Fkj) {
            return CheckNpe.checkEqual(((C403220Fkj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublicGroupCreateResultEvent:%s,%s", LIZ());
    }

    public C403220Fkj(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = true;
        this.LIZIZ = conversationId;
    }
}
