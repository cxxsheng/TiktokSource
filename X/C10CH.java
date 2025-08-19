package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.10CH, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CH {
    public static final List<C10CJ> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C10CJ[]{C10CJ.LIZIZ, C10CJ.LIZJ, C10CJ.LIZLLL, C10CJ.LJ, C10CJ.LJFF, C10CJ.LJI, C10CJ.LJII, C10CJ.LJIIIIZZ});
    public static final List<C10CJ> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C10CJ[]{C10CJ.LJIIJ, C10CJ.LJIIJJI, C10CJ.LJIIL, C10CJ.LJIILIIL});

    public static boolean LIZ(String str) {
        List<C10CJ> list = LIZIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C10CJ) it.next()).LIZ, str)) {
                    return true;
                }
            }
        }
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "child", false, 2, null)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(C10CJ c10cj) {
        String str;
        List<C10CJ> list = LIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), c10cj)) {
                    return true;
                }
            }
        }
        if (c10cj != null && (str = c10cj.LIZ) != null && StringsKt__StringsJVMKt.startsWith$default(str, "theater", false, 2, null)) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(C10CJ c10cj) {
        if (!Intrinsics.areEqual(c10cj, C10CJ.LIZJ) && !Intrinsics.areEqual(c10cj, C10CJ.LIZLLL) && !Intrinsics.areEqual(c10cj, C10CJ.LJ) && !Intrinsics.areEqual(c10cj, C10CJ.LJFF) && !Intrinsics.areEqual(c10cj, C10CJ.LJI) && !Intrinsics.areEqual(c10cj, C10CJ.LJII) && !Intrinsics.areEqual(c10cj, C10CJ.LJIIIIZZ) && !Intrinsics.areEqual(c10cj, C10CJ.LJIIJJI) && !Intrinsics.areEqual(c10cj, C10CJ.LJIILIIL) && !Intrinsics.areEqual(c10cj, C10CJ.LJIIL)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(C10CJ c10cj, C10CJ c10cj2) {
        String str;
        List<C10CJ> list = LIZIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), c10cj)) {
                    return true;
                }
            }
        }
        if (c10cj2 != null) {
            str = c10cj2.LIZ;
        } else {
            str = null;
        }
        if (LIZ(str) && LIZLLL(c10cj)) {
            return true;
        }
        return false;
    }
}
