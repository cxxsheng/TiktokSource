package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16SW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16SW {

    @SerializedName("master_share_play_info")
    public final C16SU LIZ;

    @SerializedName("guest_share_play_info")
    public final C16SU LIZIZ;

    @SerializedName("need_request")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16SW)) {
            return false;
        }
        C16SW c16sw = (C16SW) obj;
        return Intrinsics.areEqual(this.LIZ, c16sw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16sw.LIZIZ) && this.LIZJ == c16sw.LIZJ;
    }

    public final int hashCode() {
        C16SU c16su = this.LIZ;
        int iHashCode = (c16su == null ? 0 : c16su.hashCode()) * 31;
        C16SU c16su2 = this.LIZIZ;
        return ((iHashCode + (c16su2 != null ? c16su2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingShareInfo(masterSharePlayInfo=");
        sb.append(this.LIZ);
        sb.append(", guestSharePlayInfo=");
        sb.append(this.LIZIZ);
        sb.append(", needRequest=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C16SU LIZ() {
        return this.LIZIZ;
    }

    public final C16SU LIZIZ() {
        return this.LIZ;
    }

    public C16SW() {
        this(null, null, false);
    }

    public C16SW(C16SU c16su, C16SU c16su2, boolean z) {
        this.LIZ = c16su;
        this.LIZIZ = c16su2;
        this.LIZJ = z;
    }
}
