package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NJ1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NJ1 {
    public static final IntRange LIZ = RangesKt___RangesKt.until(50001, 100000);
    public static final C0NJ2 LIZIZ = new C0NJ2(0);
    public static final C0NJ2 LIZJ = new C0NJ2(3000);
    public static final C0NJ2 LIZLLL = new C0NJ2(50001);

    public static int LIZ(int i) {
        if (i < 3000) {
            return i + 3000;
        }
        if (i >= 4000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("native card type range overflow, input is ");
            sb.append(i);
            ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        return i;
    }

    public static int LIZIZ(int i) {
        C0NJ2 c0nj2;
        IntRange intRange = LIZ;
        int first = intRange.getFirst();
        if (i <= intRange.getLast() && first <= i) {
            c0nj2 = LIZLLL;
        } else {
            c0nj2 = LIZJ;
        }
        Integer num = c0nj2.LIZLLL.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return i;
    }

    public static int LIZJ(ECHybridListItemVO vo) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(vo, "vo");
        Integer itemType = vo.getItemType();
        if (itemType != null) {
            iIntValue = itemType.intValue();
        } else {
            iIntValue = 3000;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer spanSize = vo.getSpanSize();
        boolean z = false;
        if (spanSize != null && spanSize.intValue() >= 2) {
            z = true;
        }
        return LIZLLL(numValueOf, z);
    }

    public static int LIZLLL(Integer num, boolean z) {
        int iIntValue;
        C0NJ2 c0nj2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3000;
        }
        IntRange intRange = LIZ;
        int first = intRange.getFirst();
        if (iIntValue <= intRange.getLast() && first <= iIntValue) {
            c0nj2 = LIZLLL;
        } else {
            c0nj2 = LIZJ;
        }
        return c0nj2.LIZ(iIntValue, z);
    }
}
