package X;

import android.text.TextUtils;
import com.monitor.cloudmessage.entity.ConsumerResult;
import org.json.JSONObject;

/* renamed from: X.0HRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445370HRs extends AbstractC445230HRe {
    public C0HSC LIZIZ;

    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "route";
    }

    @Override // X.AbstractC445230HRe
    public final boolean LJI(C445400HRv c445400HRv) {
        String strOptString = new JSONObject(c445400HRv.LIZ).optString("schema");
        if (TextUtils.isEmpty(strOptString)) {
            AbstractC445230HRe.LJIIIIZZ("路由scheme为空", c445400HRv);
            return true;
        }
        C0HSC c0hsc = this.LIZIZ;
        if (c0hsc != null) {
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJIIIZ(strOptString);
            ((C0HS5) c0hsc).LIZ = ConsumerResult.build(true, null, null);
            ConsumerResult consumerResult = ((C0HS5) this.LIZIZ).LIZ;
            if (consumerResult.isSuccess()) {
                AbstractC445230HRe.LJIIIZ(c445400HRv);
                return true;
            }
            AbstractC445230HRe.LJII(consumerResult.getErrMsg(), consumerResult.getSpecificParams(), c445400HRv);
            return true;
        }
        return false;
    }
}
