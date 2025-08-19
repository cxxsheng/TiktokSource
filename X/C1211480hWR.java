package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hWR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211480hWR {

    @SerializedName("enter_from")
    public final String LIZ;

    @SerializedName("info")
    public final C1211490hWS LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1211480hWR)) {
            return false;
        }
        C1211480hWR c1211480hWR = (C1211480hWR) obj;
        return Intrinsics.areEqual(this.LIZ, c1211480hWR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1211480hWR.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1211490hWS c1211490hWS = this.LIZIZ;
        return iHashCode + (c1211490hWS != null ? c1211490hWS.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchBcmBean(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", info=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1211490hWS LIZIZ() {
        return this.LIZIZ;
    }

    public C1211480hWR() {
        this(null, null);
    }

    public C1211480hWR(String str, C1211490hWS c1211490hWS) {
        this.LIZ = str;
        this.LIZIZ = c1211490hWS;
    }
}
