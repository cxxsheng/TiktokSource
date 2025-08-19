package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.1GbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339511GbC {

    @SerializedName("offset_distance")
    public int LIZ;

    @SerializedName("no_gps_request_interval")
    public int LIZIZ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2339511GbC() {
        this(LivePhotoEditExperiments.DEFAULT, 2);
    }

    public C2339511GbC(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
