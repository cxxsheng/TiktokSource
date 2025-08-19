package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.titlebar.DuxTitleBar;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Wqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840170Wqq {
    public static final void LIZ(final DuxTitleBar duxTitleBar, Context context, boolean z, Function1<? super DuxTitleBar, Unit> otherAction) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(duxTitleBar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(otherAction, "otherAction");
        float f = 44;
        duxTitleBar.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        duxTitleBar.LIZLLL(true);
        duxTitleBar.setDividerLineBackground(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06024f));
        if (z) {
            i = R.color.__res_0x7f060121;
        } else {
            i = R.color.__res_0x7f060005;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        duxTitleBar.setBackground(gradientDrawable);
        if (z) {
            i2 = R.color.TextPrimary;
        } else {
            i2 = R.color.TextReverse;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2);
        duxTitleBar.setTitleColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156);
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (duxTitleBar instanceof DuxTextTitleBar) {
            DuxTextTitleBar duxTextTitleBar = (DuxTextTitleBar) duxTitleBar;
            duxTextTitleBar.setStartTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            if (duxTextTitleBar.getEndButtonType() == 1) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
            }
            duxTextTitleBar.setEndTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            if (ViewCompat.isAttachedToWindow(duxTitleBar)) {
                ViewExtensionsKt.increaseHitAreaForViews(duxTitleBar, iRoundToInt, iRoundToInt, duxTextTitleBar.getStartText(), duxTextTitleBar.getEndText());
            } else {
                duxTitleBar.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Wqu
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                        duxTitleBar.removeOnAttachStateChangeListener(this);
                        DuxTitleBar duxTitleBar2 = duxTitleBar;
                        int i3 = iRoundToInt;
                        ViewExtensionsKt.increaseHitAreaForViews(duxTitleBar2, i3, i3, ((DuxTextTitleBar) duxTitleBar2).getStartText(), ((DuxTextTitleBar) duxTitleBar).getEndText());
                    }
                });
            }
        } else if (duxTitleBar instanceof DuxNormalTitleBar) {
            DuxNormalTitleBar duxNormalTitleBar = (DuxNormalTitleBar) duxTitleBar;
            ImageView startBtn = duxNormalTitleBar.getStartBtn();
            if (startBtn != null) {
                startBtn.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            }
            ImageView endBtn = duxNormalTitleBar.getEndBtn();
            if (endBtn != null) {
                endBtn.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            }
            if (ViewCompat.isAttachedToWindow(duxTitleBar)) {
                ViewExtensionsKt.increaseHitAreaForViews(duxTitleBar, iRoundToInt, iRoundToInt, duxNormalTitleBar.getStartBtn(), duxNormalTitleBar.getEndBtn());
            } else {
                duxTitleBar.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Wqv
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                        duxTitleBar.removeOnAttachStateChangeListener(this);
                        DuxTitleBar duxTitleBar2 = duxTitleBar;
                        int i3 = iRoundToInt;
                        ViewExtensionsKt.increaseHitAreaForViews(duxTitleBar2, i3, i3, ((DuxNormalTitleBar) duxTitleBar2).getStartBtn(), ((DuxNormalTitleBar) duxTitleBar).getEndBtn());
                    }
                });
            }
        } else if (duxTitleBar instanceof DuxButtonTitleBar) {
            DuxButtonTitleBar duxButtonTitleBar = (DuxButtonTitleBar) duxTitleBar;
            duxButtonTitleBar.getStartBtn().setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            TextView endBtn2 = duxButtonTitleBar.getEndBtn();
            if (duxButtonTitleBar.getEndButtonType() == 1) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
            }
            endBtn2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            if (ViewCompat.isAttachedToWindow(duxTitleBar)) {
                ViewExtensionsKt.increaseHitAreaForViews(duxTitleBar, iRoundToInt, iRoundToInt, duxButtonTitleBar.getStartBtn(), duxButtonTitleBar.getEndBtn());
            } else {
                duxTitleBar.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Wqs
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                        duxTitleBar.removeOnAttachStateChangeListener(this);
                        DuxTitleBar duxTitleBar2 = duxTitleBar;
                        int i3 = iRoundToInt;
                        ViewExtensionsKt.increaseHitAreaForViews(duxTitleBar2, i3, i3, ((DuxButtonTitleBar) duxTitleBar2).getStartBtn(), ((DuxButtonTitleBar) duxTitleBar).getEndBtn());
                    }
                });
            }
        } else if (duxTitleBar instanceof C840180Wqr) {
            C840180Wqr c840180Wqr = (C840180Wqr) duxTitleBar;
            c840180Wqr.f = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            c840180Wqr.g = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            c840180Wqr.h = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            c840180Wqr.i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            if (ViewCompat.isAttachedToWindow(duxTitleBar)) {
                ImageView startButton0 = c840180Wqr.getStartButton0();
                Intrinsics.checkNotNull(startButton0);
                ImageView endButton0 = c840180Wqr.getEndButton0();
                Intrinsics.checkNotNull(endButton0);
                ViewExtensionsKt.increaseHitAreaForViews(duxTitleBar, iRoundToInt, iRoundToInt, startButton0, endButton0);
            } else {
                duxTitleBar.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Wqt
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                        duxTitleBar.removeOnAttachStateChangeListener(this);
                        DuxTitleBar duxTitleBar2 = duxTitleBar;
                        int i3 = iRoundToInt;
                        ImageView startButton02 = ((C840180Wqr) duxTitleBar2).getStartButton0();
                        Intrinsics.checkNotNull(startButton02);
                        ImageView endButton02 = ((C840180Wqr) duxTitleBar).getEndButton0();
                        Intrinsics.checkNotNull(endButton02);
                        ViewExtensionsKt.increaseHitAreaForViews(duxTitleBar2, i3, i3, startButton02, endButton02);
                    }
                });
            }
        }
        otherAction.invoke(duxTitleBar);
    }
}
