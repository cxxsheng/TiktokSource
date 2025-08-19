package X;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589920MyB {
    public final int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final int LJ;

    public final boolean LIZIZ() {
        int i;
        int i2 = this.LIZJ;
        int i3 = this.LIZIZ;
        if (i3 >= 0 && i3 <= i2 && (i = this.LIZLLL) >= 0 && i <= (i2 - i3) + 1) {
            return true;
        }
        return false;
    }

    public final int LIZJ() {
        if (!LIZIZ()) {
            return 0;
        }
        return ((this.LIZJ - this.LIZIZ) + 1) - this.LIZLLL;
    }

    public final void LIZ(ECHybridListItemVO item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!LIZIZ()) {
            return;
        }
        this.LIZJ--;
        if (item.LJIILIIL()) {
            this.LIZLLL--;
        }
    }

    public C589920MyB(int i, int i2, int i3, int i4, Integer num) {
        int iIntValue;
        this.LIZ = i4;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        if (num != null && num.intValue() > 0) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        this.LJ = iIntValue;
    }
}
