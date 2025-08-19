package X;

import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0To3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762000To3 {
    public static C0UBB LIZ(ImageTemplateParams params) {
        ImageEditBean imageEditBean;
        float transX;
        float transY;
        float scale;
        float resultWidth;
        float resultHeight;
        ImageAdjustInfo imageAdjustInfo;
        ImageAdjustInfo imageAdjustInfo2;
        ImageAdjustInfo imageAdjustInfo3;
        ImageAdjustInfo imageAdjustInfo4;
        ImageAdjustInfo imageAdjustInfo5;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getImageEditBean() == null || (imageEditBean = params.getImageEditBean()) == null || imageEditBean.getImageAdjustInfo() == null) {
            return null;
        }
        ImageEditBean imageEditBean2 = params.getImageEditBean();
        if (imageEditBean2 != null && (imageAdjustInfo5 = imageEditBean2.getImageAdjustInfo()) != null) {
            transX = imageAdjustInfo5.getTransX();
        } else {
            transX = 0.0f;
        }
        ImageEditBean imageEditBean3 = params.getImageEditBean();
        if (imageEditBean3 != null && (imageAdjustInfo4 = imageEditBean3.getImageAdjustInfo()) != null) {
            transY = imageAdjustInfo4.getTransY();
        } else {
            transY = 0.0f;
        }
        ImageEditBean imageEditBean4 = params.getImageEditBean();
        if (imageEditBean4 != null && (imageAdjustInfo3 = imageEditBean4.getImageAdjustInfo()) != null) {
            scale = imageAdjustInfo3.getScale();
        } else {
            scale = 1.0f;
        }
        ImageEditBean imageEditBean5 = params.getImageEditBean();
        if (imageEditBean5 != null && (imageAdjustInfo2 = imageEditBean5.getImageAdjustInfo()) != null) {
            resultWidth = imageAdjustInfo2.getResultWidth();
        } else {
            resultWidth = 0.0f;
        }
        ImageEditBean imageEditBean6 = params.getImageEditBean();
        if (imageEditBean6 != null && (imageAdjustInfo = imageEditBean6.getImageAdjustInfo()) != null) {
            resultHeight = imageAdjustInfo.getResultHeight();
        } else {
            resultHeight = 0.0f;
        }
        return new C0UBB(transX, transY, scale, resultWidth, resultHeight);
    }
}
