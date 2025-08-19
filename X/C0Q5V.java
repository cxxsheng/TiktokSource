package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q5V, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q5V {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("key")
    public final String LIZIZ;

    @SerializedName("items")
    public final Map<String, List<C01PY>> LIZJ;

    @SerializedName("relativeLocation")
    public final Boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public final Map<String, List<C01PY>> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeatAnimateInfo(type='");
        sb.append(this.LIZ);
        sb.append("', key=");
        sb.append(this.LIZIZ);
        sb.append(", items=");
        sb.append(this.LIZJ);
        sb.append(", hasBeenUsed=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0Q5V(String type, String str, Map<String, ? extends List<C01PY>> map, Boolean bool, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = bool;
        this.LJ = z;
        this.LJFF = z2;
    }
}
