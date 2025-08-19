package X;

import android.os.MessageQueue;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.lynx.tasm.base.TraceEvent;

/* renamed from: X.0pj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526840pj5 implements MessageQueue.IdleHandler {
    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        TraceEvent.beginSection("GlobalPropsIdleHandler:queueIdle");
        try {
            GlobalPropsHelper.INSTANCE.getClass();
            GlobalPropsHelper.LJIILL();
            TraceEvent.endSection("GlobalPropsIdleHandler:queueIdle");
            return false;
        } catch (Throwable th) {
            TraceEvent.endSection("GlobalPropsIdleHandler:queueIdle");
            throw th;
        }
    }
}
