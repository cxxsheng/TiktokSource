package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Abb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270160Abb {
    public final String LIZ = "auto";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JoinChorusEvent:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C270160Abb)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C270160Abb) obj).LIZ}, new Object[]{this.LIZ});
    }
}
