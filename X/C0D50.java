package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D50, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D50 {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("avatar")
    public final ECUrlModel LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("follow_status")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D50)) {
            return false;
        }
        C0D50 c0d50 = (C0D50) obj;
        return Intrinsics.areEqual(this.LIZ, c0d50.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d50.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d50.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d50.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowAuthorInfoDTO(authorName=");
        sb.append(this.LIZ);
        sb.append(", avatarMedium=");
        sb.append(this.LIZIZ);
        sb.append(", windowSchema=");
        sb.append(this.LIZJ);
        sb.append(", followStatus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C0D50() {
        this(null, null, null, null);
    }

    public C0D50(String str, ECUrlModel eCUrlModel, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = str2;
        this.LIZLLL = num;
    }
}
