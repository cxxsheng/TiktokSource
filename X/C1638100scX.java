package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* renamed from: X.0scX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638100scX implements InterfaceC1637790sc2 {
    public static final Integer[] LIZ = {Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT), 700, 6000, 10000};
    public static final Long[] LIZIZ = {1000L, 1500L, 1500L, 1500L, 2000L};
    public static final Integer[] LIZJ = {Integer.valueOf(R.drawable.__res_0x7f0863ca), Integer.valueOf(R.drawable.__res_0x7f0863cf), Integer.valueOf(R.drawable.__res_0x7f0863d4), Integer.valueOf(R.drawable.__res_0x7f0863d9), Integer.valueOf(R.drawable.__res_0x7f0863de)};
    public static final Integer[] LIZLLL = {Integer.valueOf(R.drawable.__res_0x7f0863cd), Integer.valueOf(R.drawable.__res_0x7f0863d2), Integer.valueOf(R.drawable.__res_0x7f0863d7), Integer.valueOf(R.drawable.__res_0x7f0863dc), Integer.valueOf(R.drawable.__res_0x7f0863e1)};

    @Override // X.InterfaceC1637790sc2
    public final int LJI(long j) {
        int iLJIILIIL = LJIILIIL(j);
        if (iLJIILIIL < 5) {
            return LIZJ[iLJIILIIL].intValue();
        }
        return R.drawable.__res_0x7f0863ca;
    }

    @Override // X.InterfaceC1637790sc2
    public final int LJII(long j) {
        int iLJIILIIL = LJIILIIL(j);
        if (iLJIILIIL < 5) {
            return LIZLLL[iLJIILIIL].intValue();
        }
        return R.drawable.__res_0x7f0863cd;
    }

    public static int LJIIL(long j) {
        Integer num;
        int iLJIILIIL = LJIILIIL(j);
        ReadOnlyProperty readOnlyProperty = C1638650sdQ.LJIJI;
        KProperty<?>[] kPropertyArr = C1638650sdQ.LIZ;
        if (iLJIILIIL <= ((C1638140scb) readOnlyProperty.getValue(null, kPropertyArr[18])).LIZIZ().length && (num = (Integer) ArraysKt___ArraysKt.getOrNull(((C1638140scb) readOnlyProperty.getValue(null, kPropertyArr[18])).LIZIZ(), iLJIILIIL)) != null) {
            return num.intValue();
        }
        return 0;
    }

    public static int LJIILIIL(long j) {
        Integer[] numArr = LIZ;
        int i = 0;
        if (j < numArr[0].intValue()) {
            return 0;
        }
        while (j >= numArr[i].intValue()) {
            i++;
            if (i >= 4) {
                return 4;
            }
        }
        return i;
    }

    @Override // X.InterfaceC1637790sc2
    public final long LJFF(float f, long j) {
        Long l;
        long jLongValue;
        Long[] lArr = LIZIZ;
        int iLJIIL = LJIIL(j);
        if (iLJIIL < 5) {
            l = lArr[iLJIIL];
        } else {
            l = null;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 1000;
        }
        return RangesKt___RangesKt.coerceAtLeast((long) (jLongValue / f), 1000L);
    }

    @Override // X.InterfaceC1637790sc2
    public final long LIZJ(float f, long j) {
        long j2;
        if (f <= 0.0f) {
            f = 1.0f;
        }
        if (j >= 28888) {
            j2 = 7975;
        } else if (j >= 10001) {
            j2 = 6975;
        } else if (j >= PageSessionHandleDelay.DEFAULT) {
            j2 = 5975;
        } else if (j >= 399) {
            j2 = 3975;
        } else if (j >= 66) {
            j2 = 2975;
        } else {
            j2 = 1975;
        }
        return RangesKt___RangesKt.coerceAtLeast((long) (j2 / f), 1000L);
    }
}
