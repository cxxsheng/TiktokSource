package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADL {

    @SerializedName("coin_num")
    public final String LIZ;

    @SerializedName("coin_type")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADL)) {
            return false;
        }
        C0ADL c0adl = (C0ADL) obj;
        return Intrinsics.areEqual(this.LIZ, c0adl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0adl.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinInfo(coinNum=");
        sb.append(this.LIZ);
        sb.append(", coinType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ADL() {
        this(null, null);
    }

    public C0ADL(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
