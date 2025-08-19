package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.notification.ImageDownloadCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.notification.AsyncImageDownloadWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Hg4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC451290Hg4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C451280Hg3 a;
    public final /* synthetic */ ImageDownloadCallback b;
    public final /* synthetic */ AsyncImageDownloadWrapper c;

    @Override // java.lang.Runnable
    public final void run() {
        final Bitmap bitmapDownloadImage;
        try {
            bitmapDownloadImage = this.c.mImageDownloader.downloadImage(this.a);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.no.AsyncImageDownloadWrapper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            bitmapDownloadImage = null;
        }
        this.c.mHandler.post(new Runnable() { // from class: X.0Hg7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmap = bitmapDownloadImage;
                if (bitmap != null && !bitmap.isRecycled()) {
                    this.b.b.onSuccess(bitmapDownloadImage);
                } else {
                    this.b.b.onFailed();
                }
            }
        });
    }

    public RunnableC451290Hg4(AsyncImageDownloadWrapper asyncImageDownloadWrapper, C451280Hg3 c451280Hg3, ImageDownloadCallback imageDownloadCallback) {
        this.c = asyncImageDownloadWrapper;
        this.a = c451280Hg3;
        this.b = imageDownloadCallback;
    }
}
