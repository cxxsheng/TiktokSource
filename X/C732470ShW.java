package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ShW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732470ShW {
    public final List<C2312821FYf> LIZ;
    public final List<C2312821FYf> LIZIZ;
    public final C732480ShX LIZJ;

    public C732470ShW() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = arrayList;
        this.LIZJ = C732480ShX.a;
    }

    public final void LIZ(C2312821FYf item) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(item, "item");
        int iIndexOf2 = ((ArrayList) this.LIZ).indexOf(item);
        if (iIndexOf2 >= 0) {
            for (C2312821FYf c2312821FYf : this.LIZ) {
                if (c2312821FYf.b == item.b) {
                    if (c2312821FYf != null && (iIndexOf = ((ArrayList) this.LIZ).indexOf(c2312821FYf)) >= 0 && iIndexOf2 != iIndexOf) {
                        Collections.swap(this.LIZ, iIndexOf2, iIndexOf);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
