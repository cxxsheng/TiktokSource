package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409370Fue {

    @SerializedName("item_id")
    public Long LIZ;

    @SerializedName("item_type")
    public final Long LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    @SerializedName("count")
    public final Long LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;
    public boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409370Fue)) {
            return false;
        }
        C409370Fue c409370Fue = (C409370Fue) obj;
        return Intrinsics.areEqual(this.LIZ, c409370Fue.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409370Fue.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409370Fue.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c409370Fue.LIZLLL) && Intrinsics.areEqual(this.LJ, c409370Fue.LJ) && this.LJFF == c409370Fue.LJFF;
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
        return ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkVideo(itemId=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZJ);
        sb.append(", likeCount=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", isGray=");
        sb.append(this.LJFF);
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
        return this.LIZLLL;
    }

    public C409370Fue() {
        this(null, null, null, null, null, false);
    }

    public final void LIZLLL(Long l) {
        this.LIZ = l;
    }

    public C409370Fue(Long l, Long l2, String str, Long l3, String str2, boolean z) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = l3;
        this.LJ = str2;
        this.LJFF = z;
    }
}
