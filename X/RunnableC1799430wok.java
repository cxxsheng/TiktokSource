package X;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1799430wok implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ BdpBitmapLoadCallback b;
    public final /* synthetic */ ImageView c;

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.a;
        if (bitmap == null) {
            BdpBitmapLoadCallback bdpBitmapLoadCallback = this.b;
            if (bdpBitmapLoadCallback != null) {
                bdpBitmapLoadCallback.onFail(new Exception("load fail due to bitmap is null"));
                return;
            }
            return;
        }
        this.c.setImageBitmap(bitmap);
        BdpBitmapLoadCallback bdpBitmapLoadCallback2 = this.b;
        if (bdpBitmapLoadCallback2 == null) {
            return;
        }
        bdpBitmapLoadCallback2.onSuccess();
    }

    public RunnableC1799430wok(Bitmap bitmap, BdpBitmapLoadCallback bdpBitmapLoadCallback, ImageView imageView) {
        this.a = bitmap;
        this.b = bdpBitmapLoadCallback;
        this.c = imageView;
    }
}
