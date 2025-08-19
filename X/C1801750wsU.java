package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801750wsU {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("msg_id")
    public String LIZIZ;

    @SerializedName("status")
    public Long LIZJ;

    @SerializedName("accept_status")
    public Long LIZLLL;

    @SerializedName("type")
    public Long LJ;

    @SerializedName("times_type")
    public Long LJFF;

    @SerializedName("always_subscribe")
    public Boolean LJI;

    @SerializedName("reminder_list")
    public List<C1801830wsc> LJII;

    @SerializedName("subscribe_result")
    public Long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1801750wsU)) {
            return false;
        }
        C1801750wsU c1801750wsU = (C1801750wsU) obj;
        return Intrinsics.areEqual(this.LIZ, c1801750wsU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1801750wsU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1801750wsU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1801750wsU.LIZLLL) && Intrinsics.areEqual(this.LJ, c1801750wsU.LJ) && Intrinsics.areEqual(this.LJFF, c1801750wsU.LJFF) && Intrinsics.areEqual(this.LJI, c1801750wsU.LJI) && Intrinsics.areEqual(this.LJII, c1801750wsU.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1801750wsU.LJIIIIZZ);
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
        Long l3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<C1801830wsc> list = this.LJII;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        Long l5 = this.LJIIIIZZ;
        return iHashCode8 + (l5 != null ? l5.hashCode() : 0);
    }

    public final Long LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<C1801830wsc> LIZLLL() {
        return this.LJII;
    }

    public final Long LJ() {
        return this.LJIIIIZZ;
    }

    public final Long LJFF() {
        return this.LJFF;
    }

    public final Long LJI() {
        return this.LJ;
    }

    public C1801750wsU() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(this)");
        return json;
    }

    public final boolean LJII() {
        Long l = this.LIZJ;
        if (l != null && l.longValue() == 1) {
            return true;
        }
        return false;
    }

    public C1801750wsU(String str, String str2, Long l, Long l2, Long l3, Long l4, Boolean bool, List<C1801830wsc> list, Long l5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = l4;
        this.LJI = bool;
        this.LJII = list;
        this.LJIIIIZZ = l5;
    }
}
