package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654420Pev {
    public InterfaceC654470Pf0 LIZ;
    public final ArrayList<C654440Pex> LIZIZ = new ArrayList<>();

    public final void LIZ() {
        Iterator<C654440Pex> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            C654440Pex next = it.next();
            if (next.LIZIZ.getOneDrawCallback() == null) {
                next.LIZIZ.setOneDrawCallback(new ALambdaS952S0100000_15(next, 20));
            }
        }
    }

    public final void LIZIZ(InterfaceC654430Pew viewStatistics) {
        Intrinsics.checkNotNullParameter(viewStatistics, "viewStatistics");
        String typeName = viewStatistics.getTypeName();
        Iterator<C654440Pex> it = this.LIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C654440Pex next = it.next();
            if (Intrinsics.areEqual(next.LIZ, typeName)) {
                if (next != null) {
                    this.LIZIZ.remove(next);
                }
            }
        }
        ArrayList<C654440Pex> arrayList = this.LIZIZ;
        C654440Pex c654440Pex = new C654440Pex(typeName, viewStatistics, this);
        if (c654440Pex.LIZIZ.getOneDrawCallback() == null) {
            c654440Pex.LIZIZ.setOneDrawCallback(new ALambdaS952S0100000_15(c654440Pex, 20));
        }
        arrayList.add(c654440Pex);
    }
}
