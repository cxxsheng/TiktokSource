package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07hA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1971707hA {

    @SerializedName("product_tag")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1971707hA) && Intrinsics.areEqual(this.LIZ, ((C1971707hA) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagInfoTrack(productTag=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1971707hA() {
        this(null);
    }

    public C1971707hA(String str) {
        this.LIZ = str;
    }
}
