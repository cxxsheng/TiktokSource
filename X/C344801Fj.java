package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C344801Fj {
    public static Object[] LIZ() {
        Boolean bool = Boolean.FALSE;
        return new Object[]{null, bool, bool};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C344801Fj)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMJSBConversationExt:%s,%s,%s", LIZ());
    }
}
