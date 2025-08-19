package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599780NXp {

    @SerializedName("nick_name")
    public final String LIZ;

    @SerializedName("user_avatar")
    public final ECUrlModel LIZIZ;

    @SerializedName("marquee_text")
    public final String LIZJ;

    @SerializedName("marquee_type")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C599780NXp)) {
            return false;
        }
        C599780NXp c599780NXp = (C599780NXp) obj;
        return Intrinsics.areEqual(this.LIZ, c599780NXp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c599780NXp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c599780NXp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c599780NXp.LIZLLL);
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
        sb.append("ECStoreTopMarqueeItemDTO(nickName=");
        sb.append(this.LIZ);
        sb.append(", userAvatar=");
        sb.append(this.LIZIZ);
        sb.append(", marqueeText=");
        sb.append(this.LIZJ);
        sb.append(", marqueeType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final ECUrlModel LIZLLL() {
        return this.LIZIZ;
    }

    public C599780NXp() {
        this(null, null, null, null);
    }

    public C599780NXp(String str, ECUrlModel eCUrlModel, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = str2;
        this.LIZLLL = num;
    }
}
