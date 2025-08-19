package X;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URLEncoder;

/* renamed from: X.0Vtl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816500Vtl {
    public int LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public String LJFF;

    public final String LIZ() {
        String strLIZ;
        Uri.Builder builderBuildUpon;
        int i = this.LIZ;
        if (i > 0) {
            strLIZ = C455870HnS.LIZIZ.LIZ(i);
        } else {
            strLIZ = null;
        }
        if (this.LIZJ) {
            builderBuildUpon = Uri.parse("sslocal://polaris").buildUpon();
            Uri.Builder builderBuildUpon2 = Uri.parse(strLIZ).buildUpon();
            if (!TextUtils.isEmpty(null)) {
                builderBuildUpon2.appendQueryParameter("enter_from", null);
            }
            builderBuildUpon.appendQueryParameter("url", URLEncoder.encode(builderBuildUpon2.toString()));
        } else {
            builderBuildUpon = Uri.parse(strLIZ).buildUpon();
            if (!TextUtils.isEmpty(null)) {
                builderBuildUpon.appendQueryParameter("enter_from", null);
            } else if (builderBuildUpon == null) {
                return "";
            }
        }
        if (this.LIZIZ) {
            builderBuildUpon.appendQueryParameter("hide_bar", String.valueOf(1));
        }
        if (this.LIZLLL) {
            builderBuildUpon.appendQueryParameter("hide_status_bar", String.valueOf(1));
        }
        if (this.LJ) {
            builderBuildUpon.appendQueryParameter("hide_back_button", String.valueOf(1));
        }
        if (!TextUtils.isEmpty(this.LJFF)) {
            builderBuildUpon.appendQueryParameter("back_button_color", this.LJFF);
        }
        return builderBuildUpon.toString();
    }
}
