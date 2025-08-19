package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319540CXt {
    public static final /* synthetic */ int LIZLLL = 0;
    public final List<String> LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319540CXt)) {
            return false;
        }
        C319540CXt c319540CXt = (C319540CXt) obj;
        return Intrinsics.areEqual(this.LIZ, c319540CXt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319540CXt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319540CXt.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpHybridMessageParams(globalDataKeys=");
        sb.append(this.LIZ);
        sb.append(", eventName=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319540CXt(List<String> list, String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = list;
        this.LIZIZ = eventName;
        this.LIZJ = map;
    }
}
