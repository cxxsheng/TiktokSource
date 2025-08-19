package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C347001Gf {
    public C347001Gf() {
        throw null;
    }

    public final Object[] LIZ() {
        Boolean bool = Boolean.FALSE;
        return new Object[]{0, 0, bool, bool, bool, bool, 0};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C347001Gf) {
            return CheckNpe.checkEqual(((C347001Gf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkyLightStyleTextUtils$SkyLightInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }
}
