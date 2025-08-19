package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107980epV {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("schema_url")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1107980epV)) {
            return false;
        }
        C1107980epV c1107980epV = (C1107980epV) obj;
        return Intrinsics.areEqual(this.LIZ, c1107980epV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1107980epV.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinButtonInfo(buttonText=");
        sb.append(this.LIZ);
        sb.append(", buttonSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1107980epV() {
        this(null, null);
    }

    public C1107980epV(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
