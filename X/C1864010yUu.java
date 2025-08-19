package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864010yUu {
    public final int LIZ;
    public final C1863900yUj LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1864010yUu) {
            return CheckNpe.checkEqual(((C1864010yUu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IndicatorClickedEvent:%s,%s", LIZ());
    }

    public C1864010yUu(int i, C1863900yUj tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.LIZ = i;
        this.LIZIZ = tab;
    }
}
