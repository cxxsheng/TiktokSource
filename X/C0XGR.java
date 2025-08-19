package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0XGR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XGR {

    @SerializedName(Constants.APP_ID)
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LIZIZ;

    @SerializedName("is_clicked")
    public boolean LIZJ;

    @SerializedName("is_showed")
    public boolean LIZLLL;

    @SerializedName("high_value_extra")
    public String LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
    }

    public final void LIZLLL(boolean z) {
        this.LIZJ = z;
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJFF(String str) {
        this.LJ = str;
    }

    public final void LJI(boolean z) {
        this.LIZLLL = z;
    }
}
