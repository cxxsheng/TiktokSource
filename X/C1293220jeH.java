package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293220jeH {

    @SerializedName("exception_name")
    public final String LIZ;

    @SerializedName("exception_message")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1293220jeH)) {
            return false;
        }
        C1293220jeH c1293220jeH = (C1293220jeH) obj;
        return Intrinsics.areEqual(this.LIZ, c1293220jeH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1293220jeH.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorInfo(exceptionName=");
        sb.append(this.LIZ);
        sb.append(", exceptionMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1293220jeH() {
        this(null, null);
    }

    public C1293220jeH(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
