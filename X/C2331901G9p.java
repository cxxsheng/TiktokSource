package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.crash.Ensure;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1G9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331901G9p {
    public final Bitmap LIZ;
    public final List<C2331921G9r> LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final List<InterfaceC2331941G9t> LJ;
    public Rect LJFF;

    public C2331901G9p(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZJ = 16;
        this.LIZLLL = 12544;
        ArrayList arrayList2 = new ArrayList();
        this.LJ = arrayList2;
        if (bitmap == null || bitmap.isRecycled()) {
            Ensure.ensureNotReachHere(new IllegalArgumentException("Bitmap is not valid"));
        }
        arrayList2.add(C2331911G9q.LJFF);
        this.LIZ = bitmap;
        arrayList.add(C2331921G9r.LJ);
        arrayList.add(C2331921G9r.LJFF);
        arrayList.add(C2331921G9r.LJI);
        arrayList.add(C2331921G9r.LJII);
        arrayList.add(C2331921G9r.LJIIIIZZ);
        arrayList.add(C2331921G9r.LJIIIZ);
    }
}
