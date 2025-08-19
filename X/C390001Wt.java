package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C390001Wt {

    @SerializedName("use_enter_id_interceptor")
    public final boolean LIZ;

    @SerializedName("enter_id_config_map")
    public final Map<String, C970380bFZ> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390001Wt)) {
            return false;
        }
        C390001Wt c390001Wt = (C390001Wt) obj;
        return this.LIZ == c390001Wt.LIZ && Intrinsics.areEqual(this.LIZIZ, c390001Wt.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, C970380bFZ> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterIdConfigEntity(useEnterIdInterceptor=");
        sb.append(this.LIZ);
        sb.append(", enterIdConfigList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C970380bFZ> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C390001Wt() {
        this(true, new LinkedHashMap());
    }

    public C390001Wt(boolean z, Map<String, C970380bFZ> map) {
        this.LIZ = z;
        this.LIZIZ = map;
    }
}
