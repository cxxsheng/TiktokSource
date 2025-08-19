package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.User.AnchorLevel")
/* renamed from: X.1IFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384411IFo implements InterfaceC266610AQe {

    @SerializedName("level")
    public int LIZ;

    @SerializedName("experience")
    public long LIZIZ;

    @SerializedName("lowest_experience_this_level")
    public long LIZJ;

    @SerializedName("highest_experience_this_level")
    public long LIZLLL;

    @SerializedName("task_start_experience")
    public long LJ;

    @SerializedName("task_start_time")
    public long LJFF;

    @SerializedName("task_decrease_experience")
    public long LJI;

    @SerializedName("task_target_experience")
    public long LJII;

    @SerializedName("task_end_time")
    public long LJIIIIZZ;

    @SerializedName("profile_dialog_bg")
    public ImageModel LJIIIZ;

    @SerializedName("profile_dialog_bg_back")
    public ImageModel LJIIJ;

    @SerializedName("stage_level")
    public ImageModel LJIIJJI;

    @SerializedName("small_icon")
    public ImageModel LJIIL;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        ImageModel imageModel = this.LJIIL;
        int iHashCode5 = 0;
        if (imageModel != null) {
            iHashCode = imageModel.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((iHashCode * 31) + this.LIZ) * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJ;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJFF;
        int i6 = (i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJI;
        int i7 = (i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.LJII;
        int i8 = (i7 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.LJIIIIZZ;
        int i9 = (i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        ImageModel imageModel2 = this.LJIIIZ;
        if (imageModel2 != null) {
            iHashCode2 = imageModel2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i10 = (i9 + iHashCode2) * 31;
        ImageModel imageModel3 = this.LJIIJ;
        if (imageModel3 != null) {
            iHashCode3 = imageModel3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i11 = (i10 + iHashCode3) * 31;
        ImageModel imageModel4 = this.LJIIJJI;
        if (imageModel4 != null) {
            iHashCode4 = imageModel4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i12 = (i11 + iHashCode4) * 31;
        ImageModel imageModel5 = this.LJIIL;
        if (imageModel5 != null) {
            iHashCode5 = imageModel5.hashCode();
        }
        return i12 + iHashCode5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2384411IFo.class != obj.getClass()) {
            return false;
        }
        C2384411IFo c2384411IFo = (C2384411IFo) obj;
        if (this.LIZ != c2384411IFo.LIZ || this.LIZIZ != c2384411IFo.LIZIZ || this.LIZJ != c2384411IFo.LIZJ || this.LIZLLL != c2384411IFo.LIZLLL || this.LJ != c2384411IFo.LJ || this.LJFF != c2384411IFo.LJFF || this.LJI != c2384411IFo.LJI || this.LJII != c2384411IFo.LJII || this.LJIIIIZZ != c2384411IFo.LJIIIIZZ) {
            return false;
        }
        ImageModel imageModel = this.LJIIIZ;
        if (imageModel != null) {
            if (!imageModel.equals(c2384411IFo.LJIIIZ)) {
                return false;
            }
        } else if (c2384411IFo.LJIIIZ != null) {
            return false;
        }
        ImageModel imageModel2 = this.LJIIJ;
        if (imageModel2 != null) {
            if (!imageModel2.equals(c2384411IFo.LJIIJ)) {
                return false;
            }
        } else if (c2384411IFo.LJIIJ != null) {
            return false;
        }
        ImageModel imageModel3 = this.LJIIJJI;
        if (imageModel3 != null) {
            if (!imageModel3.equals(c2384411IFo.LJIIJJI)) {
                return false;
            }
        } else if (c2384411IFo.LJIIJJI != null) {
            return false;
        }
        ImageModel imageModel4 = this.LJIIL;
        ImageModel imageModel5 = c2384411IFo.LJIIL;
        if (imageModel4 != null) {
            return imageModel4.equals(imageModel5);
        }
        if (imageModel5 == null) {
            return true;
        }
        return false;
    }
}
