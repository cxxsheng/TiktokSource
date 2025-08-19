package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967820bBR {
    public static final C967820bBR LIZJ = new C967820bBR(2, null);
    public final int LIZ;
    public final Map<String, Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967820bBR)) {
            return false;
        }
        C967820bBR c967820bBR = (C967820bBR) obj;
        return this.LIZ == c967820bBR.LIZ && Intrinsics.areEqual(this.LIZIZ, c967820bBR.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<String, Integer> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MinFramesInfo(minFrames=");
        sb.append(this.LIZ);
        sb.append(", positionMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967820bBR(int i, Map<String, Integer> map) {
        this.LIZ = i;
        this.LIZIZ = map;
    }
}
