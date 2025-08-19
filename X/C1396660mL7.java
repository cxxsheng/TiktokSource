package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0mL7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396660mL7 {

    @SerializedName("urlModel")
    public final UrlModel LIZ;

    @SerializedName("followStatus")
    public final int LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("desc")
    public final String LIZLLL;

    @SerializedName("secId")
    public final String LJ;

    @SerializedName("orientation")
    public final int LJFF;

    @SerializedName("id")
    public final String LJI;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final UrlModel LJI() {
        return this.LIZ;
    }

    public C1396660mL7() {
        this(null, 0, "", "", "", 0, "");
    }

    public C1396660mL7(UrlModel urlModel, int i, String str, String str2, String str3, int i2, String str4) {
        this.LIZ = urlModel;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = i2;
        this.LJI = str4;
    }
}
