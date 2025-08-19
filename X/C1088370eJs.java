package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088370eJs implements InterfaceC1088000eJH {
    public final ImageView LIZ;
    public final Activity LIZIZ;

    @Override // X.InterfaceC1088000eJH
    public final void LIZJ() {
        this.LIZ.clearAnimation();
        LIZIZ(1.0f);
    }

    @Override // X.InterfaceC1088000eJH
    public final void LIZLLL() {
        this.LIZ.animate().scaleX(1.06f).scaleY(1.06f).setDuration(300L).withEndAction(new Runnable() { // from class: X.0eJw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.06f, 0.95f, 1.06f, 0.95f, 1, 0.5f, 1, 0.5f);
                scaleAnimation.setDuration(600L);
                scaleAnimation.setRepeatMode(2);
                scaleAnimation.setRepeatCount(-1);
                this.a.LIZ.startAnimation(scaleAnimation);
            }
        }).start();
    }

    @Override // X.InterfaceC1088000eJH
    public final void LIZIZ(float f) {
        this.LIZ.setScaleX(f);
        this.LIZ.setScaleY(f);
    }

    public C1088370eJs(Activity activity, ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = iconView;
        this.LIZIZ = activity;
    }

    @Override // X.InterfaceC1088000eJH
    public final void LIZ(UrlModel url, final InterfaceC1088390eJu listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(url));
        lightenImageRequestBuilderLoad.LIZLLL = this.LIZIZ;
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.0eJt
            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onFailed(Throwable th) {
                listener.onFailed();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCompleted(File file) {
                if (file == null) {
                    listener.onFailed();
                    return;
                }
                listener.onFinish();
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.intoImageView(this.LIZ);
                lightenImageRequestBuilderLoad.display();
            }
        });
    }
}
