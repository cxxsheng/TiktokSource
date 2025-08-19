package X;

import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0LdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551470LdG {

    @SerializedName("enable_view_holder_opt")
    public boolean LIZ;

    @SerializedName("nita_num_for_static_normal_view")
    public int LIZIZ;

    @SerializedName("enable_ml_recall_reason_nita_view")
    public boolean LIZJ;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public C551470LdG() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this.LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
        this.LIZIZ = 6;
        this.LIZJ = true;
    }
}
