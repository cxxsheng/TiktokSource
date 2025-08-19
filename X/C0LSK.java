package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LSK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LSK {
    public final String LIZ;

    public C0LSK() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HideRefreshLoadingMessage:%s", this.LIZ);
    }

    public C0LSK(int i) {
        this.LIZ = "hide";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LSK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0LSK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
