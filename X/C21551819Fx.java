package X;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21551819Fx {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static File LIZJ;
    public static String LIZLLL;
    public static String LJ;
    public static int LJFF;
    public static C21551219Fr LJIIIZ;
    public static final ConcurrentHashMap<String, C19G1> LJI = new ConcurrentHashMap<>();
    public static final Map<String, Integer> LJII = new LinkedHashMap();
    public static final ArrayList<Integer> LJIIIIZZ = new ArrayList<>();
    public static final List<C19G2> LJIIJ = new ArrayList();

    @JvmStatic
    public static final boolean LIZ() {
        Set<Map.Entry<String, C19G1>> setEntrySet = LJI.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Map.Entry) it.next()).getValue(), C19G4.LIZ)) {
                i++;
            }
        }
        if (i != LJFF || !LIZ) {
            return false;
        }
        return true;
    }
}
