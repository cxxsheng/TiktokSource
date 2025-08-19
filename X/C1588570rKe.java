package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588570rKe {
    @JvmStatic
    public static void LIZ(View itemView, TextView titleView, TextView subTitleView, HSImageView iconView, C1587080rIF model) {
        int iLJIIJ;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(titleView, "titleView");
        Intrinsics.checkNotNullParameter(subTitleView, "subTitleView");
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        Intrinsics.checkNotNullParameter(model, "model");
        IPublicAreaHoverMessage iPublicAreaHoverMessage = model.LJII;
        if (iPublicAreaHoverMessage.getHeight() > 0) {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(iPublicAreaHoverMessage.getHeight());
        } else {
            iLJIIJ = -2;
        }
        LayoutParamExtensionsKt.LJIIJ(itemView, iLJIIJ);
        titleView.setText(iPublicAreaHoverMessage.getMainContent());
        subTitleView.setText(iPublicAreaHoverMessage.getSubContent());
        IImageModel hoverImage = iPublicAreaHoverMessage.getHoverImage();
        if (hoverImage == null) {
            UtilityKotlinExtentionsKt.LJIJI(iconView);
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(iconView);
        LayoutParamExtensionsKt.LJIILL(iconView, UtilityKotlinExtentionsKt.LJIIJ(hoverImage.getWidth()));
        LayoutParamExtensionsKt.LJIIJ(iconView, UtilityKotlinExtentionsKt.LJIIJ(hoverImage.getHeight()));
        ImageUtil.LJ(iconView, hoverImage, 0);
    }
}
