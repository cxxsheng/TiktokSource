package com.bytedance.android.live.core.utils;

import X.C1615660s2L;
import X.C1615680s2N;
import X.C1621630sBy;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;

/* loaded from: classes27.dex */
public class ImageUtil {
    public static String LIZ(IImageModel iImageModel) {
        if (iImageModel != null && !Lists.isEmpty(iImageModel.getUrls())) {
            return iImageModel.getUrls().get(0);
        }
        return "";
    }

    public static boolean LIZIZ(Context context) {
        if (context == null) {
            return false;
        }
        if (!(context instanceof Activity)) {
            if ((context instanceof Application) || !(context instanceof ContextWrapper)) {
                return true;
            }
            return LIZIZ(((ContextWrapper) context).getBaseContext());
        }
        if (((Activity) context).isDestroyed()) {
            return false;
        }
        return !r3.isFinishing();
    }

    public static void LIZJ(LottieAnimationView lottieAnimationView, String str) {
        if (!TextUtils.isEmpty(str) && LIZIZ(lottieAnimationView.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(lottieAnimationView.getContext());
            c1615680s2NLJIIJJI.LJII(str);
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
            c1615680s2NLJIIJJI.LJIIZILJ = true;
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
            c1615680s2NLJIIJJI.LJFF(lottieAnimationView);
        }
    }

    public static void LJII(ImageView imageView, String str) {
        if (!TextUtils.isEmpty(str) && LIZIZ(imageView.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
            c1615680s2NLJIIJJI.LJII(str);
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
            c1615680s2NLJIIJJI.LJFF(imageView);
        }
    }

    public static void LJIIL(ImageView imageView, IImageModel iImageModel) {
        if (imageView != null && LIZIZ(imageView.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
            c1615680s2NLJIIJJI.LJI = iImageModel;
            c1615680s2NLJIIJJI.LJIIJ();
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
            c1615680s2NLJIIJJI.LJFF(imageView);
        }
    }

    public static void LJ(ImageView imageView, IImageModel iImageModel, int i) {
        loadImage(imageView, iImageModel, -1, -1, i, null);
    }

    public static void LJIIIZ(HSImageView hSImageView, IImageModel iImageModel, ImageLoadListener imageLoadListener) {
        LJI(hSImageView, iImageModel, -1, -1, true, 0, ImageView.ScaleType.CENTER_CROP, true, imageLoadListener, null);
    }

    public static void LJIIIIZZ(ImageView imageView, String str, ImageView.ScaleType scaleType) {
        if (!TextUtils.isEmpty(str) && LIZIZ(imageView.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
            c1615680s2NLJIIJJI.LJII(str);
            c1615680s2NLJIIJJI.LIZ(scaleType);
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
            c1615680s2NLJIIJJI.LJFF(imageView);
        }
    }

    public static void LJIIJ(HSImageView hSImageView, Integer num, ImageView.ScaleType scaleType) {
        if (!LIZIZ(hSImageView.getContext())) {
            return;
        }
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(hSImageView.getContext());
        c1615680s2NLJIIJJI.LJI(num.intValue());
        c1615680s2NLJIIJJI.LIZ(scaleType);
        c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
        c1615680s2NLJIIJJI.LJFF(hSImageView);
    }

    public static void LJIILL(ImageView imageView, int i, int i2, int i3) {
        if (!LIZIZ(imageView.getContext())) {
            return;
        }
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
        c1615680s2NLJIIJJI.LJI(i);
        c1615680s2NLJIIJJI.LJIIJ();
        c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
        c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
        if (i2 > 0 && i3 > 0) {
            c1615680s2NLJIIJJI.LJIIIZ(i2, i3);
        }
        c1615680s2NLJIIJJI.LJFF(imageView);
    }

    public static void loadImageWithRadius(ImageView imageView, IImageModel iImageModel, int i, int i2) {
        if (iImageModel != null && LIZIZ(imageView.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
            c1615680s2NLJIIJJI.LJII(LIZ(iImageModel));
            c1615680s2NLJIIJJI.LIZLLL(C1621630sBy.LIZJ(i2));
            c1615680s2NLJIIJJI.LJI = iImageModel;
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
            if (i != 0) {
                c1615680s2NLJIIJJI.LJIIIIZZ(i);
            }
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(iImageModel, null, false);
            c1615680s2NLJIIJJI.LJFF(imageView);
        }
    }

    public static void loadImage(ImageView imageView, IImageModel iImageModel, int i, ImageView.ScaleType scaleType) {
        if (imageView == null || iImageModel == null || CollectionUtils.isEmpty(iImageModel.getUrls()) || !LIZIZ(imageView.getContext())) {
            return;
        }
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
        c1615680s2NLJIIJJI.LJII(LIZ(iImageModel));
        c1615680s2NLJIIJJI.LJI = iImageModel;
        c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
        c1615680s2NLJIIJJI.LJIIJJI = C1615680s2N.LIZIZ(scaleType, GenericDraweeHierarchyBuilder.DEFAULT_SCALE_TYPE);
        if (i > 0) {
            c1615680s2NLJIIJJI.LJIIIIZZ(i);
        }
        c1615680s2NLJIIJJI.LJ = new C1615660s2L(iImageModel, null, false);
        c1615680s2NLJIIJJI.LJFF(imageView);
    }

    public static void loadImage(ImageView imageView, IImageModel iImageModel, int i, int i2, int i3, ImageLoadListener imageLoadListener) {
        LIZLLL(i, i2, i3, imageView, iImageModel, imageLoadListener, false);
    }

    public static void LJIILIIL(ImageView imageView, IImageModel iImageModel, int i, int i2, int i3, ImageLoadListenerAdapter imageLoadListenerAdapter) {
        if (!LIZIZ(imageView.getContext())) {
            return;
        }
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
        c1615680s2NLJIIJJI.LJI = iImageModel;
        c1615680s2NLJIIJJI.LJIIJ();
        c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
        if (i > 0 && i2 > 0) {
            c1615680s2NLJIIJJI.LJIIIZ(i, i2);
        }
        if (i3 > 0) {
            c1615680s2NLJIIJJI.LJIIIIZZ(i3);
        }
        if (imageLoadListenerAdapter != null) {
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(iImageModel, imageLoadListenerAdapter, false);
        } else {
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
        }
        c1615680s2NLJIIJJI.LJFF(imageView);
    }

    public static void LJIILJJIL(ImageView imageView, IImageModel iImageModel, int i, int i2, float f, boolean z) {
        if (!LIZIZ(imageView.getContext())) {
            return;
        }
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
        c1615680s2NLJIIJJI.LJI = iImageModel;
        c1615680s2NLJIIJJI.LJIIJ();
        if (c1615680s2NLJIIJJI.LJIILLIIL == null) {
            c1615680s2NLJIIJJI.LJIILLIIL = new RoundingParams();
        }
        c1615680s2NLJIIJJI.LJIILLIIL.setBorder(i2, f);
        c1615680s2NLJIIJJI.LJIILLIIL.setScaleDownInsideBorders(z);
        c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
        if (i > 0) {
            c1615680s2NLJIIJJI.LJIIIIZZ(i);
        }
        c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, null, false);
        c1615680s2NLJIIJJI.LJFF(imageView);
    }

    public static void LIZLLL(int i, int i2, int i3, ImageView imageView, IImageModel iImageModel, ImageLoadListener imageLoadListener, boolean z) {
        LJFF(imageView, iImageModel, i, i2, z, i3, ImageView.ScaleType.CENTER_CROP, imageLoadListener);
    }

    public static void LJIIJJI(ImageView imageView, IImageModel iImageModel, int i, float f, float f2, float f3, float f4) {
        if (iImageModel != null && LIZIZ(imageView.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
            c1615680s2NLJIIJJI.LJII(LIZ(iImageModel));
            c1615680s2NLJIIJJI.LIZJ(C1621630sBy.LIZJ(f), C1621630sBy.LIZJ(f2), C1621630sBy.LIZJ(f3), C1621630sBy.LIZJ(f4));
            c1615680s2NLJIIJJI.LJI = iImageModel;
            c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
            if (i != 0) {
                c1615680s2NLJIIJJI.LJIIIIZZ(i);
            }
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(iImageModel, null, false);
            c1615680s2NLJIIJJI.LJFF(imageView);
        }
    }

    public static void LJFF(ImageView imageView, IImageModel iImageModel, int i, int i2, boolean z, int i3, ImageView.ScaleType scaleType, ImageLoadListener imageLoadListener) {
        LJI(imageView, iImageModel, i, i2, z, i3, scaleType, false, imageLoadListener, null);
    }

    public static void loadImageWithRadiiAndScaleType(ImageView imageView, IImageModel iImageModel, int i, float f, float f2, float f3, float f4, ImageView.ScaleType scaleType) {
        if (iImageModel != null && LIZIZ(imageView.getContext())) {
            C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
            c1615680s2NLJIIJJI.LJII(LIZ(iImageModel));
            c1615680s2NLJIIJJI.LIZJ(C1621630sBy.LIZJ(f), C1621630sBy.LIZJ(f2), C1621630sBy.LIZJ(f3), C1621630sBy.LIZJ(f4));
            c1615680s2NLJIIJJI.LJI = iImageModel;
            c1615680s2NLJIIJJI.LIZ(scaleType);
            if (i != 0) {
                c1615680s2NLJIIJJI.LJIIIIZZ(i);
            }
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(iImageModel, null, false);
            c1615680s2NLJIIJJI.LJFF(imageView);
        }
    }

    public static void LJI(ImageView imageView, IImageModel iImageModel, int i, int i2, boolean z, int i3, ImageView.ScaleType scaleType, boolean z2, ImageLoadListener imageLoadListener, String str) {
        if (imageView == null) {
            return;
        }
        if (iImageModel == null) {
            if (imageLoadListener != null) {
                imageLoadListener.onFailed(iImageModel, new IllegalArgumentException("imageModel == null"));
                return;
            }
            return;
        }
        if (CollectionUtils.isEmpty(iImageModel.getUrls())) {
            if (imageLoadListener != null) {
                imageLoadListener.onFailed(iImageModel, new IllegalArgumentException("CollectionUtils.isEmpty(imageModel.urls)"));
                return;
            }
            return;
        }
        if (!LIZIZ(imageView.getContext())) {
            if (imageLoadListener != null) {
                imageLoadListener.onFailed(iImageModel, new IllegalArgumentException("!isActivityOK(view.getContext())"));
                return;
            }
            return;
        }
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
        c1615680s2NLJIIJJI.LJII(LIZ(iImageModel));
        c1615680s2NLJIIJJI.LJI = iImageModel;
        c1615680s2NLJIIJJI.LIZ(scaleType);
        if (i > 0 && i2 > 0) {
            c1615680s2NLJIIJJI.LJIIIZ(i, i2);
        }
        if (i3 > 0) {
            c1615680s2NLJIIJJI.LJIIIIZZ(i3);
        }
        if (z) {
            c1615680s2NLJIIJJI.LJIIZILJ = true;
        }
        if (!TextUtils.isEmpty(str)) {
            c1615680s2NLJIIJJI.LJIIIIZZ = str;
        }
        c1615680s2NLJIIJJI.LJ = new C1615660s2L(iImageModel, imageLoadListener, z2);
        c1615680s2NLJIIJJI.LJFF(imageView);
    }
}
