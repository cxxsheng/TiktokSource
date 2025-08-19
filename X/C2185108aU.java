package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.08aU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2185108aU implements ImageDisplayListener {
    public final ScaleType LIZIZ;

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onRelease(Uri uri) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onStart(Uri uri, View view) {
    }

    public C2185108aU(ScaleType scaleType) {
        this.LIZIZ = scaleType;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, final View view, final ImageInfo imageInfo, Animatable animatable) {
        if (view != null && this.LIZIZ == ScaleType.FIT_XY && view.getId() == R.id.xff && imageInfo != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08aT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int width = (int) (view.getWidth() * (imageInfo.getHeight() / imageInfo.getWidth()));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = width;
                    }
                    view.requestLayout();
                }
            });
        }
    }
}
