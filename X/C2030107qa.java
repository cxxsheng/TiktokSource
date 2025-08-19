package X;

import android.view.View;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2030107qa {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(View view, Float f, Float f2) {
        if (view != null) {
            if (f != null) {
                float fFloatValue = f.floatValue();
                view.getLayoutParams().width = (int) UIUtils.dip2Px(view.getContext(), fFloatValue);
            }
            if (f2 != null) {
                float fFloatValue2 = f2.floatValue();
                view.getLayoutParams().height = (int) UIUtils.dip2Px(view.getContext(), fFloatValue2);
            }
        }
    }
}
