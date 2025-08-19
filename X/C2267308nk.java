package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2267308nk {

    @SerializedName("comment_max_line")
    public final int LIZ;

    @SerializedName("comment_loop_second")
    public final int LIZIZ;

    @SerializedName("like_tag_text")
    public final String LIZJ;

    @SerializedName("comment_label_bg")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2267308nk)) {
            return false;
        }
        C2267308nk c2267308nk = (C2267308nk) obj;
        return this.LIZ == c2267308nk.LIZ && this.LIZIZ == c2267308nk.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2267308nk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2267308nk.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedStoryInteractionConfig(commentMaxLine=");
        sb.append(this.LIZ);
        sb.append(", commentLoopSecond=");
        sb.append(this.LIZIZ);
        sb.append(", likeTagText=");
        sb.append(this.LIZJ);
        sb.append(", commentLabelBackground=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C2267308nk() {
        this(4, 4, "等 %s 个朋友", "26FFFFFF");
    }

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C2267308nk(int i, int i2, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
