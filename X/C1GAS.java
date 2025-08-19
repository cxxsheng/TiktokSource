package X;

import android.util.Pair;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1GAS, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GAS {
    public DownloadTask LIZIZ;
    public final List<Pair<String, String>> LIZJ;
    public final C1GAU LJ;
    public final C1GAR LJFF;
    public int LIZLLL = -1;
    public boolean LIZ = false;

    public final void LIZ() {
        String strSubstring;
        this.LIZLLL++;
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url((String) ((Pair) ((ArrayList) this.LIZJ).get(this.LIZLLL)).first);
        String str = (String) ((Pair) ((ArrayList) this.LIZJ).get(this.LIZLLL)).second;
        int iLastIndexOf = str.lastIndexOf("/");
        String strSubstring2 = null;
        if (iLastIndexOf != -1) {
            strSubstring = str.substring(iLastIndexOf + 1);
        } else {
            strSubstring = null;
        }
        downloadTaskWith.name(strSubstring);
        downloadTaskWith.monitorScene("live_anchor_backtrack");
        String str2 = (String) ((Pair) ((ArrayList) this.LIZJ).get(this.LIZLLL)).second;
        int iLastIndexOf2 = str2.lastIndexOf("/");
        if (iLastIndexOf2 != -1) {
            strSubstring2 = str2.substring(0, iLastIndexOf2);
        }
        downloadTaskWith.savePath(strSubstring2);
        this.LIZIZ = downloadTaskWith;
        downloadTaskWith.mainThreadListener(this.LJFF);
        this.LIZIZ.download();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1GAR] */
    public C1GAS(List list, final C1GAT c1gat) {
        this.LIZJ = new ArrayList(list);
        this.LJ = c1gat;
        this.LJFF = new AbsDownloadListener() { // from class: X.1GAR
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                super.onProgress(downloadInfo);
                if (downloadInfo != null) {
                    int size = ((ArrayList) this.b.LIZJ).size();
                    ((C1GAT) c1gat).LIZ.onNext(Integer.valueOf(((((this.b.LIZLLL * 100) / size) + (downloadInfo.getDownloadProcess() / size)) * 90) / 100));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                C1GAS c1gas = this.b;
                if (c1gas.LIZLLL == ((ArrayList) c1gas.LIZJ).size() - 1) {
                    ((C1GAT) this.b.LJ).LIZ.onComplete();
                } else {
                    this.b.LIZ();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                C1GAT c1gat2 = (C1GAT) this.b.LJ;
                ObservableEmitter observableEmitter = c1gat2.LIZ;
                Throwable runtimeException = baseException;
                if (baseException == null) {
                    c1gat2.LIZIZ.getClass();
                    runtimeException = new RuntimeException("download failed.");
                }
                observableEmitter.onError(runtimeException);
            }
        };
    }
}
