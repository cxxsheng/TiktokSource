package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@ABKey("deeplink_back_above_android12_exp")
/* renamed from: X.01AH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AH {

    @Group(isDefault = true, value = "默认开启 Deeplink 返回承接 Android 12 兼容开关")
    public static final C01AI LIZ;
    public static final C01AI LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = 0;
        }
        C01AI c01ai = new C01AI(zBooleanValue, ((Number) callScope2.getCallResult().value).intValue());
        LIZ = c01ai;
        C01AI c01ai2 = (C01AI) C385001Uv.LJ("ab_repo_cold_boot").LJII("deeplink_back_above_android12_exp", "com/ss/android/ugc/aweme/deeplink/ab/DeeplinkBackAndroid12Exp", C01AI.class, c01ai, "ExpGroup1");
        if (c01ai2 != null) {
            c01ai = c01ai2;
        }
        LIZIZ = c01ai;
    }
}
