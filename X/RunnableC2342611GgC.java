package X;

import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2342611GgC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ GoodsShelvesPagingFragment b;

    public RunnableC2342611GgC(boolean z, GoodsShelvesPagingFragment goodsShelvesPagingFragment) {
        this.a = z;
        this.b = goodsShelvesPagingFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a && this.b.f11044m) {
            return;
        }
        C2238841CdD.LIZ(new C20300514Oq("life_live_shelf_detail_api_preload"));
        if (this.a) {
            this.b.f11044m = true;
        }
    }
}
