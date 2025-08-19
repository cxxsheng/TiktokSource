package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesListFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2340121GcB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ GoodsShelvesListFragment b;

    public RunnableC2340121GcB(boolean z, GoodsShelvesListFragment goodsShelvesListFragment) {
        this.a = z;
        this.b = goodsShelvesListFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a && this.b.n) {
            return;
        }
        HostServiceUtilsKt.LJJLIIIJ().LIZ("life_live_shelf_detail_api_preload");
        if (this.a) {
            this.b.n = true;
        }
    }
}
