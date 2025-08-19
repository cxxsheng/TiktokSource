package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C371001Pl {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("url_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C371001Pl)) {
            return false;
        }
        C371001Pl c371001Pl = (C371001Pl) obj;
        return Intrinsics.areEqual(this.LIZ, c371001Pl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c371001Pl.LIZIZ);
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

    public C371001Pl() {
        this(null, null);
    }

    public C371001Pl(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
