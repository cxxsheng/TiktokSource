package X;

import android.content.Context;
import com.bytedance.squirtle.security.jump.consumer.ConsumeManager;
import com.bytedance.squirtle.security.jump.consumer.UnitEventReport;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236450iAi {
    public InterfaceC1236520iAp LIZ;
    public InterfaceC1236530iAq LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final Context LJ;
    public final C1236490iAm LJFF;

    public final void LIZ() {
        ArrayList arrayList;
        CopyOnWriteArrayList<InterfaceC1235320i8t> copyOnWriteArrayList = ConsumeManager.LIZ;
        if (this.LIZJ) {
            C1236370iAa c1236370iAa = ConsumeManager.LIZIZ;
            CopyOnWriteArrayList<InterfaceC1235320i8t> copyOnWriteArrayList2 = ConsumeManager.LIZ;
            if (!copyOnWriteArrayList2.contains(c1236370iAa)) {
                copyOnWriteArrayList2.add(c1236370iAa);
            }
        } else {
            C1236370iAa c1236370iAa2 = ConsumeManager.LIZIZ;
            CopyOnWriteArrayList<InterfaceC1235320i8t> copyOnWriteArrayList3 = ConsumeManager.LIZ;
            if (copyOnWriteArrayList3.contains(c1236370iAa2)) {
                copyOnWriteArrayList3.remove(c1236370iAa2);
            }
        }
        if (this.LIZLLL) {
            UnitEventReport unitEventReport = ConsumeManager.LIZJ;
            CopyOnWriteArrayList<InterfaceC1235320i8t> copyOnWriteArrayList4 = ConsumeManager.LIZ;
            if (!copyOnWriteArrayList4.contains(unitEventReport)) {
                copyOnWriteArrayList4.add(unitEventReport);
            }
        } else {
            UnitEventReport unitEventReport2 = ConsumeManager.LIZJ;
            CopyOnWriteArrayList<InterfaceC1235320i8t> copyOnWriteArrayList5 = ConsumeManager.LIZ;
            if (copyOnWriteArrayList5.contains(unitEventReport2)) {
                copyOnWriteArrayList5.remove(unitEventReport2);
            }
        }
        C1236480iAl c1236480iAl = C1236620iAz.LIZ;
        InterfaceC1236520iAp interfaceC1236520iAp = this.LIZ;
        c1236480iAl.getClass();
        C1236480iAl.LJI = interfaceC1236520iAp;
        InterfaceC1236530iAq interfaceC1236530iAq = this.LIZIZ;
        c1236480iAl.getClass();
        C1236480iAl.LJII = interfaceC1236530iAq;
        Context context = this.LJ;
        C1236490iAm c1236490iAm = this.LJFF;
        c1236480iAl.getClass();
        if (!C1236480iAl.LIZ.get()) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context.applicationContext");
            C1236480iAl.LIZJ = applicationContext;
            C1236480iAl.LIZIZ = c1236490iAm;
            C1236480iAl.LJFF = c1236490iAm.LIZLLL();
            C1236430iAg c1236430iAg = C1236430iAg.LJ;
            int i = C1236480iAl.LJFF;
            synchronized (c1236430iAg) {
                arrayList = new ArrayList();
                if ((i & 1) == 1) {
                    arrayList.add(C1236430iAg.LIZIZ);
                }
                if ((i & 2) == 2) {
                    arrayList.add(C1236430iAg.LIZ);
                }
                if ((i & 4) == 4) {
                    arrayList.add(C1236430iAg.LIZJ);
                }
                arrayList.add(C1236430iAg.LIZLLL);
            }
            C1236480iAl.LJ = arrayList;
            C1236550iAs c1236550iAs = new C1236550iAs(context);
            if (!c1236550iAs.LIZJ) {
                c1236550iAs.LIZJ = true;
            }
            c1236550iAs.LIZIZ = c1236490iAm.LJIIL();
            Iterator<InterfaceC1236460iAj> it = c1236550iAs.LIZ.iterator();
            while (it.hasNext()) {
                InterfaceC1236460iAj next = it.next();
                C1236580iAv c1236580iAv = c1236490iAm.LIZIZ().get(next.name());
                if (c1236580iAv == null) {
                    c1236580iAv = new C1236580iAv(0, false);
                }
                next.LIZ(c1236580iAv);
            }
            if (!c1236550iAs.LIZJ) {
                c1236550iAs.LIZJ = true;
            }
            C1236480iAl.LIZLLL = c1236550iAs;
            Iterator<T> it2 = C1236480iAl.LJ.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1236470iAk) it2.next()).LIZ(c1236490iAm);
            }
            C1236480iAl.LIZ.set(true);
            C1235250i8m.LIZJ("JumpTrafficShield", new ALambdaS858S0100000_27(c1236490iAm, 51));
        }
    }

    public C1236450iAi(Context context, C1236490iAm c1236490iAm) {
        this.LJ = context;
        this.LJFF = c1236490iAm;
    }
}
