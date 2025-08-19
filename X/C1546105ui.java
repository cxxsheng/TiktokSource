package X;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1546105ui {
    public static final C1546105ui LIZ = new C1546105ui();
    public static final Map<Integer, C16045069w> LIZIZ = new LinkedHashMap();

    public final void LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LIZIZ.remove(Integer.valueOf(fragment.hashCode()));
    }

    public final C16045069w LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        int iHashCode = fragment.hashCode();
        Map<Integer, C16045069w> map = LIZIZ;
        Integer numValueOf = Integer.valueOf(iHashCode);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object c16045069w = linkedHashMap.get(numValueOf);
        if (c16045069w == null) {
            c16045069w = new C16045069w();
            linkedHashMap.put(numValueOf, c16045069w);
        }
        return (C16045069w) c16045069w;
    }
}
