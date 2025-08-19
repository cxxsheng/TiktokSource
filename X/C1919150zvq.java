package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919150zvq {

    @SerializedName("copy_link")
    public String LIZ;

    @SerializedName("generate_picture")
    public String LIZIZ;

    @SerializedName("generate_group")
    public String LIZJ;

    @SerializedName("save_to_album")
    public String LIZLLL;

    @SerializedName("wechat_copy_link")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919150zvq)) {
            return false;
        }
        C1919150zvq c1919150zvq = (C1919150zvq) obj;
        return Intrinsics.areEqual(this.LIZ, c1919150zvq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919150zvq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919150zvq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1919150zvq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1919150zvq.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkShareIntensifyTextConfig(copyLink=");
        sb.append(this.LIZ);
        sb.append(", generatePicture=");
        sb.append(this.LIZIZ);
        sb.append(", generateGroup=");
        sb.append(this.LIZJ);
        sb.append(", saveToAlbum=");
        sb.append(this.LIZLLL);
        sb.append(", wechatCopyLink=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public C1919150zvq() {
        this(null, null, null, null, null);
    }

    public C1919150zvq(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
