package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0OTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624290OTw {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Long l, String str, String str2, String str3, boolean z) {
        long jLongValue;
        if (str3 != null && l != null) {
            l.longValue();
            Map<String, Long> mapLJJJ = ControllerCenter.LIZLLL(str, str2).LJJJ();
            Long l2 = mapLJJJ.get(str3);
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("AuctionFreq");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check freq, key=");
            sb.append(str3);
            sb.append(", limit=");
            sb.append(l);
            sb.append(", onlyCheck=");
            sb.append(z);
            sb.append(", currentCount=");
            sb.append(jLongValue);
            eCLoggerTag.i(StringBuilderCache.release(sb));
            if (jLongValue >= l.longValue()) {
                return false;
            }
            if (!z) {
                mapLJJJ.put(str3, Long.valueOf(jLongValue + 1));
            }
        }
        return true;
    }
}
