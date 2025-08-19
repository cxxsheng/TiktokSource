package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284850AzI {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j) {
        String strValueOf;
        Calendar cal = Calendar.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(cal, "cal");
        cal.setTimeInMillis(j);
        int i = cal.get(15) / 3600000;
        if (i >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('+');
            sb.append(i);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(i);
        }
        String str = String.format("%d-%02d-%02d %02d:%02d:%02d.%03d GMT%s", Arrays.copyOf(new Object[]{Integer.valueOf(cal.get(1)), Integer.valueOf(cal.get(2) + 1), Integer.valueOf(cal.get(5)), Integer.valueOf(cal.get(11)), Integer.valueOf(cal.get(12)), Integer.valueOf(cal.get(13)), Integer.valueOf(cal.get(14)), strValueOf}, 8));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        return str;
    }
}
