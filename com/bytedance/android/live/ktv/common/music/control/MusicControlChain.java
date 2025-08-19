package com.bytedance.android.live.ktv.common.music.control;

import X.C652010Pb2;
import X.InterfaceC652430Pbi;
import X.InterfaceC652440Pbj;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MusicControlChain {
    public final InterfaceC652430Pbi LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public final CopyOnWriteArrayList<IMusicControlNode> LIZJ() {
        return (CopyOnWriteArrayList) this.LIZJ.getValue();
    }

    public final CopyOnWriteArrayList<IMusicControlNode> LIZLLL() {
        return (CopyOnWriteArrayList) this.LIZIZ.getValue();
    }

    public final void LIZIZ(BaseMusicControlNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        LIZLLL().add(node);
        LJ("addNode");
    }

    public final void LJFF(IMusicControlNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        LIZJ().remove(node);
        LJ("removeNode");
    }

    public MusicControlChain(InterfaceC652430Pbi callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(MusicControlChain$waitingList$2.INSTANCE);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(MusicControlChain$runningList$2.INSTANCE);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(MusicControlChain$interceptors$2.INSTANCE);
    }

    public final void LJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicControlChain#loop, source: ");
        sb.append(source);
        sb.append(", waitingList size: ");
        sb.append(LIZLLL().size());
        sb.append(",running size:");
        sb.append(LIZJ().size());
        C652010Pb2.LIZ(StringBuilderCache.release(sb));
        if (LIZLLL().isEmpty()) {
            return;
        }
        Iterator<IMusicControlNode> it = LIZLLL().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IMusicControlNode next = it.next();
            InterfaceC652440Pbj interfaceC652440Pbj = (InterfaceC652440Pbj) ((Map) this.LIZLLL.getValue()).get(next.getType());
            if (interfaceC652440Pbj != null) {
                Intrinsics.checkNotNull(next);
                if (!interfaceC652440Pbj.LIZ(next, LIZLLL(), LIZJ())) {
                    LIZLLL().remove(next);
                    LIZJ().add(next);
                    next.LIZIZ(this.LIZ);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept node, ");
            sb2.append(source);
            C652010Pb2.LIZ(StringBuilderCache.release(sb2));
        }
    }

    public final void LIZ(IMusicControlNode.OperationType type, InterfaceC652440Pbj interceptor) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((Map) this.LIZLLL.getValue()).put(type, interceptor);
    }
}
