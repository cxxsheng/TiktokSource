package com.bytedance.android.ec.core.imagex;

import X.C0OL8;
import X.C1886380z4z;
import com.bytedance.android.ec.model.ECUrlModel;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ImageHelper {
    public static final ImageHelper INSTANCE = new ImageHelper();

    @JvmStatic
    public static final IterativeBoxBlurPostProcessor LJII(Integer num) {
        if (num == null) {
            return new IterativeBoxBlurPostProcessor(80);
        }
        return new IterativeBoxBlurPostProcessor(num.intValue(), 80);
    }

    public static void LIZ(SimpleDraweeView simpleDraweeView, int i) {
        if (simpleDraweeView == null) {
            return;
        }
        simpleDraweeView.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(i).build().getSourceUri());
    }

    public static void LJIIIIZZ(ECUrlModel eCUrlModel, C1886380z4z c1886380z4z) {
        String firstUrl;
        if (eCUrlModel != null && (firstUrl = eCUrlModel.getFirstUrl()) != null && firstUrl.length() != 0) {
            ImageExtensionsKt.LJJIFFI(null, null, c1886380z4z, firstUrl, null, null, null, null, true);
        }
    }

    public static C0OL8 LJI(ECUrlModel eCUrlModel, C1886380z4z c1886380z4z, Function1 function1) {
        List<String> urlList;
        if (eCUrlModel == null || (urlList = eCUrlModel.getUrlList()) == null || urlList.isEmpty()) {
            return null;
        }
        return ImageExtensionsKt.LJI(urlList, c1886380z4z, null, null, null, function1);
    }

    public static void LJ(GenericDraweeView draweeView, String str, C1886380z4z c1886380z4z, Integer num, Integer num2, int i) {
        Integer num3 = num;
        Integer num4 = null;
        if ((i & 8) != 0) {
            num3 = null;
        }
        if ((i & 16) == 0) {
            num4 = num2;
        }
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        if (str != null && str.length() != 0) {
            ImageExtensionsKt.LJIIZILJ(draweeView, str, null, c1886380z4z, num3, num4, null, null, null, true, null, null, null);
        }
    }

    @JvmStatic
    public static final void LIZIZ(GenericDraweeView draweeView, ECUrlModel eCUrlModel, C1886380z4z c1886380z4z, Integer num, Integer num2, Postprocessor postprocessor, ControllerListener<? super ImageInfo> controllerListener) {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        if (eCUrlModel != null) {
            urlList = eCUrlModel.getUrlList();
        } else {
            urlList = null;
        }
        LIZJ(draweeView, urlList, c1886380z4z, num, num2, postprocessor, controllerListener);
    }

    @JvmStatic
    public static final void LIZJ(GenericDraweeView draweeView, List<String> list, C1886380z4z c1886380z4z, Integer num, Integer num2, Postprocessor postprocessor, ControllerListener<? super ImageInfo> controllerListener) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        if (list != null && !list.isEmpty()) {
            ImageExtensionsKt.LJIJ(draweeView, list, null, c1886380z4z, num, num2, null, postprocessor, controllerListener, true, null, null, null, null);
        }
    }
}
