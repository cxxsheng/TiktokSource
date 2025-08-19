package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Arq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280230Arq {

    @SerializedName("map")
    public final Map<String, C277810Anw> LIZ;

    public final Map<String, C277810Anw> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FpsMonitorExtraSampleHitExperiment$Config:%s", this.LIZ);
    }

    public C280230Arq(Map<String, C277810Anw> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C280230Arq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C280230Arq) obj).LIZ}, new Object[]{this.LIZ});
    }
}
