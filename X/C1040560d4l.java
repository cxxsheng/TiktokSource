package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.0d4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1040560d4l extends BaseControllerListener<ImageInfo> {
    public final String LIZ;

    public C1040560d4l(String str) {
        this.LIZ = str;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public void onFailure(String str, Throwable th) {
        HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
        C1059010dYW.LJIIJ("image");
        C1040620d4r.LIZJ(this.LIZ, "fail", null, String.valueOf(th), false, null, 52);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        Integer numValueOf;
        Integer numValueOf2;
        HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
        C1059010dYW.LJIIJ("image");
        String str2 = this.LIZ;
        Long lValueOf = null;
        if (imageInfo != null) {
            numValueOf = Integer.valueOf(imageInfo.getWidth());
            numValueOf2 = Integer.valueOf(imageInfo.getHeight());
            lValueOf = Long.valueOf(imageInfo.getSampleSize());
        } else {
            numValueOf = null;
            numValueOf2 = null;
        }
        C1040620d4r.LIZJ(str2, "success", new C964400b5v(numValueOf, numValueOf2, lValueOf), null, false, null, 56);
    }
}
