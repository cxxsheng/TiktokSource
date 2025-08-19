package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LS {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("item")
    public List<Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01LS)) {
            return false;
        }
        C01LS c01ls = (C01LS) obj;
        return Intrinsics.areEqual(this.LIZ, c01ls.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01ls.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Object> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchRelate(relateName=");
        sb.append(this.LIZ);
        sb.append(", ralateList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01LS() {
        this("", new ArrayList());
    }

    public C01LS(String str, List<Object> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
