package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5808028d {
    public final Context LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Map<String, Object> LIZLLL;

    public C5808028d() {
        this(null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5808028d)) {
            return false;
        }
        C5808028d c5808028d = (C5808028d) obj;
        return Intrinsics.areEqual(this.LIZ, c5808028d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c5808028d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c5808028d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c5808028d.LIZLLL);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LIZLLL;
        return iHashCode3 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlenderGlobalPropsConfig(context=");
        sb.append(this.LIZ);
        sb.append(", blenderGlobalProps=");
        sb.append(this.LIZIZ);
        sb.append(", rootGlobalProps=");
        sb.append(this.LIZJ);
        sb.append(", ecGlobalProps=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C5808028d(Context context, Map map, int i) {
        context = (i & 1) != 0 ? null : context;
        map = (i & 2) != 0 ? null : map;
        this.LIZ = context;
        this.LIZIZ = map;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
