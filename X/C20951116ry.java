package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20951116ry {
    public final C20991416yT LIZ;

    public final List<String> LIZ() {
        return this.LIZ.LIZJ();
    }

    public final Map<String, Object> LIZJ() {
        return this.LIZ.LIZLLL().LIZ;
    }

    public final int LIZLLL() {
        return this.LIZ.LIZ.size();
    }

    public final List<String> LIZIZ() {
        List<C20991716yW> listLJIIIZ = this.LIZ.LJIIIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJIIIZ) {
            if (((C20991716yW) obj).LJFF) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C20991716yW) it.next()).LIZ);
        }
        return arrayList2;
    }

    public C20951116ry(C20991416yT real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    public final C20951216rz LJ(String str) {
        C20991716yW c20991716yWLJIIIIZZ = this.LIZ.LJIIIIZZ(str);
        if (c20991716yWLJIIIIZZ != null) {
            return new C20951216rz(c20991716yWLJIIIIZZ);
        }
        return null;
    }
}
