package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedTitleLargeFontAdaption;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0tS8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670090tS8 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(View view) {
        if (C21620319cc.LIZIZ.LIZJ().LJ() != null && view != null) {
            view.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    public static float LIZLLL(Number originSize) {
        C470620IQv c470620IQvLJ;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(originSize, "originSize");
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LIZJ().LJ() != null) {
            return r0.LIZIZ;
        }
        if (FeedTitleLargeFontAdaption.LIZ() && (c470620IQvLJ = c21620319cc.dataService().LJ()) != null && (fValueOf = Float.valueOf(c470620IQvLJ.LIZLLL)) != null) {
            return originSize.floatValue() * fValueOf.floatValue();
        }
        return originSize.floatValue();
    }

    public static void LIZJ(View view, ImageView imageView, TextView textView) {
        C470620IQv c470620IQvLJ;
        Float fValueOf;
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LIZJ().LJ() != null) {
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            }
            if (textView != null) {
                textView.setTextSize(1, r4.LIZIZ);
            }
            if (view != null) {
                view.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                return;
            }
            return;
        }
        if (!FeedTitleLargeFontAdaption.LIZ() || (c470620IQvLJ = c21620319cc.dataService().LJ()) == null || (fValueOf = Float.valueOf(c470620IQvLJ.LIZLLL)) == null) {
            return;
        }
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            layoutParams2.width = (int) (imageView.getMeasuredWidth() * fValueOf.floatValue());
            layoutParams2.height = (int) (imageView.getMeasuredHeight() * fValueOf.floatValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        }
        if (textView == null) {
            return;
        }
        textView.setTextSize(0, textView.getTextSize() * fValueOf.floatValue());
    }

    @JvmStatic
    public static final void LIZ(ImageView imageView, TextView textView, View view, View view2, ImageView imageView2) {
        C470620IQv c470620IQvLJ;
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LIZJ().LJ() != null) {
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            }
            if (imageView2 != null) {
                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
            }
            if (textView != null) {
                textView.setTextSize(1, r4.LIZIZ);
            }
            if (view2 != null) {
                view2.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (view != null) {
                view.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                return;
            }
            return;
        }
        if (!FeedTitleLargeFontAdaption.LIZ() || (c470620IQvLJ = c21620319cc.dataService().LJ()) == null) {
            return;
        }
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c470620IQvLJ.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c470620IQvLJ.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
        }
        if (textView == null) {
            return;
        }
        textView.setTextSize(1, c470620IQvLJ.LIZ);
    }
}
