package X;

import android.text.TextUtils;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONObject;

/* renamed from: X.11U5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11U5 {
    public static final String LIZ = C11U5.class.getSimpleName();

    public static String LIZ(C11XA c11xa) {
        if (!TextUtils.isEmpty(c11xa.LIZ.LJIL)) {
            return c11xa.LIZ.LJIL;
        }
        JSONObject jSONObjectOptJSONObject = C11X4.LJIILIIL(c11xa).optJSONObject("download_dir");
        boolean z = false;
        String str = "application/vnd.android.package-archive";
        if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("dir_name"))) {
            String str2 = c11xa.LIZ.LJIILJJIL;
            if (TextUtils.isEmpty(str2)) {
                str2 = "application/vnd.android.package-archive";
            }
            String strLJ = C11YS.LJ(c11xa, str2, true);
            DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(C11XO.LIZ(), c11xa.LIZ.LJIIJ);
            if (appDownloadInfo == null ? !(!"application/vnd.android.package-archive".equalsIgnoreCase(AppDownloader.getInstance().getMimeType(strLJ, str2)) || AhUtils.getSavePathRedirectedCode(C11X4.LJIILIIL(c11xa)) != 0) : appDownloadInfo.isSavePathRedirected()) {
                z = true;
            }
        }
        String str3 = c11xa.LIZ.LJIILJJIL;
        if (!TextUtils.isEmpty(str3)) {
            str = str3;
        }
        return C11YS.LJ(c11xa, str, z);
    }
}
