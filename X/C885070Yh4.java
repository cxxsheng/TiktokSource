package X;

import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock$inflateRecomWordsLayout$1$layoutManager$1;
import com.ss.android.ugc.aweme.search.abtest.experiment.ClickRecomStyleOptEnableExperiment;
import com.ss.android.ugc.aweme.settings.FtStaggerDualColumnLargeFont;
import com.ss.android.ugc.aweme.widget.SearchFollowFeedLayout;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Yh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885070Yh4 extends C886040Yid {
    public final View LJIJJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C885070Yh4(View wrapperView, C885790YiE adapter, StaggerRecommendWordsBlock$inflateRecomWordsLayout$1$layoutManager$1 layoutManager, C885960YiV itemDecoration, boolean z) {
        SearchFollowFeedLayout searchFollowFeedLayout;
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(itemDecoration, "itemDecoration");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wrapperView, R.id.vk__res_0x7f0a8d90);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, adapter, layoutManager, itemDecoration, !ClickRecomStyleOptEnableExperiment.LIZ(), z);
        this.LJIJJ = wrapperView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIILL, R.id.vk__res_0x7f0a8d90);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(null);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPaddingRelative(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingStart(), 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingEnd(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (ClickRecomStyleOptEnableExperiment.LIZ()) {
            this.LJIIZILJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f0601ad));
            this.LJIIZILJ.setTextSize(14.0f);
            C1214150hak.LJIIIIZZ(this.LJI, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            TextView textView = this.LJIIZILJ;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(15, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIILL, R.id.cjk);
            if (imageView != null) {
                Drawable drawable = ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f082ecc);
                if (drawable != null) {
                    DrawableCompat.wrap(drawable);
                    Drawable drawableMutate = drawable.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060291));
                    imageView.setImageDrawable(drawableMutate);
                }
                float f = 10;
                imageView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                float f2 = 32;
                layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
                C864730XpM.LJIIIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageView);
            }
            View view = this.LJIILL;
            view.setPadding(view.getPaddingLeft(), 0, this.LJIILL.getPaddingRight(), 0);
        } else {
            C1214150hak.LJIIIIZZ(this.LJI, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            TextView textView2 = this.LJIIZILJ;
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.__res_0x7f0601ad));
        }
        C0YN2.LJIIJ(wrapperView, 8, false, false, true, true);
        View view2 = this.LIZ;
        if ((view2 instanceof SearchFollowFeedLayout) && (searchFollowFeedLayout = (SearchFollowFeedLayout) view2) != null) {
            searchFollowFeedLayout.setVisibilityChangeListener(new ALambdaS905S0100000_21(this, 75));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIILL, R.id.cjk);
        if (FtStaggerDualColumnLargeFont.LIZ() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            int i = C775300UMr.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1 && i != 2) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(MathKt__MathJVMKt.roundToInt(C938603ev.LIZ(10)), MathKt__MathJVMKt.roundToInt(C938603ev.LIZ(9)), MathKt__MathJVMKt.roundToInt(C938603ev.LIZ(8)), MathKt__MathJVMKt.roundToInt(C938603ev.LIZ(7)));
        }
    }
}
