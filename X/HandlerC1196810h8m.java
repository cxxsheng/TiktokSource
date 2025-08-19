package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class HandlerC1196810h8m extends TransmitHandler {
    public boolean r;
    public final List<Runnable> s;

    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public final void dispatchMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1196810h8m(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.r = true;
        this.s = new ArrayList();
    }

    public final void LJI(Message msg) {
        List<Runnable> list;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.dispatchMessage(msg);
        synchronized (this) {
            Runnable runnable = (Runnable) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(this.s);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchMessage ");
            sb.append(System.identityHashCode(msg.getCallback()));
            sb.append(", removedTask: ");
            sb.append(System.identityHashCode(runnable));
            CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb));
            if (!((ArrayList) this.s).isEmpty()) {
                list = CollectionsKt___CollectionsKt.toList(this.s);
                ((ArrayList) this.s).clear();
            } else {
                list = null;
            }
        }
        if (list != null) {
            for (Runnable runnable2 : list) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("prune pending task ");
                sb2.append(System.identityHashCode(runnable2));
                CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb2));
                runnable2.run();
            }
        }
    }
}
