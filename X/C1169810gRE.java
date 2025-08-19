package X;

import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gRE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169810gRE {
    public final HashMap<String, InterfaceCallableC1169830gRG<?>> LIZ = new HashMap<>();
    public final HashMap<String, InterfaceCallableC1169830gRG<?>> LIZIZ = new HashMap<>();
    public final HashMap<C0ZC8, C1169930gRQ> LIZJ = new HashMap<>();

    public final synchronized List<C1168870gPi> LIZ(C0ZC8 scene) {
        List<C1168870gPi> listEmptyList;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1169930gRQ c1169930gRQ = this.LIZJ.get(scene);
        if (c1169930gRQ == null || (listEmptyList = c1169930gRQ.LIZIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return listEmptyList;
    }
}
