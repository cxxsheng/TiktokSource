package X;

import android.content.Context;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366610lYe {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final float LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UIUtils.dip2Px(context, 20.0f);
    }

    @JvmStatic
    public static final float LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZIZ(context) + UIUtils.dip2Px(context, 12.0f);
    }

    @JvmStatic
    public static final float LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJIIIZ = C706770RhA.LJIIIZ(context);
        float fDip2Px = UIUtils.dip2Px(context, 12.0f);
        float fLIZJ = LIZJ(context);
        float fDip2Px2 = UIUtils.dip2Px(context, 52.0f);
        float fDip2Px3 = UIUtils.dip2Px(context, 80.0f);
        float f = (float) (((iLJIIIZ - fLIZJ) - (fDip2Px * 5)) / 5.3d);
        if (f >= fDip2Px2) {
            if (f > fDip2Px3) {
                return fDip2Px3;
            }
            return f;
        }
        return fDip2Px2;
    }
}
