package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1326940kWf implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1326950kWg a;

    public RunnableC1326940kWf(C1326950kWg c1326950kWg) {
        this.a = c1326950kWg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1326890kWa c1326890kWa = this.a.f;
        Iterator<AbstractC1326900kWb> it = c1326890kWa.d.iterator();
        while (it.hasNext()) {
            it.next().pausePlay();
        }
        C1327020kWn c1327020kWn = c1326890kWa.a;
        if (!CollectionUtils.isEmpty(c1327020kWn.LJFF)) {
            Iterator<AbstractC1326990kWk> it2 = c1327020kWn.LJFF.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                AbstractC1326990kWk next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                AbstractC1326990kWk abstractC1326990kWk = next;
                if (abstractC1326990kWk.LIZ == 1) {
                    abstractC1326990kWk.LJFF(0);
                }
            }
        }
    }
}
