package X;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QXT, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QXT {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;

    static {
        Calendar calendar = Calendar.getInstance();
        LIZ = calendar.get(1);
        LIZIZ = calendar.get(2);
        LIZJ = calendar.get(5);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, -1);
        LIZLLL = calendar2.get(1);
        LJ = calendar2.get(2);
        LJFF = calendar2.get(5);
    }

    @JvmStatic
    public static final String LIZ(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        boolean z = true;
        int i = calendar.get(1);
        int i2 = calendar.get(2);
        int i3 = calendar.get(5);
        int i4 = LIZ;
        if (i == i4 && i2 == LIZIZ && i3 == LIZJ) {
            return "今天";
        }
        if (i == LIZLLL && i2 == LJ && i3 == LJFF) {
            return "昨天";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j <= jCurrentTimeMillis && j > jCurrentTimeMillis - 518400000) {
            switch (calendar.get(7)) {
                case 1:
                    return "星期日";
                case 2:
                    return "星期一";
                case 3:
                    return "星期二";
                case 4:
                    return "星期三";
                case 5:
                    return "星期四";
                case 6:
                    return "星期五";
                case 7:
                    return "星期六";
                default:
                    return "";
            }
        }
        if (i != i4) {
            z = false;
        }
        if (z) {
            String str = new SimpleDateFormat("M月d日", Locale.CHINA).format(calendar.getTime());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = new SimpleDateFormat("yyyy年M月d日", Locale.CHINA).format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
