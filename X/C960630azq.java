package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960630azq {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DismissBubbleGuideEvent:%s", this.LIZ);
    }

    public C960630azq(String hideType) {
        Intrinsics.checkNotNullParameter(hideType, "hideType");
        this.LIZ = hideType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960630azq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C960630azq) obj).LIZ}, new Object[]{this.LIZ});
    }
}
