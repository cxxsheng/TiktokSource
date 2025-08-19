package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404110FmA {
    public final boolean LIZ;
    public final int LIZIZ;
    public final HashMap<String, String> LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404110FmA) {
            return CheckNpe.checkEqual(((C404110FmA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WithFormatParams:%s,%s,%s,%s", LIZ());
    }

    public C404110FmA(boolean z, int i, HashMap<String, String> formatLogExtra, boolean z2) {
        Intrinsics.checkNotNullParameter(formatLogExtra, "formatLogExtra");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = formatLogExtra;
        this.LIZLLL = z2;
    }
}
