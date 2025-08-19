package X;

import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0b7M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965290b7M {

    @SerializedName("use_bullet")
    public final Boolean LIZ;

    @SerializedName("feelgood_url_100_test")
    public final String LIZIZ;

    @SerializedName("feelgood_url_100_online")
    public final String LIZJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C965290b7M() {
        Boolean bool = Boolean.TRUE;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "https://tosv.byted.org/obj/gecko-internal/1324/gecko/resource/feelgood_task_web/dist/index.html";
        }
        String str = (String) callScope.getCallResult().value;
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/feelgood_task_web/dist/index.html";
        }
        this(bool, str, (String) callScope2.getCallResult().value);
    }

    public C965290b7M(Boolean bool, String str, String str2) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
