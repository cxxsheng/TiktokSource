package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K4K, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K4K {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("reqid")
    public String LIZIZ;

    @SerializedName("rows")
    public List<C0AYQ> LIZJ;

    @Expose
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0K4K)) {
            return false;
        }
        C0K4K c0k4k = (C0K4K) obj;
        return Intrinsics.areEqual(this.LIZ, c0k4k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0k4k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0k4k.LIZJ) && this.LIZLLL == c0k4k.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C0AYQ> list = this.LIZJ;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CaptionInfo(text=");
        sb.append(this.LIZ);
        sb.append(", reqID=");
        sb.append(this.LIZIZ);
        sb.append(", rows=");
        sb.append(this.LIZJ);
        sb.append(", recognizeStatus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0AYQ> LIZ() {
        return this.LIZJ;
    }

    public C0K4K() {
        this(null, null, null, 0);
    }

    public C0K4K(String str, String str2, List<C0AYQ> list, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = i;
    }
}
