package X;

import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.1666, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1666 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONObject jSONObject, C1909230zfq c1909230zfq) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            c1909230zfq.LIZJ(jSONObject.opt(next), next);
        }
    }
}
