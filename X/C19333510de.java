package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* renamed from: X.10de, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19333510de {
    public static final C19333510de LJFF = new C19333510de();

    @SerializedName("contact_single_share_height_max")
    public final int LIZ = OpenOptimizeTakePhotoMaxW.OPTION_W;

    @SerializedName("contact_single_share_height_min")
    public final int LIZIZ = 620;

    @SerializedName("contact_noplay_single_share_height_max")
    public final int LIZJ = 600;

    @SerializedName("contact_noplay_single_share_height_min")
    public final int LIZLLL = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("homepage_tab_height")
    public final int LJ;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }
}
