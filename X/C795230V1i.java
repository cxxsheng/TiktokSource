package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.VcdService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795230V1i {
    public static final boolean LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static void LIZIZ(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (LIZ) {
            ((VcdService) AccountProxyService.vcdService()).LIZJ();
            map.put("is_vcd_multi_account", ProfileManager.VERSION);
        }
    }

    public static String LIZ(boolean z) {
        if (!LIZ && !z) {
            return "user_info,assist_account_info,verify_ticket,oper_staff_relation";
        }
        ((VcdService) AccountProxyService.vcdService()).LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user_info,assist_account_info,verify_ticket,oper_staff_relation");
        sb.append(",vcd_account");
        return StringBuilderCache.release(sb);
    }
}
