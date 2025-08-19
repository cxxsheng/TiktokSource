package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0fqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147160fqh {
    public final String LIZ = "dismiss";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogEvent:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1147160fqh)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1147160fqh) obj).LIZ}, new Object[]{this.LIZ});
    }
}
