package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319170CWi {

    @SerializedName("force_popview_default_enable")
    public final boolean LIZ;

    @SerializedName("disable_close_ability_id_list")
    public final List<String> LIZIZ;

    @SerializedName("override_config")
    public final Map<String, List<String>> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319170CWi)) {
            return false;
        }
        C319170CWi c319170CWi = (C319170CWi) obj;
        return this.LIZ == c319170CWi.LIZ && Intrinsics.areEqual(this.LIZIZ, c319170CWi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319170CWi.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, List<String>> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForcePopviewConfig(forcePopviewDefaultEnable=");
        sb.append(this.LIZ);
        sb.append(", disableCloseAbilityIdList=");
        sb.append(this.LIZIZ);
        sb.append(", overrideConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LIZJ() {
        return this.LIZJ;
    }

    public C319170CWi() {
        this(false, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C319170CWi(boolean z, List<String> list, Map<String, ? extends List<String>> map) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = map;
    }
}
