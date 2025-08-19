package X;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0qzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1575700qzt {

    @SerializedName("left_diamond")
    public int LIZ;

    @SerializedName("msg_id")
    public long LIZIZ;

    @SerializedName("order_id")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZLLL;

    @SerializedName("is_send_tcs")
    public final boolean LJ;

    @SerializedName("show_identity")
    public int LJFF;

    @SerializedName("identity_label")
    public IImageModel LJI;

    @SerializedName("msg")
    public final String LJII;

    public final IImageModel LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LJ;
    }
}
