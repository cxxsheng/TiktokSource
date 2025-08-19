package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.abtest.IMChatWallpaperCardCompatibleSetting;

/* renamed from: X.0Lft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553100Lft {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("uri")
    public final String LIZIZ;

    @SerializedName("oid")
    public final String LIZJ;

    @SerializedName("skey")
    public final String LIZLLL;

    @SerializedName("md5")
    public final String LJ;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C553100Lft() {
        this("", "", "", "", "");
    }

    public final boolean LJFF() {
        if (IMChatWallpaperCardCompatibleSetting.LIZ()) {
            String str = this.LIZIZ;
            if (str != null && str.length() != 0) {
                return false;
            }
            return true;
        }
        String str2 = this.LIZJ;
        if (str2 != null && str2.length() != 0) {
            return false;
        }
        return true;
    }

    public C553100Lft(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
