package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWE, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWE {

    @SerializedName("pageId")
    public final String LIZ;

    @SerializedName("bizParams")
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWE)) {
            return false;
        }
        C0CWE c0cwe = (C0CWE) obj;
        return Intrinsics.areEqual(this.LIZ, c0cwe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cwe.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowParams(pageId=");
        sb.append(this.LIZ);
        sb.append(", bizParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZIZ;
    }

    public C0CWE() {
        this(null, null);
    }

    public C0CWE(String str, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
