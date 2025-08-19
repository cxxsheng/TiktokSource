package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07tE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2046507tE {
    public final Object LIZ = new Object();

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserAvatarLiveConfig:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2046507tE)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2046507tE) obj).LIZ}, new Object[]{this.LIZ});
    }
}
