package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@ABKey("search_feelgood_config")
/* renamed from: X.0b7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965310b7O {
    public static final C965300b7N LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Boolean bool = Boolean.TRUE;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "https://tosv.byted.org/obj/gecko-internal/1324/gecko/resource/feelgood_task_web/dist/index.html";
        }
        C965300b7N c965300b7N = new C965300b7N(bool, (String) callScope.getCallResult().value, "https://survey.feelgood.cn/embed-survey");
        C965300b7N c965300b7N2 = (C965300b7N) ABManager.getInstance().getValueSafely(true, "search_feelgood_config", 31744, C965300b7N.class, c965300b7N);
        if (c965300b7N2 != null) {
            c965300b7N = c965300b7N2;
        }
        LIZ = c965300b7N;
    }
}
