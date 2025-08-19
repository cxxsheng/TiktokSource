package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jPN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283980jPN {
    public static volatile boolean LIZ;

    public static void LIZ(C1284000jPP c1284000jPP) {
        ApmContext.LIZJ = c1284000jPP;
        Context applicationContext = c1284000jPP.LIZ;
        if (applicationContext != null) {
            if (!(applicationContext instanceof Application)) {
                applicationContext = applicationContext.getApplicationContext();
            }
            C1284350jPy.LIZIZ = (Application) applicationContext;
        }
        ApmContext.LJIIJJI = System.currentTimeMillis();
        ApmContext.LJIIL = System.currentTimeMillis();
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("APM init start in process ");
            sb.append(com.bytedance.apm.ApmContext.getCurrentProcessName());
            C1284320jPv.LIZ("APM-Hub", StringBuilderCache.release(sb));
        }
        C1284320jPv.LIZ = new C1284270jPq() { // from class: X.0jPp
            @Override // X.C1284270jPq, X.InterfaceC1284330jPw
            public final void e(String str, String str2) {
                C1284280jPr.LIZIZ(str, str2, null);
            }

            @Override // X.C1284270jPq, X.InterfaceC1284330jPw
            public final void e(String str, String str2, Throwable th) {
                C1284280jPr.LIZIZ(str, str2, th);
            }
        };
        C1283360jON.LIZ.put(InterfaceC1282620jNB.class, new C1283380jOP());
    }
}
