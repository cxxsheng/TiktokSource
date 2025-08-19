package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470660IQz {
    public final Function0<Boolean> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditTextPanelAction:%s", this.LIZ);
    }

    public C470660IQz(Function0<Boolean> isUseScalePreviewPlan) {
        Intrinsics.checkNotNullParameter(isUseScalePreviewPlan, "isUseScalePreviewPlan");
        this.LIZ = isUseScalePreviewPlan;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470660IQz)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470660IQz) obj).LIZ}, new Object[]{this.LIZ});
    }
}
