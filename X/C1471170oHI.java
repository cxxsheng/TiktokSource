package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0oHI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471170oHI {

    @SerializedName("appID")
    public String LIZ;

    @SerializedName("entryPagePath")
    public String LIZIZ;

    @SerializedName("startPageUrl")
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("appName")
    public String LJ;

    @SerializedName("schema")
    public String LJFF;

    @SerializedName("iconURI")
    public String LJI;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public C1471170oHI() {
        this("", "", "", "", "", "", "");
    }

    public C1471170oHI(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
