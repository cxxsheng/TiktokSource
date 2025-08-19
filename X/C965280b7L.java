package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@ABKey("ecom_search_feelgood_config")
/* renamed from: X.0b7L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965280b7L {
    public static final C965290b7M LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Boolean bool = Boolean.TRUE;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "https://tosv.byted.org/obj/gecko-internal/1324/gecko/resource/feelgood_task_web/dist/index.html";
        }
        String str = (String) callScope.getCallResult().value;
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/feelgood_task_web/dist/index.html";
        }
        C965290b7M c965290b7M = new C965290b7M(bool, str, (String) callScope2.getCallResult().value);
        C965290b7M c965290b7M2 = (C965290b7M) ABManager.getInstance().getValueSafely(true, "ecom_search_feelgood_config", 31744, C965290b7M.class, c965290b7M);
        if (c965290b7M2 != null) {
            c965290b7M = c965290b7M2;
        }
        LIZ = c965290b7M;
    }
}
