package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407540Frh {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("chapter_list")
    public final List<C409800FvL> LIZJ;

    @SerializedName("chapter_bar_color")
    public final List<ChapterBarColorModel> LIZLLL;

    @SerializedName("chapter_abstract")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407540Frh)) {
            return false;
        }
        C407540Frh c407540Frh = (C407540Frh) obj;
        return this.LIZ == c407540Frh.LIZ && Intrinsics.areEqual(this.LIZIZ, c407540Frh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407540Frh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c407540Frh.LIZLLL) && Intrinsics.areEqual(this.LJ, c407540Frh.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<C409800FvL> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ChapterBarColorModel> list2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendChapterGetResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", chapterInfo=");
        sb.append(this.LIZJ);
        sb.append(", chapterBarColor=");
        sb.append(this.LIZLLL);
        sb.append(", chapterAbstract=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final List<ChapterBarColorModel> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C409800FvL> LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C407540Frh() {
        this(0, "", null, null, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C407540Frh(int i, String str, List<C409800FvL> list, List<? extends ChapterBarColorModel> list2, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = str2;
    }
}
