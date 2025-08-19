package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ST, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ST {

    @SerializedName("share_play_info")
    public final String LIZ;

    @SerializedName("status_code")
    public final int LIZIZ;

    @SerializedName("status_message")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16ST)) {
            return false;
        }
        C16ST c16st = (C16ST) obj;
        return Intrinsics.areEqual(this.LIZ, c16st.LIZ) && this.LIZIZ == c16st.LIZIZ && Intrinsics.areEqual(this.LIZJ, c16st.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePlayInfo(sharePlayInfo=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMessage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C16ST() {
        this(null, -1, null);
    }

    public C16ST(String str, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
    }
}
