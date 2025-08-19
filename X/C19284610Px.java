package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19284610Px {

    @SerializedName("main_title")
    public final String LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("img")
    public final UrlModel LIZJ;

    @SerializedName("jump_text")
    public final String LIZLLL;

    @SerializedName("jump_collection_type")
    public final int LJ;

    @SerializedName("max_expose_cnt")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19284610Px)) {
            return false;
        }
        C19284610Px c19284610Px = (C19284610Px) obj;
        return Intrinsics.areEqual(this.LIZ, c19284610Px.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19284610Px.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19284610Px.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19284610Px.LIZLLL) && this.LJ == c19284610Px.LJ && this.LJFF == c19284610Px.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomSnackBar(mainTitle=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", img=");
        sb.append(this.LIZJ);
        sb.append(", jumpText=");
        sb.append(this.LIZLLL);
        sb.append(", jumpCollectionType=");
        sb.append(this.LJ);
        sb.append(", maxExposeCnt=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C19284610Px() {
        this(null, null, null, null, 0, -1);
    }

    public C19284610Px(String str, String str2, UrlModel urlModel, String str3, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = urlModel;
        this.LIZLLL = str3;
        this.LJ = i;
        this.LJFF = i2;
    }
}
