package X;

import com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17bI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21102517bI {
    public static boolean LIZ(int i, long j) {
        if (i == IGiftExposureAnimInfo.FreqCtlIntervalEnum.FreqCtlIntervalEnumDay.getValue()) {
            return C21102417bH.LIZJ(new C21075617St(j));
        }
        if (i == IGiftExposureAnimInfo.FreqCtlIntervalEnum.FreqCtlIntervalEnumWeek.getValue()) {
            new C21075617St(j);
            Calendar calendar = Calendar.getInstance();
            calendar.setFirstDayOfWeek(2);
            calendar.set(7, calendar.getFirstDayOfWeek());
            Intrinsics.checkNotNull(calendar);
            C21102417bH.LJ(calendar);
            long timeInMillis = calendar.getTimeInMillis();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setFirstDayOfWeek(2);
            calendar2.set(7, calendar2.getFirstDayOfWeek() + 6);
            Intrinsics.checkNotNull(calendar2);
            C21102417bH.LIZLLL(calendar2);
            long timeInMillis2 = calendar2.getTimeInMillis();
            if (timeInMillis <= j && j < timeInMillis2) {
                return true;
            }
            return false;
        }
        if (i == IGiftExposureAnimInfo.FreqCtlIntervalEnum.FreqCtlIntervalEnumMonth.getValue()) {
            new C21075617St(j);
            Calendar calendar3 = Calendar.getInstance();
            calendar3.set(calendar3.get(1), calendar3.get(2), 1);
            Intrinsics.checkNotNull(calendar3);
            C21102417bH.LJ(calendar3);
            long timeInMillis3 = calendar3.getTimeInMillis();
            Calendar calendar4 = Calendar.getInstance();
            calendar4.set(calendar4.get(1), calendar4.get(2), 1);
            calendar4.roll(5, -1);
            Intrinsics.checkNotNull(calendar4);
            C21102417bH.LIZLLL(calendar4);
            long timeInMillis4 = calendar4.getTimeInMillis();
            if (timeInMillis3 <= j && j < timeInMillis4) {
                return true;
            }
            return false;
        }
        if (i == IGiftExposureAnimInfo.FreqCtlIntervalEnum.FreqCtlIntervalEnumYear.getValue()) {
            new C21075617St(j);
            Calendar calendar5 = Calendar.getInstance();
            calendar5.set(6, 1);
            Intrinsics.checkNotNull(calendar5);
            C21102417bH.LJ(calendar5);
            long timeInMillis5 = calendar5.getTimeInMillis();
            Calendar calendar6 = Calendar.getInstance();
            calendar6.set(6, 1);
            calendar6.roll(6, -1);
            Intrinsics.checkNotNull(calendar6);
            C21102417bH.LIZLLL(calendar6);
            long timeInMillis6 = calendar6.getTimeInMillis();
            if (timeInMillis5 <= j && j < timeInMillis6) {
                return true;
            }
            return false;
        }
        return false;
    }
}
