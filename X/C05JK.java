package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05JK, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05JK {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("group")
    public int LIZIZ;

    @SerializedName("last_read_time")
    public long LIZJ;

    @SerializedName("text")
    public String LIZLLL;

    @SerializedName("image_url")
    public UrlModel LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05JK)) {
            return false;
        }
        C05JK c05jk = (C05JK) obj;
        return Intrinsics.areEqual(this.LIZ, c05jk.LIZ) && this.LIZIZ == c05jk.LIZIZ && this.LIZJ == c05jk.LIZJ && Intrinsics.areEqual(this.LIZLLL, c05jk.LIZLLL) && Intrinsics.areEqual(this.LJ, c05jk.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.LJ;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FoldGuideItemStruct(name=");
        sb.append(this.LIZ);
        sb.append(", group=");
        sb.append(this.LIZIZ);
        sb.append(", last_read_time=");
        sb.append(this.LIZJ);
        sb.append(", text=");
        sb.append(this.LIZLLL);
        sb.append(", imageUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final UrlModel LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C05JK() {
        this(null, 0, 0L, null, null);
    }

    public C05JK(String str, int i, long j, String str2, UrlModel urlModel) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = urlModel;
    }
}
