package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0koY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338030koY {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("activity_video_type")
    public final Integer LIZ;

    @SerializedName("activity_mob_json")
    public final String LIZIZ;

    @SerializedName("shoot_way")
    public final String LIZJ;

    @SerializedName("enter_from")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1338030koY)) {
            return false;
        }
        C1338030koY c1338030koY = (C1338030koY) obj;
        return Intrinsics.areEqual(this.LIZ, c1338030koY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1338030koY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1338030koY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1338030koY.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C1338030koY() {
        this(null, null, null, null);
    }

    public final String toString() {
        String json = GsonUtil.toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public C1338030koY(Integer num, String str, String str2, String str3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
