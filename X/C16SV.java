package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16SV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16SV {

    @SerializedName("master_share_play_info")
    public final C16ST LIZ;

    @SerializedName("guest_share_play_info")
    public final C16ST LIZIZ;

    @SerializedName("need_request")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16SV)) {
            return false;
        }
        C16SV c16sv = (C16SV) obj;
        return Intrinsics.areEqual(this.LIZ, c16sv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16sv.LIZIZ) && this.LIZJ == c16sv.LIZJ;
    }

    public final int hashCode() {
        C16ST c16st = this.LIZ;
        int iHashCode = (c16st == null ? 0 : c16st.hashCode()) * 31;
        C16ST c16st2 = this.LIZIZ;
        return ((iHashCode + (c16st2 != null ? c16st2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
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

    public final C16ST LIZ() {
        return this.LIZIZ;
    }

    public final C16ST LIZIZ() {
        return this.LIZ;
    }

    public C16SV() {
        this(null, null, false);
    }

    public C16SV(C16ST c16st, C16ST c16st2, boolean z) {
        this.LIZ = c16st;
        this.LIZIZ = c16st2;
        this.LIZJ = z;
    }
}
