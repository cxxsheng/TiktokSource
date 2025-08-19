package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965450b7c {

    @SerializedName("component_level_config")
    public final C780290UcS LIZ;

    @SerializedName("agg_level_config")
    public final C965430b7a LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965450b7c)) {
            return false;
        }
        C965450b7c c965450b7c = (C965450b7c) obj;
        return Intrinsics.areEqual(this.LIZ, c965450b7c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965450b7c.LIZIZ);
    }

    public final int hashCode() {
        C780290UcS c780290UcS = this.LIZ;
        int iHashCode = (c780290UcS == null ? 0 : c780290UcS.hashCode()) * 31;
        C965430b7a c965430b7a = this.LIZIZ;
        return iHashCode + (c965430b7a != null ? c965430b7a.hashCode() : 0);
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

    public final C965430b7a LIZ() {
        return this.LIZIZ;
    }

    public final C780290UcS LIZIZ() {
        return this.LIZ;
    }

    public C965450b7c() {
        this(null, null);
    }

    public C965450b7c(C780290UcS c780290UcS, C965430b7a c965430b7a) {
        this.LIZ = c780290UcS;
        this.LIZIZ = c965430b7a;
    }
}
