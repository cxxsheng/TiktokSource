package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.abtest.experiment.DistanceConfig;

/* renamed from: X.0YiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885850YiK {

    @SerializedName("cell_image_size")
    public final int LIZ;

    @SerializedName("card_margins")
    public final DistanceConfig LIZIZ = new DistanceConfig(0, 14, 0, 14);

    @SerializedName("cell_height")
    public final float LIZJ = 40.0f;

    @SerializedName("cell_image_style_content_padding")
    public final DistanceConfig LIZLLL = new DistanceConfig(4, 0, 8, 0);

    @SerializedName("cell_image_space_with_words")
    public final int LJ = 8;

    public final DistanceConfig LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final DistanceConfig LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }
}
