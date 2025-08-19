package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cM4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012850cM4 {

    @SerializedName("activity_id")
    public final String LIZ;

    @SerializedName("activity_name")
    public final String LIZIZ;

    @SerializedName("picture_url")
    public final UrlModel LIZJ;

    @SerializedName("schema_url")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1012850cM4)) {
            return false;
        }
        C1012850cM4 c1012850cM4 = (C1012850cM4) obj;
        return Intrinsics.areEqual(this.LIZ, c1012850cM4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1012850cM4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1012850cM4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1012850cM4.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerResource(activityId=");
        sb.append(this.LIZ);
        sb.append(", activityName=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final UrlModel LIZLLL() {
        return this.LIZJ;
    }

    public C1012850cM4() {
        this(null, null, null, null);
    }

    public C1012850cM4(String str, String str2, UrlModel urlModel, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = urlModel;
        this.LIZLLL = str3;
    }
}
