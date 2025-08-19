package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.utils.MemoriesTimer;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m54, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386710m54 {
    public final String LIZ;
    public final boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final Map<String, Object> LJ;

    public final long LIZ() {
        Map<String, C1386710m54> map;
        if (this.LIZLLL != 0) {
            LIZIZ();
        }
        long j = this.LIZJ;
        this.LIZJ = 0L;
        if (this.LIZIZ) {
            map = MemoriesTimer.LIZ;
        } else {
            map = MemoriesTimer.LIZIZ;
        }
        map.remove(this.LIZ);
        return j;
    }

    public final void LIZJ() {
        this.LIZLLL = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timer. record  id = ");
        sb.append(this.LIZ);
        sb.append(", isLifecycle = ");
        sb.append(this.LIZIZ);
        sb.append(", timestamp = ");
        sb.append(this.LIZLLL);
        sb.append(", time = ");
        sb.append(this.LIZJ);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    public final void LIZIZ() {
        this.LIZJ += System.currentTimeMillis() - this.LIZLLL;
        this.LIZLLL = 0L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timer. pause   id = ");
        sb.append(this.LIZ);
        sb.append(", isLifecycle = ");
        sb.append(this.LIZIZ);
        sb.append(", timestamp = ");
        sb.append(this.LIZLLL);
        sb.append(", time = ");
        sb.append(this.LIZJ);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    public C1386710m54(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = z;
        this.LJ = MapsKt__MapsKt.emptyMap();
    }
}
