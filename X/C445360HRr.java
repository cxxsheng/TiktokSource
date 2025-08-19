package X;

import com.monitor.cloudmessage.entity.ConsumerResult;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0HRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445360HRr extends AbstractC445230HRe {
    public C0HSA LIZIZ;

    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "patch";
    }

    @Override // X.AbstractC445230HRe
    public final boolean LJI(C445400HRv c445400HRv) {
        JSONObject jSONObject = new JSONObject(c445400HRv.LIZ);
        if (this.LIZIZ == null) {
            return false;
        }
        if (AbstractC445230HRe.LJ(jSONObject, c445400HRv)) {
            return true;
        }
        jSONObject.optString("url");
        jSONObject.optString("md5");
        C445440HRz c445440HRz = (C445440HRz) this.LIZIZ;
        c445440HRz.getClass();
        ConsumerResult consumerResultBuild = ConsumerResult.build(true, null, null);
        Intrinsics.checkNotNullExpressionValue(consumerResultBuild, "build(...)");
        c445440HRz.LIZ = consumerResultBuild;
        ConsumerResult consumerResult = ((C445440HRz) this.LIZIZ).getConsumerResult();
        if (consumerResult.isSuccess()) {
            AbstractC445230HRe.LJIIIZ(c445400HRv);
            return true;
        }
        AbstractC445230HRe.LJII(consumerResult.getErrMsg(), consumerResult.getSpecificParams(), c445400HRv);
        return true;
    }
}
