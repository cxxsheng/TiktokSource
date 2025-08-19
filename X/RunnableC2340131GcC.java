package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2340131GcC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ GoodsShelvesPagingFragment b;

    public RunnableC2340131GcC(boolean z, GoodsShelvesPagingFragment goodsShelvesPagingFragment) {
        this.a = z;
        this.b = goodsShelvesPagingFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a && this.b.f8008m) {
            return;
        }
        HostServiceUtilsKt.LJJLIIIJ().LIZ("life_live_shelf_detail_api_preload");
        if (this.a) {
            this.b.f8008m = true;
        }
    }
}
