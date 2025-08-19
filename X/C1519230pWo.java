package X;

import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519230pWo {
    public static void LIZ(int i, String business, String process, String str, String str2, Map map) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(process, "process");
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && iHostContextDepend.isDebuggable()) {
            StringBuilder sb = new StringBuilder();
            if (str2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("className: ");
                sb2.append(str2);
                sb2.append(' ');
                sb.append(StringBuilderCache.release(sb2));
            }
            if (str != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("scene: ");
                sb3.append(str);
                sb.append(StringBuilderCache.release(sb3));
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("markProcess: ");
            sb4.append(business);
            sb4.append(" --> ");
            sb4.append(process);
            sb.append(StringBuilderCache.release(sb4));
            if (map != null) {
                sb.append("--> extra --> ");
                for (Map.Entry entry : map.entrySet()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append((String) entry.getKey());
                    sb5.append(':');
                    sb5.append(entry.getValue());
                    sb5.append(", ");
                    sb.append(StringBuilderCache.release(sb5));
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply {\n…\n            }.toString()");
            LokiLogger.LIZ("LokiMarker", string);
        }
    }
}
