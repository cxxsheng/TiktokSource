package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C370901Pk {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("url_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370901Pk)) {
            return false;
        }
        C370901Pk c370901Pk = (C370901Pk) obj;
        return Intrinsics.areEqual(this.LIZ, c370901Pk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c370901Pk.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageUrl(uri=");
        sb.append(this.LIZ);
        sb.append(", urlList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public C370901Pk() {
        this(null, null);
    }

    public C370901Pk(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
