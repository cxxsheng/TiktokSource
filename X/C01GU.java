package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01GU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GU {
    public static Object[] LIZ() {
        return new Object[]{null, null, null, null, null, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01GU)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonRewardInnerPushParams:%s,%s,%s,%s,%s,%s", LIZ());
    }
}
