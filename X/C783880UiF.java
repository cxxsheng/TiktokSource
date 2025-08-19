package X;

import com.bytedance.ies.security.settings.SeclinkFlexibleSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783880UiF {

    @SerializedName("options")
    public final Map<String, C783890UiG> LIZ;

    public C783880UiF() {
        this(null, 1, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C783880UiF) && Intrinsics.areEqual(this.LIZ, ((C783880UiF) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, C783890UiG> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeclinkFlexibleOptions(options=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C783890UiG> LIZ() {
        return this.LIZ;
    }

    public C783880UiF(Map<String, C783890UiG> map) {
        this.LIZ = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C783880UiF(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            C783890UiG c783890UiG = SeclinkFlexibleSettings.LIZ;
            map = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default", SeclinkFlexibleSettings.LIZ));
        }
        this(map);
    }
}
