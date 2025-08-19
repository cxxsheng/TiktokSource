package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14PS, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PS {

    @SerializedName("play")
    public final C1GMK LIZ;

    @SerializedName("pre_render")
    public final C1GMK LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14PS)) {
            return false;
        }
        C14PS c14ps = (C14PS) obj;
        return Intrinsics.areEqual(this.LIZ, c14ps.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14ps.LIZIZ);
    }

    public final int hashCode() {
        C1GMK c1gmk = this.LIZ;
        int iHashCode = (c1gmk == null ? 0 : c1gmk.hashCode()) * 31;
        C1GMK c1gmk2 = this.LIZIZ;
        return iHashCode + (c1gmk2 != null ? c1gmk2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JatoPlayConfig(playConfig=");
        sb.append(this.LIZ);
        sb.append(", preRenderConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1GMK LIZ() {
        return this.LIZ;
    }

    public final C1GMK LIZIZ() {
        return this.LIZIZ;
    }

    public C14PS() {
        this(null, null);
    }

    public C14PS(C1GMK c1gmk, C1GMK c1gmk2) {
        this.LIZ = c1gmk;
        this.LIZIZ = c1gmk2;
    }
}
