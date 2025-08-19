package X;

import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bNX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975320bNX {

    @SerializedName("pageInfo")
    public C975330bNY LIZ;

    @SerializedName("layout")
    public Map<String, List<String>> LIZIZ;

    @SerializedName("nodes")
    public Map<String, GuessLikeNode> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C975320bNX)) {
            return false;
        }
        C975320bNX c975320bNX = (C975320bNX) obj;
        return Intrinsics.areEqual(this.LIZ, c975320bNX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c975320bNX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c975320bNX.LIZJ);
    }

    public final int hashCode() {
        C975330bNY c975330bNY = this.LIZ;
        int iHashCode = (c975330bNY == null ? 0 : c975330bNY.hashCode()) * 31;
        Map<String, List<String>> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, GuessLikeNode> map2 = this.LIZJ;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessLikePageModel(pageInfo=");
        sb.append(this.LIZ);
        sb.append(", layout=");
        sb.append(this.LIZIZ);
        sb.append(", nodes=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<String>> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, GuessLikeNode> LIZIZ() {
        return this.LIZJ;
    }

    public final C975330bNY LIZJ() {
        return this.LIZ;
    }

    public C975320bNX() {
        this(null, null, null);
    }

    public final void LIZLLL(Map<String, List<String>> map) {
        this.LIZIZ = map;
    }

    public final void LJ(Map<String, GuessLikeNode> map) {
        this.LIZJ = map;
    }

    public final void LJFF(C975330bNY c975330bNY) {
        this.LIZ = c975330bNY;
    }

    public C975320bNX(C975330bNY c975330bNY, Map<String, List<String>> map, Map<String, GuessLikeNode> map2) {
        this.LIZ = c975330bNY;
        this.LIZIZ = map;
        this.LIZJ = map2;
    }
}
