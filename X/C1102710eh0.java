package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102710eh0 {

    @SerializedName("data")
    public final C1102700egz LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C1102720eh1 LIZIZ;

    @SerializedName("status_code")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1102710eh0)) {
            return false;
        }
        C1102710eh0 c1102710eh0 = (C1102710eh0) obj;
        return Intrinsics.areEqual(this.LIZ, c1102710eh0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1102710eh0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1102710eh0.LIZJ);
    }

    public final int hashCode() {
        C1102700egz c1102700egz = this.LIZ;
        int iHashCode = (c1102700egz == null ? 0 : c1102700egz.hashCode()) * 31;
        C1102720eh1 c1102720eh1 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1102720eh1 == null ? 0 : c1102720eh1.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendDiggResponse(data=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1102700egz LIZ() {
        return this.LIZ;
    }

    public final C1102720eh1 LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C1102710eh0() {
        this(null, new C1102720eh1(null, false), 0);
    }

    public C1102710eh0(C1102700egz c1102700egz, C1102720eh1 c1102720eh1, Integer num) {
        this.LIZ = c1102700egz;
        this.LIZIZ = c1102720eh1;
        this.LIZJ = num;
    }
}
