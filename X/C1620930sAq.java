package X;

import com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620930sAq {
    public final LivePerfBizType LIZ;
    public final LivePerfBizLevel LIZIZ;
    public boolean LIZJ;
    public C1621110sB8 LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicPerfInfo(type=");
        sb.append(this.LIZ.name());
        sb.append(", level=");
        sb.append(this.LIZIZ.getLevel());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1620930sAq(LivePerfBizType type, LivePerfBizLevel level) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(level, "level");
        this.LIZ = type;
        this.LIZIZ = level;
    }
}
