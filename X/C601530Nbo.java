package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0Nbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601530Nbo {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("image")
    public ECUrlModel LIZIZ;

    @SerializedName("animated_image")
    public ECUrlModel LIZJ;

    @SerializedName("image_height")
    public Integer LIZLLL;

    @SerializedName("image_width")
    public Integer LJ;

    public final ECUrlModel LIZ() {
        return this.LIZJ;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZ;
    }
}
