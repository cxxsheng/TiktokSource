package X;

import Y.AComparatorS80S0000000_27;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0iLC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242950iLC {
    public static final CopyOnWriteArrayList<INetworkComplianceApi> LIZ = new CopyOnWriteArrayList<>();

    public static List LIZ() {
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(LIZ, new AComparatorS80S0000000_27(10));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            if (((INetworkComplianceApi) obj).LIZ() == INetworkComplianceApi.Type.REQUEST_GUARD) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS80S0000000_27(11));
    }

    public static List LIZIZ() {
        CopyOnWriteArrayList<INetworkComplianceApi> copyOnWriteArrayList = LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<INetworkComplianceApi> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            INetworkComplianceApi next = it.next();
            if (next.LIZ() == INetworkComplianceApi.Type.RESPONSE_GUARD) {
                arrayList.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS80S0000000_27(12));
    }

    public static List LIZJ() {
        CopyOnWriteArrayList<INetworkComplianceApi> copyOnWriteArrayList = LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<INetworkComplianceApi> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            INetworkComplianceApi next = it.next();
            if (next.LIZ() == INetworkComplianceApi.Type.TRAFFIC_GUARD) {
                arrayList.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS80S0000000_27(13));
    }
}
