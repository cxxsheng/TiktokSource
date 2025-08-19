package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2060807vX {

    @SerializedName("gecko_config")
    public final C2060607vV LIZ;

    @SerializedName("use_sif_sdk")
    public final Boolean LIZIZ;

    @SerializedName("ttdownloader_config")
    public final C2024807pj LIZJ;

    @SerializedName("client_ai_feature_config")
    public final C2061007vZ LIZLLL;

    @SerializedName("smartphone_config")
    public final C2060907vY LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2060807vX)) {
            return false;
        }
        C2060807vX c2060807vX = (C2060807vX) obj;
        return Intrinsics.areEqual(this.LIZ, c2060807vX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2060807vX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2060807vX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2060807vX.LIZLLL) && Intrinsics.areEqual(this.LJ, c2060807vX.LJ);
    }

    public final int hashCode() {
        C2060607vV c2060607vV = this.LIZ;
        int iHashCode = (c2060607vV == null ? 0 : c2060607vV.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        C2024807pj c2024807pj = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2024807pj == null ? 0 : c2024807pj.hashCode())) * 31;
        C2061007vZ c2061007vZ = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2061007vZ == null ? 0 : c2061007vZ.hashCode())) * 31;
        C2060907vY c2060907vY = this.LJ;
        return iHashCode4 + (c2060907vY != null ? c2060907vY.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MannorSettingsModel(geckoConfig=");
        sb.append(this.LIZ);
        sb.append(", useSifSdk=");
        sb.append(this.LIZIZ);
        sb.append(", ttDownloaderConfig=");
        sb.append(this.LIZJ);
        sb.append(", clientAIFeatureConfig=");
        sb.append(this.LIZLLL);
        sb.append(", smartPhoneConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2060607vV LIZ() {
        return this.LIZ;
    }

    public final C2024807pj LIZIZ() {
        return this.LIZJ;
    }

    public C2060807vX() {
        this(null, null, null, null, null);
    }

    public C2060807vX(C2060607vV c2060607vV, Boolean bool, C2024807pj c2024807pj, C2061007vZ c2061007vZ, C2060907vY c2060907vY) {
        this.LIZ = c2060607vV;
        this.LIZIZ = bool;
        this.LIZJ = c2024807pj;
        this.LIZLLL = c2061007vZ;
        this.LJ = c2060907vY;
    }
}
