package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bD6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968850bD6 {

    @SerializedName("user_info")
    public final C968210bC4 LIZ;

    @SerializedName("score_tags")
    public final List<C791010Utk> LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZJ;

    @SerializedName("thumbnails")
    public final List<C01QG> LIZLLL;

    @SerializedName("item_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968850bD6)) {
            return false;
        }
        C968850bD6 c968850bD6 = (C968850bD6) obj;
        return Intrinsics.areEqual(this.LIZ, c968850bD6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968850bD6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968850bD6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968850bD6.LIZLLL) && Intrinsics.areEqual(this.LJ, c968850bD6.LJ);
    }

    public final int hashCode() {
        C968210bC4 c968210bC4 = this.LIZ;
        int iHashCode = (c968210bC4 == null ? 0 : c968210bC4.hashCode()) * 31;
        List<C791010Utk> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<C01QG> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgcItemData(userInfo=");
        sb.append(this.LIZ);
        sb.append(", scoreTags=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", thumbnails=");
        sb.append(this.LIZLLL);
        sb.append(", itemId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final List<C791010Utk> LIZJ() {
        return this.LIZIZ;
    }

    public final List<C01QG> LIZLLL() {
        return this.LIZLLL;
    }

    public final C968210bC4 LJ() {
        return this.LIZ;
    }

    public C968850bD6() {
        this(null, null, null, null, null);
    }

    public C968850bD6(C968210bC4 c968210bC4, List<C791010Utk> list, String str, List<C01QG> list2, String str2) {
        this.LIZ = c968210bC4;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = list2;
        this.LJ = str2;
    }
}
