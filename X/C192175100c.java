package X;

import com.bytedance.android.livesdk.livecommerce.network.response.ECBackgroundAnimationType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192175100c {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("duration")
    public final Long LIZIZ;

    @SerializedName("times")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192175100c)) {
            return false;
        }
        C192175100c c192175100c = (C192175100c) obj;
        return this.LIZ == c192175100c.LIZ && Intrinsics.areEqual(this.LIZIZ, c192175100c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c192175100c.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Long l = this.LIZIZ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBannerAnimation(type=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", times=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C192175100c() {
        this(ECBackgroundAnimationType.NUMBER.getType(), null, null);
    }

    public C192175100c(int i, Long l, Long l2) {
        this.LIZ = i;
        this.LIZIZ = l;
        this.LIZJ = l2;
    }
}
