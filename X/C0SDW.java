package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SDW, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDW {
    public static String LIZ = "";

    public static void LIZIZ() {
        String strDeepToString = Arrays.deepToString(ThreadMethodProxy.currentThread().getStackTrace());
        Intrinsics.checkNotNullExpressionValue(strDeepToString, "deepToString(...)");
        LIZ = strDeepToString;
    }

    public static void LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('<');
        sb.append(tag);
        sb.append("> sy888 traceInfo = ");
        sb.append(LIZ);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
    }
}
