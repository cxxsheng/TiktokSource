package X;

import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.FeedRefreshAnimOptExperiment;
import kotlin.jvm.JvmStatic;

/* renamed from: X.14GH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14GH {
    public static final int LIZ = UnitUtils.dp2px(4.0d);
    public static final int LIZIZ = UnitUtils.dp2px(6.0d);

    @JvmStatic
    public static final float LIZIZ(float f) {
        double d;
        if (FeedRefreshAnimOptExperiment.LIZ()) {
            if (f <= 0.5d) {
                d = 1.0d - (f * 2);
            } else {
                d = 0.0d;
            }
            return (float) d;
        }
        return 1 - (f * 2);
    }

    @JvmStatic
    public static final float LIZ(float f) {
        Number numberValueOf;
        if (FeedRefreshAnimOptExperiment.LIZ()) {
            double d = f;
            if (d <= 0.5d) {
                return 0.0f;
            }
            if (d <= 0.75d) {
                numberValueOf = Double.valueOf((d - 0.5d) * 4);
            } else {
                numberValueOf = Float.valueOf(1.0f);
            }
            return numberValueOf.floatValue();
        }
        return (2 * f) - 1;
    }
}
