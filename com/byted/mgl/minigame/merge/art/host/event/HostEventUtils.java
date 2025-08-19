package com.byted.mgl.minigame.merge.art.host.event;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class HostEventUtils {
    public static String checkAndModifyEventNName(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("host_event_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("host_event_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static String trimHostEventPrefix(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("host_event_")) {
            return str.replaceFirst("host_event_", "");
        }
        return str;
    }
}
