package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599760NXn {

    @SerializedName("nick_name")
    public final String LIZ;

    @SerializedName("user_avatars")
    public final List<ECUrlModel> LIZIZ;

    @SerializedName("marquee_text")
    public final String LIZJ;

    @SerializedName("marquee_type")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C599760NXn)) {
            return false;
        }
        C599760NXn c599760NXn = (C599760NXn) obj;
        return Intrinsics.areEqual(this.LIZ, c599760NXn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c599760NXn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c599760NXn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c599760NXn.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ECUrlModel> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECStoreTopMultiMarqueeItemDTO(nickName=");
        sb.append(this.LIZ);
        sb.append(", userAvatars=");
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

    public final List<ECUrlModel> LIZLLL() {
        return this.LIZIZ;
    }

    public C599760NXn() {
        this(null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C599760NXn(String str, List<? extends ECUrlModel> list, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = num;
    }
}
