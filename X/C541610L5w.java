package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541610L5w implements ImageDisplayListener {
    public final String LIZIZ;

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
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

    public C541610L5w(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZIZ = tag;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('l');
        sb.append(this.LIZIZ);
        sb.append(" load icon ");
        sb.append(uri);
        sb.append(" onIntermediateImageFailed ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALogger.e("GameStickerService", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(" load icon ");
        sb.append(uri);
        sb.append(" onFailed ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALogger.e("GameStickerService", StringBuilderCache.release(sb));
    }
}
