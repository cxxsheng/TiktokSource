package X;

import android.os.SystemClock;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.clonex.LogLevel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1Aad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186281Aad {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", time:");
        sb.append(SystemClock.elapsedRealtime());
        String strRelease = StringBuilderCache.release(sb);
        Function2<? super LogLevel, ? super String, Unit> function2 = ProfileNaviService.LJIIIZ;
        if (function2 != null) {
            LogLevel logLevel = LogLevel.LEVEL_INFO;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[CLONEX_LOG]：");
            sb2.append(strRelease);
            function2.invoke(logLevel, StringBuilderCache.release(sb2));
        }
    }
}
