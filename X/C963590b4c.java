package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963590b4c {

    @SerializedName("raw_rank")
    public final Integer LIZ;

    @SerializedName("clip_name")
    public final String LIZIZ;

    @SerializedName("clip_author")
    public final String LIZJ;

    @SerializedName("clip_cover_url")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963590b4c)) {
            return false;
        }
        C963590b4c c963590b4c = (C963590b4c) obj;
        return Intrinsics.areEqual(this.LIZ, c963590b4c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963590b4c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963590b4c.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c963590b4c.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartMusicMetaStruct(rawRank=");
        sb.append(this.LIZ);
        sb.append(", clipName=");
        sb.append(this.LIZIZ);
        sb.append(", clipAuthor=");
        sb.append(this.LIZJ);
        sb.append(", clipCoverUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963590b4c(Integer num, String str, String str2, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = list;
    }
}
