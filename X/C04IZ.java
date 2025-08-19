package X;

import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.MultiSceneInnerDrawPreloadConfig;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.04IZ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04IZ implements C04KW {
    public C908910ZeQ a;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.C04KW
    public final void ui1(C1116504Ie c1116504Ie) {
        C908910ZeQ c908910ZeQ = this.a;
        if (c908910ZeQ != null) {
            c908910ZeQ.LIZIZ();
            C908910ZeQ c908910ZeQ2 = this.a;
            c908910ZeQ2.f = 0;
            c908910ZeQ2.i.resetSeiTime();
            c1116504Ie.LIZJ.setPreloadManager(null);
        }
    }

    @Override // X.C04KW
    public final void Aw0(C1116504Ie c1116504Ie, C1116204Ib c1116204Ib) {
        if (MultiSceneInnerDrawPreloadConfig.INSTANCE.isInnerDrawPreload()) {
            Bundle bundle = c1116204Ib.LIZLLL;
            if (c1116504Ie.LIZJ != null && bundle != null && !bundle.containsKey("feed_live_view_stub")) {
                c1116504Ie.LIZJ.setPreloadManager(this.a);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[layoutLoad] set pre load manager to player widget ");
                sb.append(this.a);
                ALogger.d("InteractPreloadService", StringBuilderCache.release(sb));
            }
        }
    }
}
