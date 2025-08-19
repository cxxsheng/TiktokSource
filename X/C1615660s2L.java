package X;

import Y.ARunnableS164S0200000_32;
import android.graphics.drawable.Animatable;
import com.bytedance.android.live.WebpOpt;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.common.utility.Lists;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0s2L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1615660s2L implements ControllerListener<ImageInfo> {
    public final IImageModel LIZ;
    public final ImageLoadListener LIZIZ;
    public final boolean LIZJ;

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onRelease(String str) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        ImageLoadListener imageLoadListener = this.LIZIZ;
        if (imageLoadListener != null) {
            imageLoadListener.onFailed(this.LIZ, new RuntimeException(th));
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        ImageLoadListener imageLoadListener = this.LIZIZ;
        if (imageLoadListener != null) {
            imageLoadListener.onStarted(this.LIZ);
        }
    }

    public C1615660s2L(IImageModel iImageModel, ImageLoadListener imageLoadListener, boolean z) {
        this.LIZ = iImageModel;
        this.LIZIZ = imageLoadListener;
        this.LIZJ = z;
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        boolean z;
        int width;
        List<String> urls;
        ImageInfo imageInfo2 = imageInfo;
        C1615670s2M c1615670s2M = C1615670s2M.LJ;
        IImageModel iImageModel = this.LIZ;
        if (c1615670s2M.LIZLLL == null) {
            c1615670s2M.LIZLLL = new SettingKey<Boolean>() { // from class: X.0s2J
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue();
        }
        if (c1615670s2M.LIZLLL != Boolean.TRUE && iImageModel != null && !Lists.isEmpty(iImageModel.getUrls())) {
            synchronized (c1615670s2M.LIZJ) {
                Iterator<String> it = iImageModel.getUrls().iterator();
                while (it.hasNext()) {
                    if (((LinkedList) c1615670s2M.LIZIZ).contains(it.next())) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
        } else {
            z = false;
        }
        int height = -1;
        if (imageInfo2 != null) {
            width = imageInfo2.getWidth();
            height = imageInfo2.getHeight();
        } else {
            width = -1;
        }
        if ((animatable instanceof AnimatedDrawable2) && this.LIZJ) {
            WebpOpt.enableDropFrameScheduler((AnimatedDrawable2) animatable);
        }
        IImageModel iImageModel2 = this.LIZ;
        if (iImageModel2 != null) {
            C1615670s2M c1615670s2M2 = C1615670s2M.LJ;
            Boolean bool = c1615670s2M2.LIZLLL;
            if ((bool == null || !bool.booleanValue()) && (urls = iImageModel2.getUrls()) != null && !urls.isEmpty()) {
                c1615670s2M2.LIZ.execute(new ARunnableS164S0200000_32(c1615670s2M2, urls, 1));
            }
            this.LIZ.setLoaded(true);
        }
        ImageLoadListener imageLoadListener = this.LIZIZ;
        if (imageLoadListener != null) {
            imageLoadListener.onImageInfo(imageInfo2, z);
            this.LIZIZ.onSuccess(this.LIZ, width, height, z);
            this.LIZIZ.onFinalImageSet(str, imageInfo2, animatable);
        }
    }
}
