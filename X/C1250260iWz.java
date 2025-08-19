package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.performance.brightness.NumberConversionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250260iWz {
    public static float LIZ(Object thresholdStr, String statusName, String comparisonType) throws NumberConversionException {
        Intrinsics.checkNotNullParameter(thresholdStr, "thresholdStr");
        Intrinsics.checkNotNullParameter(statusName, "statusName");
        Intrinsics.checkNotNullParameter(comparisonType, "comparisonType");
        try {
            if (thresholdStr instanceof Float) {
                return ((Number) thresholdStr).floatValue();
            }
            if (thresholdStr instanceof Double) {
                return (float) ((Number) thresholdStr).doubleValue();
            }
            if (thresholdStr instanceof Integer) {
                return ((Number) thresholdStr).intValue();
            }
            if (thresholdStr instanceof String) {
                return Float.parseFloat((String) thresholdStr);
            }
            throw new NumberConversionException("Cannot convert threshold '" + thresholdStr + "' to Float for " + comparisonType + " with " + statusName);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pe.bri6.ConditionEngine$Companion", "saftfl", "java/lang/NumberFormatException", ProfileManager.VERSION);
            throw new NumberConversionException("Cannot convert threshold '" + thresholdStr + "' to Float for " + comparisonType + " with " + statusName);
        }
    }
}
