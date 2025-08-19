package X;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01IU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IU {
    /* JADX WARN: Multi-variable type inference failed */
    public static final String LIZ(String str, String channelAwemeLite) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(channelAwemeLite, "channelAwemeLite");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = str;
        }
        return (String) callScope.getCallResult().value;
    }
}
