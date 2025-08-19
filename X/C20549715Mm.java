package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20549715Mm {
    public final C0UTW LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SaasOpenCityPanelParamModel:%s", this.LIZ);
    }

    public C20549715Mm(C0UTW custom_style) {
        Intrinsics.checkNotNullParameter(custom_style, "custom_style");
        this.LIZ = custom_style;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20549715Mm)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20549715Mm) obj).LIZ}, new Object[]{this.LIZ});
    }
}
