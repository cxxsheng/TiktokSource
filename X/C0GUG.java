package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueCountMax;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GUG, reason: invalid class name */
/* loaded from: classes2.dex */
public class C0GUG {
    public final C0GUH LIZ;
    public final Lazy LIZIZ;

    public C0GUG() {
        AICreationQueueCountMax config = AICreationQueueCountMax.LIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 21));
    }

    public final boolean LIZ() {
        boolean z;
        if (!this.LIZ.getEnable()) {
            return true;
        }
        long j = 60;
        if ((((System.currentTimeMillis() - ((Keva) this.LIZIZ.getValue()).getLong("queue_timestamp_first", 0L)) / 1000) / j) / j >= this.LIZ.getExpireTime()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((Keva) this.LIZIZ.getValue()).storeInt("queue_count", 0);
            if (this.LIZ.getMaxCount() > 0) {
                return true;
            }
            return false;
        }
        if (((Keva) this.LIZIZ.getValue()).getInt("queue_count", 0) < this.LIZ.getMaxCount()) {
            return true;
        }
        return false;
    }
}
