package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503980Jir {

    @SerializedName("err")
    public final Integer LIZ;

    @SerializedName("err_reason")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C503980Jir)) {
            return false;
        }
        C503980Jir c503980Jir = (C503980Jir) obj;
        return Intrinsics.areEqual(this.LIZ, c503980Jir.LIZ) && Intrinsics.areEqual(this.LIZIZ, c503980Jir.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatLiveCloudGameMsgUEEngineError(errType=");
        sb.append(this.LIZ);
        sb.append(", errReason=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C503980Jir() {
        this(null, null);
    }

    public C503980Jir(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
