package X;

import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0b73, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965100b73 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_first_preload_type")
    public int LIZIZ;

    @SerializedName("enable_request_more_early")
    public boolean LIZJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Boolean] */
    public C965100b73() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        this.LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = 1;
        }
        this.LIZIZ = ((Number) callScope2.getCallResult().value).intValue();
        CallScope callScope3 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope3.getHasMatched()) {
            callScope3.getCallResult().value = Boolean.FALSE;
        }
        this.LIZJ = ((Boolean) callScope3.getCallResult().value).booleanValue();
    }
}
