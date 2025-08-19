package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01XW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XW {

    @SerializedName("des")
    public String LIZ;

    @SerializedName("pic")
    public List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01XW)) {
            return false;
        }
        C01XW c01xw = (C01XW) obj;
        return Intrinsics.areEqual(this.LIZ, c01xw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01xw.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkVideoIntroduce(des=");
        sb.append(this.LIZ);
        sb.append(", pic=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C01XW() {
        this(null, null);
    }

    public C01XW(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
