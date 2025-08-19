package X;

import X.C14L5;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14L5, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14L5 {
    public static final C14L5 LIZ = new C14L5();

    public static long LIZIZ() {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, 0);
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        return calendar.getTimeInMillis();
    }

    public static String LIZLLL(long j) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS", Locale.getDefault()).format(Long.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static long LIZ(int i) {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, -i);
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        return calendar.getTimeInMillis();
    }

    public final boolean LIZJ(final int i, final long j) {
        final boolean z;
        if (j > LIZ(i) && j < LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        C105Y.LIZIZ(this, new Function0<String>() { // from class: com.bytedance.ies.ugc.aweme.category.utils.TimeUtils$isInNDays$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isInNDays ");
                sb.append(z);
                sb.append(", time: ");
                sb.append(C14L5.LIZLLL(j));
                sb.append(", min: ");
                sb.append(C14L5.LIZLLL(C14L5.LIZ(i)));
                sb.append(", max: ");
                sb.append(C14L5.LIZLLL(C14L5.LIZIZ()));
                return StringBuilderCache.release(sb);
            }
        });
        return z;
    }
}
