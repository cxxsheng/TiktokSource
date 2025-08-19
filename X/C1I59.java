package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.photo.IPhotoProcessService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;

/* renamed from: X.1I59, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1I59 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ C1I5B b;

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        try {
            try {
                this.b.LIZIZ.mPhotoLocalPath = C1893040zFj.LIZIZ(13, FileUtils.LJIIL(), this.a);
                this.a.recycle();
                runnable = new Runnable() { // from class: X.1I5A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        C1I5B c1i5b = this.a.b;
                        IPhotoProcessService.IPhotoServiceListener iPhotoServiceListener = c1i5b.LIZ;
                        if (iPhotoServiceListener != null) {
                            if (FileUtils.LIZJ(c1i5b.LIZIZ.mPhotoLocalPath)) {
                                i = 0;
                            } else {
                                i = -1;
                            }
                            iPhotoServiceListener.onSaved(i, this.a.b.LIZIZ);
                        }
                    }
                };
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.ut.MvThemeUtils$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.a.recycle();
                runnable = new Runnable() { // from class: X.1I5A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        C1I5B c1i5b = this.a.b;
                        IPhotoProcessService.IPhotoServiceListener iPhotoServiceListener = c1i5b.LIZ;
                        if (iPhotoServiceListener != null) {
                            if (FileUtils.LIZJ(c1i5b.LIZIZ.mPhotoLocalPath)) {
                                i = 0;
                            } else {
                                i = -1;
                            }
                            iPhotoServiceListener.onSaved(i, this.a.b.LIZIZ);
                        }
                    }
                };
            }
            C1301720jrz.LIZ(runnable);
        } catch (Throwable th) {
            this.a.recycle();
            C1301720jrz.LIZ(new Runnable() { // from class: X.1I5A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    C1I5B c1i5b = this.a.b;
                    IPhotoProcessService.IPhotoServiceListener iPhotoServiceListener = c1i5b.LIZ;
                    if (iPhotoServiceListener != null) {
                        if (FileUtils.LIZJ(c1i5b.LIZIZ.mPhotoLocalPath)) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        iPhotoServiceListener.onSaved(i, this.a.b.LIZIZ);
                    }
                }
            });
            throw th;
        }
    }

    public C1I59(C1I5B c1i5b, Bitmap bitmap) {
        this.b = c1i5b;
        this.a = bitmap;
    }
}
