package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C608902Iy {

    @SerializedName("enable_enter_from_list")
    public final List<String> LIZ;

    @SerializedName("enabled_scene_config_map")
    public final HashMap<String, C609002Iz> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608902Iy)) {
            return false;
        }
        C608902Iy c608902Iy = (C608902Iy) obj;
        return Intrinsics.areEqual(this.LIZ, c608902Iy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c608902Iy.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        HashMap<String, C609002Iz> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessLikeSetting(enabledEnterFromList=");
        sb.append(this.LIZ);
        sb.append(", enabledSceneConfigMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final HashMap<String, C609002Iz> LIZIZ() {
        return this.LIZIZ;
    }

    public C608902Iy() {
        this(null, null);
    }

    public C608902Iy(List<String> list, HashMap<String, C609002Iz> map) {
        this.LIZ = list;
        this.LIZIZ = map;
    }
}
