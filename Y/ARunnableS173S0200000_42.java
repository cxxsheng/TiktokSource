package Y;

import X.C20696315ry;
import X.InterfaceC20696815s3;
import X.InterfaceC20732315xm;
import X.RunnableC20732115xk;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.port.internal.MainActivityCallback;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;

/* loaded from: classes38.dex */
public class ARunnableS173S0200000_42 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$2(ARunnableS173S0200000_42 aRunnableS173S0200000_42) {
        MainActivityCallback.LIZ((MainActivityCallback) aRunnableS173S0200000_42.l0, (PublishModel) aRunnableS173S0200000_42.l1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS173S0200000_42 aRunnableS173S0200000_42) {
        InterfaceC20732315xm<T> interfaceC20732315xm = ((RunnableC20732115xk) aRunnableS173S0200000_42.l0).b.LIZ;
        if (interfaceC20732315xm != 0) {
            interfaceC20732315xm.LIZ();
        }
    }

    public static final void run$1(ARunnableS173S0200000_42 aRunnableS173S0200000_42) {
        Bitmap underlyingBitmap;
        C20696315ry c20696315ry = (C20696315ry) aRunnableS173S0200000_42.l0;
        DataSource dataSource = (DataSource) aRunnableS173S0200000_42.l1;
        c20696315ry.getClass();
        try {
            if (dataSource.isFinished()) {
                CloseableReference<CloseableImage> closeableReference = c20696315ry.LIZIZ.closeableImageRef;
                if (closeableReference != null && (closeableReference.get() instanceof CloseableBitmap)) {
                    underlyingBitmap = ((CloseableBitmap) c20696315ry.LIZIZ.closeableImageRef.get()).getUnderlyingBitmap();
                } else {
                    underlyingBitmap = null;
                }
                ImageView imageView = c20696315ry.LIZIZ.mQrImage;
                if (imageView != null) {
                    imageView.setImageBitmap(underlyingBitmap);
                }
                c20696315ry.LIZIZ.onQRImageLoadSuccess(underlyingBitmap);
                c20696315ry.LIZIZ.isQRLoadFinish = true;
                CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", "download qrcode image success, isQRLoadFinish = true.");
                c20696315ry.LIZIZ.doAnimate();
                InterfaceC20696815s3 interfaceC20696815s3 = c20696315ry.LIZIZ.mQRCodeGenerateListener;
                if (interfaceC20696815s3 != null) {
                    interfaceC20696815s3.onResult(true);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.di.BaseQRCodeShareDialog$1", "lambda$onNewResultImpl$0", "java/lang/Throwable", ProfileManager.VERSION);
            InterfaceC20696815s3 interfaceC20696815s32 = c20696315ry.LIZIZ.mQRCodeGenerateListener;
            if (interfaceC20696815s32 != null) {
                interfaceC20696815s32.onResult(false);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            CrashlyticsWrapper.log(5, "BaseQRCodeShareDialog", "download qrcode image failed for exception.");
        }
    }

    public ARunnableS173S0200000_42(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public ARunnableS173S0200000_42(C20696315ry c20696315ry, DataSource dataSource, QRCodeInfo qRCodeInfo, int i) {
        this.$t = i;
        this.l0 = c20696315ry;
        this.l1 = dataSource;
    }
}
