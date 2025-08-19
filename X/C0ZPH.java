package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPH, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPH {
    public final String LIZ;
    public final C0ZPG LIZIZ;
    public final C0ZPO LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZPH) {
            return CheckNpe.checkEqual(((C0ZPH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerMultiOutput:%s,%s,%s,%s", LIZ());
    }

    public C0ZPH(String id, C0ZPG input, C0ZPO displayRect, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(displayRect, "displayRect");
        this.LIZ = id;
        this.LIZIZ = input;
        this.LIZJ = displayRect;
        this.LIZLLL = i;
    }
}
