package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0pfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524650pfY extends C1522510pc6 {

    @SerializedName("sign_verify_mode")
    public final int LIZ;

    @SerializedName("disable_global_pk_sign")
    public final Boolean LIZIZ;

    @SerializedName("url_degrade_list")
    public final List<String> LIZJ;

    @SerializedName("enable_ts_verify")
    public final Boolean LIZLLL;

    @SerializedName("block_timestamp")
    public final Long LJ;

    @SerializedName("high_risk_scene_list")
    public final List<String> LJFF;

    @SerializedName("high_risk_url_degrade_list")
    public final List<String> LJI;

    public final Long LIZ() {
        return this.LJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LJFF;
    }

    public final List<String> LJ() {
        return this.LJI;
    }

    public final List<String> LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public C1524650pfY() {
        this(0, Boolean.FALSE, null, Boolean.FALSE, null, null, null);
    }

    public C1524650pfY(int i, Boolean bool, List<String> list, Boolean bool2, Long l, List<String> list2, List<String> list3) {
        this.LIZ = i;
        this.LIZIZ = bool;
        this.LIZJ = list;
        this.LIZLLL = bool2;
        this.LJ = l;
        this.LJFF = list2;
        this.LJI = list3;
    }
}
