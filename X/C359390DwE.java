package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359390DwE {
    public static final void LIZ(ECDraweeView eCDraweeView, ECUrlModel eCUrlModel) {
        int height;
        ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
        layoutParams.width = -2;
        if (eCUrlModel != null) {
            height = eCUrlModel.getHeight();
        } else {
            height = 14;
        }
        layoutParams.height = eCDraweeView.getDp(Integer.valueOf(height));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
        Intrinsics.checkNotNullParameter(ImageHelper.INSTANCE, "<this>");
        ImageHelper.LIZIZ(eCDraweeView, eCUrlModel, new C1886380z4z("redundancy", "redundancy", "redundancy"), null, null, null, null);
    }
}
