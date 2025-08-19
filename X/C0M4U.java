package X;

import android.content.Context;
import android.content.res.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M4U, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M4U {
    public static List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public static final long LIZJ() {
        long jLJJJIL = C2268221DjV.LIZ().LJLJLLL().LJJJIL() * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(jCurrentTimeMillis);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(jLJJJIL);
        if (jLJJJIL == 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
            gregorianCalendar3.setTimeInMillis(jCurrentTimeMillis2);
            int i = 9 - (gregorianCalendar3.get(12) % 10);
            int i2 = 60 - gregorianCalendar3.get(13);
            gregorianCalendar3.add(12, i);
            gregorianCalendar3.add(13, i2);
            return gregorianCalendar3.getTimeInMillis();
        }
        long jLIZLLL = LIZLLL(jLJJJIL, jCurrentTimeMillis);
        if (jLJJJIL > jCurrentTimeMillis) {
            if (jLIZLLL >= 7) {
                gregorianCalendar2.add(5, ((int) jLIZLLL) + 6);
                return gregorianCalendar2.getTimeInMillis();
            }
            return gregorianCalendar2.getTimeInMillis();
        }
        if (gregorianCalendar2.get(11) > gregorianCalendar.get(11) || (gregorianCalendar2.get(11) == gregorianCalendar.get(11) && gregorianCalendar2.get(12) > gregorianCalendar.get(12))) {
            gregorianCalendar2.add(5, (int) jLIZLLL);
        } else {
            gregorianCalendar2.add(5, ((int) jLIZLLL) + 1);
        }
        return gregorianCalendar2.getTimeInMillis();
    }

    public static final String LJ(int i) {
        if (i <= 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public static final String LIZIZ(Long l) {
        if (l == null) {
            return "";
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(new Date(l.longValue()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJ(gregorianCalendar.get(11)));
        sb.append(':');
        sb.append(LJ(gregorianCalendar.get(12)));
        return StringBuilderCache.release(sb);
    }

    public static final long LIZLLL(long j, long j2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(j2);
        GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
        gregorianCalendar3.set(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
        GregorianCalendar gregorianCalendar4 = new GregorianCalendar();
        gregorianCalendar4.set(gregorianCalendar2.get(1), gregorianCalendar2.get(2), gregorianCalendar2.get(5));
        return (gregorianCalendar4.getTimeInMillis() - gregorianCalendar3.getTimeInMillis()) / 86400000;
    }

    public static final String LIZ(Long l, Context context, long j) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (l == null) {
            return "";
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(l.longValue());
        new GregorianCalendar().setTimeInMillis(j);
        long jLIZLLL = LIZLLL(j, l.longValue());
        long jLongValue = l.longValue();
        if (LIZ.isEmpty()) {
            LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{context.getResources().getString(R.string.__res_0x7f111f70), context.getResources().getString(R.string.__res_0x7f111f6d), context.getResources().getString(R.string.__res_0x7f111f72), context.getResources().getString(R.string.__res_0x7f111f73), context.getResources().getString(R.string.__res_0x7f111f71), context.getResources().getString(R.string.__res_0x7f111f6c), context.getResources().getString(R.string.__res_0x7f111f6f)});
        }
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(jLongValue);
        String string = LIZ.get(gregorianCalendar2.get(7) - 1);
        if (jLIZLLL == 0) {
            string = context.getResources().getString(R.string.__res_0x7f111f5f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (jLIZLLL == 1) {
            string = context.getResources().getString(R.string.__res_0x7f111f60);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (jLIZLLL == 2) {
            string = context.getResources().getString(R.string.__res_0x7f111f5e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(gregorianCalendar.get(2) + 1);
        sb.append('/');
        sb.append(gregorianCalendar.get(5));
        String strRelease = StringBuilderCache.release(sb);
        if (!Intrinsics.areEqual(string, "")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(string);
            sb2.append(' ');
            sb2.append(strRelease);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }
}
