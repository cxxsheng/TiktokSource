package X;

import android.util.TypedValue;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.ui.ec.widget.tools.UnitExtensionKt;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DEO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DEO implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ C0DEP a;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        AnchorV3Param anchorV3ParamAl1;
        int iDp2px;
        ProductFeedViewModel productFeedViewModel;
        ProductFeedViewModel productFeedViewModel2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
        int measuredHeight = this.a.getMeasuredHeight();
        int measuredWidth = this.a.getMeasuredWidth();
        int preferred_dialog_height = SharedUtils.Companion.getPREFERRED_DIALOG_HEIGHT() - measuredHeight;
        C0DE8 anchorInflowFeedItem = this.a.getAnchorInflowFeedItem();
        AnchorV3Param anchorV3ParamAl12 = null;
        if (anchorInflowFeedItem != null && (productFeedViewModel2 = anchorInflowFeedItem.LJIJ) != null) {
            anchorV3ParamAl1 = productFeedViewModel2.al1();
        } else {
            anchorV3ParamAl1 = null;
        }
        boolean zLIZ = C0DAC.LIZ(anchorV3ParamAl1);
        C0DE8 anchorInflowFeedItem2 = this.a.getAnchorInflowFeedItem();
        if (anchorInflowFeedItem2 != null && (productFeedViewModel = anchorInflowFeedItem2.LJIJ) != null) {
            anchorV3ParamAl12 = productFeedViewModel.al1();
        }
        if (!C0DAA.LIZ(anchorV3ParamAl12) && !zLIZ) {
            int iDp2px2 = UnitExtensionKt.dp2px(40);
            if (preferred_dialog_height < iDp2px2) {
                this.a.LJIIIIZZ(measuredWidth - (iDp2px2 - preferred_dialog_height));
                return;
            }
            return;
        }
        if (!C0DCA.LJIIJ() && !zLIZ) {
            iDp2px = UnitExtensionKt.dp2px(50);
        } else {
            iDp2px = UnitExtensionKt.dp2px(30);
        }
        if (preferred_dialog_height < iDp2px) {
            this.a.LJIIIIZZ(measuredWidth);
            this.a.LJIIIZ((measuredWidth - (iDp2px - preferred_dialog_height)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            this.a.LJIIIIZZ(measuredWidth);
            this.a.LJIIIZ(measuredWidth + (preferred_dialog_height - iDp2px) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public C0DEO(C0DEP c0dep) {
        this.a = c0dep;
    }
}
