package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.User.Border")
/* renamed from: X.0AXZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AXZ implements InterfaceC1703006ev {

    @SerializedName("icon")
    public ImageModel LIZ;

    @SerializedName("level")
    public long LIZIZ;

    @SerializedName("thumb_icon")
    public ImageModel LIZJ;

    @SerializedName("dress_id")
    public String LIZLLL;

    public final ImageModel LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final ImageModel LIZJ() {
        return this.LIZ;
    }

    public final int hashCode() {
        int iHashCode;
        ImageModel imageModel = this.LIZ;
        if (imageModel != null) {
            iHashCode = imageModel.hashCode();
        } else {
            iHashCode = 0;
        }
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0AXZ.class != obj.getClass()) {
            return false;
        }
        C0AXZ c0axz = (C0AXZ) obj;
        if (this.LIZIZ != c0axz.LIZIZ) {
            return false;
        }
        ImageModel imageModel = this.LIZ;
        ImageModel imageModel2 = c0axz.LIZ;
        if (imageModel != null) {
            return imageModel.equals(imageModel2);
        }
        if (imageModel2 == null) {
            return true;
        }
        return false;
    }
}
