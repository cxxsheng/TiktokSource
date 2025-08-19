package X;

import com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideStripesHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11Ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class RunnableC19509411Ej implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PublishGuideStripesHolder a;

    public RunnableC19509411Ej(PublishGuideStripesHolder publishGuideStripesHolder) {
        this.a = publishGuideStripesHolder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PublishGuideStripesHolder publishGuideStripesHolder = this.a;
        InterfaceC2262711Dac interfaceC2262711Dac = publishGuideStripesHolder.a;
        if (interfaceC2262711Dac != null) {
            interfaceC2262711Dac.onItemDeleted(publishGuideStripesHolder.j);
        }
    }
}
