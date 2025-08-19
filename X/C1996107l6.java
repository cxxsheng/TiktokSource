package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07l6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1996107l6 {
    public static final /* synthetic */ int LIZ = 0;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1996107l6) {
            return CheckNpe.checkEqual(((C1996107l6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileUIUtil$Area:%s,%s,%s,%s", LIZ());
    }
}
