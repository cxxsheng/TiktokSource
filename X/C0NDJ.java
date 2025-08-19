package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDJ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NDJ {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final boolean LIZJ;
    public final Function4<String, Long, ECHybridConfigDTO, String, Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NDJ)) {
            return false;
        }
        C0NDJ c0ndj = (C0NDJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0ndj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ndj.LIZIZ) && this.LIZJ == c0ndj.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0ndj.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        return ((((iHashCode + (map != null ? map.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallApiPreloadParams(schema=");
        sb.append(this.LIZ);
        sb.append(", extraParams=");
        sb.append(this.LIZIZ);
        sb.append(", executeDirectly=");
        sb.append(this.LIZJ);
        sb.append(", callBack=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NDJ(String str, Map map, Function4 callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = true;
        this.LIZLLL = callBack;
    }
}
