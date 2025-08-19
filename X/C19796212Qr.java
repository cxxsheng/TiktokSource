package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import kotlin.Lazy;

/* renamed from: X.12Qr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19796212Qr {
    /* JADX WARN: Removed duplicated region for block: B:40:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19796212Qr.LIZ():boolean");
    }

    public static void LIZIZ(String str) {
        WorldTechMonitor.containerFlow(0L, "useCloudGameReason", str, null);
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useCloudGameReason:");
        sb.append(str);
        LogUtil.LIZ("DowngradeStrategy", StringBuilderCache.release(sb));
    }
}
