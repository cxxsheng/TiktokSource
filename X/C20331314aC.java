package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.14aC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20331314aC {
    public final Deque<Runnable> LIZ = new LinkedList();
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final int LIZJ = CameraPositionSearchWaitTime.DEFAULT;

    public final void LIZ() {
        synchronized (this) {
            this.LIZIZ.set(true);
            while (((LinkedList) this.LIZ).size() > 0) {
                ((Runnable) ((LinkedList) this.LIZ).pop()).run();
            }
        }
    }

    public final void LIZIZ(Runnable runnable) {
        synchronized (this) {
            if (this.LIZIZ.get()) {
                runnable.run();
            } else if (((LinkedList) this.LIZ).size() < this.LIZJ) {
                ((LinkedList) this.LIZ).add(runnable);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("throw task ");
                sb.append(runnable);
                sb.append(", because there are too many tasks in queue");
                C20332614aP.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }
}
