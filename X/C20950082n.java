package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.082n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20950082n {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("access_chain")
    public final List<C0FF3> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20950082n)) {
            return false;
        }
        C20950082n c20950082n = (C20950082n) obj;
        return Intrinsics.areEqual(this.LIZ, c20950082n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20950082n.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C0FF3> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MergeMsgGetObjUrlRequest(uri=");
        sb.append(this.LIZ);
        sb.append(", accessChain=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20950082n() {
        this(null, null);
    }

    public C20950082n(String str, List<C0FF3> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
