package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Q2, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14Q2 {

    @SerializedName("right_space_symbols")
    public final String LIZ;

    @SerializedName("left_space_symbols")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14Q2)) {
            return false;
        }
        C14Q2 c14q2 = (C14Q2) obj;
        return Intrinsics.areEqual(this.LIZ, c14q2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14q2.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShelfTitleChineseSymbols(right_space_symbols=");
        sb.append(this.LIZ);
        sb.append(", left_space_symbols=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C14Q2() {
        this(null, null);
    }

    public C14Q2(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
