package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431270Gos {
    public static final String LIZ(String stuff) {
        Intrinsics.checkNotNullParameter(stuff, "stuff");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmssSSS", Locale.US);
        Date time = Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(time));
        sb.append('-');
        sb.append(stuff);
        return StringBuilderCache.release(sb);
    }
}
