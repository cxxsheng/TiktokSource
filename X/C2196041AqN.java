package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196041AqN {

    @SerializedName("new_user_btn_landing_text")
    public String LIZ = "去汽水听完整版歌曲";

    @SerializedName("old_user_btn_landing_text")
    public String LIZIZ = "去汽水听完整版歌曲";

    @SerializedName("new_user_btn_default_text")
    public String LIZJ = "去汽水听完整版歌曲";

    @SerializedName("old_user_btn_default_text")
    public String LIZLLL = "去汽水听完整版歌曲";

    @SerializedName("new_user_btn_landing_text_short")
    public String LJ;

    @SerializedName("old_user_btn_landing_text_short")
    public String LJFF;

    @SerializedName("new_user_btn_default_text_short")
    public String LJI;

    @SerializedName("old_user_btn_default_text_short")
    public String LJII;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public C2196041AqN() {
        String str;
        String str2;
        String str3;
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str = "下载听完整版";
        } else {
            str = "去听完整版";
        }
        this.LJ = str;
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str2 = "下载听完整版";
        } else {
            str2 = "去听完整版";
        }
        this.LJFF = str2;
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str3 = "下载听完整版";
        } else {
            str3 = "去听完整版";
        }
        this.LJI = str3;
        this.LJII = DownloadComplianceKeysButtonTextChange.LIZ() ? "下载听完整版" : "去听完整版";
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LJIIJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public final void LJIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJIILIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJII = str;
    }

    public final void LJIILJJIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void LJIILL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }
}
