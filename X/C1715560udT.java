package X;

import Y.ACallableS63S0300000_34;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.ActionMultiThreadMode;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715560udT {
    public final Conversation LIZ;
    public final List<AbstractC1715550udS<Object>> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final ConcurrentHashMap<String, AtomicBoolean> LIZLLL;

    public final void LIZ() {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            AbstractC1715550udS abstractC1715550udS = (AbstractC1715550udS) it.next();
            Object obj = ((LinkedHashMap) this.LIZJ).get(abstractC1715550udS.LIZIZ());
            Conversation conversation = this.LIZ;
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            abstractC1715550udS.LIZ.remove(conversation.getConversationId());
            if (abstractC1715550udS.LIZ(conversation, obj)) {
                this.LIZJ.remove(abstractC1715550udS.LIZIZ());
            }
        }
    }

    public final void LIZIZ(PreloadScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        for (AbstractC1715550udS<Object> abstractC1715550udS : this.LIZIZ) {
            if (abstractC1715550udS.LJ(scene) == ActionMultiThreadMode.MULTI) {
                ImTask.callInBackground("ConversationPreloader_preload", new ACallableS63S0300000_34(this, abstractC1715550udS, scene, 2));
            } else {
                LIZJ(abstractC1715550udS, scene);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1715560udT(Conversation conversation, List<? extends AbstractC1715550udS<Object>> action) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = conversation;
        this.LIZIZ = action;
        this.LIZJ = new LinkedHashMap();
        ConcurrentHashMap<String, AtomicBoolean> concurrentHashMap = new ConcurrentHashMap<>();
        Iterator it = action.iterator();
        while (it.hasNext()) {
            concurrentHashMap.put(((AbstractC1715550udS) it.next()).LIZIZ(), new AtomicBoolean(false));
        }
        this.LIZLLL = concurrentHashMap;
    }

    public final void LIZJ(AbstractC1715550udS<Object> abstractC1715550udS, PreloadScene scene) {
        AtomicBoolean atomicBoolean = this.LIZLLL.get(abstractC1715550udS.LIZIZ());
        if (atomicBoolean == null) {
            return;
        }
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                Object obj = ((LinkedHashMap) this.LIZJ).get(abstractC1715550udS.LIZIZ());
                Conversation conversation = this.LIZ;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (abstractC1715550udS.LIZ.contains(conversation.getConversationId())) {
                    IMLog2.LIZ(IMModuleTag.PRELOAD, "preload resolve skipped", null);
                } else {
                    IMLog2.LIZ(IMModuleTag.PRELOAD, "preload resolve start", null);
                    if (abstractC1715550udS.LIZLLL(conversation, obj, scene)) {
                        Conversation conversation2 = this.LIZ;
                        Intrinsics.checkNotNullParameter(conversation2, "conversation");
                        Object objLIZJ = abstractC1715550udS.LIZJ(conversation2, obj, scene);
                        abstractC1715550udS.LIZ.add(conversation2.getConversationId());
                        this.LIZJ.put(abstractC1715550udS.LIZIZ(), objLIZJ);
                        return;
                    }
                }
                return;
            } finally {
                atomicBoolean.set(false);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload conflict ");
        sb.append(abstractC1715550udS.LIZIZ());
        IMLog.i(StringBuilderCache.release(sb));
    }
}
