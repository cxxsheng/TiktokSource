package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0coa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030530coa {

    @SerializedName("sign_keys")
    public List<String> LIZ;

    @SerializedName("card_key")
    public String LIZIZ;

    @SerializedName("video_duration")
    public Integer LIZJ;

    @SerializedName("pic_duration")
    public Integer LIZLLL;
    public final Set<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030530coa)) {
            return false;
        }
        C1030530coa c1030530coa = (C1030530coa) obj;
        return Intrinsics.areEqual(this.LIZ, c1030530coa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1030530coa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1030530coa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1030530coa.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayDurationConfig(signKeys=");
        sb.append(this.LIZ);
        sb.append(", cardKey=");
        sb.append(this.LIZIZ);
        sb.append(", videoDuration=");
        sb.append(this.LIZJ);
        sb.append(", picDuration=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public C1030530coa() {
        this(null, null, null, null);
    }

    public final void LIZJ() {
        List<String> list = this.LIZ;
        if (list != null) {
            this.LJ.addAll(list);
        }
        String str = this.LIZIZ;
        if (str != null) {
            this.LJ.add(str);
        }
    }

    public C1030530coa(List<String> list, String str, Integer num, Integer num2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = new LinkedHashSet();
    }
}
