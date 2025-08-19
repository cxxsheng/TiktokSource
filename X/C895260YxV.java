package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895260YxV {
    public final String LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C895260YxV) {
            return CheckNpe.checkEqual(((C895260YxV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChunkCardReuseInfo:%s,%s", LIZ());
    }

    public C895260YxV(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        this.LIZ = cardId;
        this.LIZIZ = false;
    }
}
