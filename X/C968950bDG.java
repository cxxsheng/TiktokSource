package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968950bDG {

    @SerializedName("item_id")
    public final String LIZ;

    @SerializedName("cover_url")
    public final UrlModel LIZIZ;

    @SerializedName("user_name")
    public final String LIZJ;

    @SerializedName("user_avatar_url")
    public final UrlModel LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968950bDG)) {
            return false;
        }
        C968950bDG c968950bDG = (C968950bDG) obj;
        return Intrinsics.areEqual(this.LIZ, c968950bDG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968950bDG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968950bDG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968950bDG.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel2 = this.LIZLLL;
        return iHashCode3 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlAwemeVideoItem(item_id=");
        sb.append(this.LIZ);
        sb.append(", coverUrlModel=");
        sb.append(this.LIZIZ);
        sb.append(", userName=");
        sb.append(this.LIZJ);
        sb.append(", userAvatarUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final UrlModel LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C968950bDG() {
        this("", null, "", null);
    }

    public C968950bDG(String str, UrlModel urlModel, String str2, UrlModel urlModel2) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
        this.LIZJ = str2;
        this.LIZLLL = urlModel2;
    }
}
