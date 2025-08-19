package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708310uRm {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1708310uRm) {
            return CheckNpe.checkEqual(((C1708310uRm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetSug:%s,%s", LIZ());
    }

    public C1708310uRm(String content, String sugId) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sugId, "sugId");
        this.LIZ = content;
        this.LIZIZ = sugId;
    }
}
