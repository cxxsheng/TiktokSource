package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWB, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWB {
    public final Map<String, ? extends Object> LIZ;
    public final Map<String, ? extends Object> LIZIZ;

    public C0CWB() {
        this((LinkedTreeMap) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWB)) {
            return false;
        }
        C0CWB c0cwb = (C0CWB) obj;
        return Intrinsics.areEqual(this.LIZ, c0cwb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cwb.LIZIZ);
    }

    public final int hashCode() {
        Map<String, ? extends Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, ? extends Object> map2 = this.LIZIZ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuTrackParam(trackParams=");
        sb.append(this.LIZ);
        sb.append(", addCartTrackMeta=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0CWB(LinkedTreeMap linkedTreeMap, int i) {
        this((i & 1) != 0 ? null : linkedTreeMap, (Map<String, ? extends Object>) null);
    }

    public C0CWB(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
