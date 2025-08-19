package X;

import com.ss.android.ugc.aweme.homepage.experiment.HomepageTopTabBadgeDegradeWhiteListSettings;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTopTabBadgePriorityLogicOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTopTabBadgePrioritySettings;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.017T, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017T {
    public static final Map<String, Double> LIZ = (Map) HomepageTopTabBadgePrioritySettings.LIZ.getValue();
    public static final String[] LIZIZ = (String[]) HomepageTopTabBadgeDegradeWhiteListSettings.LIZIZ.getValue();

    public static boolean LIZIZ(String str) {
        String[] strArr = LIZIZ;
        if (strArr != null) {
            return ArraysKt___ArraysKt.contains(strArr, str);
        }
        return false;
    }

    public static double LIZ(String str) {
        Double d;
        Map<String, Double> map = LIZ;
        if (map != null && (d = map.get(str)) != null) {
            return d.doubleValue();
        }
        return Double.MAX_VALUE;
    }

    public static boolean LIZJ(String badgeType) {
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (((Number) HomepageTopTabBadgePriorityLogicOpt.LIZ.getValue()).intValue() > 0 && Intrinsics.areEqual(badgeType, "RedDot")) {
            return true;
        }
        return false;
    }
}
