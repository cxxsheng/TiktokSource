package X;

import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.1B40, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B40 {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("strategy")
    public int LIZIZ;

    @SerializedName("expiration_time")
    public Long LIZJ;

    @SerializedName("placer_timeout")
    public long LIZLLL;

    @SerializedName("load_cache_delay")
    public long LJ;

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final boolean LIZ() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (this.LIZIZ == 3) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        int i = this.LIZIZ;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
    public C1B40() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        this.LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = 0;
        }
        this.LIZIZ = ((Number) callScope2.getCallResult().value).intValue();
        this.LIZJ = 604800000L;
    }
}
