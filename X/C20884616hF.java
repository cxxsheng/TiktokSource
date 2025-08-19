package X;

import androidx.lifecycle.MutableLiveData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20884616hF {
    public final InterfaceC20901816k1 LIZ;

    public final C20896316j8 LIZ() {
        InterfaceC20912116lg interfaceC20912116lgU1;
        MutableLiveData mutableLiveDataRy0;
        List list;
        String strLIZJ;
        C20880916ge c20880916geLLLLZLL;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        Object obj = null;
        if (interfaceC20901816k1 == null || (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) == null || (mutableLiveDataRy0 = interfaceC20912116lgU1.ry0()) == null || (list = (List) mutableLiveDataRy0.getValue()) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = ((C20896316j8) next).LJI;
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
            if (interfaceC20901816k12 != null && (c20880916geLLLLZLL = interfaceC20901816k12.LLLLZLL()) != null) {
                strLIZJ = c20880916geLLLLZLL.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (!Intrinsics.areEqual(str, strLIZJ)) {
                obj = next;
                break;
            }
        }
        return (C20896316j8) obj;
    }

    public C20884616hF(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }
}
