package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02AS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AS {

    @SerializedName("aspect_config_map")
    public final Map<String, C02AR> LIZ;

    public final Map<String, C02AR> LIZ() {
        return this.LIZ;
    }

    public C02AS() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClientSmartContentEvaluatorConfigDataV2:%s", this.LIZ);
    }

    public C02AS(Map<String, C02AR> sceneConfigMap) {
        Intrinsics.checkNotNullParameter(sceneConfigMap, "sceneConfigMap");
        this.LIZ = sceneConfigMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02AS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C02AS) obj).LIZ}, new Object[]{this.LIZ});
    }
}
