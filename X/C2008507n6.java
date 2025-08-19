package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07n6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2008507n6 {
    public final int LIZ = 1;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2008507n6) {
            return CheckNpe.checkEqual(((C2008507n6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishPlaybackEvent:%s", LIZ());
    }
}
