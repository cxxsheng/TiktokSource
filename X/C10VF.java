package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.panda.bean.LandingType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10VF, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10VF {
    public final LandingType LIZ;
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10VF)) {
            return false;
        }
        C10VF c10vf = (C10VF) obj;
        return this.LIZ == c10vf.LIZ && Intrinsics.areEqual(this.LIZIZ, c10vf.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandingEvent(landingType=");
        sb.append(this.LIZ);
        sb.append(", param=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10VF(LandingType landingType, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(landingType, "landingType");
        this.LIZ = landingType;
        this.LIZIZ = map;
    }
}
