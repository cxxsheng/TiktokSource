package X;

import com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl;
import com.ss.android.ugc.aweme.search.voice.constant.TouchModeEnum;
import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0gWA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1172870gWA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC1172890gWC a;

    public RunnableC1172870gWA(AbstractC1172890gWC abstractC1172890gWC) {
        this.a = abstractC1172890gWC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIIJJI().el1(TouchModeEnum.PRESS);
        C1172920gWF.LIZ(this.a.LJIIJJI().x, VosSignalEnum.CLICK_ENTRANCE);
        ((VosComponentImpl) this.a.LIZ).LJJ(null, false);
    }
}
