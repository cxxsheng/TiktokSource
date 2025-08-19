package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C345801Ft {

    @SerializedName("report_rule")
    public final HashMap<String, C361201Lr> LIZ;

    public final HashMap<String, C361201Lr> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardPerfReportConfig:%s", this.LIZ);
    }

    public C345801Ft() {
        this(new HashMap());
    }

    public C345801Ft(HashMap<String, C361201Lr> reportRule) {
        Intrinsics.checkNotNullParameter(reportRule, "reportRule");
        this.LIZ = reportRule;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C345801Ft)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C345801Ft) obj).LIZ}, new Object[]{this.LIZ});
    }
}
