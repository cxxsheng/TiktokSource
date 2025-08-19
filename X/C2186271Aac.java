package X;

import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.clonex.LogLevel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1Aac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186271Aac {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        Function2<? super LogLevel, ? super String, Unit> function2 = ProfileNaviService.LJIIIZ;
        if (function2 != null) {
            LogLevel logLevel = LogLevel.LEVEL_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[CLONEX_LOG]：");
            sb.append(str);
            function2.invoke(logLevel, StringBuilderCache.release(sb));
        }
    }
}
