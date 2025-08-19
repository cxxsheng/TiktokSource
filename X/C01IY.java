package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01IY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IY {
    public final C19355210h9 LIZ;

    public C01IY() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnColdLaunchParam:%s", this.LIZ);
    }

    public C01IY(C19355210h9 c19355210h9) {
        this.LIZ = c19355210h9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01IY)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01IY) obj).LIZ}, new Object[]{this.LIZ});
    }
}
