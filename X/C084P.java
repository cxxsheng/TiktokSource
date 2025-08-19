package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084P, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084P {

    @SerializedName("code")
    public Integer LIZ;

    @SerializedName("timestamp")
    public String LIZIZ;

    @SerializedName("pitaya_trace_id")
    public String LIZJ;

    @SerializedName("render_doc_list")
    public List<C777330UUm> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C084P)) {
            return false;
        }
        C084P c084p = (C084P) obj;
        return Intrinsics.areEqual(this.LIZ, c084p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c084p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c084p.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c084p.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C777330UUm> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchPreRenderModel(code=");
        sb.append(this.LIZ);
        sb.append(", timestamp=");
        sb.append(this.LIZIZ);
        sb.append(", pitayaTraceId=");
        sb.append(this.LIZJ);
        sb.append(", renderDocList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C777330UUm> LIZ() {
        return this.LIZLLL;
    }

    public C084P() {
        this(null, null, null, null);
    }

    public C084P(Integer num, String str, String str2, List<C777330UUm> list) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = list;
    }
}
