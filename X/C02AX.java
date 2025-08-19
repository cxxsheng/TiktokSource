package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02AX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AX {

    @SerializedName("aspect_config_map")
    public final Map<String, C587802Av> LIZ;

    public final Map<String, C587802Av> LIZ() {
        return this.LIZ;
    }

    public C02AX() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentScoreEvaluatorV3ConfigBean:%s", this.LIZ);
    }

    public C02AX(Map<String, C587802Av> aspectConfigs) {
        Intrinsics.checkNotNullParameter(aspectConfigs, "aspectConfigs");
        this.LIZ = aspectConfigs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02AX)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C02AX) obj).LIZ}, new Object[]{this.LIZ});
    }
}
