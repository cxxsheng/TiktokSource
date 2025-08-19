package X;

import com.bytedance.dux.picker.WheelView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19250410Ct {
    public static Integer LIZ;
    public static Integer LIZIZ;

    public static Triple LIZIZ() {
        return new Triple(Integer.valueOf(Calendar.getInstance().get(1)), Integer.valueOf(Calendar.getInstance().get(2) + 1), Integer.valueOf(Calendar.getInstance().get(5)));
    }

    public static List LIZ(int i, int i2, String str) {
        ArrayList arrayList = new ArrayList();
        if (i <= i2) {
            while (true) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append(str);
                arrayList.add(StringBuilderCache.release(sb));
                if (i == i2) {
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    public static void LIZJ(int i, Integer num, Integer num2, List wheelViews) {
        Intrinsics.checkNotNullParameter(wheelViews, "wheelViews");
        if (wheelViews.size() != 2) {
            return;
        }
        Triple tripleLIZIZ = LIZIZ();
        int iIntValue = ((Number) tripleLIZIZ.getFirst()).intValue();
        int iIntValue2 = ((Number) tripleLIZIZ.getSecond()).intValue();
        if (num != null) {
            iIntValue = num.intValue();
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        ((WheelView) wheelViews.get(0)).setCurrentIndex(iIntValue - i, true);
        ((WheelView) wheelViews.get(1)).setCurrentIndex(iIntValue2 - 1, true);
    }
}
