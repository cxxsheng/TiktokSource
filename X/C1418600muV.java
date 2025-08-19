package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0muV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1418600muV {

    @SerializedName("is_verified")
    public boolean LIZ;

    @SerializedName("mobile")
    public String LIZIZ;

    @SerializedName("enterprise_user_type")
    public int LIZJ;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        int i = this.LIZJ;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }
}
