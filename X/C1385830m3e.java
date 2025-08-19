package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385830m3e {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1385830m3e) {
            return CheckNpe.checkEqual(((C1385830m3e) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniDoActionParam:%s,%s,%s", LIZ());
    }

    public C1385830m3e(String descriptorSource, String actionKey) {
        Intrinsics.checkNotNullParameter(descriptorSource, "descriptorSource");
        Intrinsics.checkNotNullParameter(actionKey, "actionKey");
        this.LIZ = descriptorSource;
        this.LIZIZ = "DoAction";
        this.LIZJ = actionKey;
    }
}
