package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.04vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1297904vm {

    @SerializedName("valid_hours")
    public Integer LIZ = 12;

    @SerializedName("max_times")
    public Integer LIZIZ = 12;

    @SerializedName("recommend_show_times")
    public Integer LIZJ = 1;

    @SerializedName("nearby_show_times")
    public Integer LIZLLL = 1;

    @SerializedName("panel_title")
    public String LJ = "开启个性化内容推荐";

    @SerializedName("panel_subtitle")
    public String LJFF = "更丰富的内容和功能，正期待你来体验";

    @SerializedName("positive_title")
    public String LJI = "一键开启";

    public final String LIZ() {
        String str = this.LJFF;
        if (str == null) {
            return "更丰富的内容和功能，正期待你来体验";
        }
        return str;
    }

    public final String LIZIZ() {
        String str = this.LJ;
        if (str == null) {
            return "开启个性化内容推荐";
        }
        return str;
    }

    public final String LIZJ() {
        String str = this.LJI;
        if (str == null) {
            return "一键开启";
        }
        return str;
    }
}
