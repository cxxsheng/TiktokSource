package X;

import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0OaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C626100OaL {
    public static TEFrameSizei LIZ(List list, int i, boolean z, int i2) {
        int i3;
        if (z) {
            double d = (i2 * 1.0d) / i;
            for (int size = list.size() - 1; size >= 0; size--) {
                TEFrameSizei tEFrameSizei = (TEFrameSizei) list.get(size);
                int i4 = tEFrameSizei.a;
                if (i4 >= i && (i3 = tEFrameSizei.b) >= i2) {
                    if (i4 > i * 2) {
                        break;
                    }
                    if (Double.doubleToLongBits(d) == Double.doubleToLongBits((i3 * 1.0d) / i4)) {
                        return tEFrameSizei;
                    }
                }
            }
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                TEFrameSizei tEFrameSizei2 = (TEFrameSizei) list.get(size2);
                if (tEFrameSizei2.a >= i && tEFrameSizei2.b >= i2) {
                    return tEFrameSizei2;
                }
            }
        }
        Iterator it = list.iterator();
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (it.hasNext()) {
            TEFrameSizei tEFrameSizei3 = (TEFrameSizei) it.next();
            int i5 = tEFrameSizei3.a;
            if (i5 == i && tEFrameSizei3.b == i2) {
                return tEFrameSizei3;
            }
            if (i5 == 960) {
                if (tEFrameSizei3.b == 540) {
                    z2 = true;
                }
            } else if (i5 == 1280) {
                if (tEFrameSizei3.b == 720) {
                    z3 = true;
                }
            } else if (i5 == 1920 && tEFrameSizei3.b == 1080) {
                z4 = true;
            }
        }
        if (z2 && i <= 960 && i2 <= 540) {
            return new TEFrameSizei(960, 540);
        }
        if (z3 && i <= 1280 && i2 <= 720) {
            return new TEFrameSizei(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W);
        }
        if (!z4 || i > 1920 || i2 > 1080) {
            return null;
        }
        return new TEFrameSizei(1920, 1080);
    }
}
