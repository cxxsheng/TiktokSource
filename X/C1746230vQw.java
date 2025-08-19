package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.im.platform.PlatformAbility;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746230vQw {
    @JvmStatic
    public static final int LIZ(Context context, Integer num, boolean z) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (num != null) {
            if (num.intValue() != -1) {
                int iDip2Px = (int) UIUtils.dip2Px(context, num.intValue());
                if (z) {
                    f = iDip2Px;
                    f2 = PlatformAbility.LIZIZ.getFont().getFontMode().LIZIZ;
                } else {
                    return iDip2Px;
                }
            } else {
                int iMin = Math.min((int) UIUtils.dip2Px(context, 300.0f), (int) UIUtils.dip2Px(context, context.getResources().getConfiguration().screenWidthDp - 112.0f));
                if (!z) {
                    return iMin;
                }
                f = iMin;
                f2 = PlatformAbility.LIZIZ.getFont().getFontMode().LIZIZ;
            }
            return (int) (f / f2);
        }
        return 0;
    }
}
