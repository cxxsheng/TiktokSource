package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttvideoengine.download.DownloadTask;
import com.ss.ttvideoengine.utils.Error;

/* renamed from: X.0IOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerC470060IOr extends TransmitHandler {
    public final /* synthetic */ DownloadTask r;
    public final /* synthetic */ DownloadTask s;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJI(Message message) {
        if (message == null || this.r == null) {
            return;
        }
        super.handleMessage(message);
        int i = message.what;
        if (i == 111) {
            this.r.LJIIIIZZ(0);
            DownloadTask downloadTask = this.r;
            C470050IOq c470050IOq = downloadTask.LJIILL;
            if (c470050IOq != null) {
                c470050IOq.LIZJ.remove(downloadTask);
                c470050IOq.LJI.remove(Long.valueOf(downloadTask.LIZIZ));
                c470050IOq.LIZLLL.remove(downloadTask);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("task info: ");
                sb.append(downloadTask.toString());
                downloadTask.LJI(new Error("kTTVideoErrorDomainDownload", -9995, 0, StringBuilderCache.release(sb)));
                return;
            }
            return;
        }
        if (i == 112) {
            DownloadTask downloadTask2 = this.r;
            Error error = (Error) message.obj;
            downloadTask2.LJI = error;
            if (!this.s.LIZ(error)) {
                this.r.LJIIIIZZ(5);
            }
            DownloadTask downloadTask3 = this.r;
            C470050IOq c470050IOq2 = downloadTask3.LJIILL;
            if (c470050IOq2 == null) {
                return;
            }
            c470050IOq2.LIZIZ(downloadTask3, downloadTask3.LJI);
            return;
        }
        if (i != 113) {
            return;
        }
        DownloadTask downloadTask4 = this.r;
        downloadTask4.LJI = null;
        downloadTask4.LJIIIIZZ(5);
        DownloadTask downloadTask5 = this.r;
        C470050IOq c470050IOq3 = downloadTask5.LJIILL;
        if (c470050IOq3 == null) {
            return;
        }
        c470050IOq3.LIZIZ(downloadTask5, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC470060IOr(DownloadTask downloadTask, Looper looper, DownloadTask downloadTask2) {
        super(looper);
        this.s = downloadTask;
        this.r = downloadTask2;
    }
}
