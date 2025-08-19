package X;

import com.ss.android.ugc.aweme.music.model.OriginalMaterial;
import com.ss.android.ugc.aweme.panel.api.InflowType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kl6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335890kl6 {
    public final InflowType LIZ;
    public final List<OriginalMaterial> LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, String> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1335890kl6) {
            return CheckNpe.checkEqual(((C1335890kl6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetailPanelNetworkManager$AwemeInflowSchemaRequest:%s,%s,%s,%s", LIZ());
    }

    public C1335890kl6(InflowType inflowType, List<OriginalMaterial> material, Map<String, String> activityMobMap, Map<String, String> extraInfo) {
        Intrinsics.checkNotNullParameter(inflowType, "inflowType");
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(activityMobMap, "activityMobMap");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.LIZ = inflowType;
        this.LIZIZ = material;
        this.LIZJ = activityMobMap;
        this.LIZLLL = extraInfo;
    }
}
