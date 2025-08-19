package X;

import androidx.core.util.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d9O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043430d9O implements InterfaceC1043530d9Y {
    public final Map<Class<? extends InterfaceC1043340d9F>, List<Consumer<InterfaceC1043340d9F>>> LIZ = new LinkedHashMap();

    @Override // X.InterfaceC1043530d9Y
    public final void LIZIZ(InterfaceC1043340d9F event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List list = (List) ((LinkedHashMap) this.LIZ).get(event.getClass());
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(event);
            }
        }
    }

    @Override // X.InterfaceC1043530d9Y
    public final void LIZ(Class<? extends InterfaceC1043340d9F> clazz, Consumer<InterfaceC1043340d9F> observer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(observer, "observer");
        List list = (List) ((LinkedHashMap) this.LIZ).get(clazz);
        if (list != null) {
            list.remove(observer);
            if (list != null && list.isEmpty()) {
                this.LIZ.remove(clazz);
            }
        }
    }

    @Override // X.InterfaceC1043530d9Y
    public final void LIZJ(Class<? extends InterfaceC1043340d9F> clazz, Consumer<InterfaceC1043340d9F> observer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZ;
        Object arrayList = linkedHashMap.get(clazz);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(clazz, arrayList);
        }
        List list = (List) arrayList;
        if (!list.contains(observer)) {
            list.add(observer);
        }
    }
}
