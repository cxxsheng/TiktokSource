package X;

import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17bH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21102417bH {
    public static final void LIZLLL(Calendar calendar) {
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
    }

    public static final void LJ(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    public static final long LIZIZ(C21075617St c21075617St) {
        Intrinsics.checkNotNullParameter(c21075617St, "<this>");
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNull(calendar);
        LJ(calendar);
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(c21075617St.a);
        Intrinsics.checkNotNull(calendar2);
        LJ(calendar2);
        return (timeInMillis - calendar2.getTimeInMillis()) / C21075617St.f;
    }

    public static final boolean LIZJ(C21075617St c21075617St) {
        Intrinsics.checkNotNullParameter(c21075617St, "<this>");
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNull(calendar);
        LJ(calendar);
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, 1);
        Intrinsics.checkNotNull(calendar2);
        LJ(calendar2);
        long timeInMillis2 = calendar2.getTimeInMillis();
        long j = c21075617St.a;
        if (timeInMillis <= j && j < timeInMillis2) {
            return true;
        }
        return false;
    }

    public static final Observable<Long> LIZ(C21075617St total, C21075617St interval) {
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(interval, "interval");
        return RxUtilKt.LIZJ(total.a, interval.a);
    }
}
