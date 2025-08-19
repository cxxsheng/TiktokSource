package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0847, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0847 {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("chapter_share_info_list")
    public final List<C0MP9> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0847)) {
            return false;
        }
        AnonymousClass0847 anonymousClass0847 = (AnonymousClass0847) obj;
        return this.LIZ == anonymousClass0847.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass0847.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0847.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<C0MP9> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterShareInfo(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", chapterList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0MP9> LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public AnonymousClass0847() {
        this(-1, null, null);
    }

    public AnonymousClass0847(int i, String str, List<C0MP9> list) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
    }
}
