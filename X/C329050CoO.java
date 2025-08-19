package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CoO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329050CoO {
    public static final /* synthetic */ int LJII = 0;

    @SerializedName("url_path")
    public final String LIZ;

    @SerializedName("use_post")
    public final Boolean LIZIZ;

    @SerializedName("params")
    public final Map<String, String> LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LIZLLL;

    @SerializedName("use_cache")
    public final Boolean LJ;

    @SerializedName("cache_id")
    public final String LJFF;

    @SerializedName("allow_duplicate")
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C329050CoO)) {
            return false;
        }
        C329050CoO c329050CoO = (C329050CoO) obj;
        return Intrinsics.areEqual(this.LIZ, c329050CoO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c329050CoO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c329050CoO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c329050CoO.LIZLLL) && Intrinsics.areEqual(this.LJ, c329050CoO.LJ) && Intrinsics.areEqual(this.LJFF, c329050CoO.LJFF) && Intrinsics.areEqual(this.LJI, c329050CoO.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool3 = this.LJI;
        return iHashCode6 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncFetchDataParams(urlPath=");
        sb.append(this.LIZ);
        sb.append(", usePost=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", useCache=");
        sb.append(this.LJ);
        sb.append(", cacheId=");
        sb.append(this.LJFF);
        sb.append(", allowDuplicate=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final Boolean LJFF() {
        return this.LJ;
    }

    public final Boolean LJI() {
        return this.LIZIZ;
    }

    public C329050CoO() {
        this(null, Boolean.FALSE, null, null, Boolean.FALSE, null, Boolean.FALSE);
    }

    public C329050CoO(String str, Boolean bool, Map<String, String> map, Map<String, String> map2, Boolean bool2, String str2, Boolean bool3) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = bool2;
        this.LJFF = str2;
        this.LJI = bool3;
    }
}
