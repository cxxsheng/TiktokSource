package X;

import com.bytedance.android.livesdk.gift.platform.core.download.TTDownloadException;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.WriteStorageException;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HQJ, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HQJ extends AbstractC21217117tm {
    public InterfaceC21216117tc<String> c;
    public volatile float d;
    public volatile int e;

    public C1HQJ(InterfaceC21216617th interfaceC21216617th) {
        super(interfaceC21216617th);
    }

    public final String LIZLLL(String str) {
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            return str.substring(0, iLastIndexOf);
        }
        return null;
    }

    public final void LJ(DownloadInfo downloadInfo) {
        if (C0Q6U.LIZ()) {
            synchronized (this) {
                this.d = (float) (this.d + downloadInfo.getDownloadSpeed());
                this.e++;
            }
        }
    }

    @Override // X.InterfaceC21216217td
    public void LIZ(final C21215217tT c21215217tT, InterfaceC21216117tc<String> interfaceC21216117tc) {
        String strSubstring;
        if (c21215217tT == null) {
            C21223317um.LIZ("TTDownloadProducer", "GetResourceRequest is null.");
            return;
        }
        this.c = interfaceC21216117tc;
        final String strLIZIZ = LIZIZ(c21215217tT);
        if (strLIZIZ != null && !strLIZIZ.isEmpty()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final String strLIZIZ2 = c21215217tT.LIZIZ();
            DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
            downloadTaskWith.url(strLIZIZ2);
            int iLastIndexOf = strLIZIZ.lastIndexOf("/");
            if (iLastIndexOf != -1) {
                strSubstring = strLIZIZ.substring(iLastIndexOf);
            } else {
                strSubstring = null;
            }
            downloadTaskWith.name(strSubstring);
            downloadTaskWith.monitorScene("gift_asset");
            downloadTaskWith.savePath(LIZLLL(strLIZIZ));
            downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.1HQO
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                    super.onProgress(downloadInfo);
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
                    long length;
                    long realDownloadTime;
                    double downloadSpeed;
                    super.onSuccessed(downloadInfo);
                    if (this.e.b) {
                        c21215217tT.LJII = downloadInfo.getTotalBytes();
                        length = c21215217tT.LJII;
                        if (length == 0) {
                            C1HQJ c1hqj = this.e;
                            String str = strLIZIZ;
                            c1hqj.getClass();
                            File file = new File(str);
                            if (file.exists()) {
                                length = file.length();
                            } else {
                                length = 0;
                            }
                            c21215217tT.LJII = length;
                        }
                    } else {
                        File file2 = new File(strLIZIZ);
                        if (file2.exists()) {
                            length = file2.length();
                        } else {
                            length = 0;
                        }
                    }
                    if (!C1646440spz.LJI().LIZIZ()) {
                        JSONObject jSONObject = new JSONObject();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        long j = jCurrentTimeMillis - c21215217tT.LJIIIZ;
                        if (downloadInfo != null) {
                            C1641790siU.LJIILJJIL(jSONObject, "in_duration", Long.valueOf(downloadInfo.getDownloadStartTimeStamp() - jCurrentTimeMillis));
                            C1641790siU.LJIILJJIL(jSONObject, "prepare", Long.valueOf(downloadInfo.getDownloadPrepareTime()));
                            C1641790siU.LJIILJJIL(jSONObject, "speed", Double.valueOf(downloadInfo.getDownloadSpeed()));
                            C1641790siU.LJIILJJIL(jSONObject, "real_time", Long.valueOf(downloadInfo.getRealDownloadTime()));
                        }
                        long j2 = jCurrentTimeMillis2 - c21215217tT.LJIIIZ;
                        C1641790siU.LJIILJJIL(jSONObject, "fileLength", Long.valueOf(length));
                        C1641790siU.LJIILJJIL(jSONObject, "downTime", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                        C1641790siU.LJIILJJIL(jSONObject, "asset_id", Long.valueOf(c21215217tT.LIZ));
                        C1641790siU.LJIILJJIL(jSONObject, "out_duration", Long.valueOf(j));
                        C1641790siU.LJIILJJIL(jSONObject, "total_duration", Long.valueOf(j2));
                        C1641790siU.LJIIJJI(0, c21215217tT.LIZLLL, jSONObject, 10);
                    } else {
                        if (downloadInfo != null) {
                            downloadSpeed = downloadInfo.getDownloadSpeed();
                            realDownloadTime = downloadInfo.getRealDownloadTime();
                        } else {
                            realDownloadTime = 0;
                            downloadSpeed = 0.0d;
                        }
                        C1HQJ c1hqj2 = this.e;
                        C21215217tT c21215217tT2 = c21215217tT;
                        long j3 = jCurrentTimeMillis;
                        String str2 = strLIZIZ2;
                        c1hqj2.getClass();
                        AbstractC21217117tm.LIZJ(c21215217tT2, length, j3, realDownloadTime, str2, downloadSpeed, 0, "", "ttnet", 2);
                    }
                    this.e.c.LJFF(c21215217tT, strLIZIZ);
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    super.onFailed(downloadInfo, baseException);
                    this.e.c.LJI(c21215217tT, new TTDownloadException(baseException.getErrorMessage(), baseException, c21215217tT, baseException.getErrorCode(), new C1899220zPh(downloadInfo.getUrl())));
                    if (!C1646440spz.LJI().LIZIZ()) {
                        Integer numValueOf = Integer.valueOf(baseException.getErrorCode());
                        String errorMessage = baseException.getErrorMessage();
                        Integer numValueOf2 = Integer.valueOf(baseException.getErrorCode());
                        C21215217tT c21215217tT2 = c21215217tT;
                        C1641790siU.LJIIJ(numValueOf, errorMessage, numValueOf2, c21215217tT2.LIZLLL, 10, c21215217tT2.LIZ);
                        return;
                    }
                    C1HQJ c1hqj = this.e;
                    C21215217tT c21215217tT3 = c21215217tT;
                    long j = jCurrentTimeMillis;
                    String str = strLIZIZ2;
                    int errorCode = baseException.getErrorCode();
                    String errorMessage2 = baseException.getErrorMessage();
                    c1hqj.getClass();
                    AbstractC21217117tm.LIZJ(c21215217tT3, 0L, j, 0L, str, 0.0d, errorCode, errorMessage2, "ttnet", 2);
                }
            });
            downloadTaskWith.download();
            return;
        }
        this.c.LJI(c21215217tT, new WriteStorageException("write storage failed.", new IOException("mkdirs return false"), c21215217tT));
    }
}
