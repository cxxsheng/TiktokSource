package X;

import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import kotlin.Pair;

/* renamed from: X.08WU, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08WU {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(float f) {
        int i = C08WT.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i == 2 && f <= 20.0f) {
                return (float) Math.floor(f * 1.2d);
            }
            return f;
        }
        return LIZIZ(f);
    }

    public static float LIZIZ(float f) {
        double dCeil;
        if (f > 20.0f) {
            return f;
        }
        if (f < 15.0f) {
            dCeil = Math.floor(f * 1.1d);
        } else {
            dCeil = Math.ceil(f * 1.1d);
        }
        return (float) dCeil;
    }

    public static float LIZJ(float f) {
        int i = C08WT.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return (float) Math.ceil(f * 1.1d);
            }
            return f;
        }
        if (f <= 16.0f) {
            return (float) Math.ceil(f * 1.1d);
        }
        return f;
    }

    public static Pair LIZLLL(float f, int i) {
        if (SearchLargeFontModelAB.LIZ()) {
            if (2 != i && 1 != i) {
                return new Pair(Integer.valueOf(i), Float.valueOf(f));
            }
            int i2 = C08WT.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    return new Pair(Integer.valueOf(i), Float.valueOf(f));
                }
                if (f <= 20.0f) {
                    f = (float) Math.floor(f * 1.2d);
                }
                return new Pair(1, Float.valueOf(f));
            }
            return new Pair(1, Float.valueOf(LIZIZ(f)));
        }
        return new Pair(Integer.valueOf(i), Float.valueOf(f));
    }
}
