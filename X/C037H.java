package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037H, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037H {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("no_post_idle")
    public final Boolean LIZIZ;

    @SerializedName("white_listener_list")
    public final List<String> LIZJ;

    @SerializedName("black_listener_list")
    public final List<String> LIZLLL;

    @SerializedName("listener_opt_config")
    public final Map<String, C037J> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C037H)) {
            return false;
        }
        C037H c037h = (C037H) obj;
        return Intrinsics.areEqual(this.LIZ, c037h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c037h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c037h.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c037h.LIZLLL) && Intrinsics.areEqual(this.LJ, c037h.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, C037J> map = this.LJ;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainFlippableViewPagerOptConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", enableNoPostIdle=");
        sb.append(this.LIZIZ);
        sb.append(", whiteListenerList=");
        sb.append(this.LIZJ);
        sb.append(", blackListenerList=");
        sb.append(this.LIZLLL);
        sb.append(", listenerOptConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C037H() {
        this(null, null, null, null, null);
    }

    public final boolean LIZ() {
        Boolean bool = this.LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean LIZIZ() {
        Boolean bool = this.LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final C037J LIZJ(String str) {
        String str2;
        C037J c037j;
        List<String> list;
        if (LIZIZ()) {
            if (str != null && str.length() != 0) {
                str2 = str;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "default";
            }
            List<String> list2 = this.LIZJ;
            if (list2 != null && !list2.isEmpty()) {
                if (this.LIZJ.contains(str2) && ((list = this.LIZLLL) == null || !list.contains(str2))) {
                }
            } else {
                List<String> list3 = this.LIZLLL;
                if (list3 != null && list3.contains(str2)) {
                    return null;
                }
            }
            if (str == null || str.length() == 0) {
                str = "default";
            }
            Map<String, C037J> map = this.LJ;
            if (map != null && (c037j = map.get(str)) != null) {
                return c037j;
            }
            Map<String, C037J> map2 = this.LJ;
            if (map2 != null) {
                return map2.get("default");
            }
        }
        return null;
    }

    public C037H(Boolean bool, Boolean bool2, List<String> list, List<String> list2, Map<String, C037J> map) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = map;
    }
}
