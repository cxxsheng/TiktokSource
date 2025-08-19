package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tbf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676000tbf {
    public boolean LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public final boolean LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("??lyd 卡片停留时长 ");
        sb.append(this.LIZJ);
        C1682500tm9.LIZ(StringBuilderCache.release(sb));
        if (this.LIZJ <= 2000) {
            return true;
        }
        return false;
    }

    public C1676000tbf(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }
}
