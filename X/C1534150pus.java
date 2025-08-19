package X;

import com.bytedance.ug.sdk.poi.model.PoiOperationType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.0pus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534150pus {
    public static final C1534170puu LIZJ = new C1534170puu();
    public static C1534150pus LIZLLL;
    public final C1534160put LIZ;
    public final C1534180puv LIZIZ;

    public C1534150pus() {
        C1534160put c1534160put = new C1534160put();
        this.LIZ = c1534160put;
        this.LIZIZ = new C1534180puv(c1534160put);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0puq, java.lang.Runnable] */
    public final void LIZIZ() {
        InterfaceC1489500okr interfaceC1489500okr;
        C1534180puv c1534180puv = this.LIZIZ;
        if (c1534180puv != null) {
            final C1534160put c1534160put = c1534180puv.LIZ;
            if (c1534160put != null) {
                ?? r1 = new Runnable() { // from class: X.0puq
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ C1534200pux b = C1534190puw.LIZ;

                    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 561
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1534130puq.run():void");
                    }
                };
                C1488440oj9 c1488440oj9 = C1488480ojD.LIZ;
                if (c1488440oj9 != null && (interfaceC1489500okr = c1488440oj9.LIZJ) != 0) {
                    interfaceC1489500okr.LIZ(r1);
                } else {
                    C436070Gwc.LIZ.submit((Runnable) r1);
                }
            } else {
                throw new IllegalStateException("you must invoke the method addOperation one time before you report");
            }
        }
        LIZJ.getClass();
        LIZLLL = null;
    }

    public final void LIZ(PoiOperationType poiOperationType, String str) {
        C1534180puv c1534180puv = this.LIZIZ;
        if (c1534180puv != null) {
            C1534140pur c1534140pur = new C1534140pur(poiOperationType, str);
            if (c1534180puv.LIZ == null) {
                c1534180puv.LIZ = new C1534160put();
            }
            C1534160put c1534160put = c1534180puv.LIZ;
            if (c1534160put.LIZIZ == null) {
                c1534160put.LIZIZ = new ArrayList();
            }
            ((ArrayList) c1534160put.LIZIZ).add(c1534140pur);
        }
    }
}
