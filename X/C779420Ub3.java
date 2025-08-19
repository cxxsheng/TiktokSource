package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ub3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779420Ub3 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedTaskGuideCardInsertEvent:%s", this.LIZ);
    }

    public C779420Ub3(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = enterFrom;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779420Ub3)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C779420Ub3) obj).LIZ}, new Object[]{this.LIZ});
    }
}
