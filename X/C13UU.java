package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13UU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13UU {
    public String LIZ = "";
    public ArrayList<C13UX> LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public final void LIZ() {
        ArrayList<C13UX> arrayList = this.LIZIZ;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (arrayList.size() > 0) {
                ArrayList<C13UX> arrayList2 = this.LIZIZ;
                Intrinsics.checkNotNull(arrayList2);
                Iterator<C13UX> it = arrayList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C13UX next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C13UX c13ux = next;
                    this.LIZJ += c13ux.LIZ;
                    this.LIZLLL += c13ux.LIZIZ;
                }
            }
        }
    }
}
