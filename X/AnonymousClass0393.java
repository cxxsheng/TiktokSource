package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0393, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0393 {

    @SerializedName("need_update_ext_key_list")
    public final List<String> LIZ;

    @SerializedName("request_data_keys")
    public final Map<String, String> LIZIZ;

    @SerializedName("response_data_mapping")
    public final Map<String, List<String>> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0393)) {
            return false;
        }
        AnonymousClass0393 anonymousClass0393 = (AnonymousClass0393) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0393.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0393.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0393.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, List<String>> map2 = this.LIZJ;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AchieveUpdateMapping(updateKeyList=");
        sb.append(this.LIZ);
        sb.append(", requestDataKey=");
        sb.append(this.LIZIZ);
        sb.append(", responseDataKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, List<String>> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public AnonymousClass0393() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass0393(List<String> list, Map<String, String> map, Map<String, ? extends List<String>> map2) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = map2;
    }
}
