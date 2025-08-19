package X;

import com.ss.android.ugc.aweme.R;

/* renamed from: X.07Hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1878807Hj {
    public final int LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public C1878807Hj() {
        this(0.0f, 7);
    }

    public C1878807Hj(float f, int i) {
        int i2;
        float f2;
        if ((i & 1) != 0) {
            i2 = R.color.__res_0x7f0623ac;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0.5f;
        } else {
            f2 = 0.0f;
        }
        f = (i & 4) != 0 ? 0.0f : f;
        this.LIZ = i2;
        this.LIZIZ = f2;
        this.LIZJ = f;
    }
}
