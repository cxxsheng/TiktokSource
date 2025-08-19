package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14SX, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14SX {

    @SerializedName("type")
    public int LIZ;

    @SerializedName("img_url")
    public String LIZIZ;

    @SerializedName("img_url_light")
    public String LIZJ;

    @SerializedName("img_url_dark")
    public String LIZLLL;

    @SerializedName("text_list")
    public List<String> LJ;

    @SerializedName("seckill_count_down")
    public long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14SX)) {
            return false;
        }
        C14SX c14sx = (C14SX) obj;
        return this.LIZ == c14sx.LIZ && Intrinsics.areEqual(this.LIZIZ, c14sx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14sx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c14sx.LIZLLL) && Intrinsics.areEqual(this.LJ, c14sx.LJ) && this.LJFF == c14sx.LJFF;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.LJ;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        long j = this.LJFF;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeCollectTag(type=");
        sb.append(this.LIZ);
        sb.append(", imgUrl=");
        sb.append(this.LIZIZ);
        sb.append(", imgUrlLight=");
        sb.append(this.LIZJ);
        sb.append(", imgUrlDark=");
        sb.append(this.LIZLLL);
        sb.append(", textList=");
        sb.append(this.LJ);
        sb.append(", seckillCountDown=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LJFF;
    }

    public final List<String> LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public C14SX() {
        this(0, null, null, null, null, 0L);
    }

    public C14SX(int i, String str, String str2, String str3, List<String> list, long j) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = list;
        this.LJFF = j;
    }
}
