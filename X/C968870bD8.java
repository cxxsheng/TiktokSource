package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bD8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968870bD8 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("poi_list_ids")
    public final List<String> LIZIZ;

    @SerializedName("poi_list")
    public final List<C1489920olX> LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968870bD8)) {
            return false;
        }
        C968870bD8 c968870bD8 = (C968870bD8) obj;
        return Intrinsics.areEqual(this.LIZ, c968870bD8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968870bD8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968870bD8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968870bD8.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C1489920olX> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiListInfoContent(title=");
        sb.append(this.LIZ);
        sb.append(", poiListIds=");
        sb.append(this.LIZIZ);
        sb.append(", poiList=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZLLL;
    }

    public final List<C1489920olX> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C968870bD8() {
        this(null, null, null, null);
    }

    public C968870bD8(String str, List<String> list, List<C1489920olX> list2, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = map;
    }
}
