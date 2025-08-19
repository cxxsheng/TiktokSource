package X;

import com.ss.android.ugc.aweme.account.experiment.AccountSDKInterceptSafetyErrorCodeExperiment;
import com.ss.android.ugc.aweme.account.experiment.AccountSDKInterceptSafetyErrorCodeListExperiment;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C343301Eu {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (((Boolean) AccountSDKInterceptSafetyErrorCodeExperiment.LIZ.getValue()).booleanValue() || ((int[]) AccountSDKInterceptSafetyErrorCodeListExperiment.LIZIZ.getValue()).length != 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(int i) {
        if (!((Boolean) AccountSDKInterceptSafetyErrorCodeExperiment.LIZ.getValue()).booleanValue() && !ArraysKt___ArraysKt.contains((int[]) AccountSDKInterceptSafetyErrorCodeListExperiment.LIZIZ.getValue(), i)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(List errorCodeList) {
        Intrinsics.checkNotNullParameter(errorCodeList, "errorCodeList");
        if (((Boolean) AccountSDKInterceptSafetyErrorCodeExperiment.LIZ.getValue()).booleanValue()) {
            return true;
        }
        if (!(errorCodeList instanceof Collection) || !errorCodeList.isEmpty()) {
            Iterator it = errorCodeList.iterator();
            while (it.hasNext()) {
                if (ArraysKt___ArraysKt.contains((int[]) AccountSDKInterceptSafetyErrorCodeListExperiment.LIZIZ.getValue(), ((Number) it.next()).intValue())) {
                    return true;
                }
            }
        }
        return false;
    }
}
