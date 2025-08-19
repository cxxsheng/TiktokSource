package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1249, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1249 {

    @SerializedName("is_auto_login")
    public final Boolean LIZ;

    @SerializedName("is_first_login")
    public final Boolean LIZIZ;

    @SerializedName("is_success")
    public final Boolean LIZJ;

    @SerializedName("fail_status")
    public final Integer LIZLLL;

    @SerializedName("fail_msg")
    public final String LJ;

    @SerializedName("is_new_user")
    public final Boolean LJFF;

    @SerializedName("passport_uid")
    public final Long LJI;

    @SerializedName("sdk_open_id")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1249)) {
            return false;
        }
        AnonymousClass1249 anonymousClass1249 = (AnonymousClass1249) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1249.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1249.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1249.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1249.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1249.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass1249.LJFF) && Intrinsics.areEqual(this.LJI, anonymousClass1249.LJI) && Intrinsics.areEqual(this.LJII, anonymousClass1249.LJII);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LJII;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OSDKLoginEvent(isAutoLogin=");
        sb.append(this.LIZ);
        sb.append(", isFirstLogin=");
        sb.append(this.LIZIZ);
        sb.append(", isSuccess=");
        sb.append(this.LIZJ);
        sb.append(", errorCode=");
        sb.append(this.LIZLLL);
        sb.append(", errorMsg=");
        sb.append(this.LJ);
        sb.append(", isNewUser=");
        sb.append(this.LJFF);
        sb.append(", passportUid=");
        sb.append(this.LJI);
        sb.append(", sdkOpenId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1249() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.TRUE, 0, "", Boolean.FALSE, 0L, "");
    }

    public AnonymousClass1249(Boolean bool) {
        this(bool, Boolean.FALSE, Boolean.TRUE, 0, "", Boolean.FALSE, 0L, "");
    }

    public AnonymousClass1249(Boolean bool, Boolean bool2) {
        this(bool, bool2, Boolean.TRUE, 0, "", Boolean.FALSE, 0L, "");
    }

    public AnonymousClass1249(Boolean bool, Boolean bool2, Boolean bool3) {
        this(bool, bool2, bool3, 0, "", Boolean.FALSE, 0L, "");
    }

    public AnonymousClass1249(Boolean bool, Boolean bool2, Boolean bool3, Integer num) {
        this(bool, bool2, bool3, num, "", Boolean.FALSE, 0L, "");
    }

    public AnonymousClass1249(Boolean bool, Boolean bool2, Boolean bool3, Integer num, String str) {
        this(bool, bool2, bool3, num, str, Boolean.FALSE, 0L, "");
    }

    public AnonymousClass1249(Boolean bool, Boolean bool2, Boolean bool3, Integer num, String str, Boolean bool4) {
        this(bool, bool2, bool3, num, str, bool4, 0L, "");
    }

    public AnonymousClass1249(Boolean bool, Boolean bool2, Boolean bool3, Integer num, String str, Boolean bool4, Long l) {
        this(bool, bool2, bool3, num, str, bool4, l, "");
    }

    public AnonymousClass1249(Boolean bool, Boolean bool2, Boolean bool3, Integer num, String str, Boolean bool4, Long l, String str2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = num;
        this.LJ = str;
        this.LJFF = bool4;
        this.LJI = l;
        this.LJII = str2;
    }
}
