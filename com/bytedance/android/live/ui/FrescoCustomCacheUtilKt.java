package com.bytedance.android.live.ui;

import X.C1614340s0D;
import X.C1615660s2L;
import X.C1615680s2N;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.config.InteractCustomDiskConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FrescoCustomCacheUtilKt {
    public static final boolean enable() {
        InteractCustomDiskConfig value = new SSettingKey<InteractCustomDiskConfig>() { // from class: X.0s0E
            {
                new InteractCustomDiskConfig();
                new InteractCustomDiskConfig();
            }
        }.getValue();
        if (value == null || !value.LIZ()) {
            return false;
        }
        return true;
    }

    public static final void showAnimation(SimpleDraweeView simpleDraweeView, IImageModel iImageModel, ImageLoadListener imageLoadListener, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<this>");
        if (iImageModel != null) {
            if (enable()) {
                str = "live_multi_player_scene_fresco_cache";
            } else {
                str = "";
            }
            C1614340s0D.LIZ(simpleDraweeView, iImageModel, z, 0, null, imageLoadListener, str);
        }
    }

    public static final void showImage(SimpleDraweeView simpleDraweeView, IImageModel iImageModel, int i, ImageLoadListener imageLoadListener) {
        String str;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<this>");
        if (iImageModel != null) {
            if (enable()) {
                str = "live_multi_player_scene_fresco_cache";
            } else {
                str = "";
            }
            C1614340s0D.LIZ(simpleDraweeView, iImageModel, false, i, null, imageLoadListener, str);
        }
    }

    public static final void showImage(SimpleDraweeView simpleDraweeView, IImageModel iImageModel, Drawable drawable, ImageView.ScaleType scaleType, int i, ImageLoadListener imageLoadListener) {
        String str;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<this>");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        if (iImageModel != null) {
            if (enable()) {
                str = "live_multi_player_scene_fresco_cache";
            } else {
                str = "";
            }
            if (CollectionUtils.isEmpty(iImageModel.getUrls())) {
                if (imageLoadListener != null) {
                    imageLoadListener.onFailed(iImageModel, new IllegalArgumentException("CollectionUtils.isEmpty(imageModel.urls)"));
                    return;
                }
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
            c1615680s2NLJIIJJI.LIZLLL(i);
            c1615680s2NLJIIJJI.LIZ(scaleType);
            if (drawable != null) {
                c1615680s2NLJIIJJI.LJIIJ = drawable;
                c1615680s2NLJIIJJI.LJIIJJI = C1615680s2N.LIZIZ(scaleType, GenericDraweeHierarchyBuilder.DEFAULT_SCALE_TYPE);
            }
            if (!TextUtils.isEmpty(str)) {
                c1615680s2NLJIIJJI.LJIIIIZZ = str;
            }
            c1615680s2NLJIIJJI.LJ = new C1615660s2L(iImageModel, imageLoadListener, false);
            c1615680s2NLJIIJJI.LJFF(simpleDraweeView);
        }
    }
}
