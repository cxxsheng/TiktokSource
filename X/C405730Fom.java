package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405730Fom {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405730Fom) {
            return CheckNpe.checkEqual(((C405730Fom) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchSceneEvent:%s", LIZ());
    }

    public C405730Fom(boolean z) {
        this.LIZ = z;
    }
}
