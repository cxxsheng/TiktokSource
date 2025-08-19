package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.listener.ImageLoadListener;

/* renamed from: X.0Qmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C684660Qmb implements ImageLoadListener {
    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onCanceled() {
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public void onFailed(Throwable th) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onProgress(float f) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public void onCompleted(Bitmap bitmap) {
        C1275970jCS.LIZ(bitmap);
    }
}
