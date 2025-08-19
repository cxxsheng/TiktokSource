package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUK, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUK {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("isEnabled")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUK)) {
            return false;
        }
        C0UUK c0uuk = (C0UUK) obj;
        return Intrinsics.areEqual(this.LIZ, c0uuk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uuk.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchPrefetchWithSceneConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", isEnabled=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C0UUK() {
        this(null, null);
    }

    public C0UUK(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
