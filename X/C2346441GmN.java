package X;

import com.bytedance.android.livesdk.livecommerce.actionrecord.event.EventType;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2346441GmN {
    public static final /* synthetic */ int LIZ = 0;

    public static C1878960yt1 LIZ(C2346561GmZ node, EventType eventType, String eventName, Map map) {
        C2346521GmV c2346521GmV;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1878960yt1 c1878960yt1 = new C1878960yt1(eventName, eventType, node.LIZ.getModule(), node.LIZ.getAction(), node.LIZIZ);
        if (c1878960yt1.LJFF == null) {
            return c1878960yt1;
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Map<String, String> map2 = c1878960yt1.LJFF;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("extra_");
                sb.append((String) entry.getKey());
                map2.put(StringBuilderCache.release(sb), String.valueOf(entry.getValue()));
            }
        }
        if ((node instanceof C2346521GmV) && (c2346521GmV = (C2346521GmV) node) != null) {
            c1878960yt1.LJFF.put(PushMessageHelper.ERROR_TYPE, c2346521GmV.LIZJ.getValue());
            c1878960yt1.LJFF.put("error_code", String.valueOf(c2346521GmV.LIZLLL));
            c1878960yt1.LJFF.put("error_msg", c2346521GmV.LJ);
        }
        return c1878960yt1;
    }
}
