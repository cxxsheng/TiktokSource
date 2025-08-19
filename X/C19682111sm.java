package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19682111sm {

    @SerializedName("evaluation_info")
    public final C19684311t8 LIZ;

    @SerializedName("show_safe_tag")
    public final Boolean LIZIZ;

    @SerializedName("has_mini_game")
    public final Boolean LIZJ;

    @SerializedName("notice")
    public final C19684911tE LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19682111sm)) {
            return false;
        }
        C19682111sm c19682111sm = (C19682111sm) obj;
        return Intrinsics.areEqual(this.LIZ, c19682111sm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19682111sm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19682111sm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19682111sm.LIZLLL);
    }

    public final int hashCode() {
        C19684311t8 c19684311t8 = this.LIZ;
        int iHashCode = (c19684311t8 == null ? 0 : c19684311t8.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C19684911tE c19684911tE = this.LIZLLL;
        return iHashCode3 + (c19684911tE != null ? c19684911tE.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameBasicInfoData(evaluationInfo=");
        sb.append(this.LIZ);
        sb.append(", showSafeTag=");
        sb.append(this.LIZIZ);
        sb.append(", hasMiniGame=");
        sb.append(this.LIZJ);
        sb.append(", reserveNotice=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19684311t8 LIZ() {
        return this.LIZ;
    }

    public final C19684911tE LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public C19682111sm() {
        this(null, Boolean.FALSE, Boolean.FALSE, null);
    }

    public C19682111sm(C19684311t8 c19684311t8, Boolean bool, Boolean bool2, C19684911tE c19684911tE) {
        this.LIZ = c19684311t8;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = c19684911tE;
    }
}
