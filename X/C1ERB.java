package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ERB, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ERB {

    @SerializedName("d_uid")
    public final String LIZ;

    @SerializedName("d_name")
    public final String LIZIZ;

    @SerializedName("nick_name")
    public final String LIZJ;

    @SerializedName("avatar_thumb")
    public final UrlModel LIZLLL;

    @SerializedName("sec_uid")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1ERB)) {
            return false;
        }
        C1ERB c1erb = (C1ERB) obj;
        return Intrinsics.areEqual(this.LIZ, c1erb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1erb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1erb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1erb.LIZLLL) && Intrinsics.areEqual(this.LJ, c1erb.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateAuthor(dUid=");
        sb.append(this.LIZ);
        sb.append(", dName=");
        sb.append(this.LIZIZ);
        sb.append(", nickName=");
        sb.append(this.LIZJ);
        sb.append(", avatarThumb=");
        sb.append(this.LIZLLL);
        sb.append(", secUid=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public C1ERB() {
        this(null, null, null, null, null);
    }

    public C1ERB(String str, String str2, String str3, UrlModel urlModel, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = urlModel;
        this.LJ = str4;
    }
}
