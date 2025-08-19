package X;

import com.bytedance.bpea.basics.CertContext;
import org.json.JSONObject;

/* renamed from: X.0iCT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237540iCT {
    public static final ThreadLocal<C963360b4F> LIZ = new ThreadLocal<>();

    public static C1237550iCU LIZ(Integer num) {
        C963360b4F c963360b4F = LIZ.get();
        if (c963360b4F != null && num != null) {
            return c963360b4F.LIZ.get(Integer.valueOf(num.intValue()));
        }
        return null;
    }

    public static void LIZIZ(CertContext certContext, JSONObject jSONObject, JSONObject jSONObject2, long j) {
        C963360b4F c963360b4F;
        ThreadLocal<C963360b4F> threadLocal = LIZ;
        if (threadLocal.get() == null) {
            c963360b4F = new C963360b4F(null);
        } else {
            c963360b4F = threadLocal.get();
        }
        if (certContext != null) {
            c963360b4F.LIZ.put(Integer.valueOf(certContext.getApiId()), new C1237550iCU(certContext, new C1237560iCV(jSONObject, jSONObject2, j, System.nanoTime())));
        }
        if (!c963360b4F.LIZ.isEmpty()) {
            threadLocal.set(c963360b4F);
        }
    }
}
