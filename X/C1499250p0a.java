package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1499250p0a {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("load_type")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1499250p0a)) {
            return false;
        }
        C1499250p0a c1499250p0a = (C1499250p0a) obj;
        return Intrinsics.areEqual(this.LIZ, c1499250p0a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1499250p0a.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreLoadConfig(url=");
        sb.append(this.LIZ);
        sb.append(", loadType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1499250p0a() {
        this(null, null);
    }

    public C1499250p0a(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
