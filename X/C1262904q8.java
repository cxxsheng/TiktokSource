package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04q8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1262904q8 {
    public final int LIZ;
    public final String LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1262904q8) {
            return CheckNpe.checkEqual(((C1262904q8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimpleDialogData:%s,%s,%s", LIZ());
    }

    public C1262904q8(int i, String title, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = i;
        this.LIZIZ = title;
        this.LIZJ = z;
    }
}
