package com.bytedance.android.gamecp.host_api.service.hybrid;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GamecpSubscriberJsEvent {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GamecpSubscriberJsEvent)) {
            return false;
        }
        GamecpSubscriberJsEvent gamecpSubscriberJsEvent = (GamecpSubscriberJsEvent) obj;
        return Intrinsics.areEqual(this.LIZ, gamecpSubscriberJsEvent.LIZ) && Intrinsics.areEqual(this.LIZIZ, gamecpSubscriberJsEvent.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamecpSubscriberJsEvent(eventName=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public GamecpSubscriberJsEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = map;
    }
}
