package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373140EdJ {

    @SerializedName("web_uri")
    public final String LIZ;

    @SerializedName("format")
    public final String LIZIZ;

    @SerializedName("height")
    public final int LIZJ;

    @SerializedName("width")
    public final int LIZLLL;

    @SerializedName("url_list")
    public final List<C373120EdH> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C373140EdJ)) {
            return false;
        }
        C373140EdJ c373140EdJ = (C373140EdJ) obj;
        return Intrinsics.areEqual(this.LIZ, c373140EdJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c373140EdJ.LIZIZ) && this.LIZJ == c373140EdJ.LIZJ && this.LIZLLL == c373140EdJ.LIZLLL && Intrinsics.areEqual(this.LJ, c373140EdJ.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        List<C373120EdH> list = this.LJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackImage(webUri=");
        sb.append(this.LIZ);
        sb.append(", format=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", urlList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final List<C373120EdH> LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public C373140EdJ(String str, String str2, int i, int i2, List<C373120EdH> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = list;
    }
}
