package X;

import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.TrackerUpdateType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319810CYu {
    public final TrackerUpdateType LIZ;
    public final Map<String, Map<String, String>> LIZIZ;
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319810CYu)) {
            return false;
        }
        C319810CYu c319810CYu = (C319810CYu) obj;
        return this.LIZ == c319810CYu.LIZ && Intrinsics.areEqual(this.LIZIZ, c319810CYu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319810CYu.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Map<String, String>> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackerExtraObject(type=");
        sb.append(this.LIZ);
        sb.append(", addExtra=");
        sb.append(this.LIZIZ);
        sb.append(", removeExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C319810CYu(TrackerUpdateType type, Map<String, ? extends Map<String, String>> map, List<String> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = map;
        this.LIZJ = list;
    }
}
