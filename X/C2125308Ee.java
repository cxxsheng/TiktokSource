package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;

/* renamed from: X.08Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2125308Ee {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static boolean LIZ(Aweme aweme) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(C1IUN.LIZJ.x(aweme));
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
