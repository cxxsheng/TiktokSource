package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781490UeO {

    @SerializedName("method")
    public final String LIZ;

    @SerializedName("params")
    public final Map<String, Object> LIZIZ;

    @SerializedName("callback")
    public final C781480UeN LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781490UeO)) {
            return false;
        }
        C781490UeO c781490UeO = (C781490UeO) obj;
        return Intrinsics.areEqual(this.LIZ, c781490UeO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781490UeO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c781490UeO.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C781480UeN c781480UeN = this.LIZJ;
        return iHashCode2 + (c781480UeN != null ? c781480UeN.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSBAction(method=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(", highExec=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C781480UeN LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZJ() {
        return this.LIZIZ;
    }

    public C781490UeO() {
        this(null, null, null);
    }

    public C781490UeO(String str, Map<String, ? extends Object> map, C781480UeN c781480UeN) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = c781480UeN;
    }
}
