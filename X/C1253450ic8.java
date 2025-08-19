package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0ic8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1253450ic8 {
    public final boolean LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final Map<String, C1254870ieQ> LJ;

    public C1253450ic8() {
        this(0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{enable = ");
        sb.append(this.LIZ);
        sb.append(", bizEventCacheListCapacity = ");
        sb.append(this.LIZIZ);
        sb.append(", beforeRouteTimeWindow = ");
        sb.append(this.LIZJ);
        sb.append(", afterRouteTimeWindow = ");
        sb.append(this.LIZLLL);
        sb.append(", canRecordBizEventMap = ");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1253450ic8(int i) {
        this(false, CameraPositionSearchWaitTime.DEFAULT, 6000L, 6000L, new HashMap());
    }

    public C1253450ic8(boolean z, int i, long j, long j2, Map<String, C1254870ieQ> map) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = map;
    }
}
