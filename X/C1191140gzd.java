package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191140gzd {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i, Context context, boolean z) {
        float fDip2Px;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            int i3 = i / 5;
            if (i % 5 > 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            i = i2 + i3;
        }
        if (i <= 4) {
            if (z) {
                fDip2Px = (C14HI.LIZIZ(context, null, null) - UIUtils.dip2Px(context, 96.0f)) / 5;
            } else {
                fDip2Px = UIUtils.dip2Px(context, 40.0f);
            }
            return (((int) fDip2Px) * i) + (((int) UIUtils.dip2Px(context, 16.0f)) * (i + 1)) + ((int) UIUtils.dip2Px(context, 53.0f));
        }
        return UIUtils.getScreenHeight(context) - UIUtils.getStatusBarHeight(context);
    }
}
