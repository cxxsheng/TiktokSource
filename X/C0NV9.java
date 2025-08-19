package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;

/* renamed from: X.0NV9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NV9 {
    public static final void LIZ(ECDraweeView eCDraweeView, ECUrlModel eCUrlModel) {
        int iLIZ;
        int height;
        ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
        if (eCUrlModel != null) {
            iLIZ = C0NV7.LIZ(Integer.valueOf(eCUrlModel.getWidth()));
        } else {
            iLIZ = -2;
        }
        layoutParams.width = iLIZ;
        if (eCUrlModel != null) {
            height = eCUrlModel.getHeight();
        } else {
            height = 14;
        }
        layoutParams.height = C0NV7.LIZ(Integer.valueOf(height));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
        ExtensionsKt.LJ(ImageHelper.INSTANCE, eCDraweeView, eCUrlModel);
    }
}
