package X;

import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0VZF, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0VZF implements C0VZQ {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ Map LIZJ;
    public final /* synthetic */ C0VZD LIZLLL;

    @Override // X.C0VZQ
    public final void LIZ() {
        final boolean z;
        final boolean z2;
        int iLIZIZ = C0VYY.LIZIZ("/passport/safe/get_token/");
        final boolean z3 = false;
        if (iLIZIZ != 3 && iLIZIZ != 1) {
            z = false;
        } else {
            z = true;
        }
        if (iLIZIZ != 3 && iLIZIZ != 2) {
            z2 = false;
        } else {
            z2 = true;
        }
        C0VYY.LIZ();
        if (C0VYY.LJJIIZI) {
            C0VYY.LIZ();
            if (C0VYY.LIZJ("/passport/safe/get_token/", C0VYY.LJJIJIL, C0VYY.LJJIJL, C0VYY.LJJIJLIJ, C0VYY.LJJIL)) {
                z3 = true;
            }
        }
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0VZE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0VZF c0vzf = this.d;
                String str = c0vzf.LIZ;
                String str2 = c0vzf.LIZIZ;
                String strHost = TTAccountInit.getConfig().host();
                boolean z4 = z;
                C0VZP c0vzp = new C0VZP(str, str2, strHost, "/passport/safe/get_token/", "x-tt-token", !z4, false, z4, z2, this.d.LIZLLL.b.LJFF(), z3);
                this.d.LIZLLL.b.getClass();
                C813110VoI c813110VoILJIILJJIL = C0VZ8.LJIILJJIL(c0vzp);
                C0VZF c0vzf2 = this.d;
                C0VZ8 c0vz8 = c0vzf2.LIZLLL.b;
                Map map = c0vzf2.LIZJ;
                c0vz8.getClass();
                C0VZ8.LIZIZ(map, c0vzp, c813110VoILJIILJJIL);
                C0VZF c0vzf3 = this.d;
                c0vzf3.LIZLLL.a.LIZ(c0vzf3.LIZJ);
            }
        });
    }

    public C0VZF(C0VZD c0vzd, String str, String str2, Map map) {
        this.LIZLLL = c0vzd;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
    }
}
