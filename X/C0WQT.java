package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WQT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WQT {
    public final String LIZ = "tab_comment";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollToNavEvent:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WQT)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0WQT) obj).LIZ}, new Object[]{this.LIZ});
    }
}
