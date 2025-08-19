package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0Nmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608310Nmk {

    @SerializedName("prefix")
    public final C608330Nmm LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C608330Nmm LIZIZ;

    @SerializedName("suffix")
    public final C608330Nmm LIZJ;

    @SerializedName("bg_color")
    public final String LIZLLL;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final C608330Nmm LIZIZ() {
        return this.LIZ;
    }

    public final C608330Nmm LIZJ() {
        return this.LIZJ;
    }

    public final C608330Nmm LIZLLL() {
        return this.LIZIZ;
    }

    public C608310Nmk(C608330Nmm c608330Nmm, C608330Nmm c608330Nmm2, C608330Nmm c608330Nmm3, String str) {
        this.LIZ = c608330Nmm;
        this.LIZIZ = c608330Nmm2;
        this.LIZJ = c608330Nmm3;
        this.LIZLLL = str;
    }
}
