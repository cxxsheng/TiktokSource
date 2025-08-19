package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1AX8, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AX8 {

    @SerializedName("verify_type")
    public final String LIZ;

    @SerializedName("token")
    public final String LIZIZ;

    @SerializedName("live_detection_detail")
    public final C1512160pLP LIZJ;

    @SerializedName("confirm_check_detail")
    public final C1AXN LIZLLL;

    @SerializedName("new_risk_detail")
    public final C1512080pLH LJ;

    public final C1AXN LIZ() {
        return this.LIZLLL;
    }

    public final C1512160pLP LIZIZ() {
        return this.LIZJ;
    }

    public final C1512080pLH LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1AX8() {
        this(null, null, null, null, null);
    }

    public C1AX8(String str, String str2, C1512160pLP c1512160pLP, C1AXN c1axn, C1512080pLH c1512080pLH) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1512160pLP;
        this.LIZLLL = c1axn;
        this.LJ = c1512080pLH;
    }
}
