package X;

import com.bytedance.android.horizon.progress.view.dotline.DotLineIndicatorViewImpl;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0bNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975510bNq {
    public static float LIZIZ(float f, float f2, float f3) {
        return (f * (1 - f3)) + (f2 * f3);
    }

    public static int LIZLLL(float f) {
        return (int) Math.ceil(f);
    }

    public static int LJ(float f) {
        return (int) Math.floor(f);
    }

    public static float LIZJ(float f) {
        DotLineIndicatorViewImpl.LJIIJ.getClass();
        return f - LJ(f);
    }

    public static int LIZ(float f, int i, int i2) {
        int iIntValue = 0;
        Integer[] numArr = {0, 8, 16, 24};
        ArrayList arrayList = new ArrayList(4);
        int i3 = 0;
        do {
            int iIntValue2 = numArr[i3].intValue();
            DotLineIndicatorViewImpl.LJIIJ.getClass();
            arrayList.add(Integer.valueOf(((int) ((((i >>> iIntValue2) & 255) * (1 - f)) + (((i2 >>> iIntValue2) & 255) * f))) << iIntValue2));
            i3++;
        } while (i3 < 4);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iIntValue |= ((Number) it.next()).intValue();
        }
        return iIntValue;
    }
}
