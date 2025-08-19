package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C344201Fd {
    public static Object[] LIZ() {
        return new Object[]{Boolean.FALSE, 0, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C344201Fd)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiSearchEnterConfigModel:%s,%s,%s", LIZ());
    }
}
