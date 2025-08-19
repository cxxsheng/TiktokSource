package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYT, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYT {

    @SerializedName("event_name")
    public final String LIZ;

    @SerializedName("btm")
    public final String LIZIZ;

    @SerializedName("params")
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYT)) {
            return false;
        }
        C0CYT c0cyt = (C0CYT) obj;
        return Intrinsics.areEqual(this.LIZ, c0cyt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cyt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cyt.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackerEvent(eventName=");
        sb.append(this.LIZ);
        sb.append(", btmId=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0CYT(String eventName, String btmId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        this.LIZ = eventName;
        this.LIZIZ = btmId;
        this.LIZJ = map;
    }
}
