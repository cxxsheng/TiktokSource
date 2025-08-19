package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965460b7d {

    @SerializedName("component_level_config")
    public final C780300UcT LIZ;

    @SerializedName("agg_level_config")
    public final C965440b7b LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965460b7d)) {
            return false;
        }
        C965460b7d c965460b7d = (C965460b7d) obj;
        return Intrinsics.areEqual(this.LIZ, c965460b7d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965460b7d.LIZIZ);
    }

    public final int hashCode() {
        C780300UcT c780300UcT = this.LIZ;
        int iHashCode = (c780300UcT == null ? 0 : c780300UcT.hashCode()) * 31;
        C965440b7b c965440b7b = this.LIZIZ;
        return iHashCode + (c965440b7b != null ? c965440b7b.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LevelConfig(componentLevelConfig=");
        sb.append(this.LIZ);
        sb.append(", aggLevelConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C965440b7b LIZ() {
        return this.LIZIZ;
    }

    public final C780300UcT LIZIZ() {
        return this.LIZ;
    }

    public C965460b7d() {
        this(null, null);
    }

    public C965460b7d(C780300UcT c780300UcT, C965440b7b c965440b7b) {
        this.LIZ = c780300UcT;
        this.LIZIZ = c965440b7b;
    }
}
