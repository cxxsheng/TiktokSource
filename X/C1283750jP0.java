package X;

import android.text.TextUtils;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.util.TopK;

/* renamed from: X.0jP0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1283750jP0 {
    public String LIZ;
    public C1283750jP0 LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public long LJI;
    public boolean LJII;
    public final /* synthetic */ C1283730jOy LJIIIIZZ;

    public C1283750jP0(C1283730jOy c1283730jOy) {
        this.LJIIIIZZ = c1283730jOy;
    }

    public final void LIZ(long j) {
        int i;
        long j2 = this.LIZJ + j;
        this.LIZJ = j2;
        int i2 = this.LJ + 1;
        this.LJ = i2;
        C1283750jP0 c1283750jP0 = this.LIZIZ;
        if (c1283750jP0 != null && i2 == (i = this.LIZLLL)) {
            if (this.LJII) {
                c1283750jP0.LJII = true;
            }
            C1283730jOy c1283730jOy = this.LJIIIIZZ;
            if (j2 >= c1283730jOy.k && !this.LJII) {
                String str = this.LIZ;
                c1283730jOy.getClass();
                ApmContext.isDebugMode();
                if (j2 <= 17179869184L) {
                    if (c1283730jOy.B == null) {
                        c1283730jOy.B = new TopK<>(c1283730jOy.l);
                    }
                    c1283730jOy.B.add(new C1283760jP1(str, j2, i));
                }
                this.LIZIZ.LJII = true;
            }
            this.LIZIZ.LIZ(this.LIZJ);
            if (this.LJFF) {
                this.LJIIIIZZ.LJIIIZ(this.LIZLLL, this.LIZJ, this.LJI, this.LIZ);
            }
            if (TextUtils.equals(this.LIZ, C1283730jOy.D)) {
                this.LJIIIIZZ.p = this.LIZJ;
                return;
            }
            if (TextUtils.equals(this.LIZ, C1283730jOy.E)) {
                this.LJIIIIZZ.q = this.LIZJ;
            } else if (TextUtils.equals(this.LIZ, this.LJIIIIZZ.n)) {
                this.LJIIIIZZ.r = this.LIZJ;
            } else {
                if (!TextUtils.equals(this.LIZ, this.LJIIIIZZ.o)) {
                    return;
                }
                this.LJIIIIZZ.s = this.LIZJ;
            }
        }
    }
}
