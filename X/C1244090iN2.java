package X;

import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0iN2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244090iN2 extends AbstractC1244110iN4 {
    public final List<String> LIZIZ = new ArrayList();

    @Override // X.AbstractC1244110iN4
    public final void LIZIZ(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("allowList")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                List<String> list = this.LIZIZ;
                String strOptString = jSONArrayOptJSONArray.optString(i);
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "optString(i)");
                ((ArrayList) list).add(strOptString);
            }
        }
    }

    @Override // X.InterfaceC1244050iMy
    public final CheckResult LIZ(CertContext certContext) throws BPEAException {
        Object extraInfo = certContext.getExtraInfo("methodName");
        if (extraInfo == null) {
            extraInfo = certContext.getEntryToken();
        }
        if ((!((ArrayList) this.LIZIZ).isEmpty()) && extraInfo != null) {
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(extraInfo, it.next())) {
                    z = true;
                }
            }
            if (!z) {
                throw new BPEAException(-2001, "entryToken verify fail");
            }
        }
        return new CheckResult(0, "");
    }
}
