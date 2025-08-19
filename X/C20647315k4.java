package X;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.share.utils.Wrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15k4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20647315k4 {
    public static final int LIZIZ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
        float[] fArr = new float[3];
        Color.colorToHSV(C2255171D8m.LIZ.LJFF(bitmap), fArr);
        LIZ(fArr);
        return Color.HSVToColor(fArr);
    }

    public static final void LIZ(float[] hsl) {
        Intrinsics.checkNotNullParameter(hsl, "hsl");
        if (hsl[2] > 0.7f || hsl[1] <= 0.0f) {
            float f = hsl[1];
            if (f == 0.0f) {
                hsl[2] = 0.5f;
            } else {
                if (f <= 0.0f) {
                    return;
                }
                hsl[1] = f + 0.3f;
                hsl[2] = 0.7f;
            }
        }
    }

    public static final void LIZJ(TextView textView, Float f) {
        float textSize;
        int i;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (f != null) {
            textSize = f.floatValue();
            i = 1;
        } else {
            textSize = textView.getTextSize() * C20647415k5.LIZIZ.getBigFontScale();
            i = 0;
        }
        textView.setTextSize(i, textSize);
    }

    public static final void LJII(ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (Build.VERSION.SDK_INT >= 26) {
            if (z) {
                viewGroup.setImportantForAccessibility(0);
            } else {
                viewGroup.setImportantForAccessibility(4);
            }
        }
    }

    public static final void LJI(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 300);
            layoutParams.height = (int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), i);
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static final void LJFF(int i, int i2, View view) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Wrapper wrapper = new Wrapper(view);
        ObjectAnimator.ofInt(wrapper, "height", layoutParams.height, (int) UIUtils.dip2Px(view.getContext(), i2)).setDuration(300L).start();
        ObjectAnimator.ofInt(wrapper, "width", layoutParams.width, (int) UIUtils.dip2Px(view.getContext(), i)).setDuration(300L).start();
    }

    public static final void LIZLLL(View view, Integer num, Integer num2, Integer num3, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (num != null) {
                num.intValue();
                layoutParams.width = num.intValue();
                layoutParams.height = num.intValue();
            }
            if (num2 != null) {
                layoutParams.width = num2.intValue();
            }
            if (num3 != null) {
                layoutParams.height = num3.intValue();
            }
            if (num == null && num2 == null && num3 == null && z) {
                float f = layoutParams.width;
                C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
                layoutParams.width = (int) (f * c20647415k5.getBigFontScale());
                layoutParams.height = (int) (layoutParams.height * c20647415k5.getBigFontScale());
            }
        }
    }
}
