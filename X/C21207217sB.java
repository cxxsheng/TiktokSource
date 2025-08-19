package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IGradeBuffInfo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* renamed from: X.17sB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21207217sB {

    @SerializedName("score")
    public long LIZ;

    @SerializedName("level")
    public long LIZIZ;

    @SerializedName("this_grade_min_diamond")
    public long LIZJ;

    @SerializedName("this_grade_max_diamond")
    public long LIZLLL;

    @SerializedName("grade_describe")
    public String LJ;

    @SerializedName("new_im_icon_with_level")
    public IImageModel LJFF;

    @SerializedName("new_live_icon")
    public IImageModel LJI;

    @SerializedName("buff_info")
    public IGradeBuffInfo LJII;

    @SerializedName("grade_describe_shining")
    public boolean LJIIIIZZ;

    @SerializedName("describe_type")
    public int LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LJIIJ;

    public final IGradeBuffInfo LIZ() {
        return this.LJII;
    }

    public final void LIZIZ(IGradeBuffInfo iGradeBuffInfo) {
        this.LJII = iGradeBuffInfo;
    }

    public final void LIZJ(int i) {
        this.LJIIIZ = i;
    }

    public final void LIZLLL(Map<String, String> map) {
        this.LJIIJ = map;
    }

    public final void LJ(String str) {
        this.LJ = str;
    }

    public final void LJFF(boolean z) {
        this.LJIIIIZZ = z;
    }

    public final void LJI(long j) {
        this.LIZIZ = j;
    }

    public final void LJII(IImageModel iImageModel) {
        this.LJFF = iImageModel;
    }

    public final void LJIIIIZZ(IImageModel iImageModel) {
        this.LJI = iImageModel;
    }

    public final void LJIIIZ(long j) {
        this.LIZ = j;
    }

    public final void LJIIJ(long j) {
        this.LIZLLL = j;
    }

    public final void LJIIJJI(long j) {
        this.LIZJ = j;
    }
}
