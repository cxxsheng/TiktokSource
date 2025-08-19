package X;

import Y.AComparatorS80S0000000_27;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0iqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262350iqU {
    public static volatile C1262350iqU LIZJ;
    public final ConcurrentHashMap<IMemoryMonitor.Type, InterfaceC1262360iqV> LIZ = new ConcurrentHashMap<>();
    public volatile ArrayList<InterfaceC1262360iqV> LIZIZ = new ArrayList<>();

    public static C1262350iqU LIZIZ() {
        if (LIZJ == null) {
            synchronized (C1262350iqU.class) {
                if (LIZJ == null) {
                    LIZJ = new C1262350iqU();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZ(InterfaceC1262360iqV interfaceC1262360iqV) {
        C1262370iqW c1262370iqW = new C1262370iqW(interfaceC1262360iqV);
        this.LIZ.putIfAbsent(c1262370iqW.getType(), c1262370iqW);
    }

    public final synchronized void LIZJ(ArrayList<InterfaceC1262360iqV> arrayList) {
        arrayList.clear();
        if (this.LIZIZ == null) {
            this.LIZIZ = arrayList;
        }
    }

    public final void LJ(IMemoryMonitor.Type type) {
        InterfaceC1262360iqV interfaceC1262360iqV;
        if (type == null || (interfaceC1262360iqV = this.LIZ.get(type)) == null) {
            return;
        }
        interfaceC1262360iqV.stop();
        interfaceC1262360iqV.report();
    }

    public final IMemoryMonitor.Type LIZLLL(String str) {
        ArrayList<InterfaceC1262360iqV> arrayList;
        synchronized (this) {
            arrayList = this.LIZIZ;
            this.LIZIZ = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
        }
        for (Map.Entry<IMemoryMonitor.Type, InterfaceC1262360iqV> entry : this.LIZ.entrySet()) {
            if (entry.getValue().isEnable(str)) {
                arrayList.add(entry.getValue());
            }
        }
        if (arrayList.isEmpty()) {
            LIZJ(arrayList);
        } else {
            Collections.sort(arrayList, new AComparatorS80S0000000_27(24));
            InterfaceC1262360iqV interfaceC1262360iqV = arrayList.get(0);
            LIZJ(arrayList);
            if (interfaceC1262360iqV != null) {
                interfaceC1262360iqV.start(str);
                return interfaceC1262360iqV.getType();
            }
        }
        return null;
    }
}
