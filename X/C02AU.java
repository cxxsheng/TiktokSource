package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02AU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AU {

    @SerializedName("scene_config_map")
    public final Map<String, C02AW> LIZ;

    public final Map<String, C02AW> LIZ() {
        return this.LIZ;
    }

    public C02AU() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClientSmartContentEvaluatorConfigData:%s", this.LIZ);
    }

    public C02AU(Map<String, C02AW> sceneConfigMap) {
        Intrinsics.checkNotNullParameter(sceneConfigMap, "sceneConfigMap");
        this.LIZ = sceneConfigMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02AU)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C02AU) obj).LIZ}, new Object[]{this.LIZ});
    }
}
