package X;

import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0b75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965120b75 {

    @SerializedName("enable_default_value_cut_out")
    public boolean LIZ;

    @SerializedName("serialized_opt_type")
    public int LIZIZ;

    @SerializedName("enable_first_light_feed")
    public boolean LIZJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    public C965120b75() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = -1;
        }
        this.LIZIZ = ((Number) callScope.getCallResult().value).intValue();
        this.LIZJ = true;
    }
}
