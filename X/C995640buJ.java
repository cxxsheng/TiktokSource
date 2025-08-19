package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0buJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995640buJ {

    @SerializedName("mode")
    public final Integer LIZ;

    @SerializedName("delay_time")
    public final Integer LIZIZ;

    @SerializedName("delay_hide_mock_image")
    public final Integer LIZJ;

    @SerializedName("delay_hide_mock_image_post_count")
    public final Integer LIZLLL;

    @SerializedName("feed_card_count")
    public final Integer LJ;

    @SerializedName("enable_remove_cache_image_uri")
    public final Integer LJFF;

    @SerializedName("remove_cache_image_uri_blacklist")
    public final String[][] LJI;

    @SerializedName("refine_config")
    public final C1002460c5J LJII;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final Integer LJFF() {
        return this.LIZ;
    }

    public final C1002460c5J LJI() {
        return this.LJII;
    }

    public final String[][] LJII() {
        return this.LJI;
    }

    public C995640buJ() {
        this(null, null, null, null, null, null, null, null);
    }

    public C995640buJ(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String[][] strArr, C1002460c5J c1002460c5J) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
        this.LJI = strArr;
        this.LJII = c1002460c5J;
    }
}
