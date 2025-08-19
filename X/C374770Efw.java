package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Efw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374770Efw {
    public final C374760Efv LIZ;
    public final C374760Efv LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C374770Efw) {
            return CheckNpe.checkEqual(((C374770Efw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HangoutWidget42Action$Content:%s,%s", LIZ());
    }

    public C374770Efw(C374760Efv first, C374760Efv second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        this.LIZ = first;
        this.LIZIZ = second;
    }
}
