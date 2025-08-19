package X;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960060ayv {
    public final boolean LIZ = false;
    public final int LIZIZ = CameraPositionSearchWaitTime.DEFAULT;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960060ayv) {
            return CheckNpe.checkEqual(((C960060ayv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentListMergeConfigCompat:%s,%s", LIZ());
    }
}
