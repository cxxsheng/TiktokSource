package com.bytedance.android.livesdk.chatroom.event;

import android.text.Spannable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorFansGroupPopEvent {
    public final Spannable content;
    public final Map<String, String> extra;
    public final String schema;

    public final AnchorFansGroupPopEvent copy(Spannable content, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new AnchorFansGroupPopEvent(content, str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorFansGroupPopEvent)) {
            return false;
        }
        AnchorFansGroupPopEvent anchorFansGroupPopEvent = (AnchorFansGroupPopEvent) obj;
        return Intrinsics.areEqual(this.content, anchorFansGroupPopEvent.content) && Intrinsics.areEqual(this.schema, anchorFansGroupPopEvent.schema) && Intrinsics.areEqual(this.extra, anchorFansGroupPopEvent.extra);
    }

    public int hashCode() {
        int iHashCode = this.content.hashCode() * 31;
        String str = this.schema;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.extra;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorFansGroupPopEvent(content=");
        sb.append((Object) this.content);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Spannable getContent() {
        return this.content;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getSchema() {
        return this.schema;
    }

    public AnchorFansGroupPopEvent(Spannable content, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
        this.schema = str;
        this.extra = map;
    }
}
