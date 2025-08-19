package X;

import androidx.compose.foundation.layout.LayoutOrientation;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F68, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F68 {
    public static final C0F64 LIZ;

    static {
        int i = C0F7C.LIZ;
        C0F24.LIZ.getClass();
        LIZ = new C0F64(C0F1O.LJIIIZ);
        new C0F63(C0F1O.LJIIL);
    }

    public static final int LIZIZ(C0F3U c0f3u, long j, LayoutOrientation layoutOrientation, Function1<? super C0FCX, Unit> function1) {
        if (C0F6P.LIZIZ(C0F6P.LIZ(c0f3u)) == 0.0f) {
            C0FCX c0fcxLJJI = c0f3u.LJJI(C0F69.LIZJ(C0F69.LIZIZ(j, 0, 0, 14), layoutOrientation));
            function1.invoke(c0fcxLJJI);
            if (layoutOrientation == LayoutOrientation.Horizontal) {
                return c0fcxLJJI.a;
            }
            return c0fcxLJJI.b;
        }
        if (layoutOrientation == LayoutOrientation.Horizontal) {
            return c0f3u.LJ(UserPublishActiveness.INVALID_VALUE);
        }
        return c0f3u.LJIILJJIL(UserPublishActiveness.INVALID_VALUE);
    }

    public static final int LIZ(List<? extends C0F4Z> list, Function3<? super C0F4Z, ? super Integer, ? super Integer, Integer> function3, Function3<? super C0F4Z, ? super Integer, ? super Integer, Integer> function32, int i, int i2, int i3, int i4) {
        int iIntValue;
        int iIntValue2;
        if (list.isEmpty()) {
            return 0;
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
        if (orNull != null) {
            iIntValue = function32.invoke(orNull, 0, Integer.valueOf(i)).intValue();
            iIntValue2 = function3.invoke(orNull, 0, Integer.valueOf(iIntValue)).intValue();
        } else {
            iIntValue = 0;
            iIntValue2 = 0;
        }
        int size = list.size();
        int i5 = i;
        int i6 = 0;
        int i7 = 0;
        int iMax = 0;
        int i8 = 0;
        while (i6 < size) {
            list.get(i6);
            Intrinsics.checkNotNull(orNull);
            i5 -= iIntValue2;
            iMax = Math.max(iMax, iIntValue);
            i6++;
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, i6);
            if (orNull != null) {
                iIntValue = function32.invoke(orNull, Integer.valueOf(i6), Integer.valueOf(i)).intValue();
                iIntValue2 = function3.invoke(orNull, Integer.valueOf(i6), Integer.valueOf(iIntValue)).intValue() + i2;
            } else {
                iIntValue = 0;
                iIntValue2 = 0;
            }
            if (i5 < 0 || i6 == list.size() || i6 - i8 == i4 || i5 - iIntValue2 < 0) {
                i7 += iMax + i3;
                iIntValue2 -= i2;
                i5 = i;
                iMax = 0;
                i8 = i6;
            }
        }
        return i7 - i3;
    }
}
