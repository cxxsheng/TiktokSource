package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;

@ABKey("client_extra_move_to_post_body")
/* renamed from: X.015q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3195015q {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ() {
        CallScope callScope = new CallScope();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
