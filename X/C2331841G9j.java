package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1G9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331841G9j {
    public final Bitmap LIZ;
    public final List<C2331861G9l> LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final List<InterfaceC2331881G9n> LJFF;
    public Rect LJI;

    public C2331841G9j(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZJ = 16;
        this.LIZLLL = 12544;
        this.LJ = -1;
        ArrayList arrayList2 = new ArrayList();
        this.LJFF = arrayList2;
        if (bitmap != null && !bitmap.isRecycled()) {
            arrayList2.add(C2331851G9k.LJFF);
            this.LIZ = bitmap;
            arrayList.add(C2331861G9l.LJ);
            arrayList.add(C2331861G9l.LJFF);
            arrayList.add(C2331861G9l.LJI);
            arrayList.add(C2331861G9l.LJII);
            arrayList.add(C2331861G9l.LJIIIIZZ);
            arrayList.add(C2331861G9l.LJIIIZ);
            return;
        }
        throw new IllegalArgumentException("Bitmap is not valid");
    }
}
