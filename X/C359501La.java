package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01La, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C359501La {

    @SerializedName("time_data")
    public final Map<String, Integer> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C359501La) && Intrinsics.areEqual(this.LIZ, ((C359501La) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Integer> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleRecord(timesData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Integer> LIZ() {
        return this.LIZ;
    }

    public C359501La() {
        this(new LinkedHashMap());
    }

    public C359501La(Map<String, Integer> map) {
        this.LIZ = map;
    }
}
