package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620310s9q implements InterfaceC1620680sAR, InterfaceC515550K3q {
    public final String LIZ;
    public final HashMap<String, HashMap<String, InterfaceC1620440sA3>> LIZIZ;
    public final HashMap<String, List<String>> LIZJ;
    public final HashMap<String, HashMap<String, InterfaceC1620440sA3>> LIZLLL;
    public final HashMap<String, InterfaceC1620440sA3> LJ;
    public final C1620650sAO LJFF;
    public final HashSet<String> LJI;

    public final void LIZLLL() {
        if (!C1620290s9o.LIZ.getValue().LIZ()) {
            return;
        }
        C515530K3o c515530K3o = C515530K3o.a;
        c515530K3o.getClass();
        Intrinsics.checkNotNullParameter(this, "listener");
        ArrayList arrayList = (ArrayList) C515530K3o.b;
        if (arrayList.isEmpty()) {
            MiddlewareLiveLogger.inst().addSendLogFilter(C515530K3o.class, c515530K3o);
        }
        arrayList.add(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Room(");
        sb.append(this.LIZ);
        sb.append(") NfaManager Prepared");
        String info = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("StrategyCepNfa", info);
    }

    @Override // X.InterfaceC1620680sAR
    public final void LIZ(String nfaName) {
        Intrinsics.checkNotNullParameter(nfaName, "nfaName");
        InterfaceC1620440sA3 interfaceC1620440sA3 = this.LJ.get(nfaName);
        if (interfaceC1620440sA3 != null) {
            LIZJ(interfaceC1620440sA3);
        }
    }

    public C1620310s9q(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = roomId;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
        this.LJFF = new C1620650sAO(roomId);
        this.LJI = new HashSet<>();
    }

    @Override // X.InterfaceC1620680sAR
    public final void LIZIZ(String nfaName) {
        Intrinsics.checkNotNullParameter(nfaName, "nfaName");
        List<String> list = this.LIZJ.get(nfaName);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                HashMap<String, InterfaceC1620440sA3> map = this.LIZIZ.get(it.next());
                if (map != null) {
                    map.remove(nfaName);
                }
            }
        }
        this.LIZJ.remove(nfaName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(InterfaceC1620440sA3 interfaceC1620440sA3) {
        for (Object obj : interfaceC1620440sA3.Z7()) {
            HashMap<String, InterfaceC1620440sA3> map = this.LIZIZ.get(obj);
            if (map == null) {
                map = new HashMap<>();
                this.LIZIZ.put(obj, map);
            }
            map.put(interfaceC1620440sA3.a8(), interfaceC1620440sA3);
        }
        List<String> listZ7 = interfaceC1620440sA3.Z7();
        if (!listZ7.isEmpty()) {
            this.LIZJ.put(interfaceC1620440sA3.a8(), listZ7);
        }
    }

    @Override // X.InterfaceC515550K3q
    public void onNewEvent(String eventKey, Map<String, Object> eventParams) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        if (!this.LJI.contains(eventKey)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        HashMap<String, InterfaceC1620440sA3> map = this.LIZIZ.get(eventKey);
        if (map != null) {
            for (Map.Entry<String, InterfaceC1620440sA3> entry : map.entrySet()) {
                C1620020s9N.LIZ(entry.getValue(), eventKey, eventParams);
                hashSet.add(entry.getKey());
                arrayList.add(entry.getValue());
            }
        }
        HashMap<String, InterfaceC1620440sA3> map2 = this.LIZLLL.get(eventKey);
        if (map2 != null) {
            for (Map.Entry<String, InterfaceC1620440sA3> entry2 : map2.entrySet()) {
                if (!hashSet.contains(entry2.getKey())) {
                    C1620020s9N.LIZ(entry2.getValue(), eventKey, eventParams);
                    arrayList.add(entry2.getValue());
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1620440sA3 interfaceC1620440sA3 = (InterfaceC1620440sA3) it.next();
            LIZIZ(interfaceC1620440sA3.a8());
            LIZJ(interfaceC1620440sA3);
        }
    }
}
