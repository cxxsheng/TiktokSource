package X;

import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0b7N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965300b7N {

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
    public C965300b7N() {
        Boolean bool = Boolean.TRUE;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "https://tosv.byted.org/obj/gecko-internal/1324/gecko/resource/feelgood_task_web/dist/index.html";
        }
        this(bool, (String) callScope.getCallResult().value, "https://survey.feelgood.cn/embed-survey");
    }

    public C965300b7N(Boolean bool, String str, String str2) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
