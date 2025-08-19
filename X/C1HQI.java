package X;

import com.bytedance.android.livesdk.gift.platform.core.download.TTDownloadException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HQI, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HQI extends AbstractC21217117tm {
    public InterfaceC21216117tc<String> c;

    public C1HQI(InterfaceC21216617th interfaceC21216617th) {
        super(interfaceC21216617th);
    }

    public final long LIZLLL(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    @Override // X.InterfaceC21216217td
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final X.C21215217tT r20, X.InterfaceC21216117tc<java.lang.String> r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HQI.LIZ(X.17tT, X.17tc):void");
    }

    public final void LJ(final C21215217tT c21215217tT, final String str, final int i) {
        String strSubstring;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strLIZIZ = c21215217tT.LIZIZ();
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(strLIZIZ);
        int iLastIndexOf = str.lastIndexOf("/");
        String strSubstring2 = null;
        if (iLastIndexOf != -1) {
            strSubstring = str.substring(iLastIndexOf);
        } else {
            strSubstring = null;
        }
        downloadTaskWith.name(strSubstring);
        downloadTaskWith.monitorScene("gift_asset");
        int iLastIndexOf2 = str.lastIndexOf("/");
        if (iLastIndexOf2 != -1) {
            strSubstring2 = str.substring(0, iLastIndexOf2);
        }
        downloadTaskWith.savePath(strSubstring2);
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.1HQP
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
                long jLIZLLL;
                double downloadSpeed;
                super.onSuccessed(downloadInfo);
                JSONObject jSONObject = new JSONObject();
                C1HQI c1hqi = this.f;
                long realDownloadTime = 0;
                if (c1hqi.b) {
                    jLIZLLL = c21215217tT.LJII;
                    if (jLIZLLL == 0) {
                        jLIZLLL = c1hqi.LIZLLL(str);
                        c21215217tT.LJII = jLIZLLL;
                    }
                } else {
                    jLIZLLL = c1hqi.LIZLLL(str);
                }
                if (!C1646440spz.LJI().LIZIZ()) {
                    C1641790siU.LJIILJJIL(jSONObject, "fileLength", Long.valueOf(jLIZLLL));
                    C1641790siU.LJIILJJIL(jSONObject, "downTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    C1641790siU.LJIILJJIL(jSONObject, "fromPcdn", ProfileManager.VERSION);
                    C1641790siU.LJIIJJI(0, c21215217tT.LIZLLL, jSONObject, i);
                } else {
                    if (downloadInfo != null) {
                        downloadSpeed = downloadInfo.getDownloadSpeed();
                        realDownloadTime = downloadInfo.getRealDownloadTime();
                    } else {
                        downloadSpeed = 0.0d;
                    }
                    C1HQI c1hqi2 = this.f;
                    C21215217tT c21215217tT2 = c21215217tT;
                    long j = jCurrentTimeMillis;
                    String str2 = strLIZIZ;
                    c1hqi2.getClass();
                    AbstractC21217117tm.LIZJ(c21215217tT2, jLIZLLL, j, realDownloadTime, str2, downloadSpeed, 0, "", "ttnet", 3);
                }
                this.f.c.LJFF(c21215217tT, str);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                this.f.c.LJI(c21215217tT, new TTDownloadException(baseException.getErrorMessage(), baseException, c21215217tT, baseException.getErrorCode(), new C1899220zPh(downloadInfo.getUrl())));
                if (!C1646440spz.LJI().LIZIZ()) {
                    Integer numValueOf = Integer.valueOf(baseException.getErrorCode());
                    String errorMessage = baseException.getErrorMessage();
                    Integer numValueOf2 = Integer.valueOf(baseException.getErrorCode());
                    C21215217tT c21215217tT2 = c21215217tT;
                    C1641790siU.LJIIJ(numValueOf, errorMessage, numValueOf2, c21215217tT2.LIZLLL, i, c21215217tT2.LIZ);
                    return;
                }
                C1HQI c1hqi = this.f;
                C21215217tT c21215217tT3 = c21215217tT;
                long j = jCurrentTimeMillis;
                String str2 = strLIZIZ;
                int errorCode = baseException.getErrorCode();
                String errorMessage2 = baseException.getErrorMessage();
                c1hqi.getClass();
                AbstractC21217117tm.LIZJ(c21215217tT3, 0L, j, 0L, str2, 0.0d, errorCode, errorMessage2, "ttnet", 3);
            }
        });
        downloadTaskWith.download();
    }
}
