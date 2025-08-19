package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetComponent;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.14Sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20310214Sj implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SwitchNetComponent a;

    public RunnableC20310214Sj(SwitchNetComponent switchNetComponent) {
        this.a = switchNetComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.o = SystemClock.uptimeMillis();
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInnerPushService().LJJIZ();
        Lazy<InterfaceC19892912lg> lazy = SwitchNetTask.c;
        SwitchNetTask.e = false;
    }
}
