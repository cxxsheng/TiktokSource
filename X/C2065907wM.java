package X;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07wM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2065907wM {
    public static final Map<String, Long> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        new LinkedHashMap();
        linkedHashMap.put("enable_ab_complete_event_degrade", Long.valueOf(PageSessionHandleDelay.DEFAULT));
    }

    public static long LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l = (Long) ((LinkedHashMap) LIZ).get(key);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }
}
