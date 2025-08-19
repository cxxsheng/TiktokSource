package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.listener.ImageLoadListener;

/* renamed from: X.0gyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1190740gyz implements ImageLoadListener {
    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public void onCanceled() {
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
