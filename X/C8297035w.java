package X;

import com.ss.android.ugc.aweme.diversion.api.IDiversionAppService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.035w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8297035w {
    public final IDiversionAppService LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    public C8297035w() {
        IDiversionAppService.LIZ.getClass();
        this.LIZ = C8298035x.LIZ();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
