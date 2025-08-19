package X;

import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.detailfeed.hotspot.feed.TeenHotSpotTextSwitcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;

/* renamed from: X.0kBP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1313760kBP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TeenHotSpotTextSwitcher a;

    public RunnableC1313760kBP(TeenHotSpotTextSwitcher teenHotSpotTextSwitcher) {
        this.a = teenHotSpotTextSwitcher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        String title;
        if (this.a.getMList().size() != 0 && (lifecycle = this.a.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            TeenHotSpotTextSwitcher teenHotSpotTextSwitcher = this.a;
            if (!teenHotSpotTextSwitcher.i) {
                int mCursor = teenHotSpotTextSwitcher.getMCursor();
                this.a.setMCursor(mCursor + 1);
                teenHotSpotTextSwitcher.setIndex(mCursor % this.a.getMList().size());
                TeenHotSpotTextSwitcher teenHotSpotTextSwitcher2 = this.a;
                teenHotSpotTextSwitcher2.setCurrentItem(teenHotSpotTextSwitcher2.getMList().get(this.a.getIndex()));
                TeenHotSpotTextSwitcher teenHotSpotTextSwitcher3 = this.a;
                TeenHotSpot currentItem = teenHotSpotTextSwitcher3.getCurrentItem();
                if (currentItem != null) {
                    title = currentItem.getTitle();
                } else {
                    title = null;
                }
                teenHotSpotTextSwitcher3.setText(title);
                TeenHotSpot currentItem2 = this.a.getCurrentItem();
                if (currentItem2 != null) {
                    Iterator<InterfaceC1306260jzJ> it = this.a.c.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(currentItem2);
                    }
                }
            }
        }
    }
}
