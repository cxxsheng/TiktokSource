package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.User.PayGrade.GradeIcon")
/* renamed from: X.0AGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264160AGt {

    @SerializedName("level_str")
    public String LIZ;

    @SerializedName("icon_diamond")
    public int LIZIZ;

    @SerializedName("icon")
    public ImageModel LIZJ;

    @SerializedName("level")
    public int LIZLLL;

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((iHashCode * 31) + this.LIZIZ) * 31;
        ImageModel imageModel = this.LIZJ;
        if (imageModel != null) {
            iHashCode2 = imageModel.hashCode();
        }
        return ((i + iHashCode2) * 31) + this.LIZLLL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C264160AGt.class != obj.getClass()) {
            return false;
        }
        C264160AGt c264160AGt = (C264160AGt) obj;
        if (this.LIZIZ != c264160AGt.LIZIZ || this.LIZLLL != c264160AGt.LIZLLL) {
            return false;
        }
        String str = this.LIZ;
        if (str != null) {
            if (!str.equals(c264160AGt.LIZ)) {
                return false;
            }
        } else if (c264160AGt.LIZ != null) {
            return false;
        }
        ImageModel imageModel = this.LIZJ;
        ImageModel imageModel2 = c264160AGt.LIZJ;
        if (imageModel != null) {
            return imageModel.equals(imageModel2);
        }
        if (imageModel2 == null) {
            return true;
        }
        return false;
    }
}
