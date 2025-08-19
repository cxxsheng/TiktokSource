package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ysT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878620ysT {
    public static C1878590ysQ LIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1878590ysQ c1878590ysQ = new C1878590ysQ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath());
        sb.append('/');
        sb.append("ai_text");
        c1878590ysQ.LIZIZ = StringBuilderCache.release(sb);
        String str = c1878590ysQ.LIZIZ;
        if (str == null) {
            str = "";
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c1878590ysQ.LIZIZ);
        sb2.append('/');
        sb2.append(System.currentTimeMillis());
        sb2.append(".jpeg");
        c1878590ysQ.LIZ = StringBuilderCache.release(sb2);
        c1878590ysQ.LIZLLL = !z ? 1 : 0;
        return c1878590ysQ;
    }
}
