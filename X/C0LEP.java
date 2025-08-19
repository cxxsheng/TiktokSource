package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0LEP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LEP {

    @SerializedName("appId")
    public String LIZ;

    @SerializedName("appTitle")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LIZJ;

    @SerializedName("appUrl")
    public String LIZLLL;

    @SerializedName("open_platform_third_app_schema")
    public String LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJFF;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final void LJ(String str) {
        this.LIZ = str;
    }

    public final void LJFF(String str) {
        this.LIZIZ = str;
    }

    public final void LJI(String str) {
        this.LIZLLL = str;
    }

    public final void LJII(String str) {
        this.LIZJ = str;
    }
}
