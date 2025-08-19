package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613960Nvr {

    @SerializedName("start_time")
    public final Long LIZ;

    @SerializedName("end_time")
    public final Long LIZIZ;

    @SerializedName("preload_imgs")
    public final List<String> LIZJ;

    @SerializedName("biz_tag")
    public final String LIZLLL;

    @SerializedName("scene_tag")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C613960Nvr)) {
            return false;
        }
        C613960Nvr c613960Nvr = (C613960Nvr) obj;
        return Intrinsics.areEqual(this.LIZ, c613960Nvr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c613960Nvr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c613960Nvr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c613960Nvr.LIZLLL) && Intrinsics.areEqual(this.LJ, c613960Nvr.LJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StaticPreloadConfig(startTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(", preloadImgs=");
        sb.append(this.LIZJ);
        sb.append(", bizTag=");
        sb.append(this.LIZLLL);
        sb.append(", sceneTag=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final Long LJ() {
        return this.LIZ;
    }

    public C613960Nvr() {
        this(null, null, null, null, null);
    }

    public C613960Nvr(Long l, Long l2, List<String> list, String str, String str2) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = list;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
