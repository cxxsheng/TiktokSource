package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916120zqx {
    public Long LIZ;
    public Long LIZIZ;
    public final Map<String, C1916260zrB> LIZJ;

    public C1916120zqx(C1911940zkD ditoAction) {
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        this.LIZJ = new LinkedHashMap();
    }

    public final C1916260zrB LIZ(InterfaceC1912050zkO ditoActionHandler) {
        Intrinsics.checkNotNullParameter(ditoActionHandler, "ditoActionHandler");
        Map<String, C1916260zrB> map = this.LIZJ;
        String name = ditoActionHandler.getName();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object c1916260zrB = linkedHashMap.get(name);
        if (c1916260zrB == null) {
            c1916260zrB = new C1916260zrB(ditoActionHandler.getName());
            linkedHashMap.put(name, c1916260zrB);
        }
        return (C1916260zrB) c1916260zrB;
    }
}
