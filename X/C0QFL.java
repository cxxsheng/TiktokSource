package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0QFL, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QFL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HSImageView a;
    public final /* synthetic */ IImageModel b;

    public C0QFL(HSImageView hSImageView, IImageModel iImageModel) {
        this.a = hSImageView;
        this.b = iImageModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final HSImageView hSImageView = this.a;
        LiveImageUtils.LJIILIIL(hSImageView, this.b, new ImageLoadListener() { // from class: X.0QFK
            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onFailed(IImageModel iImageModel, Exception exc) {
                ImageLoadListener.CC.$default$onFailed(this, iImageModel, exc);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                ImageLoadListener.CC.$default$onStarted(iImageModel, this);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
            public final void onSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                if (i > 0) {
                    LayoutParamExtensionsKt.LJIILL(hSImageView, UtilityKotlinExtentionsKt.LJIIJ(i / 3));
                }
            }
        });
    }
}
