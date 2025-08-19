package X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.ColorUtils;

/* renamed from: X.1CIK, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CIK {
    public static final ThreadLocal<TypedValue> LIZ = new ThreadLocal<>();
    public static final int[] LIZIZ = {-16842910};
    public static final int[] LIZJ = {R.attr.state_focused};
    public static final int[] LIZLLL = {R.attr.state_pressed};
    public static final int[] LJ = {R.attr.state_checked};
    public static final int[] LJFF = new int[0];
    public static final int[] LJI = new int[1];

    public static void LIZ(Context context) {
        if (!C1289100jXd.LIZ()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.windowIsFloating, R.attr.windowAnimationStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040000, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04000f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040010, com.ss.android.ugc.aweme.R.attr.__res_0x7f040011, com.ss.android.ugc.aweme.R.attr.__res_0x7f040012, com.ss.android.ugc.aweme.R.attr.__res_0x7f040013, com.ss.android.ugc.aweme.R.attr.__res_0x7f040014, com.ss.android.ugc.aweme.R.attr.__res_0x7f040015, com.ss.android.ugc.aweme.R.attr.__res_0x7f040016, com.ss.android.ugc.aweme.R.attr.__res_0x7f040017, com.ss.android.ugc.aweme.R.attr.__res_0x7f040018, com.ss.android.ugc.aweme.R.attr.__res_0x7f040019, com.ss.android.ugc.aweme.R.attr.__res_0x7f04001a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04001b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040042, com.ss.android.ugc.aweme.R.attr.__res_0x7f040077, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400e9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ea, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400eb, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ec, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ed, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ee, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ef, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f0, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f2, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400f9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fa, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fb, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fc, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fd, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400fe, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400ff, com.ss.android.ugc.aweme.R.attr.__res_0x7f040100, com.ss.android.ugc.aweme.R.attr.__res_0x7f040101, com.ss.android.ugc.aweme.R.attr.__res_0x7f040108, com.ss.android.ugc.aweme.R.attr.__res_0x7f040112, com.ss.android.ugc.aweme.R.attr.__res_0x7f040113, com.ss.android.ugc.aweme.R.attr.__res_0x7f040114, com.ss.android.ugc.aweme.R.attr.__res_0x7f040115, com.ss.android.ugc.aweme.R.attr.__res_0x7f04014a, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402aa, com.ss.android.ugc.aweme.R.attr.colorControlActivated, com.ss.android.ugc.aweme.R.attr.colorControlHighlight, com.ss.android.ugc.aweme.R.attr.colorControlNormal, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402e3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402f5, com.ss.android.ugc.aweme.R.attr.colorAccent, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402fe, com.ss.android.ugc.aweme.R.attr.__res_0x7f0402ff, com.ss.android.ugc.aweme.R.attr.colorPrimary, com.ss.android.ugc.aweme.R.attr.colorPrimaryDark, com.ss.android.ugc.aweme.R.attr.__res_0x7f040332, com.ss.android.ugc.aweme.R.attr.__res_0x7f04033a, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403ce, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403cf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040441, com.ss.android.ugc.aweme.R.attr.__res_0x7f040466, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ed, com.ss.android.ugc.aweme.R.attr.__res_0x7f040502, com.ss.android.ugc.aweme.R.attr.__res_0x7f04050c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040527, com.ss.android.ugc.aweme.R.attr.dropdownListPreferredItemHeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f04057a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04057b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040660, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406f7, com.ss.android.ugc.aweme.R.attr.__res_0x7f04086c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04086e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040870, com.ss.android.ugc.aweme.R.attr.__res_0x7f040873, com.ss.android.ugc.aweme.R.attr.__res_0x7f040874, com.ss.android.ugc.aweme.R.attr.__res_0x7f040875, com.ss.android.ugc.aweme.R.attr.__res_0x7f040876, com.ss.android.ugc.aweme.R.attr.__res_0x7f040877, com.ss.android.ugc.aweme.R.attr.__res_0x7f040878, com.ss.android.ugc.aweme.R.attr.__res_0x7f040988, com.ss.android.ugc.aweme.R.attr.__res_0x7f040989, com.ss.android.ugc.aweme.R.attr.__res_0x7f04098a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a04, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a06, com.ss.android.ugc.aweme.R.attr.selectableItemBackground, com.ss.android.ugc.aweme.R.attr.selectableItemBackgroundBorderless, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a8c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa6, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa7, com.ss.android.ugc.aweme.R.attr.__res_0x7f040aa8, com.ss.android.ugc.aweme.R.attr.__res_0x7f040be8, com.ss.android.ugc.aweme.R.attr.__res_0x7f040bfc, com.ss.android.ugc.aweme.R.attr.spinnerDropDownItemStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c7f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d2e, com.ss.android.ugc.aweme.R.attr.windowActionBar, com.ss.android.ugc.aweme.R.attr.windowNoTitle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d8e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d8f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d90, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d92, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d93, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d99, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dff, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e00, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e05, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e06, com.ss.android.ugc.aweme.R.attr.__res_0x7f040ef5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f36, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f37, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f38, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f39, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f3e});
            try {
                typedArrayObtainStyledAttributes.hasValue(106);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    public static int LIZJ(int i, Context context) {
        int[] iArr = LJI;
        iArr[0] = i;
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, (AttributeSet) null, iArr);
        try {
            return tintTypedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            tintTypedArrayObtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList LIZLLL(int i, Context context) {
        int[] iArr = LJI;
        iArr[0] = i;
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, (AttributeSet) null, iArr);
        try {
            return tintTypedArrayObtainStyledAttributes.getColorStateList(0);
        } finally {
            tintTypedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int LIZIZ(int i, Context context) {
        ColorStateList colorStateListLIZLLL = LIZLLL(i, context);
        if (colorStateListLIZLLL != null && colorStateListLIZLLL.isStateful()) {
            return colorStateListLIZLLL.getColorForState(LIZIZ, colorStateListLIZLLL.getDefaultColor());
        }
        ThreadLocal<TypedValue> threadLocal = LIZ;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f = typedValue.getFloat();
        return ColorUtils.setAlphaComponent(LIZJ(i, context), Math.round(Color.alpha(r1) * f));
    }
}
