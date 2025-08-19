package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.ui.BackgroundLoadCallback;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QA1, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0QA1 extends ImageLoadListenerAdapter {
    public final IVoiceLiveTheme LIZ;
    public final /* synthetic */ BaseLiveBackground LIZIZ;

    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
    public final void onLoadStarted(IImageModel iImageModel) {
        BackgroundLoadCallback backgroundLoadCallback = this.LIZIZ.LJII;
        if (backgroundLoadCallback != null) {
            backgroundLoadCallback.onStart(this.LIZ, iImageModel);
        }
        System.currentTimeMillis();
    }

    public C0QA1(BaseLiveBackground baseLiveBackground, IVoiceLiveTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.LIZIZ = baseLiveBackground;
        this.LIZ = theme;
    }

    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
    public final void onLoadFailed(IImageModel iImageModel, Exception exc) {
        BackgroundLoadCallback backgroundLoadCallback = this.LIZIZ.LJII;
        if (backgroundLoadCallback != null) {
            backgroundLoadCallback.onComplete(false, this.LIZ, iImageModel);
        }
    }

    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter, com.bytedance.android.live.core.utils.ImageLoadListener
    public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
    }

    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
    public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
        BackgroundLoadCallback backgroundLoadCallback = this.LIZIZ.LJII;
        if (backgroundLoadCallback != null) {
            backgroundLoadCallback.onComplete(true, this.LIZ, iImageModel);
        }
    }
}
