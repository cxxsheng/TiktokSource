package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319730CYm {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("strategys")
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319730CYm)) {
            return false;
        }
        C319730CYm c319730CYm = (C319730CYm) obj;
        return Intrinsics.areEqual(this.LIZ, c319730CYm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319730CYm.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralBootLandingConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", strategies=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZIZ;
    }

    public C319730CYm() {
        this(Boolean.FALSE, null);
    }

    public C319730CYm(Boolean bool, Map<String, ? extends Object> map) {
        this.LIZ = bool;
        this.LIZIZ = map;
    }
}
