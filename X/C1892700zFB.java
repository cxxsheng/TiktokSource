package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0zFB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892700zFB implements ImageDisplayListener {
    public final List<ImageDisplayListener> LIZIZ = new ArrayList();

    public final void LIZ(DummyImageDisplayListener dummyImageDisplayListener) {
        if (dummyImageDisplayListener == null) {
            return;
        }
        ((ArrayList) this.LIZIZ).add(dummyImageDisplayListener);
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onRelease(Uri uri) {
        Iterator<ImageDisplayListener> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onRelease(uri);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
        Iterator<ImageDisplayListener> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onIntermediateImageFailed(uri, th);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
        Iterator<ImageDisplayListener> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onIntermediateImageSet(uri, imageInfo);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onStart(Uri uri, View view) {
        Iterator<ImageDisplayListener> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onStart(uri, view);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        Iterator<ImageDisplayListener> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onFailed(uri, view, th);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        Iterator<ImageDisplayListener> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onComplete(uri, view, imageInfo, animatable);
        }
    }
}
