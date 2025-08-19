package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jT7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286300jT7 extends AbstractC1286280jT5 {
    public final /* synthetic */ C1286270jT4 LIZ;

    public C1286300jT7(C1286270jT4 c1286270jT4) {
        this.LIZ = c1286270jT4;
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onGCStart(int i, int i2, int i3) {
        if (C1286270jT4.LJIIJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onGCStart, tid = ");
            sb.append(i);
            sb.append(", type = ");
            sb.append(i2);
            sb.append(", cause = ");
            sb.append(i3);
            ALogger.d("LiveGcMonitorImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onWaitGc(int i, int i2, int i3) {
        if (C1286270jT4.LJIIJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onWaitGc, waitTid = ");
            sb.append(i);
            sb.append(", gcTid = ");
            sb.append(i2);
            sb.append(", cause = ");
            sb.append(i3);
            ALogger.d("LiveGcMonitorImpl", StringBuilderCache.release(sb));
        }
        C1286270jT4 c1286270jT4 = this.LIZ;
        synchronized (c1286270jT4) {
            c1286270jT4.LJ = System.currentTimeMillis();
        }
    }
}
