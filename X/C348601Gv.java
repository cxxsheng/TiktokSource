package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C348601Gv implements InterfaceC348701Gw {
    public final Object[] LIZ() {
        return new Object[]{0, null, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C348601Gv) {
            return CheckNpe.checkEqual(((C348601Gv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzConfigEntity:%s,%s,%s", LIZ());
    }
}
