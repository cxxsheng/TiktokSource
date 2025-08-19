package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320080CZv {

    @SerializedName("code")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C320070CZu LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320080CZv)) {
            return false;
        }
        C320080CZv c320080CZv = (C320080CZv) obj;
        return Intrinsics.areEqual(this.LIZ, c320080CZv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320080CZv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c320080CZv.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C320070CZu c320070CZu = this.LIZJ;
        return iHashCode2 + (c320070CZu != null ? c320070CZu.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MermaidImageResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMessage=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C320070CZu LIZ() {
        return this.LIZJ;
    }

    public C320080CZv() {
        this(null, null, null);
    }

    public C320080CZv(Integer num, String str, C320070CZu c320070CZu) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c320070CZu;
    }
}
