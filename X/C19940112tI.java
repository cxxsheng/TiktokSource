package X;

import com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.12tI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19940112tI {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(FeatureTypeConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        if (featureConfig.containSubType("cloud")) {
            return "cloud";
        }
        if (featureConfig.containSubType("cloud_short")) {
            return "cloud_short";
        }
        if (featureConfig.containSubType("cloud_r")) {
            return "cloud_r";
        }
        return null;
    }

    public static String LIZIZ(List list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (list.contains("cloud")) {
            return "cloud";
        }
        if (list.contains("cloud_short")) {
            return "cloud_short";
        }
        if (!list.contains("cloud_r")) {
            return null;
        }
        return "cloud_r";
    }

    public static boolean LIZLLL(Object obj) {
        if (obj instanceof Float) {
            Number number = (Number) obj;
            if (Float.isNaN(number.floatValue()) || Float.isInfinite(number.floatValue())) {
                return true;
            }
            return false;
        }
        if (obj instanceof Double) {
            Number number2 = (Number) obj;
            if (Double.isNaN(number2.doubleValue()) || Double.isInfinite(number2.doubleValue())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ(String cloudType, Map.Entry kv) {
        Intrinsics.checkNotNullParameter(cloudType, "cloudType");
        Intrinsics.checkNotNullParameter(kv, "kv");
        int iHashCode = cloudType.hashCode();
        if (iHashCode != -1181513230) {
            if (iHashCode != 94756405) {
                if (iHashCode == 866595048 && cloudType.equals("cloud_r") && StringsKt__StringsJVMKt.startsWith$default((String) kv.getKey(), "r_", false, 2, null)) {
                    return true;
                }
            } else if (cloudType.equals("cloud")) {
                return true;
            }
        } else if (cloudType.equals("cloud_short") && kv.getValue().toString().length() < 40) {
            return true;
        }
        return false;
    }
}
