package X;

import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521170KPg {
    public final InterfaceC521150KPe LIZ;
    public boolean LIZIZ;
    public DownloadTask LIZJ;
    public final List<Pair<String, String>> LIZLLL;
    public int LJ;
    public final C521160KPf LJFF;

    public final void LIZ() {
        this.LJ++;
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url((String) ((Pair) ((ArrayList) this.LIZLLL).get(this.LJ)).getFirst());
        String str = (String) ((Pair) ((ArrayList) this.LIZLLL).get(this.LJ)).getSecond();
        String strSubstring = null;
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
        String strSubstring2 = null;
        if (iLastIndexOf$default != -1) {
            strSubstring = str.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        downloadTaskWith.name(strSubstring);
        downloadTaskWith.monitorScene("live_highlight_mark");
        String str2 = (String) ((Pair) ((ArrayList) this.LIZLLL).get(this.LJ)).getSecond();
        int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str2, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default2 != -1) {
            strSubstring2 = str2.substring(0, iLastIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        }
        downloadTaskWith.savePath(strSubstring2);
        this.LIZJ = downloadTaskWith;
        downloadTaskWith.mainThreadListener(this.LJFF);
        DownloadTask downloadTask = this.LIZJ;
        if (downloadTask != null) {
            downloadTask.download();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0KPf] */
    public C521170KPg(List urlToPathMap, C0KPW mDownloadCallback) {
        Intrinsics.checkNotNullParameter(urlToPathMap, "urlToPathMap");
        Intrinsics.checkNotNullParameter(mDownloadCallback, "mDownloadCallback");
        this.LIZ = mDownloadCallback;
        this.LIZLLL = new ArrayList(urlToPathMap);
        this.LJ = -1;
        this.LJFF = new AbsDownloadListener() { // from class: X.0KPf
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                super.onProgress(downloadInfo);
                if (downloadInfo != null) {
                    int size = ((ArrayList) this.a.LIZLLL).size();
                    C521170KPg c521170KPg = this.a;
                    c521170KPg.LIZ.onProgress(((c521170KPg.LJ * 100) / size) + (downloadInfo.getDownloadProcess() / size));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                C521170KPg c521170KPg = this.a;
                if (c521170KPg.LJ == ((ArrayList) c521170KPg.LIZLLL).size() - 1) {
                    C521170KPg c521170KPg2 = this.a;
                    c521170KPg2.LIZ.onSuccess(c521170KPg2.LIZLLL);
                } else {
                    this.a.LIZ();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                C521170KPg c521170KPg = this.a;
                c521170KPg.LIZ.LIZ(c521170KPg.LIZLLL, baseException);
            }
        };
    }
}
