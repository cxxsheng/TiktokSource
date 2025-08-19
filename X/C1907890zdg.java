package X;

import com.bytedance.ugc.glue.UGCTools;
import java.util.ArrayList;

/* renamed from: X.0zdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907890zdg {
    public final int LIZ = UGCTools.getPxByDp(5.0f);
    public final ArrayList<Integer[]> LIZIZ = new ArrayList<>();
    public final int LIZJ;
    public final int LIZLLL;

    public C1907890zdg(int i, int i2) {
        this.LIZJ = i;
        this.LIZLLL = i2;
    }

    public final void LIZ(int i, int i2, int i3, int i4, int i5) {
        if (i5 != 0) {
            this.LIZIZ.add(new Integer[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
        }
    }
}
