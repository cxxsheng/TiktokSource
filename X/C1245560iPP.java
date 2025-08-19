package X;

import com.bytedance.helios.api.consumer.EventHandler;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0iPP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1245560iPP implements EventHandler {
    @Override // com.bytedance.helios.api.consumer.EventHandler
    public final int stage() {
        return 5;
    }

    @Override // com.bytedance.helios.api.consumer.EventHandler
    public final void LIZ(PrivacyEventLegacy privacyEventLegacy) {
        C1246840iRT.LJ.getClass();
        List<C1246360iQh> list = C1246840iRT.LIZLLL;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C1246360iQh) it.next()).LIZ));
        }
        if (arrayList.contains(Integer.valueOf(privacyEventLegacy.K))) {
            C1246790iRO.LJI(privacyEventLegacy.U, privacyEventLegacy.K, privacyEventLegacy.b2);
        }
        int i = privacyEventLegacy.K;
        if (i == 102600 || i == 102601) {
            Set<? extends Map<String, ?>> set = privacyEventLegacy.u2;
            if (set != null && !set.isEmpty()) {
                Iterator<T> it2 = privacyEventLegacy.u2.iterator();
                while (it2.hasNext()) {
                    Object obj = ((Map) it2.next()).get("extra_parameter_permissions");
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    C1244830iOE.LIZIZ((String) obj);
                }
            } else {
                C1244830iOE.LIZJ();
            }
        }
        C1247800iT1.LIZLLL.LIZIZ(privacyEventLegacy, false);
    }
}
