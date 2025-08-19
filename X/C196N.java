package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.196N, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C196N implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C196I a;

    public C196N(C196I c196i) {
        this.a = c196i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C21426618mT.LIZ("NativeButton", "执行延时算色逻辑");
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(this.a.LJIILLIIL, AdFeedComponentEnum.MANNOR_NATIVE_BUTTON, 4, null);
        if (!this.a.LJIIL()) {
            C196I c196i = this.a;
            c196i.LJIIZILJ(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(c196i.LJIILLIIL)), 300);
            this.a.LJI = true;
            InteractivePlayableServiceImpl.LJI().LIZIZ(this.a.LJIILLIIL, true);
        }
    }
}
