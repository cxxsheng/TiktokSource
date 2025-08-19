package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801790wsY {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("sub_title")
    public String LIZIZ;

    @SerializedName("times_type")
    public Long LIZJ;

    @SerializedName("show_status")
    public Long LIZLLL;

    @SerializedName("reject_flag")
    public Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1801790wsY)) {
            return false;
        }
        C1801790wsY c1801790wsY = (C1801790wsY) obj;
        return Intrinsics.areEqual(this.LIZ, c1801790wsY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1801790wsY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1801790wsY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1801790wsY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1801790wsY.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public C1801790wsY() {
        this(null, null, null, null, null);
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(this)");
        return json;
    }

    public C1801790wsY(String str, String str2, Long l, Long l2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = bool;
    }
}
