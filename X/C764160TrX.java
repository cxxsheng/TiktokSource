package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0TrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764160TrX {
    public final String LIZ = "";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxContainerStates:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C764160TrX)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C764160TrX) obj).LIZ}, new Object[]{this.LIZ});
    }
}
