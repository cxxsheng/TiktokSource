package X;

import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Cd6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322050Cd6 {
    public final HeadViewHolderBuilder LIZ;
    public HeadViewHolderBuilder LIZIZ = null;
    public final List<Float> LIZJ;
    public final int LIZLLL;

    public C322050Cd6(HeadViewHolderBuilder headViewHolderBuilder) {
        this.LIZ = headViewHolderBuilder;
        this.LIZJ = new ArrayList();
        int iLIZJ = headViewHolderBuilder.LIZJ();
        this.LIZLLL = iLIZJ;
        ArrayList arrayList = new ArrayList(iLIZJ);
        for (int i = 0; i < iLIZJ; i++) {
            arrayList.add(Float.valueOf(0.0f));
        }
        this.LIZJ = arrayList;
    }

    public final void LIZ(float f, int i) {
        float f2;
        if (i >= 0 && i < this.LIZLLL) {
            int size = ((ArrayList) this.LIZJ).size();
            for (int i2 = 0; i2 < size; i2++) {
                List<Float> list = this.LIZJ;
                if (i2 == i) {
                    f2 = f;
                } else {
                    f2 = 0.0f;
                }
                ((ArrayList) list).set(i, Float.valueOf(f2));
            }
        }
    }
}
