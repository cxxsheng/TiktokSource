package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0PAU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAU {

    @SerializedName("others_volume")
    public int LIZ = 100;

    @SerializedName("max_others_volume")
    public int LIZIZ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("default_others_volume_ratio")
    public float LIZJ = 0.7f;

    @SerializedName("voice_volume")
    public int LIZLLL = 80;

    @SerializedName("max_voice_volume")
    public int LJ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("default_voice_volume_ratio")
    public float LJFF = 0.4f;

    @SerializedName("max_ear_volume")
    public int LJI = 100;

    @SerializedName("default_ear_volume_ratio")
    public float LJII = 0.5f;

    public final float LIZ() {
        return this.LJII;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZ;
    }
}
