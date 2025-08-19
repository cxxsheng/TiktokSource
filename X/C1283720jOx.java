package X;

import com.bytedance.apm.util.TopK;

/* renamed from: X.0jOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1283720jOx {
    public String LIZ;
    public C1283720jOx LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public boolean LJI;
    public final /* synthetic */ C1283680jOt LJII;

    public C1283720jOx(C1283680jOt c1283680jOt) {
        this.LJII = c1283680jOt;
    }

    public final void LIZ(long j, TopK<C1283700jOv> topK, TopK<C1283700jOv> topK2) {
        int i;
        long j2 = this.LIZJ + j;
        this.LIZJ = j2;
        int i2 = this.LJ + 1;
        this.LJ = i2;
        C1283720jOx c1283720jOx = this.LIZIZ;
        if (c1283720jOx != null && i2 == (i = this.LIZLLL)) {
            if (this.LJI) {
                c1283720jOx.LJI = true;
            }
            C1283680jOt c1283680jOt = this.LJII;
            if (j2 >= c1283680jOt.LJIIIZ.LIZJ && !this.LJI) {
                if (j2 >= 0 && j2 <= 17179869184L) {
                    topK2.add(new C1283700jOv(c1283680jOt, this.LIZ, j2, i));
                }
                this.LIZIZ.LJI = true;
            }
            this.LIZIZ.LIZ(this.LIZJ, topK, topK2);
            if (this.LJFF) {
                C1283680jOt c1283680jOt2 = this.LJII;
                long j3 = this.LIZJ;
                c1283680jOt2.getClass();
                if (j3 >= 104857600 && j3 <= 17179869184L) {
                    C1283680jOt c1283680jOt3 = this.LJII;
                    String str = this.LIZ;
                    long j4 = this.LIZJ;
                    int i3 = this.LIZLLL;
                    topK.add(new C1283710jOw(c1283680jOt3, str, j4, i3, i3));
                }
            }
        }
    }
}
