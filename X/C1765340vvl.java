package X;

import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.vesdk.VESize;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765340vvl {
    public static VESize LIZ(List supportedSizes, VESize.Ratio ratio) {
        Intrinsics.checkNotNullParameter(supportedSizes, "supportedSizes");
        VESize vESize = new VESize(0, 0);
        Iterator it = supportedSizes.iterator();
        while (it.hasNext()) {
            TEFrameSizei tEFrameSizei = (TEFrameSizei) it.next();
            if (ratio != null) {
                if ((ratio == VESize.Ratio.RATIO_4_3 && tEFrameSizei.a * 3 == tEFrameSizei.b * 4) || (ratio == VESize.Ratio.RATIO_16_9 && tEFrameSizei.a * 9 == tEFrameSizei.b * 16)) {
                    int i = tEFrameSizei.a;
                    if (i > vESize.width) {
                        vESize.width = i;
                        vESize.height = tEFrameSizei.b;
                    }
                }
            } else {
                int i2 = tEFrameSizei.a;
                if (i2 > vESize.width) {
                    vESize.width = i2;
                    vESize.height = tEFrameSizei.b;
                }
            }
        }
        return vESize;
    }
}
