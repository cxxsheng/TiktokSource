package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11MY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11MY {
    public int LIZ = 4;
    public String LIZIZ = "";
    public final List<DownloadStatusChangeListener> LIZJ = new ArrayList();
    public final C11MX LIZLLL = new DownloadStatusChangeListener() { // from class: X.11MX
        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onIdle() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onIdle, thread:");
            sb.append(ThreadMethodProxy.currentThread().getName());
            ALog.i("AppDownloadController", StringBuilderCache.release(sb));
            Iterator<DownloadStatusChangeListener> it = this.a.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onIdle();
            }
            this.a.LIZ = 4;
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
            ALog.i("AppDownloadController", "onDownloadFailed");
            Iterator<DownloadStatusChangeListener> it = this.a.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onDownloadFailed(downloadShortInfo);
            }
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
            ALog.i("AppDownloadController", "onDownloadFinished");
            Iterator<DownloadStatusChangeListener> it = this.a.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onDownloadFinished(downloadShortInfo);
            }
            this.a.LIZ = 1;
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onInstalled(DownloadShortInfo downloadShortInfo) {
            ALog.i("AppDownloadController", "onInstalled");
            Iterator<DownloadStatusChangeListener> it = this.a.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onInstalled(downloadShortInfo);
            }
            this.a.LIZ = 3;
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
            Iterator<DownloadStatusChangeListener> it = this.a.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onDownloadActive(downloadShortInfo, i);
            }
            this.a.LIZ = 0;
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
            ALog.i("AppDownloadController", "onDownloadPaused");
            Iterator<DownloadStatusChangeListener> it = this.a.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onDownloadPaused(downloadShortInfo, i);
            }
            this.a.LIZ = 2;
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
            Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
            ALog.i("AppDownloadController", "onDownloadStart");
            Iterator<DownloadStatusChangeListener> it = this.a.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onDownloadStart(downloadModel, downloadController);
            }
            this.a.LIZ = 0;
        }
    };

    public final void LIZ(DownloadStatusChangeListener downloadStatusChangeListener) {
        if (downloadStatusChangeListener != null && !((ArrayList) this.LIZJ).contains(downloadStatusChangeListener)) {
            ((ArrayList) this.LIZJ).add(downloadStatusChangeListener);
        }
    }
}
