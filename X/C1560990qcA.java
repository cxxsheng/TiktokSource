package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560990qcA {
    public final List<String> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1560990qcA) {
            return CheckNpe.checkEqual(((C1560990qcA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdGeckoConfig:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1560990qcA(List list) {
        this(list, false, true);
    }

    public C1560990qcA(List<String> channels, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        this.LIZ = channels;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
