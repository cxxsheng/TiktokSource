package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nlq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607750Nlq implements InterfaceC607260Nl3 {
    public final List<Long> LIZ = new ArrayList();

    @Override // X.InterfaceC607260Nl3
    public final void LIZ(List<? extends C0NPE> voList) {
        Intrinsics.checkNotNullParameter(voList, "voList");
    }

    @Override // X.InterfaceC607260Nl3
    public final void onFinished() {
    }

    @Override // X.InterfaceC607260Nl3
    public final void onReset() {
        ((ArrayList) this.LIZ).clear();
    }

    @Override // X.InterfaceC607260Nl3
    public final void LIZJ(List<? extends C0NPE> voList) {
        Intrinsics.checkNotNullParameter(voList, "voList");
        List<Long> list = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : voList) {
            if (obj instanceof C608730NnQ) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Long l = ((C608730NnQ) it.next()).p;
            if (l != null) {
                arrayList2.add(l);
            }
        }
        ((ArrayList) list).addAll(arrayList2);
    }
}
