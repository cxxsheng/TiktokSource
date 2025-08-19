package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZrE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916850ZrE {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C916850ZrE) {
            return CheckNpe.checkEqual(((C916850ZrE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OtherVisibilityChangeData:%s,%s,%s", LIZ());
    }

    public C916850ZrE(boolean z, String callWidgetTag, String changeWidgetTag) {
        Intrinsics.checkNotNullParameter(callWidgetTag, "callWidgetTag");
        Intrinsics.checkNotNullParameter(changeWidgetTag, "changeWidgetTag");
        this.LIZ = z;
        this.LIZIZ = callWidgetTag;
        this.LIZJ = changeWidgetTag;
    }
}
