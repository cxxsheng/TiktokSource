package X;

import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.01AI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AI {

    @SerializedName("open_android12_compat")
    public boolean LIZ;

    @SerializedName("back_strategy")
    public int LIZIZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
    public C01AI() {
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
        this(zBooleanValue, ((Number) callScope2.getCallResult().value).intValue());
    }

    public C01AI(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
