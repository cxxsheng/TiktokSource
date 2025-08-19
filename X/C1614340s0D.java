package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.SimpleDraweeView;

/* renamed from: X.0s0D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614340s0D {
    public static final void LIZ(SimpleDraweeView simpleDraweeView, IImageModel iImageModel, boolean z, int i, Drawable drawable, ImageLoadListener imageLoadListener, String str) {
        if (drawable != null) {
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            if (simpleDraweeView != null) {
                if (iImageModel == null) {
                    if (imageLoadListener != null) {
                        imageLoadListener.onFailed(iImageModel, new IllegalArgumentException("imageModel == null"));
                        return;
                    }
                    return;
                }
                if (CollectionUtils.isEmpty(iImageModel.getUrls())) {
                    if (imageLoadListener == null) {
                        return;
                    }
                    imageLoadListener.onFailed(iImageModel, new IllegalArgumentException("CollectionUtils.isEmpty(imageModel.urls)"));
                    return;
                }
                if (!ImageUtil.LIZIZ(simpleDraweeView.getContext())) {
                    if (imageLoadListener == null) {
                        return;
                    }
                    imageLoadListener.onFailed(iImageModel, new IllegalArgumentException("!isActivityOK(view.getContext())"));
                    return;
                }
                C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(simpleDraweeView.getContext());
                c1615680s2NLJIIJJI.LJII(ImageUtil.LIZ(iImageModel));
                c1615680s2NLJIIJJI.LJI = iImageModel;
                c1615680s2NLJIIJJI.LIZ(scaleType);
                c1615680s2NLJIIJJI.LJIIJ = drawable;
                c1615680s2NLJIIJJI.LJIIJJI = C1615680s2N.LIZIZ(scaleType, GenericDraweeHierarchyBuilder.DEFAULT_SCALE_TYPE);
                if (z) {
                    c1615680s2NLJIIJJI.LJIIZILJ = true;
                }
                if (!TextUtils.isEmpty(str)) {
                    c1615680s2NLJIIJJI.LJIIIIZZ = str;
                }
                c1615680s2NLJIIJJI.LJ = new C1615660s2L(iImageModel, imageLoadListener, false);
                c1615680s2NLJIIJJI.LJFF(simpleDraweeView);
                return;
            }
            return;
        }
        ImageUtil.LJI(simpleDraweeView, iImageModel, -1, -1, z, i, ImageView.ScaleType.CENTER_CROP, false, imageLoadListener, str);
    }
}
