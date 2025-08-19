package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.config.DefaultLightenConfig;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

/* renamed from: X.0zEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892350zEc {
    public static GenericDraweeHierarchy LIZIZ(ImageView imageView, C1892360zEd c1892360zEd) {
        boolean zBooleanValue;
        if (c1892360zEd == null) {
            return null;
        }
        RoundingParams roundingParams = new RoundingParams();
        CircleOptions circleOptions = c1892360zEd.LJJ;
        if (circleOptions != null) {
            roundingParams = C1892340zEb.LJFF(roundingParams, circleOptions);
        }
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(imageView.getResources());
        genericDraweeHierarchyBuilder.setBackground(null);
        genericDraweeHierarchyBuilder.setRoundingParams(roundingParams);
        ScaleType scaleType = c1892360zEd.LJIL;
        if (scaleType != null) {
            genericDraweeHierarchyBuilder.setActualImageScaleType(C1892410zEi.LIZ(scaleType));
        }
        int i = c1892360zEd.LJIILJJIL;
        if (i > 0) {
            genericDraweeHierarchyBuilder.setPlaceholderImage(i);
        } else {
            Drawable drawable = c1892360zEd.LJIILL;
            if (drawable != null) {
                genericDraweeHierarchyBuilder.setPlaceholderImage(drawable);
            }
        }
        ScaleType scaleType2 = c1892360zEd.LJIILLIIL;
        if (scaleType2 != null) {
            genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(C1892410zEi.LIZ(scaleType2));
        }
        int i2 = c1892360zEd.LJIIZILJ;
        if (i2 > 0) {
            genericDraweeHierarchyBuilder.setFailureImage(i2);
        } else {
            Drawable drawable2 = c1892360zEd.LJIJ;
            if (drawable2 != null) {
                genericDraweeHierarchyBuilder.setFailureImage(drawable2);
            }
        }
        ScaleType scaleType3 = c1892360zEd.LJIJI;
        if (scaleType3 != null) {
            genericDraweeHierarchyBuilder.setFailureImageScaleType(C1892410zEi.LIZ(scaleType3));
        }
        if (C1891750zDe.LIZ) {
            DefaultLightenConfig.LJLJI.getClass();
            Lazy lazy = DefaultLightenConfig.LJJLJ;
            KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
            zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
        } else {
            zBooleanValue = Lighten.LIZIZ().LJJLIIIJLLLLLLLZ;
        }
        if (zBooleanValue) {
            int i3 = c1892360zEd.LJIILIIL;
            if (i3 >= 0) {
                genericDraweeHierarchyBuilder.setFadeDuration(i3);
            }
        } else {
            int i4 = c1892360zEd.LJIILIIL;
            if (i4 > 0) {
                genericDraweeHierarchyBuilder.setFadeDuration(i4);
            }
        }
        return genericDraweeHierarchyBuilder.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder LIZ(X.C1892360zEd r4, X.C1892380zEf r5, com.facebook.drawee.view.DraweeHolder<com.facebook.drawee.interfaces.DraweeHierarchy> r6) {
        /*
            java.lang.Integer r0 = X.C1891750zDe.LIZJ()
            int r0 = r0.intValue()
            r1 = 0
            r3 = 0
            if (r0 <= 0) goto L4c
            android.net.Uri r0 = r4.LIZ
            if (r0 == 0) goto L3c
            android.net.Uri r0 = r4.LIZ
            com.facebook.imagepipeline.request.ImageRequest r2 = X.C1892340zEb.LIZ(r4, r0)
        L16:
            if (r2 == 0) goto L4c
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            boolean r0 = r4.LIZLLL
            r1.setAutoPlayAnimations(r0)
            r1.setControllerListener(r5)
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = (com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder) r1
            r1.setImageOriginListener(r5)
            com.facebook.drawee.interfaces.DraweeController r0 = r6.getController()
            r1.setOldController(r0)
            r1.setImageRequest(r2)
            r1.setRetainImageOnFailure(r3)
            r1.setTapToRetryEnabled(r3)
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = (com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder) r1
            return r1
        L3c:
            com.bytedance.lighten.core.converter.BaseImageUrlModel r0 = r4.LJJIZ
            if (r0 == 0) goto L4b
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L4b
            com.facebook.imagepipeline.request.ImageRequest r2 = X.C1892340zEb.LJ(r4)
            goto L16
        L4b:
            return r1
        L4c:
            com.bytedance.lighten.core.converter.BaseImageUrlModel r0 = r4.LJJIZ
            if (r0 == 0) goto L83
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L83
            com.facebook.imagepipeline.request.ImageRequest[] r2 = X.C1892340zEb.LIZJ(r4)
            if (r2 == 0) goto L93
        L5c:
            int r0 = r2.length
            if (r0 == 0) goto L93
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            boolean r0 = r4.LIZLLL
            r1.setAutoPlayAnimations(r0)
            r1.setControllerListener(r5)
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = (com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder) r1
            r1.setImageOriginListener(r5)
            r1.setFirstAvailableImageRequests(r2)
            com.facebook.drawee.interfaces.DraweeController r0 = r6.getController()
            r1.setOldController(r0)
            r1.setRetainImageOnFailure(r3)
            r1.setTapToRetryEnabled(r3)
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = (com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder) r1
            return r1
        L83:
            android.net.Uri r0 = r4.LIZ
            if (r0 == 0) goto L93
            r0 = 1
            com.facebook.imagepipeline.request.ImageRequest[] r2 = new com.facebook.imagepipeline.request.ImageRequest[r0]
            android.net.Uri r0 = r4.LIZ
            com.facebook.imagepipeline.request.ImageRequest r0 = X.C1892340zEb.LIZ(r4, r0)
            r2[r3] = r0
            goto L5c
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1892350zEc.LIZ(X.0zEd, X.0zEf, com.facebook.drawee.view.DraweeHolder):com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder");
    }
}
