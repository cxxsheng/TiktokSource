package X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxBottomView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874940YDx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, View itemView, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lk0);
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            int i = -1;
            if (z) {
                layoutParams2.width = -1;
                int iDip2Px = (int) UIUtils.dip2Px(view.getContext(), 12.0f);
                if (view instanceof SearchAdLynxBottomView) {
                    ((SearchAdLynxBottomView) view).setMarginTop(iDip2Px);
                }
            } else {
                int iDip2Px2 = (int) UIUtils.dip2Px(view.getContext(), 0.0f);
                if (view instanceof SearchAdLynxBottomView) {
                    ((SearchAdLynxBottomView) view).setMarginTop(iDip2Px2);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                    i = layoutParams.width;
                }
                layoutParams2.width = i;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
    }

    public static void LIZIZ(View view, View itemView, boolean z, Integer num) throws Resources.NotFoundException {
        int dimensionPixelOffset;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lk0);
        if (num != null) {
            dimensionPixelOffset = num.intValue();
        } else {
            dimensionPixelOffset = itemView.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709fb);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (z) {
                if (view != null) {
                    view.setOutlineProvider(new C10838045p(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709fb)));
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C10838045p(dimensionPixelOffset));
            } else {
                if (view != null) {
                    view.setOutlineProvider(new C0YDZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709fb)));
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C869560Xx9(dimensionPixelOffset));
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
            if (view != null) {
                view.setClipToOutline(true);
            }
        }
    }
}
