package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.07DZ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07DZ {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("start_time")
    public final long LIZIZ = 3;

    @SerializedName("duration")
    public final long LIZJ = 5;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZLLL = "现在支持投屏Pad啦";

    @SerializedName("qrcode_title")
    public final String LJ = "请使用Pad打开抖音，扫描二维码打开此直播间";

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final long LJFF() {
        return this.LIZIZ;
    }

    public final boolean LIZ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }
}
