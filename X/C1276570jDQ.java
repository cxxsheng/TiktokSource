package X;

import java.util.HashMap;

/* renamed from: X.0jDQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276570jDQ extends AbstractC1268480j0N implements InterfaceC1272590j70 {
    @Override // X.InterfaceC1268310j06
    public final String name() {
        return "MemoryStateScenario";
    }

    @Override // X.InterfaceC1272590j70
    public final void LJIJI(long j, float f, long j2) {
        HashMap map = new HashMap();
        map.put("javaHeapUsedMemory", Long.valueOf(j));
        map.put("javaHeapUsedRate", Float.valueOf(f));
        map.put("nativeHeapUsedMemory", Long.valueOf(j2));
        LJJJIL().LJ("on_gc_memory_info", map);
    }
}
