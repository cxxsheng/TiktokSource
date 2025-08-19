package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ca1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320140Ca1 {

    @SerializedName("code")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320140Ca1)) {
            return false;
        }
        C320140Ca1 c320140Ca1 = (C320140Ca1) obj;
        return Intrinsics.areEqual(this.LIZ, c320140Ca1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320140Ca1.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessLikeProtocolError(code=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C320140Ca1() {
        this(null, null);
    }

    public C320140Ca1(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
