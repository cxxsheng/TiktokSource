package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08D3, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08D3 {

    @SerializedName("aid")
    public final String LIZ;

    @SerializedName("cid")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08D3)) {
            return false;
        }
        C08D3 c08d3 = (C08D3) obj;
        return Intrinsics.areEqual(this.LIZ, c08d3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c08d3.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashAdRealtimeParams(aid=");
        sb.append(this.LIZ);
        sb.append(", cid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C08D3() {
        this(null, null);
    }

    public C08D3(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
