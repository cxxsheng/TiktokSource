package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.15lF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20654615lF {
    public final Bitmap LIZ;
    public final List<C20654815lH> LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final List<InterfaceC20655015lJ> LJ;
    public Rect LJFF;

    public C20654615lF(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZJ = 16;
        this.LIZLLL = 12544;
        ArrayList arrayList2 = new ArrayList();
        this.LJ = arrayList2;
        if (bitmap.isRecycled()) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Bitmap is not valid");
            HostServiceUtilsKt.LJIIZILJ().LJIIIZ();
            HostServiceUtilsKt.LJJLIIIJJI().ensureNotReachHere(illegalArgumentException);
        }
        arrayList2.add(C20654715lG.LJFF);
        this.LIZ = bitmap;
        arrayList.add(C20654815lH.LJ);
        arrayList.add(C20654815lH.LJFF);
        arrayList.add(C20654815lH.LJI);
        arrayList.add(C20654815lH.LJII);
        arrayList.add(C20654815lH.LJIIIIZZ);
        arrayList.add(C20654815lH.LJIIIZ);
    }
}
