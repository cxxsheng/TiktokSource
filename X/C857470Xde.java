package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Xde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857470Xde {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C857470Xde) {
            return CheckNpe.checkEqual(((C857470Xde) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DPPPauseModeWordsLayout$ItemWidth:%s,%s", LIZ());
    }

    public C857470Xde(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
