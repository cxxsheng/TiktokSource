package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342200kvH {
    public final int LIZ;
    public final C1342130kvA LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1342200kvH) {
            return CheckNpe.checkEqual(((C1342200kvH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MovieRenderData:%s,%s", LIZ());
    }

    public C1342200kvH(int i, C1342130kvA model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = i;
        this.LIZIZ = model;
    }
}
