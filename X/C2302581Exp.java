package X;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Exp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302581Exp {
    public final List<C2302721Ey3> LIZ;
    public final String LIZIZ;

    public C2302581Exp() {
        this(0);
    }

    public /* synthetic */ C2302581Exp(int i) {
        this(CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public final C2302721Ey3 LIZ(String str) {
        Object next;
        Iterator<T> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C2302721Ey3) next).LIZIZ(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C2302721Ey3) next;
    }

    public C2302581Exp(List<C2302721Ey3> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
