package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1301004wH {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1301004wH) {
            return CheckNpe.checkEqual(((C1301004wH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewToolbarItemData:%s,%s,%s", LIZ());
    }

    public C1301004wH(int i, String label, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ = i;
        this.LIZIZ = label;
        this.LIZJ = z;
    }
}
