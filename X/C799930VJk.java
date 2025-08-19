package X;

import Y.ADListenerS428S0200000_19;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.tag.DuxTagNew;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginLimitLargeFontExp;
import com.ss.android.ugc.aweme.account.ui.button.BackButton;
import com.ss.android.ugc.aweme.account.ui.button.CloseButton;
import com.ss.android.ugc.aweme.account.ui.button.TextClearButton;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0VJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799930VJk {
    public static final C799930VJk LIZ = new C799930VJk();

    public static Pair LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return TuplesKt.to(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
    }

    public static void LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!AccountLoginLimitLargeFontExp.LIZ()) {
            return;
        }
        if (view instanceof DuxTextView) {
            ((DuxTextView) view).LJIJJ();
        } else if (view instanceof DuxButton) {
            AppCompatButton appCompatButton = (AppCompatButton) view;
            float textSize = appCompatButton.getTextSize();
            float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
            if (f > 1.15f) {
                textSize = (textSize / f) * 1.15f;
            }
            appCompatButton.setTextSize(0, textSize);
        } else if (view instanceof DuxRadio) {
            ((DuxRadio) view).setLimitLargeFontScale(true);
        } else if (view instanceof DuxTagNew) {
            DuxTagNew duxTagNew = (DuxTagNew) view;
            if (!duxTagNew.a) {
                duxTagNew.a = true;
                duxTagNew.LIZ();
            }
        } else if (view instanceof DmtTextView) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) view;
            float textSize2 = appCompatTextView.getTextSize();
            float f2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
            if (f2 > 1.15f) {
                textSize2 = (textSize2 / f2) * 1.15f;
            }
            appCompatTextView.setTextSize(0, textSize2);
        } else if (view instanceof DmtEditText) {
            TextView textView = (TextView) view;
            float textSize3 = textView.getTextSize();
            float f3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
            if (f3 > 1.15f) {
                textSize3 = (textSize3 / f3) * 1.15f;
            }
            textView.setTextSize(0, textSize3);
        } else if (view instanceof DuxCheckBox) {
            ((DuxCheckBox) view).LJ();
        } else if (view instanceof AccountHeaderView) {
            AccountHeaderView accountHeaderView = (AccountHeaderView) view;
            BaseAccountFlowFragment baseAccountFlowFragment = accountHeaderView.a;
            String panelType = null;
            if (baseAccountFlowFragment != null) {
                panelType = baseAccountFlowFragment.getPanelType();
            }
            if (Intrinsics.areEqual(panelType, "fullscreen")) {
                View view2 = accountHeaderView.h;
                if (view2 != null && ((view2 instanceof BackButton) || (view2 instanceof CloseButton))) {
                    C1111104Gc.LIZ(44, 44, view2);
                }
                View view3 = accountHeaderView.i;
                if (view3 != null && ((view3 instanceof BackButton) || (view3 instanceof CloseButton))) {
                    C1111104Gc.LIZ(44, 44, view3);
                }
            } else if (Intrinsics.areEqual(panelType, "halfscreen")) {
                View view4 = accountHeaderView.h;
                if (view4 != null && ((view4 instanceof BackButton) || (view4 instanceof CloseButton))) {
                    C1111104Gc.LIZ(24, 24, view4);
                }
                View view5 = accountHeaderView.i;
                if (view5 != null && ((view5 instanceof BackButton) || (view5 instanceof CloseButton))) {
                    C1111104Gc.LIZ(24, 24, view5);
                }
            }
        } else if (view instanceof TextClearButton) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.width;
                float f4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                float f5 = i;
                if (f4 > 1.15f) {
                    f5 = (f5 / f4) * 1.15f;
                }
                layoutParams.width = MathKt__MathJVMKt.roundToInt(f5);
                int i2 = layoutParams.height;
                float f6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                float f7 = i2;
                if (f6 > 1.15f) {
                    f7 = (f7 / f6) * 1.15f;
                }
                layoutParams.height = MathKt__MathJVMKt.roundToInt(f7);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        } else if (view instanceof AccountPasswordInputView) {
            view.getClass();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kz8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams2 != null) {
                    int i3 = layoutParams2.width;
                    float f8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                    float f9 = i3;
                    if (f8 > 1.15f) {
                        f9 = (f9 / f8) * 1.15f;
                    }
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(f9);
                    int i4 = layoutParams2.height;
                    float f10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                    float f11 = i4;
                    if (f10 > 1.15f) {
                        f11 = (f11 / f10) * 1.15f;
                    }
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(f11);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
        } else if (view instanceof AccountPhoneNumberInputView) {
            view.getClass();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_k_res_0x7f0a7f0d);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                C1111104Gc.LIZ(8, 8, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i5);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public static void LIZJ(DmtLoadingDialog dmtLoadingDialog, Function0 action) {
        Intrinsics.checkNotNullParameter(dmtLoadingDialog, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dmtLoadingDialog, new ADListenerS428S0200000_19(action, dmtLoadingDialog, 2));
    }

    public static void LIZ(Guideline guideline, AccountHeaderView accountHeaderView) {
        Intrinsics.checkNotNullParameter(guideline, "<this>");
        DuxWindowAdaptManager.INSTANCE.getClass();
        Integer numValueOf = null;
        float height = DuxWindowAdaptManager.LJI(null).getHeight();
        if (accountHeaderView != null) {
            numValueOf = Integer.valueOf(accountHeaderView.getHeight());
        }
        int iAtLeastZeroInt = NullableExtensionsKt.atLeastZeroInt(numValueOf);
        if (height > 704.0f) {
            guideline.setGuidelineBegin(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) (height * 0.1d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iAtLeastZeroInt);
        } else {
            guideline.setGuidelineBegin(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iAtLeastZeroInt);
        }
    }

    public static void LJFF(ConstraintLayout constraintLayout, boolean z, Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (z) {
            KeyboardUtils.dismissKeyboard(constraintLayout);
        } else {
            action.invoke();
        }
    }

    public static String LIZLLL(C799930VJk c799930VJk, DuxTextView duxTextView, String input) {
        Number numberValueOf;
        String str;
        int maxLines = duxTextView.getMaxLines();
        c799930VJk.getClass();
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.length() != 0 && duxTextView.getWidth() != 0) {
            TextPaint paint = duxTextView.getPaint();
            int width = (duxTextView.getWidth() - duxTextView.getPaddingLeft()) - duxTextView.getPaddingRight();
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(width - paint.measureText("..."), 0.0f);
            String strSubstring = input.substring(0);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < maxLines; i++) {
                int i2 = maxLines - 1;
                if (i == i2) {
                    numberValueOf = Float.valueOf(fCoerceAtLeast);
                } else {
                    numberValueOf = Integer.valueOf(width);
                }
                int iBreakText = paint.breakText(strSubstring, true, numberValueOf.floatValue(), null);
                String strSubstring2 = strSubstring.substring(0, iBreakText);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                strSubstring = strSubstring.substring(iBreakText);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring2);
                if (strSubstring.length() > 0) {
                    if (i == i2) {
                        str = "...";
                    } else {
                        str = "\n";
                    }
                    sb.append(str);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return StringsKt__StringsKt.trim((CharSequence) string).toString();
        }
        return input;
    }

    public static void LIZIZ(C799930VJk c799930VJk, View view, boolean z, final Function0 action) {
        c799930VJk.getClass();
        Intrinsics.checkNotNullParameter(action, "action");
        if (view == null) {
            action.invoke();
        } else if (z) {
            KeyboardUtils.dismissKeyboard(view);
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0Jah
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    action.invoke();
                }
            }, 200L);
        } else {
            action.invoke();
        }
    }
}
