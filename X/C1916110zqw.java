package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916110zqw {
    public Long LIZ;
    public Long LIZIZ;
    public final Map<String, C1916250zrA> LIZJ;

    public C1916110zqw(C1911960zkF ditoAction) {
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        this.LIZJ = new LinkedHashMap();
    }

    public final C1916250zrA LIZ(InterfaceC1912060zkP ditoActionHandler) {
        Intrinsics.checkNotNullParameter(ditoActionHandler, "ditoActionHandler");
        Map<String, C1916250zrA> map = this.LIZJ;
        String name = ditoActionHandler.getName();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object c1916250zrA = linkedHashMap.get(name);
        if (c1916250zrA == null) {
            c1916250zrA = new C1916250zrA(ditoActionHandler.getName());
            linkedHashMap.put(name, c1916250zrA);
        }
        return (C1916250zrA) c1916250zrA;
    }
}
