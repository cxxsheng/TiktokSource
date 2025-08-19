package X;

import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0eqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108880eqx {
    public static int LIZ(String str, String str2, Function1 function1) {
        final C1108870eqw c1108870eqw = new C1108870eqw(0);
        function1.invoke(c1108870eqw);
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(str);
        Intrinsics.checkNotNullParameter(str2, "<this>");
        String strSubstring = null;
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str2, "/", 0, false, 6, (Object) null);
        String strSubstring2 = null;
        if (iLastIndexOf$default != -1) {
            strSubstring = str2.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        downloadTaskWith.name(strSubstring);
        int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str2, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default2 != -1) {
            strSubstring2 = str2.substring(0, iLastIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        }
        downloadTaskWith.savePath(strSubstring2);
        downloadTaskWith.monitorScene("live_draft");
        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0eqy
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                c1108870eqw.LIZIZ.invoke();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                super.onProgress(downloadInfo);
                if (downloadInfo != null) {
                    c1108870eqw.LIZ.invoke(Integer.valueOf(downloadInfo.getDownloadProcess()));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                c1108870eqw.LIZJ.invoke(baseException);
            }
        });
        return downloadTaskWith.download();
    }
}
