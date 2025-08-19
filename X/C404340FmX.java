package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404340FmX implements InterfaceC404310FmU {

    @SerializedName("cache_size")
    public final Integer LIZ;

    @SerializedName("reuse_level")
    public final Integer LIZIZ;

    @SerializedName("support_mather")
    public final List<C1886420z53> LIZJ;

    @SerializedName("support_templates")
    public final Map<String, C02A2> LIZLLL;

    @SerializedName("support_reuse_image_cache")
    public final Boolean LJ;

    @SerializedName("support_reuse_image_cache_for_thumb")
    public final Boolean LJFF;

    @SerializedName("support_reuse_multi_size_preload")
    public final Boolean LJI;

    @SerializedName("matchers_type")
    public final String LJII;

    @SerializedName("ignore_match")
    public final Boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404340FmX)) {
            return false;
        }
        C404340FmX c404340FmX = (C404340FmX) obj;
        return Intrinsics.areEqual(this.LIZ, c404340FmX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404340FmX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404340FmX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404340FmX.LIZLLL) && Intrinsics.areEqual(this.LJ, c404340FmX.LJ) && Intrinsics.areEqual(this.LJFF, c404340FmX.LJFF) && Intrinsics.areEqual(this.LJI, c404340FmX.LJI) && Intrinsics.areEqual(this.LJII, c404340FmX.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c404340FmX.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C1886420z53> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, C02A2> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.LJII;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool4 = this.LJIIIIZZ;
        return iHashCode8 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSimilarConfig(cacheSize=");
        sb.append(this.LIZ);
        sb.append(", reuseLevel=");
        sb.append(this.LIZIZ);
        sb.append(", supportMather=");
        sb.append(this.LIZJ);
        sb.append(", supportTemplates=");
        sb.append(this.LIZLLL);
        sb.append(", supportReuseImageCache=");
        sb.append(this.LJ);
        sb.append(", supportReuseImageCacheForThumb=");
        sb.append(this.LJFF);
        sb.append(", multiReuseSizePreload=");
        sb.append(this.LJI);
        sb.append(", matchersType=");
        sb.append(this.LJII);
        sb.append(", ignoreMatch=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC404310FmU
    public final Boolean LIZ() {
        return this.LJIIIIZZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC404310FmU
    public final List<C1886420z53> LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LJI;
    }

    @Override // X.InterfaceC404310FmU
    public final String LJ() {
        return this.LJII;
    }

    public final Boolean LJFF() {
        return this.LJ;
    }

    public final Boolean LJI() {
        return this.LJFF;
    }

    public final Map<String, C02A2> LJII() {
        return this.LIZLLL;
    }

    public C404340FmX() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final ImageRequest.RequestLevel LJIIIIZZ() {
        Integer num = this.LIZIZ;
        if (num != null) {
            if (num.intValue() == 2) {
                return ImageRequest.RequestLevel.DISK_CACHE;
            }
            if (num.intValue() == 3) {
                return ImageRequest.RequestLevel.ENCODED_MEMORY_CACHE;
            }
        }
        return ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE;
    }

    public C404340FmX(Integer num, Integer num2, List<C1886420z53> list, Map<String, C02A2> map, Boolean bool, Boolean bool2, Boolean bool3, String str, Boolean bool4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = list;
        this.LIZLLL = map;
        this.LJ = bool;
        this.LJFF = bool2;
        this.LJI = bool3;
        this.LJII = str;
        this.LJIIIIZZ = bool4;
    }
}
