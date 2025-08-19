package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a52, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925410a52 {
    public static final C925410a52 LIZ = new C925410a52();

    public final boolean LIZ() {
        String str = SimpleDateFormat.getDateInstance().format(new Date(System.currentTimeMillis()));
        String string = Keva.getRepo("live_handle_inner_back_keva").getString("last_shown_date", "");
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("todayIsShown: today=");
        sb.append(str);
        sb.append(", lastDay = ");
        sb.append(string);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        return Intrinsics.areEqual(str, string);
    }
}
