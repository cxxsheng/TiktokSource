package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Ybp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881820Ybp {

    @SerializedName("version")
    public int LIZ = 1;

    @SerializedName("video_play_session")
    public final int LIZIZ = 5;

    @SerializedName("live_play_session")
    public final int LIZJ = 5;

    @SerializedName("commodity_default_show_lines")
    public double LIZLLL = 1.0d;

    @SerializedName("commodity_result_count")
    public int LJ = 10;

    @SerializedName("buttons_config")
    public C1HO8 LJFF = new Object() { // from class: X.1HO8

        @SerializedName("more")
        public C1HO9 LIZ = new Object() { // from class: X.1HO9

            @SerializedName("action")
            public String LIZ = "expand";

            @SerializedName("text")
            public String LIZIZ = "展开更多";

            @SerializedName("mask")
            public boolean LIZJ;

            public final void LIZ() {
                this.LIZ = "jump_commodity";
            }
        };

        @SerializedName("all")
        public C1HO9 LIZIZ;

        /* JADX WARN: Type inference failed for: r0v0, types: [X.1HO9] */
        /* JADX WARN: Type inference failed for: r0v1, types: [X.1HO9] */
        {
            ?? r0 = new Object() { // from class: X.1HO9

                @SerializedName("action")
                public String LIZ = "expand";

                @SerializedName("text")
                public String LIZIZ = "展开更多";

                @SerializedName("mask")
                public boolean LIZJ;

                public final void LIZ() {
                    this.LIZ = "jump_commodity";
                }
            };
            r0.LIZ();
            this.LIZIZ = r0;
        }
    };

    @SerializedName("video_info_url")
    public String LJI = "main";

    @SerializedName("video_click_show")
    public String LJII = "";

    @SerializedName("live_click_show")
    public String LJIIIIZZ = "sku_panel";

    @SerializedName("live_info_click_show")
    public String LJIIIZ = "sku_panel";

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }
}
