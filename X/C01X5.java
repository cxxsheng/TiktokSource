package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01X5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01X5 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01X5)) {
            return false;
        }
        C01X5 c01x5 = (C01X5) obj;
        return Intrinsics.areEqual(this.LIZ, c01x5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01x5.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedButton(text=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01X5() {
        this("", "");
    }

    public C01X5(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
