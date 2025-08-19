package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.18gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21391618gp extends BaseControllerListener<ImageInfo> {
    public final IAdImageDisplayListener LIZ;

    public C21391618gp(IAdImageDisplayListener iAdImageDisplayListener) {
        this.LIZ = iAdImageDisplayListener;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        String message;
        IAdImageDisplayListener iAdImageDisplayListener = this.LIZ;
        if (iAdImageDisplayListener != null) {
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            iAdImageDisplayListener.onFailed(message, th);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        if (imageInfo == null) {
            IAdImageDisplayListener iAdImageDisplayListener = this.LIZ;
            if (iAdImageDisplayListener != null) {
                iAdImageDisplayListener.onFailed("imageInfo == null", null);
                return;
            }
            return;
        }
        IAdImageDisplayListener iAdImageDisplayListener2 = this.LIZ;
        if (iAdImageDisplayListener2 != null) {
            iAdImageDisplayListener2.onSuccess(new AdImageInfo(imageInfo.getWidth(), imageInfo.getHeight()));
        }
    }
}
