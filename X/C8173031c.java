package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.031c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8173031c {
    public final Map<Integer, List<InterfaceC8174031d>> LIZ = new LinkedHashMap();

    public final void LIZ(InterfaceC8174031d messageResolver) {
        Intrinsics.checkNotNullParameter(messageResolver, "messageResolver");
        Iterator<T> it = messageResolver.LIZIZ().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (((LinkedHashMap) this.LIZ).get(Integer.valueOf(iIntValue)) == null) {
                this.LIZ.put(Integer.valueOf(iIntValue), new ArrayList());
            }
            List list = (List) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(iIntValue));
            if (list != null && !list.contains(messageResolver)) {
                list.add(messageResolver);
            }
        }
    }
}
