package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408080FsZ {

    @SerializedName("conv_short_id")
    public final Long LIZ;

    @SerializedName("bot_uid")
    public final Long LIZIZ;

    @SerializedName("perm")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408080FsZ)) {
            return false;
        }
        C408080FsZ c408080FsZ = (C408080FsZ) obj;
        return Intrinsics.areEqual(this.LIZ, c408080FsZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408080FsZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408080FsZ.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookInviteAidoubleRequestBody(convId=");
        sb.append(this.LIZ);
        sb.append(", botUid=");
        sb.append(this.LIZIZ);
        sb.append(", permission=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408080FsZ() {
        this(null, null, null);
    }

    public C408080FsZ(Long l, Long l2, Integer num) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = num;
    }
}
