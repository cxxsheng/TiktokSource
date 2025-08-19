package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.Logger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lk2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555670Lk2 implements ImageDisplayListener {
    public final String LIZIZ;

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

    public C555670Lk2(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZIZ = scene;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        int measuredWidth;
        String str = this.LIZIZ;
        int measuredHeight = 0;
        if (view != null) {
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
        } else {
            measuredWidth = 0;
        }
        C452690HiK.LIZ(measuredWidth, measuredHeight, -1, str, -1, false);
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        int measuredWidth;
        int measuredHeight;
        int width;
        String string;
        int height = 0;
        if (view != null) {
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
        } else {
            measuredWidth = 0;
            measuredHeight = 0;
        }
        if (imageInfo != null) {
            width = imageInfo.getWidth();
            height = imageInfo.getHeight();
        } else {
            width = 0;
        }
        C452690HiK.LIZ(measuredWidth, measuredHeight, width, this.LIZIZ, height, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onComplete,scene =[");
        sb.append(this.LIZIZ);
        sb.append("],viewWidth=");
        sb.append(measuredWidth);
        sb.append(",viewHeight=");
        sb.append(measuredHeight);
        sb.append(",imageWidth=");
        sb.append(width);
        sb.append(",imageHeight=");
        sb.append(height);
        sb.append(",uri=[");
        if (uri != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(']');
        Logger.d("TeenImageDisplayListener", StringBuilderCache.release(sb));
    }
}
