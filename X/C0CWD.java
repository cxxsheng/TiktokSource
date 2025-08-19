package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWD {

    @SerializedName("data")
    public final String LIZ;

    @SerializedName("bizParams")
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWD)) {
            return false;
        }
        C0CWD c0cwd = (C0CWD) obj;
        return Intrinsics.areEqual(this.LIZ, c0cwd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cwd.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadParams(data=");
        sb.append(this.LIZ);
        sb.append(", bizParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZIZ;
    }

    public C0CWD() {
        this(null, null);
    }

    public C0CWD(String str, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
