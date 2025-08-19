package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0XGT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XGT {

    @SerializedName(Constants.APP_ID)
    public String LIZ;

    @SerializedName("is_clicked")
    public boolean LIZIZ;

    @SerializedName("micro_app_extra")
    public String LIZJ;

    @SerializedName("bubble_msg")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(String str) {
        this.LIZ = str;
    }

    public final void LIZJ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZLLL(boolean z) {
        this.LIZIZ = z;
    }

    public final void LJ(String str) {
        this.LIZJ = str;
    }
}
