package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fn4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404670Fn4 {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("value")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404670Fn4)) {
            return false;
        }
        C404670Fn4 c404670Fn4 = (C404670Fn4) obj;
        return Intrinsics.areEqual(this.LIZ, c404670Fn4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404670Fn4.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryParam(key=");
        sb.append(this.LIZ);
        sb.append(", value=");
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

    public C404670Fn4() {
        this(null, null);
    }

    public C404670Fn4(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
