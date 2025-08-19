package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHI, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MHI {

    @SerializedName("support_out_share")
    public final String LIZ;

    @SerializedName("support_enter_chat")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MHI)) {
            return false;
        }
        C0MHI c0mhi = (C0MHI) obj;
        return Intrinsics.areEqual(this.LIZ, c0mhi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mhi.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("outShare=");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C0MHI(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
