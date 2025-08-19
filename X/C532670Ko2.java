package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ko2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532670Ko2 {
    @JvmStatic
    public static final String LIZ(String suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmss", Locale.US);
        Date time = Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(time));
        sb.append(suffix);
        return StringBuilderCache.release(sb);
    }
}
