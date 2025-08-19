package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.xelement.ecomimage.ECFrescoImageView;
import com.facebook.common.references.CloseableReference;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.ui.image.helper.ImageSource;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0zGE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1893350zGE implements ImageInterceptor.CompletionHandler {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ ECFrescoImageView LIZIZ;

    public C1893350zGE(ECFrescoImageView eCFrescoImageView, String str) {
        this.LIZIZ = eCFrescoImageView;
        this.LIZ = str;
    }

    @Override // com.lynx.tasm.behavior.ImageInterceptor.CompletionHandler
    public final void imageLoadCompletion(final Object obj, Throwable th) {
        if (!(obj instanceof CloseableReference)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0zGD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1893350zGE c1893350zGE = this.b;
                ImageSource imageSource = c1893350zGE.LIZIZ.mImageSource;
                if (imageSource != null && c1893350zGE.LIZ.equals(imageSource.getSource())) {
                    this.b.LIZIZ.mRef = ((CloseableReference) obj).m680clone();
                    this.b.LIZIZ.postInvalidate();
                }
            }
        };
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            runnable.run();
        } else {
            TimonTransmit.android_view_View_post(this.LIZIZ, runnable);
        }
    }
}
