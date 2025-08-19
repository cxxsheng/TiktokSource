package X;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IUE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IUE extends C0IUD {
    public final int LIZ = CameraPositionSearchWaitTime.DEFAULT;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IUE) {
            return CheckNpe.checkEqual(((C0IUE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlankCheckResult$Success:%s", LIZ());
    }
}
