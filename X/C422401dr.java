package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C422401dr {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("config")
    public final JsonElement LIZIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final Map<String, Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C422401dr)) {
            return false;
        }
        C422401dr c422401dr = (C422401dr) obj;
        return Intrinsics.areEqual(this.LIZ, c422401dr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c422401dr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c422401dr.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JsonElement jsonElement = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        Map<String, Integer> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpInfo(key=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonElement LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, Integer> LIZJ() {
        return this.LIZJ;
    }

    public C422401dr() {
        this(null, null, null);
    }

    public C422401dr(String str, JsonElement jsonElement, Map<String, Integer> map) {
        this.LIZ = str;
        this.LIZIZ = jsonElement;
        this.LIZJ = map;
    }
}
