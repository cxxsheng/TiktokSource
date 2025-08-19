package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fme, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404410Fme {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final Map<String, List<C409230FuQ>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404410Fme)) {
            return false;
        }
        C404410Fme c404410Fme = (C404410Fme) obj;
        return Intrinsics.areEqual(this.LIZ, c404410Fme.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404410Fme.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Map<String, List<C409230FuQ>> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Map<String, List<C409230FuQ>> LIZIZ() {
        return this.LIZIZ;
    }

    public C404410Fme() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C404410Fme(Boolean bool, Map<String, ? extends List<C409230FuQ>> map) {
        this.LIZ = bool;
        this.LIZIZ = map;
    }
}
