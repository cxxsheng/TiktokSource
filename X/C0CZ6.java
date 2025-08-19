package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZ6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZ6 {

    @SerializedName("log_name")
    public final String LIZ;

    @SerializedName("log_value")
    public final Map<String, Object> LIZIZ;

    @SerializedName("log_info_type")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZ6)) {
            return false;
        }
        C0CZ6 c0cz6 = (C0CZ6) obj;
        return Intrinsics.areEqual(this.LIZ, c0cz6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cz6.LIZIZ) && this.LIZJ == c0cz6.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        return ((iHashCode + (map != null ? map.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogInfo(logName=");
        sb.append(this.LIZ);
        sb.append(", logValue=");
        sb.append(this.LIZIZ);
        sb.append(", logInfoType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZJ() {
        return this.LIZIZ;
    }

    public C0CZ6() {
        this(null, null, 0);
    }

    public C0CZ6(String str, Map<String, ? extends Object> map, int i) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = i;
    }
}
