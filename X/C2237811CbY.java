package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237811CbY {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2237811CbY) {
            return CheckNpe.checkEqual(((C2237811CbY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InLineData:%s,%s", LIZ());
    }

    public C2237811CbY(int i, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = i;
        this.LIZIZ = content;
    }
}
