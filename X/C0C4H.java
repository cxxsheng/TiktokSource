package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C4H, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C4H {

    @SerializedName("item_id")
    public final Long LIZ;

    @SerializedName("item_type")
    public final Long LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    @SerializedName("count")
    public final Long LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0C4H)) {
            return false;
        }
        C0C4H c0c4h = (C0C4H) obj;
        return Intrinsics.areEqual(this.LIZ, c0c4h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0c4h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0c4h.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0c4h.LIZLLL) && Intrinsics.areEqual(this.LJ, c0c4h.LJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeVideo(itemId=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZJ);
        sb.append(", likeCount=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public final Long LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C0C4H() {
        this(null, null, null, null, null);
    }

    public C0C4H(Long l, Long l2, String str, Long l3, String str2) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = l3;
        this.LJ = str2;
    }
}
