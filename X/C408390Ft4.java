package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ft4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408390Ft4 {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("aweme_list")
    public final List<Aweme> LIZJ;

    @SerializedName("topic_list")
    public final List<MemoriesThemeVideoServerInfo> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408390Ft4)) {
            return false;
        }
        C408390Ft4 c408390Ft4 = (C408390Ft4) obj;
        return this.LIZ == c408390Ft4.LIZ && Intrinsics.areEqual(this.LIZIZ, c408390Ft4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408390Ft4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c408390Ft4.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<Aweme> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<MemoriesThemeVideoServerInfo> list2 = this.LIZLLL;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PastMemoryMaterialResponse(status_code=");
        sb.append(this.LIZ);
        sb.append(", status_msg=");
        sb.append(this.LIZIZ);
        sb.append(", awemeList=");
        sb.append(this.LIZJ);
        sb.append(", themeVideoInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<MemoriesThemeVideoServerInfo> LIZLLL() {
        return this.LIZLLL;
    }

    public C408390Ft4() {
        this(-1, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C408390Ft4(int i, String str, List<? extends Aweme> list, List<MemoriesThemeVideoServerInfo> list2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
