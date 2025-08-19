package X;

import com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver;
import com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC986950bgI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ItemVisibleObserver a;

    public RunnableC986950bgI(ItemVisibleObserver itemVisibleObserver) {
        this.a = itemVisibleObserver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OtherEventObserver otherEventObserver;
        ItemVisibleObserver itemVisibleObserver = this.a;
        if (itemVisibleObserver.LJI && (otherEventObserver = itemVisibleObserver.LIZLLL) != null) {
            otherEventObserver.LIZ(ItemVisibleObserver.VisibleReason.DATA_CHANGED);
        }
    }
}
