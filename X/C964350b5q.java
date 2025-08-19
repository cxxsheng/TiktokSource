package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964350b5q {

    @SerializedName("color")
    public final String LIZ;

    @SerializedName("disappear_color")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964350b5q)) {
            return false;
        }
        C964350b5q c964350b5q = (C964350b5q) obj;
        return Intrinsics.areEqual(this.LIZ, c964350b5q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964350b5q.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotDynamicTabColorConfig(color=");
        sb.append(this.LIZ);
        sb.append(", disappearColor=");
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

    public C964350b5q() {
        this(null, null);
    }

    public C964350b5q(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
