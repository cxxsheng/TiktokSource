package X;

import X.InterfaceC454280Hkt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1251250iYa<T extends InterfaceC454280Hkt> {
    public final List<T> LIZ = new ArrayList();

    public final void LIZJ(T t2) {
        synchronized (this) {
            ((ArrayList) this.LIZ).remove(t2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        ((java.util.ArrayList) r3.LIZ).add(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(T r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.List<T extends X.0Hkt> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L26
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L26
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L26
        L9:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L1d
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L26
            X.0Hkt r1 = (X.InterfaceC454280Hkt) r1     // Catch: java.lang.Throwable -> L26
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L9
            if (r1 != 0) goto L24
        L1d:
            java.util.List<T extends X.0Hkt> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L26
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L26
            r0.add(r4)     // Catch: java.lang.Throwable -> L26
        L24:
            monitor-exit(r3)
            return
        L26:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1251250iYa.LIZ(X.0Hkt):void");
    }

    public final void LIZIZ(InterfaceC1251260iYb<T> interfaceC1251260iYb) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.LIZ);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC454280Hkt reference = (InterfaceC454280Hkt) it.next();
            Intrinsics.checkExpressionValueIsNotNull(reference, "reference");
            interfaceC1251260iYb.LIZ(reference);
        }
    }
}
