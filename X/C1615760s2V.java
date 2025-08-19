package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.0s2V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1615760s2V implements ControllerListener<ImageInfo> {
    public final ImageModel LIZ;
    public final InterfaceC1615750s2U LIZIZ;

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onRelease(String str) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
    }

    public C1615760s2V(ImageModel imageModel, InterfaceC1615750s2U interfaceC1615750s2U) {
        this.LIZ = imageModel;
        this.LIZIZ = interfaceC1615750s2U;
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        InterfaceC1615750s2U interfaceC1615750s2U = this.LIZIZ;
        if (interfaceC1615750s2U != null) {
            interfaceC1615750s2U.onLoadStarted();
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        InterfaceC1615750s2U interfaceC1615750s2U = this.LIZIZ;
        if (interfaceC1615750s2U != null) {
            new RuntimeException(th);
            interfaceC1615750s2U.onLoadFailed();
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        ImageInfo imageInfo2 = imageInfo;
        if (imageInfo2 != null) {
            imageInfo2.getWidth();
            imageInfo2.getHeight();
        }
        ImageModel imageModel = this.LIZ;
        if (imageModel != null) {
            imageModel.setLoaded(true);
        }
        InterfaceC1615750s2U interfaceC1615750s2U = this.LIZIZ;
        if (interfaceC1615750s2U != null) {
            interfaceC1615750s2U.onLoadSuccess();
        }
    }
}
