package X;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834890WiK {
    public static final float LIZJ(int i) {
        return UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), i);
    }

    public static final LayoutInflater LIZ(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        Context context = layoutInflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(C1271890j5s.LIZ(context, false));
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }

    public static void LJ(TextView textView) {
        float fontScale;
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            fontScale = fontMode.getFontScale();
            if (fontScale > 1.15f) {
                fontScale = 1.15f;
            }
        } else {
            fontScale = 1.0f;
        }
        if (textView != null) {
            textView.setTextSize(0, textView.getTextSize() * fontScale);
        }
    }

    public static final int LIZIZ(int i, int i2) {
        float f = 255;
        return ColorUtil.getColorWithAlpha(((Color.alpha(i) / f) * i2) / f, i);
    }

    public static final void LIZLLL(View view, Integer num, Integer num2) {
        float fontScale;
        Integer numValueOf;
        int iIntValue;
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            fontScale = fontMode.getFontScale();
            if (fontScale > 1.15f) {
                fontScale = 1.15f;
            }
        } else {
            fontScale = 1.0f;
        }
        if (num != null || (view != null && (num = Integer.valueOf(view.getMeasuredWidth())) != null)) {
            int iIntValue2 = num.intValue();
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else if (view == null || (numValueOf = Integer.valueOf(view.getMeasuredHeight())) == null) {
                return;
            } else {
                iIntValue = numValueOf.intValue();
            }
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) (iIntValue2 * fontScale);
                    layoutParams.height = (int) (iIntValue * fontScale);
                }
                view.requestLayout();
            }
        }
    }
}
