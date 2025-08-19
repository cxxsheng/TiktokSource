package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;

/* renamed from: X.0Zpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915950Zpm {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis() - j;
        long j2 = timeInMillis / 1000;
        long j3 = timeInMillis / 60000;
        long j4 = j3 / 60;
        long j5 = j4 / 24;
        long j6 = j5 / 7;
        long j7 = j5 / 30;
        long j8 = j5 / 365;
        if (j2 < 60) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j2);
            sb.append("秒前");
            return StringBuilderCache.release(sb);
        }
        if (j3 < 60) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j3);
            sb2.append("分钟前");
            return StringBuilderCache.release(sb2);
        }
        if (j4 < 24) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(j4);
            sb3.append("小时前");
            return StringBuilderCache.release(sb3);
        }
        if (j5 < 7) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(j5);
            sb4.append("天前");
            return StringBuilderCache.release(sb4);
        }
        if (j5 < 30) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(j6);
            sb5.append("周前");
            return StringBuilderCache.release(sb5);
        }
        if (j5 < 365) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(j7);
            sb6.append("月前");
            return StringBuilderCache.release(sb6);
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(j8);
        sb7.append("年前");
        return StringBuilderCache.release(sb7);
    }
}
