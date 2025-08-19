package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4S, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q4S {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, boolean z) {
        String str;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop self emoji of fromPos ");
            sb.append(i);
            ALogger.e("interact_emoji", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stop self emoji of toPos ");
            sb2.append(i);
            ALogger.e("interact_emoji", StringBuilderCache.release(sb2));
        }
        if (C0C7H.LJIIJ().LJIIJJI()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "from_seat";
        } else {
            str = "to_seat";
        }
        linkedHashMap.put("seat_type", str);
        linkedHashMap.put("pos", Integer.valueOf(i));
        C0CB7.LJLJL("stop_seat_emoji", linkedHashMap);
    }

    public static void LIZ(int i, String str, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (C0C7H.LJIIJ().LJIIJJI()) {
            return;
        }
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("url", str);
        linkedHashMap.put("error_code", Integer.valueOf(i));
        linkedHashMap.put("error_msg", errorMsg);
        C0CB7.LJLJL("emoji_sound_error", linkedHashMap);
    }
}
