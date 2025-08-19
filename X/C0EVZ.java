package X;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EVZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EVZ {
    public static final Object LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof C0EYM) {
            C0EYM c0eym = (C0EYM) obj;
            return CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(C0EYM.LIZLLL(c0eym.LIZ)), Float.valueOf(C0EYM.LJ(c0eym.LIZ)));
        }
        if (!(obj instanceof C0FBA)) {
            return obj;
        }
        C0FBA c0fba = (C0FBA) obj;
        return CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(C0FBA.LJI(c0fba.LIZ)), Float.valueOf(C0FBA.LJFF(c0fba.LIZ)), Float.valueOf(C0FBA.LIZLLL(c0fba.LIZ)), Float.valueOf(C0FBA.LIZJ(c0fba.LIZ)));
    }
}
