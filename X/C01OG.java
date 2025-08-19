package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OG {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("recommend_word_list")
    public final List<C419690GQy> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OG)) {
            return false;
        }
        C01OG c01og = (C01OG) obj;
        return this.LIZ == c01og.LIZ && Intrinsics.areEqual(this.LIZIZ, c01og.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01og.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendPromptsResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", recommendWordList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C419690GQy> LIZ() {
        return this.LIZJ;
    }

    public C01OG(int i, String str, List<C419690GQy> recommendWordList) {
        Intrinsics.checkNotNullParameter(recommendWordList, "recommendWordList");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = recommendWordList;
    }
}
