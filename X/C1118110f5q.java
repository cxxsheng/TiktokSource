package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118110f5q {

    @SerializedName("scenes")
    public Map<String, C1118120f5r> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1118110f5q) && Intrinsics.areEqual(this.LIZ, ((C1118110f5q) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, C1118120f5r> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FakeIconModel(sceneMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C1118120f5r> LIZ() {
        return this.LIZ;
    }

    public C1118110f5q() {
        this(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("friend", new C1118120f5r("snssdk1128://aweme/familiar", "抖音朋友", "friend_fake_icon.png", "new_friend_fake_icon.png", 1, 3)), TuplesKt.to("hot_spot", new C1118120f5r("snssdk1128://search/trending", "抖音热榜", "hot_spot_fake_icon.png", "hot_spot_fake_icon.png", 1, 3))));
    }

    public C1118110f5q(Map<String, C1118120f5r> map) {
        this.LIZ = map;
    }
}
