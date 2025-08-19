package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09t4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2555109t4 {

    @SerializedName("rotation")
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2555109t4)) {
            return false;
        }
        C2555109t4 c2555109t4 = (C2555109t4) obj;
        return Intrinsics.areEqual(this.LIZ, c2555109t4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2555109t4.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Image(rotation=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C2555109t4() {
        this("", "");
    }

    public C2555109t4(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
