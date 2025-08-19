package com.bytedance.android.ec.hybrid.card.event;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECEvent implements Comparable<ECEvent> {
    public final String a;
    public final long b;
    public final String c;
    public final boolean d;
    public final Map<String, Object> e;
    public final boolean f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECEvent)) {
            return false;
        }
        ECEvent eCEvent = (ECEvent) obj;
        return Intrinsics.areEqual(this.a, eCEvent.a) && this.b == eCEvent.b && Intrinsics.areEqual(this.c, eCEvent.c) && this.d == eCEvent.d && Intrinsics.areEqual(this.e, eCEvent.e) && this.f == eCEvent.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        int iHashCode2 = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.c.hashCode()) * 31) + (this.d ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.e;
        return ((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + (this.f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECEvent(eventName=");
        sb.append(this.a);
        sb.append(", timestamp=");
        sb.append(this.b);
        sb.append(", sceneID=");
        sb.append(this.c);
        sb.append(", isGlobal=");
        sb.append(this.d);
        sb.append(", params=");
        sb.append(this.e);
        sb.append(", isSticky=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public final int compareTo(ECEvent eCEvent) {
        ECEvent other = eCEvent;
        Intrinsics.checkNotNullParameter(other, "other");
        long j = this.b;
        if (j != other.b) {
            return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(j), Long.valueOf(other.b));
        }
        return -1;
    }

    public ECEvent(long j, String eventName, String sceneID, Map map, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        this.a = eventName;
        this.b = j;
        this.c = sceneID;
        this.d = z;
        this.e = map;
        this.f = z2;
    }
}
