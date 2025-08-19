package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.025b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5728025b {

    @SerializedName("scheme")
    public final String LIZ;

    @SerializedName("authority")
    public final String LIZIZ;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final List<String> LIZJ;

    @SerializedName("query")
    public final Map<? extends String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5728025b)) {
            return false;
        }
        C5728025b c5728025b = (C5728025b) obj;
        return Intrinsics.areEqual(this.LIZ, c5728025b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c5728025b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c5728025b.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c5728025b.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<? extends String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UriStruct(scheme=");
        sb.append(this.LIZ);
        sb.append(", authority=");
        sb.append(this.LIZIZ);
        sb.append(", path=");
        sb.append(this.LIZJ);
        sb.append(", query=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C5728025b() {
        this(null, null, null, null);
    }

    public C5728025b(String str, String str2, List<String> list, Map<? extends String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = map;
    }
}
