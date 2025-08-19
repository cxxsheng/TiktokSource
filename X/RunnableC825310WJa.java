package X;

import com.bytedance.bdturing.livedetect.TuringLiveDetectGuideActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0WJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC825310WJa implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TuringLiveDetectGuideActivity a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.k.setVisibility(0);
        TimonTransmit.android_view_View_postDelayed(this.a.k, new Runnable() { // from class: X.0WJb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.k.setVisibility(8);
            }
        }, 2000L);
    }

    public RunnableC825310WJa(TuringLiveDetectGuideActivity turingLiveDetectGuideActivity) {
        this.a = turingLiveDetectGuideActivity;
    }
}
