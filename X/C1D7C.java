package X;

import com.bytedance.iac.iacGen.api.CastApi;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.impl.CastImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D7C, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D7C {
    public static boolean LIZJ() {
        return C769902so.LIZIZ.canShowMultiDeviceCastEntry();
    }

    public static boolean LIZ() {
        if (LIZIZ() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        CastApi castApiLIZ;
        Intrinsics.checkNotNullParameter(IaC.INSTANCE, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CastApi.class, false);
        if (serviceFromMap != null) {
            castApiLIZ = (CastApi) serviceFromMap;
        } else {
            castApiLIZ = CastImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(castApiLIZ, "getService(...)");
        castApiLIZ.getIntegration_control().getClass();
        return C769902so.LIZIZ.canShowCastEntry();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZLLL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LJFF() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LJI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
