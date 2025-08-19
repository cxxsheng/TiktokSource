package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01My, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C364501My {

    @SerializedName(Scene.SCENE_SERVICE)
    public final Map<String, C1565860qk1> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C364501My) && Intrinsics.areEqual(this.LIZ, ((C364501My) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, C1565860qk1> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedAdLynxTemplatePreloadSetting(scene=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C1565860qk1> LIZ() {
        return this.LIZ;
    }

    public C364501My() {
        this(null);
    }

    public C364501My(Map<String, C1565860qk1> map) {
        this.LIZ = map;
    }
}
