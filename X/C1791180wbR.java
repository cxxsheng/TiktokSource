package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791180wbR {

    @SerializedName("enable_get_install_info")
    public final boolean LIZ;

    @SerializedName("promote_icon_limit_config")
    public final C1791170wbQ LIZIZ;

    @SerializedName("promote_detail_limit_config")
    public final C1791170wbQ LIZJ;

    @SerializedName("cloud_game_limit_config")
    public final C1791170wbQ LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1791180wbR)) {
            return false;
        }
        C1791180wbR c1791180wbR = (C1791180wbR) obj;
        return this.LIZ == c1791180wbR.LIZ && Intrinsics.areEqual(this.LIZIZ, c1791180wbR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1791180wbR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1791180wbR.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C1791170wbQ c1791170wbQ = this.LIZIZ;
        int iHashCode = (i + (c1791170wbQ == null ? 0 : c1791170wbQ.hashCode())) * 31;
        C1791170wbQ c1791170wbQ2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1791170wbQ2 == null ? 0 : c1791170wbQ2.hashCode())) * 31;
        C1791170wbQ c1791170wbQ3 = this.LIZLLL;
        return iHashCode2 + (c1791170wbQ3 != null ? c1791170wbQ3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRelatePkgInfoConfig(enableGetInstallInfo=");
        sb.append(this.LIZ);
        sb.append(", promoteIconLimitConfig=");
        sb.append(this.LIZIZ);
        sb.append(", promoteDetailLimitConfig=");
        sb.append(this.LIZJ);
        sb.append(", cloudGameLimitConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1791170wbQ LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final C1791170wbQ LIZJ() {
        return this.LIZJ;
    }

    public final C1791170wbQ LIZLLL() {
        return this.LIZIZ;
    }

    public C1791180wbR() {
        this(false, null, null, null);
    }

    public C1791180wbR(boolean z, C1791170wbQ c1791170wbQ, C1791170wbQ c1791170wbQ2, C1791170wbQ c1791170wbQ3) {
        this.LIZ = z;
        this.LIZIZ = c1791170wbQ;
        this.LIZJ = c1791170wbQ2;
        this.LIZLLL = c1791170wbQ3;
    }
}
