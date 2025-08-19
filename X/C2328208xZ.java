package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08xZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2328208xZ {
    public static final List<InterfaceC2327708xU> LIZ = new CopyOnWriteArrayList();
    public static final List<Integer> LIZIZ = new ArrayList();

    public static void LIZ(int i, QModel qModel, C2329108xi callback) {
        Object next;
        Intrinsics.checkNotNullParameter(callback, "callback");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZ;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        if (i >= 0) {
            ((ArrayList) LIZIZ).add(Integer.valueOf(i));
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InterfaceC2327708xU interfaceC2327708xU = (InterfaceC2327708xU) next;
                if (((ArrayList) LIZIZ).contains(Integer.valueOf(interfaceC2327708xU.getTrigger())) && interfaceC2327708xU.LIZ(qModel)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC2327708xU interfaceC2327708xU2 = (InterfaceC2327708xU) next;
        if (interfaceC2327708xU2 == null) {
            return;
        }
        callback.LIZ(interfaceC2327708xU2.getView(), new RunnableC2328308xa(interfaceC2327708xU2));
    }
}
