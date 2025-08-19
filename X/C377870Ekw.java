package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0Ekw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377870Ekw {

    @SerializedName("find_id_page_size")
    public final int LIZ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("read_mob_sample")
    public final double LIZIZ = 0.005d;

    @SerializedName("write_mob_sample")
    public final double LIZJ = 0.01d;

    @SerializedName("db_init_mob_sample")
    public final double LIZLLL = 0.01d;

    public final double LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final double LIZJ() {
        return this.LIZIZ;
    }

    public final double LIZLLL() {
        return this.LIZJ;
    }
}
