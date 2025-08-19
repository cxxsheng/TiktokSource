package X;

import com.ss.android.ugc.aweme.R;

/* renamed from: X.0GTE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GTE {
    public final Integer LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public C0GTE(Integer num, int i) {
        Integer numValueOf;
        float f;
        if ((i & 1) != 0) {
            numValueOf = Integer.valueOf(R.drawable.__res_0x7f08038b);
        } else {
            numValueOf = null;
        }
        if ((i & 2) != 0) {
            f = 0.18285714f;
        } else {
            f = 0.0f;
        }
        float f2 = (i & 4) != 0 ? 0.35714287f : 0.0f;
        num = (i & 16) != 0 ? null : num;
        this.LIZ = numValueOf;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = null;
        this.LJ = num;
    }
}
