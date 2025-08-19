package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06kJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1736406kJ {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1736406kJ) {
            return CheckNpe.checkEqual(((C1736406kJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayResolutionUtil$VSReplayResolution:%s,%s,%s", LIZ());
    }

    public C1736406kJ(String key, String name, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = key;
        this.LIZIZ = name;
        this.LIZJ = i;
    }
}
