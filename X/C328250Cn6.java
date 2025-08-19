package X;

import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328250Cn6 {
    public static void LIZ(String message, String str, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!PdpOpenMonitor.LJFF) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message);
        sb.append(" pid=");
        sb.append(PdpOpenMonitor.LJ.getValue().intValue());
        sb.append(" sessionId=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (z) {
            ECProcessMonitor.LJIIJ(ECProcessMonitor.LIZ, "ec_product_detail", "pdp_load_page_error", strRelease, null, null, null, str, 116);
            return;
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECProcessMonitor.LIZ.getClass();
        eCLogService.tag(ECProcessMonitor.LJIILLIIL("ec_product_detail", ".Log")).i(strRelease);
    }
}
