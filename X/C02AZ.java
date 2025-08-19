package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02AZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AZ {

    @SerializedName("scene_config")
    public final Map<String, C02AY> LIZ;

    public final Map<String, C02AY> LIZ() {
        return this.LIZ;
    }

    public C02AZ() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedEvaluateConfigV2Data:%s", this.LIZ);
    }

    public C02AZ(Map<String, C02AY> sceneRatio) {
        Intrinsics.checkNotNullParameter(sceneRatio, "sceneRatio");
        this.LIZ = sceneRatio;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02AZ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C02AZ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
