package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920040zxH {

    @SerializedName("tool_bar_text")
    public String LIZ;

    @SerializedName("skip_desc_text")
    public String LIZIZ;

    @SerializedName("icon_light")
    public UrlModel LIZJ;

    @SerializedName("button_text")
    public String LIZLLL;

    @SerializedName("schema")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1920040zxH)) {
            return false;
        }
        C1920040zxH c1920040zxH = (C1920040zxH) obj;
        return Intrinsics.areEqual(this.LIZ, c1920040zxH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1920040zxH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1920040zxH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1920040zxH.LIZLLL) && Intrinsics.areEqual(this.LJ, c1920040zxH.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderGuideInfo(snackBarText=");
        sb.append(this.LIZ);
        sb.append(", skipDescText=");
        sb.append(this.LIZIZ);
        sb.append(", icon=");
        sb.append(this.LIZJ);
        sb.append(", bubbleText=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final UrlModel LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C1920040zxH() {
        this(null, null, null, null, null);
    }

    public C1920040zxH(String str, String str2, UrlModel urlModel, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = urlModel;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
