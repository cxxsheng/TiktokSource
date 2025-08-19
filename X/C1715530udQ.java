package X;

import com.bytedance.ies.im.core.client.MessageModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715530udQ {
    public final Conversation LIZ;
    public final List<InterfaceC1715540udR<Object>> LIZIZ;
    public final InterfaceC1715510udO LIZJ;
    public MessageModelImpl LIZLLL;
    public Integer LJ;
    public final AtomicBoolean LJFF;
    public final ConcurrentHashMap<String, Object> LJI;
    public final List<Message> LJII;
    public final ConcurrentHashMap<String, AtomicBoolean> LJIIIIZZ;

    public final void LIZIZ() {
        LIZ();
        this.LJI.clear();
        if (this.LJFF.compareAndSet(false, true)) {
            ((ArrayList) this.LJII).clear();
        }
    }

    public final void LIZ() {
        this.LIZLLL = null;
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1715540udR interfaceC1715540udR = (InterfaceC1715540udR) it.next();
            if (interfaceC1715540udR.LIZLLL(this.LIZ, this.LJI.get(interfaceC1715540udR.name()))) {
                this.LJI.remove(interfaceC1715540udR.name());
            }
        }
    }

    public C1715530udQ(Conversation conversation, List action, C1715590udW messageModelPreLoadWatcher) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(messageModelPreLoadWatcher, "messageModelPreLoadWatcher");
        this.LIZ = conversation;
        this.LIZIZ = action;
        this.LIZJ = messageModelPreLoadWatcher;
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new ConcurrentHashMap<>();
        this.LJII = new ArrayList();
        ConcurrentHashMap<String, AtomicBoolean> concurrentHashMap = new ConcurrentHashMap<>();
        Iterator it = action.iterator();
        while (it.hasNext()) {
            concurrentHashMap.put(((InterfaceC1715540udR) it.next()).name(), new AtomicBoolean(false));
        }
        this.LJIIIIZZ = concurrentHashMap;
    }

    public final void LIZJ(InterfaceC1715540udR<Object> interfaceC1715540udR, List<Message> list, PreloadScene preloadScene) {
        AtomicBoolean atomicBoolean = this.LJIIIIZZ.get(interfaceC1715540udR.name());
        if (atomicBoolean == null) {
            return;
        }
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                Object obj = this.LJI.get(interfaceC1715540udR.name());
                if (!interfaceC1715540udR.LIZ(this.LIZ, list, obj, preloadScene)) {
                    return;
                }
                this.LJI.put(interfaceC1715540udR.name(), interfaceC1715540udR.LIZJ(this.LIZ, list, obj, preloadScene));
                return;
            } finally {
                atomicBoolean.set(false);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload conflict ");
        sb.append(interfaceC1715540udR.name());
        IMLog.i(StringBuilderCache.release(sb));
    }
}
