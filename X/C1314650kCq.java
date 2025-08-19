package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314650kCq {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobConfig:%s", this.LIZ);
    }

    public C1314650kCq(String noticeType) {
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        this.LIZ = noticeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1314650kCq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1314650kCq) obj).LIZ}, new Object[]{this.LIZ});
    }
}
