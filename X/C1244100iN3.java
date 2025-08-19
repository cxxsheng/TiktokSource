package X;

import com.bytedance.bpea.basics.BPEALogUtil;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iN3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244100iN3 extends AbstractC1244110iN4 {
    public JSONObject LIZIZ;

    @Override // X.AbstractC1244110iN4
    public final void LIZIZ(JSONObject jSONObject) {
        this.LIZIZ = jSONObject;
    }

    @Override // X.InterfaceC1244050iMy
    public final CheckResult LIZ(CertContext certContext) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        CheckResult checkResult = new CheckResult(0, "");
        JSONObject jSONObject = this.LIZIZ;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("configuration")) != null) {
            long jNanoTime = System.nanoTime();
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "originJSON.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObjectOptJSONObject.get(next));
            }
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            BPEALogUtil bPEALogUtil = BPEALogUtil.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("copyJSON cost time:");
            sb.append(jNanoTime2 / 1000);
            sb.append("us");
            bPEALogUtil.d(StringBuilderCache.release(sb));
            C1244030iMw.LIZ(checkResult, jSONObject2);
        }
        return checkResult;
    }
}
