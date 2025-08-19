package X;

import android.content.Context;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.15Tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20566815Tb {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(5);
    }

    public static int LJ(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(2) + 1;
    }

    public static int LJFF(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(1);
    }

    public static int LIZLLL(int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, i);
        calendar.set(2, i2 - 1);
        calendar.set(5, 1);
        calendar.roll(5, -1);
        return calendar.get(5);
    }

    public static String LIZIZ(Context context, String timeStamp) {
        boolean z;
        int iLIZLLL;
        int i;
        boolean z2;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            long time = simpleDateFormat.parse(timeStamp).getTime();
            long timeInMillis = Calendar.getInstance().getTimeInMillis() - time;
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            int iLIZJ = LIZJ(new Date(time));
            int iLIZJ2 = LIZJ(new Date(System.currentTimeMillis()));
            int iLJ = LJ(new Date(time));
            int iLJ2 = LJ(new Date(System.currentTimeMillis()));
            int iLJFF = LJFF(new Date(time));
            int iLJFF2 = LJFF(new Date(System.currentTimeMillis()));
            long j = timeInMillis / 86400000;
            if (iLIZJ == iLIZJ2 && time >= calendar.getTimeInMillis()) {
                return ResourceHelper.Companion.getString(context, R.string.__res_0x7f111718, new Object[0]);
            }
            if (1 <= j && j < 30) {
                z = true;
            } else {
                z = false;
            }
            if (z || (j < 1 && iLIZJ != iLIZJ2)) {
                if (iLJFF >= iLJFF2 && iLJ >= iLJ2) {
                    iLIZLLL = iLIZJ2 - iLIZJ;
                } else {
                    iLIZLLL = iLIZJ2 + (LIZLLL(LJFF(new Date(time)), iLJ) - iLIZJ);
                }
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                if (C359110Dvm.LIZ()) {
                    i = R.string.__res_0x7f111716;
                } else {
                    i = R.string.__res_0x7f111715;
                }
                return companion.getString(context, i, Integer.valueOf(iLIZLLL));
            }
            if (30 <= j && j < 365) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt((timeInMillis * 1.0f) / 2592000000L);
                ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                if (C359110Dvm.LIZ()) {
                    i3 = R.string.__res_0x7f111712;
                } else {
                    i3 = R.string.__res_0x7f111711;
                }
                return companion2.getString(context, i3, Integer.valueOf(iRoundToInt));
            }
            ResourceHelper.Companion companion3 = ResourceHelper.Companion;
            if (C359110Dvm.LIZ()) {
                i2 = R.string.__res_0x7f111714;
            } else {
                i2 = R.string.__res_0x7f111713;
            }
            return companion3.getString(context, i2, 1);
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.ut.com55", "fornecom1ti", "java/text/ParseException", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZ(Context context, String appendTimeStamp, String commentTimeStamp) throws ParseException {
        long time;
        boolean z;
        int iLIZLLL;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appendTimeStamp, "appendTimeStamp");
        Intrinsics.checkNotNullParameter(commentTimeStamp, "commentTimeStamp");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            Date date = simpleDateFormat.parse(appendTimeStamp);
            long time2 = 0;
            if (date != null) {
                time = date.getTime();
            } else {
                time = 0;
            }
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            Date date2 = simpleDateFormat2.parse(commentTimeStamp);
            if (date2 != null) {
                time2 = date2.getTime();
            }
            long j = time - time2;
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            int iLIZJ = LIZJ(new Date(time));
            int iLIZJ2 = LIZJ(new Date(time2));
            int iLJ = LJ(new Date(time));
            int iLJ2 = LJ(new Date(time2));
            int iLJFF = LJFF(new Date(time));
            int iLJFF2 = LJFF(new Date(time2));
            long j2 = j / 86400000;
            if (iLIZJ == iLIZJ2) {
                return ResourceHelper.Companion.getString(context, R.string.__res_0x7f111721, new Object[0]);
            }
            if (1 <= j2 && j2 < 30) {
                z = true;
            } else {
                z = false;
            }
            if (z || (j2 < 1 && iLIZJ != iLIZJ2)) {
                if (iLJFF2 >= iLJFF && iLJ2 >= iLJ) {
                    iLIZLLL = iLIZJ - iLIZJ2;
                } else {
                    iLIZLLL = iLIZJ + (LIZLLL(LJFF(new Date(time2)), iLJ2) - iLIZJ2);
                }
                return ResourceHelper.Companion.getString(context, R.string.__res_0x7f111723, Integer.valueOf(iLIZLLL));
            }
            if (30 <= j2 && j2 < 365) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return ResourceHelper.Companion.getString(context, R.string.__res_0x7f111722, Integer.valueOf(MathKt__MathJVMKt.roundToInt((j * 1.0f) / 2592000000L)));
            }
            return ResourceHelper.Companion.getString(context, R.string.__res_0x7f111724, 1);
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.ut.com55", "forapcom1pubti", "java/text/ParseException", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("CommentDateUtils").e(e.getMessage(), e);
            ECExceptionMonitor.ensureNotReachHere(e);
            return "";
        }
    }
}
