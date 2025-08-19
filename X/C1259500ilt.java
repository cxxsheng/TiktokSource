package X;

import com.ss.android.ugc.aweme.commercialize.rank.PitayaRearRefreshBugfixAB;
import com.ss.android.ugc.aweme.feed.experiment.FeedLoadLatestFixSettings;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ilt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259500ilt {
    public static final Set<String> LIZ;
    public static final Set<Long> LIZIZ;
    public static long LIZJ;
    public static int LIZLLL;
    public static String LJ;
    public static double LJFF;
    public static double LJI;
    public static final Map<Integer, Float> LJII;
    public static int LJIIIIZZ;

    static {
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        LIZ = setSynchronizedSet;
        Set<Long> setSynchronizedSet2 = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet2, "synchronizedSet(...)");
        LIZIZ = setSynchronizedSet2;
        LJ = "";
        LJII = new LinkedHashMap();
        LJIIIIZZ = -1;
    }

    @JvmStatic
    public static final void LIZ(int i, int i2) {
        if (i != 2 && i != 19) {
            LIZ.clear();
            LIZIZ.clear();
            LJIIIIZZ = -1;
            if (i != 0 && i != 1) {
                if (i == 3) {
                    if (!FeedLoadLatestFixSettings.LIZ()) {
                        return;
                    }
                } else if (i != 4) {
                    return;
                }
            }
            if (i2 == 8 && PitayaRearRefreshBugfixAB.LIZ()) {
                return;
            }
            LJI = 0.0d;
        }
    }
}
