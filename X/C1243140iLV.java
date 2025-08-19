package X;

import com.bytedance.timon.network.downgrade.config.DowngradeSensitiveConfig;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0iLV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243140iLV {
    public final transient Map<String, String> LIZ;

    @SerializedName("params")
    public final Set<String> LIZIZ;

    @SerializedName("match_config")
    public final DowngradeSensitiveConfig LIZJ;

    @SerializedName("is_expired")
    public final boolean LIZLLL;

    @SerializedName("is_downgrade")
    public final boolean LJ;

    @SerializedName("action")
    public final String LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243140iLV) {
            return CheckNpe.checkEqual(((C1243140iLV) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DowngradeResult:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final Set<String> LIZJ() {
        return this.LIZIZ;
    }

    public C1243140iLV() {
        this(MapsKt__MapsKt.emptyMap(), SetsKt__SetsKt.emptySet(), null, false, false, "");
    }

    public static C1243140iLV LIZ(C1243140iLV c1243140iLV, Set set, DowngradeSensitiveConfig downgradeSensitiveConfig, boolean z, String str) {
        return new C1243140iLV(c1243140iLV.LIZ, set, downgradeSensitiveConfig, z, c1243140iLV.LJ, str);
    }

    public C1243140iLV(Map<String, String> map, Set<String> set, DowngradeSensitiveConfig downgradeSensitiveConfig, boolean z, boolean z2, String str) {
        this.LIZ = map;
        this.LIZIZ = set;
        this.LIZJ = downgradeSensitiveConfig;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = str;
    }
}
