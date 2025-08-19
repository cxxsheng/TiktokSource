package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Fh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C344601Fh {
    public static Object[] LIZ() {
        return new Object[]{0L, 0L, 0, null, null, null, 0};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C344601Fh)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StoryOneDayParam:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }
}
