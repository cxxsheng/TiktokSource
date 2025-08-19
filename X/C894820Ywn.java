package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.0Ywn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894820Ywn extends C874160YAx {

    @SerializedName("error_category")
    public String LIZIZ;

    @SerializedName("error_position")
    public String LIZJ;

    @SerializedName(PushMessageHelper.ERROR_TYPE)
    public String LIZLLL;

    @SerializedName("error_desc")
    public String LJ;

    @SerializedName("error_code")
    public Integer LJFF;

    @SerializedName("is_ssr")
    public Integer LJI;

    @SerializedName("url")
    public String LJII;

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZJ(Integer num) {
        this.LJFF = num;
    }

    public final void LIZLLL(String str) {
        this.LJ = str;
    }

    public final void LJ(String str) {
        this.LIZJ = str;
    }

    public final void LJFF(String str) {
        this.LIZLLL = str;
    }

    public final void LJI(Integer num) {
        this.LJI = num;
    }

    public final void LJII(String str) {
        this.LJII = str;
    }
}
