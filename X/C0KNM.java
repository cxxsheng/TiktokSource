package X;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KNM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KNM {
    public String LIZ;
    public String LIZIZ;
    public List<C0KNO> LIZJ;
    public Boolean LIZLLL;
    public Boolean LJ;
    public Boolean LJFF;
    public String LJI;
    public String LJII;
    public boolean LJIIIIZZ;

    public C0KNM() {
        List<C0KNO> listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
        this.LIZJ = listEmptyList;
    }

    public final int LIZ(int[] stickerTypes) {
        Intrinsics.checkNotNullParameter(stickerTypes, "stickerTypes");
        Iterator<T> it = this.LIZJ.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ArraysKt___ArraysKt.contains(stickerTypes, ((C0KNO) it.next()).LIZ) ? 1 : 0;
        }
        return i;
    }
}
