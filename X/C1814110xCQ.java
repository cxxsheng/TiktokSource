package X;

import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.common.utility.UIUtils;

/* renamed from: X.0xCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814110xCQ {
    public static final float LIZ(Float f) {
        if (f != null) {
            return UIUtils.dip2Px(XQContext.INSTANCE.getContext(), f.floatValue());
        }
        return 0.0f;
    }

    public static final float LIZIZ(Integer num) {
        Float fValueOf;
        if (num != null) {
            fValueOf = Float.valueOf(num.intValue());
        } else {
            fValueOf = null;
        }
        return LIZ(fValueOf);
    }

    public static final int LIZJ(Integer num) {
        Float fValueOf;
        if (num != null) {
            fValueOf = Float.valueOf(num.intValue());
        } else {
            fValueOf = null;
        }
        return (int) LIZ(fValueOf);
    }
}
