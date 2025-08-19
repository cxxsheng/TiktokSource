package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02AW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AW {

    @SerializedName("service")
    public final String LIZ;

    @SerializedName("group")
    public final String LIZIZ;

    @SerializedName("params")
    public final String LIZJ;

    @SerializedName("score_map")
    public final Map<Integer, Integer> LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02AW) {
            return CheckNpe.checkEqual(((C02AW) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EvaluatorConfig:%s,%s,%s,%s", LIZJ());
    }

    public final Map<Integer, Integer> LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C02AW() {
        this("smart_content_evaluate", "", "target_aweme_list", MapsKt__MapsKt.emptyMap());
    }

    public C02AW(String serviceName, String groupName, String paramsName, Map<Integer, Integer> contentScoreMap) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(paramsName, "paramsName");
        Intrinsics.checkNotNullParameter(contentScoreMap, "contentScoreMap");
        this.LIZ = serviceName;
        this.LIZIZ = groupName;
        this.LIZJ = paramsName;
        this.LIZLLL = contentScoreMap;
    }
}
