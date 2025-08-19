package X;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashSet;
import kotlin.Unit;

/* renamed from: X.017q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3247017q {
    public static final HashSet<String> LIZ = new HashSet<>();

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
