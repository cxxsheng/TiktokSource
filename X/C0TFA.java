package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TFA {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TFA) {
            return CheckNpe.checkEqual(((C0TFA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimpleDialogData:%s,%s,%s,%s", LIZ());
    }

    public C0TFA(int i, String title, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = i;
        this.LIZIZ = title;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
