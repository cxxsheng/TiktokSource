package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471030ISk {
    public final boolean LIZ = false;
    public final String LIZIZ = "";

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471030ISk) {
            return CheckNpe.checkEqual(((C471030ISk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AssetSourceType:%s,%s", LIZ());
    }
}
