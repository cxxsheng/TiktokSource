package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z2F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884680z2F extends BaseControllerListener<ImageInfo> {
    public final InterfaceC1884700z2H LIZ;
    public final Object LIZIZ;
    public ImageRequest LIZJ;

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        this.LIZ.onFailure();
    }

    public C1884680z2F(InterfaceC1884700z2H callback, Object obj) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = obj;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
        Object obj;
        CloseableReference<CloseableImage> closeableReference;
        ImageRequest imageRequest2 = null;
        if (map != null) {
            obj = map.get("image");
        } else {
            obj = null;
        }
        if ((obj instanceof CloseableReference) && (closeableReference = (CloseableReference) obj) != null) {
            this.LIZ.LIZ(closeableReference, null);
            if (imageRequest == null) {
                Object obj2 = this.LIZIZ;
                if ((obj2 instanceof C1886280z4p) && !((C1886280z4p) obj2).LJJIII) {
                    imageRequest = this.LIZJ;
                    imageRequest2 = imageRequest;
                }
            } else {
                imageRequest2 = imageRequest;
            }
            C0OL0.LIZ(imageInfo, imageRequest2, this.LIZIZ);
            return;
        }
        SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(9));
    }
}
