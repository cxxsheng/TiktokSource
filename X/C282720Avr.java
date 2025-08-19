package X;

import com.bytedance.android.livesdk.chatroom.distribution.preload.PreloadModelState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Avr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282720Avr {
    public final C282550Ava LIZ;
    public final int LIZIZ;
    public final LinkedHashMap<String, C282710Avq> LIZJ;

    public final void LIZ() {
        C282830Aw2.LIZ("PreloadTaskManager executeAllPreloadTask");
        Collection<C282710Avq> collectionValues = this.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C282710Avq) it.next()).LIZIZ();
        }
    }

    public final void LIZJ() {
        C282830Aw2.LIZ("PreloadTaskManager executeRemoveContainerTask");
        Iterator<C282710Avq> it = this.LIZJ.values().iterator();
        while (it.hasNext()) {
            C282710Avq next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C282710Avq c282710Avq = next;
            if (c282710Avq.LIZJ != null && c282710Avq.LJFF == PreloadModelState.PENDING_REMOVE) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VirtualContainerPreloadModel invokeRemovePreloadContainerTask , uniqueKey: ");
                sb.append(c282710Avq.LIZ);
                C282830Aw2.LIZ(StringBuilderCache.release(sb));
                RunnableC282800Avz runnableC282800Avz = c282710Avq.LIZJ;
                if (runnableC282800Avz != null) {
                    runnableC282800Avz.run();
                }
                it.remove();
            }
        }
    }

    public C282720Avr(C282550Ava initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = 3;
        this.LIZJ = new LinkedHashMap<>();
    }

    public final void LIZIZ(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadTaskManager executePreloadTask, uniqueKey:");
        sb.append(uniqueKey);
        C282830Aw2.LIZ(StringBuilderCache.release(sb));
        C282710Avq c282710Avq = this.LIZJ.get(uniqueKey);
        if (c282710Avq != null) {
            c282710Avq.LIZIZ();
        }
    }
}
