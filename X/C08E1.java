package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08E1, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08E1 {

    @SerializedName("cover_url")
    public final UrlModel LIZ;

    @SerializedName("main_tips")
    public final String LIZIZ;

    @SerializedName("vv_tips")
    public final String LIZJ;

    @SerializedName("status_code")
    public final int LIZLLL;

    @SerializedName("status_msg")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08E1)) {
            return false;
        }
        C08E1 c08e1 = (C08E1) obj;
        return Intrinsics.areEqual(this.LIZ, c08e1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c08e1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c08e1.LIZJ) && this.LIZLLL == c08e1.LIZLLL && Intrinsics.areEqual(this.LJ, c08e1.LJ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31;
        String str3 = this.LJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreationTip(coverUrl=");
        sb.append(this.LIZ);
        sb.append(", mainTip=");
        sb.append(this.LIZIZ);
        sb.append(", vvTip=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", statusMsg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C08E1() {
        this(null, "你有可以创建的合集", "有机会提高播放量", 0, null);
    }

    public C08E1(UrlModel urlModel, String str, String str2, int i, String str3) {
        this.LIZ = urlModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = str3;
    }
}
