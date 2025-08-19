package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919060zvh {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("highlight_title")
    public final String LIZIZ;

    @SerializedName("sub_title")
    public final String LIZJ;

    @SerializedName("background_color")
    public final String LIZLLL;

    @SerializedName("background_pic")
    public final UrlModel LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919060zvh)) {
            return false;
        }
        C1919060zvh c1919060zvh = (C1919060zvh) obj;
        return Intrinsics.areEqual(this.LIZ, c1919060zvh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919060zvh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919060zvh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1919060zvh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1919060zvh.LJ);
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
        UrlModel urlModel = this.LJ;
        return iHashCode4 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletHalfScreenGuideData(title=");
        sb.append(this.LIZ);
        sb.append(", highlightTitle=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", backgroundColor=");
        sb.append(this.LIZLLL);
        sb.append(", guidePic=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final UrlModel LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C1919060zvh() {
        this("", "", "", "", null);
    }

    public C1919060zvh(String str, String str2, String str3, String str4, UrlModel urlModel) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = urlModel;
    }
}
