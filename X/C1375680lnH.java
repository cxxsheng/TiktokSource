package X;

import android.content.Context;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lnH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375680lnH extends AbstractC1368560lbn {
    public final Context LIZ;

    public C1375680lnH(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.AbstractC1368560lbn
    public final void LIZJ(final C1368590lbq c1368590lbq, final String url, final String destFilePath) {
        Pair pair;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(destFilePath, "destFilePath");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) destFilePath, separator, 0, false, 6, (Object) null);
        if (iLastIndexOf$default > 0 && iLastIndexOf$default < destFilePath.length()) {
            String strSubstring = destFilePath.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = destFilePath.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            pair = TuplesKt.to(strSubstring, strSubstring2);
        } else {
            pair = TuplesKt.to(destFilePath, "");
        }
        DownloadTask downloadTaskWith = BaseDownloader.with(this.LIZ);
        downloadTaskWith.url(url);
        downloadTaskWith.savePath((String) pair.getFirst());
        downloadTaskWith.name((String) pair.getSecond());
        downloadTaskWith.monitorScene("creativex_file_resource");
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0lmd
            public long a;

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                super.onStart(downloadInfo);
                this.a = System.currentTimeMillis();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                super.onProgress(downloadInfo);
                if (downloadInfo != null) {
                    AbstractC1368600lbr abstractC1368600lbr = c1368590lbq;
                    String str = url;
                    String str2 = destFilePath;
                    if (abstractC1368600lbr != null) {
                        new C1368610lbs(str, str2);
                        downloadInfo.getDownloadProcess();
                    }
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String url2;
                super.onSuccessed(downloadInfo);
                AbstractC1368600lbr abstractC1368600lbr = c1368590lbq;
                if (abstractC1368600lbr != null) {
                    if (downloadInfo == null || (url2 = downloadInfo.getUrl()) == null) {
                        url2 = url;
                    }
                    abstractC1368600lbr.LJFF(System.currentTimeMillis() - this.a, url2);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String url2;
                long jCurrentTimeMillis;
                Integer numValueOf;
                super.onFailed(downloadInfo, baseException);
                AbstractC1368600lbr abstractC1368600lbr = c1368590lbq;
                if (abstractC1368600lbr != null) {
                    if (downloadInfo == null || (url2 = downloadInfo.getUrl()) == null) {
                        url2 = url;
                    }
                    if (this.a == 0) {
                        jCurrentTimeMillis = 0;
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                    }
                    if (baseException != null) {
                        numValueOf = Integer.valueOf(baseException.getErrorCode());
                    } else {
                        numValueOf = null;
                    }
                    abstractC1368600lbr.LJ(url2, jCurrentTimeMillis, baseException, numValueOf);
                }
            }
        });
        downloadTaskWith.download();
    }
}
