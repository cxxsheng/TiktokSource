package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204381B9d extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GenericDraweeHierarchy genericDraweeHierarchy;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Integer[] numArr = getCardConfig().LIZIZ.LJIIIIZZ.get(getCardContext().j);
        if (numArr == null && (numArr = getCardConfig().LIZIZ.LJIIIIZZ.get("all")) == null) {
            numArr = new Integer[0];
        }
        if (numArr.length == 4) {
            DraweeView draweeView = (DraweeView) findViewById(R.id.cw__res_0x7f0a1738);
            if (draweeView != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                genericDraweeHierarchy.setRoundingParams(RoundingParams.fromCornersRadii(TypedValue.applyDimension(1, numArr[0].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[1].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[2].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[3].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewFindViewById = findViewById(R.id.cv_);
            if (viewFindViewById != null) {
                if (viewFindViewById.getBackground() instanceof GradientDrawable) {
                    Drawable background = viewFindViewById.getBackground();
                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    ((GradientDrawable) background).setCornerRadii(new float[]{TypedValue.applyDimension(1, numArr[0].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[0].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[1].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[1].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[2].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[2].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[3].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[3].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())});
                }
                View view = getCardContext().k;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cv9)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground() instanceof GradientDrawable)) {
                    Drawable background2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground();
                    Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    ((GradientDrawable) background2).setCornerRadii(new float[]{TypedValue.applyDimension(1, numArr[0].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[0].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[1].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[1].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, 0.0f, 0.0f, 0.0f});
                }
            }
        }
    }
}
