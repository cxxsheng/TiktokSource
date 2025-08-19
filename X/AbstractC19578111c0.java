package X;

import android.content.Context;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.notification.AbsNotificationItem;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.11c0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19578111c0 extends AbsDownloadTask {
    public IAppDownloadEventHandler LJJJI;
    public String LJJJIL;
    public JSONObject LJJJJ;
    public IAppDownloadEventListener LJJJJI;
    public boolean LJJJJIZL;
    public AbsNotificationItem LJJJJJ;
    public boolean LJJJJJL;
    public boolean LJJJJL;
    public boolean LJJJJLI;
    public INotificationClickCallback LJJJJLL;

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask autoDeleteAfterFailed(boolean z) {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask LIZJ(List list) {
        this.LJIILIIL = list;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask LIZLLL(String str) {
        this.LJIJ = str;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask LJ(C19590011dv c19590011dv) {
        this.LJJIFFI = c19590011dv;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask mimeType(String str) {
        this.LJIILL = str;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask name(String str) {
        this.LIZJ = str;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask needCheckPermissions(boolean z) {
        this.LJJIII = z;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask retryCount(int i) {
        this.LJIIJ = i;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask savePath(String str) {
        this.LJFF = str;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask setCacheLifeTimeMax(long j) {
        this.LJIIJJI = j;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask showNotification(boolean z) {
        this.LJIILJJIL = z;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final AbsDownloadTask subThreadListener(IDownloadListener iDownloadListener) {
        if (iDownloadListener != null) {
            this.LJJI = iDownloadListener;
        }
        return this;
    }

    public AbstractC19578111c0(Context context, String str) {
        super(context, str);
        this.LJJJJIZL = true;
        this.LJJJJL = true;
        this.LJIILJJIL = true;
    }
}
