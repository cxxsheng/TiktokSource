package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0OKP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OKP {

    @SerializedName("bg_url")
    public String LIZ;

    @SerializedName("width")
    public int LIZIZ;

    @SerializedName("height")
    public int LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        int i;
        int i2 = this.LIZIZ;
        if (i2 > 0 && (i = this.LIZJ) > 0) {
            return i / i2;
        }
        return 1.0f;
    }
}
