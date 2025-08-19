package X;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030A, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030A {
    public static Collection LIZ(Pair... pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        ArrayList arrayList = new ArrayList();
        for (Pair pair2 : pair) {
            arrayList.add(new C030B((String) pair2.getFirst(), (InterfaceC803402yD) pair2.getSecond()));
        }
        return arrayList;
    }
}
