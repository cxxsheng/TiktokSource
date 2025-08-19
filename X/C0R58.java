package X;

import androidx.core.util.Pools;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import java.util.List;

/* renamed from: X.0R58, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R58 extends C0R5M {
    public static final Pools.SimplePool<C0R58> LIZLLL = new Pools.SimplePool<>(1);
    public List<TimeSpeedModelExtension> LIZ;
    public long LIZIZ;
    public boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordingProgressUpdateEvent{timeSpeedModels=");
        sb.append(this.LIZ);
        sb.append(", elapsedTimeInMicros=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static C0R58 LIZ(long j, List list, boolean z) {
        C0R58 c0r58Acquire = LIZLLL.acquire();
        if (c0r58Acquire == null) {
            c0r58Acquire = new C0R58();
        }
        c0r58Acquire.LIZ = list;
        c0r58Acquire.LIZIZ = j;
        c0r58Acquire.LIZJ = z;
        return c0r58Acquire;
    }
}
