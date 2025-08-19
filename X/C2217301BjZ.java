package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217301BjZ {

    @SerializedName("chapter_number")
    public final Integer LIZ;

    @SerializedName("chapter_name")
    public final String LIZIZ;

    @SerializedName("chapter_url")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2217301BjZ)) {
            return false;
        }
        C2217301BjZ c2217301BjZ = (C2217301BjZ) obj;
        return Intrinsics.areEqual(this.LIZ, c2217301BjZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2217301BjZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2217301BjZ.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NovelReadHistory(chapterNumber=");
        sb.append(this.LIZ);
        sb.append(", chapterName=");
        sb.append(this.LIZIZ);
        sb.append(", chapterUrl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C2217301BjZ() {
        this(null, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ != null && this.LIZIZ != null && this.LIZJ != null) {
            return false;
        }
        return true;
    }

    public C2217301BjZ(Integer num, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
