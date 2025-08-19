package X;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.19kL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21668219kL {
    public final Map<Integer, CopyOnWriteArraySet<InterfaceC21673319lA>> LIZ = new ConcurrentHashMap();

    public final boolean LIZIZ(int i) {
        return !((ConcurrentHashMap) this.LIZ).containsKey(Integer.valueOf(i));
    }

    public final void LIZ(int i, InterfaceC21673319lA interfaceC21673319lA) {
        if (LIZIZ(i)) {
            ((ConcurrentHashMap) this.LIZ).put(Integer.valueOf(i), new CopyOnWriteArraySet());
        }
        if (interfaceC21673319lA != null) {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.LIZ).get(Integer.valueOf(i));
            if (copyOnWriteArraySet != null) {
                copyOnWriteArraySet.add(interfaceC21673319lA);
            }
        }
    }

    public final void LIZJ(int i, String str, String str2) {
        if (LIZIZ(i)) {
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.LIZ).get(Integer.valueOf(i));
        if (copyOnWriteArraySet == null) {
            return;
        }
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC21673319lA) it.next()).LIZ(str, str2);
        }
    }

    public void onMiscEvent(int i, String str, String str2) {
        if (LIZIZ(i)) {
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.LIZ).get(Integer.valueOf(i));
        if (copyOnWriteArraySet == null) {
            return;
        }
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC21673319lA) it.next()).onMiscEvent(str, str2);
        }
    }

    public void onEvent(int i, String str, String str2, String str3, long j, long j2, String str4) {
        if (LIZIZ(i)) {
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.LIZ).get(Integer.valueOf(i));
        if (copyOnWriteArraySet == null) {
            return;
        }
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((InterfaceC21673319lA) it.next()).onEvent(str, str2, str3, j, j2, str4);
        }
    }
}
