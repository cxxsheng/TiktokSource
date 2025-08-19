package X;

import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2287041EXb implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LiveVerticalViewPager a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setScrollState(0);
        LiveVerticalViewPager liveVerticalViewPager = this.a;
        liveVerticalViewPager.C2 = true;
        if (liveVerticalViewPager.l4) {
            liveVerticalViewPager.k4 = true;
            liveVerticalViewPager.b4 = true;
            GlobalHandler.LIZLLL(new Runnable() { // from class: X.1EXm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.LJIJJ();
                    this.a.a.k4 = false;
                }
            });
            return;
        }
        liveVerticalViewPager.LJIJJ();
    }

    public RunnableC2287041EXb(LiveVerticalViewPager liveVerticalViewPager) {
        this.a = liveVerticalViewPager;
    }
}
