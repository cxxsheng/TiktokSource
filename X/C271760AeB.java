package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.overscroll.VerticalOverScrollBounceEffectDecorator;
import com.bytedance.android.livesdk.overscroll.view.OverScrollFooterView;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.feed.ILiveRoomPersonalizedBackup;
import com.bytedance.android.livesdkapi.feed.ILoadMore;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0AeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271760AeB implements ILoadMore.ILoadMoreCallback {
    public final /* synthetic */ C271440Adf LIZ;

    public C271760AeB(C271440Adf c271440Adf) {
        this.LIZ = c271440Adf;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILoadMore.ILoadMoreCallback
    public final void onError(Throwable th, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySetupOverScrollLoadMoreCallback onError, hasMore = ");
        sb.append(z);
        ALogger.i("LiveRoomInnerExtUtil", StringBuilderCache.release(sb));
        VerticalOverScrollBounceEffectDecorator verticalOverScrollBounceEffectDecorator = this.LIZ.l4;
        if (verticalOverScrollBounceEffectDecorator != null && (verticalOverScrollBounceEffectDecorator.getFooterView() instanceof OverScrollFooterView)) {
            this.LIZ.l4.setLoadingEnable(z);
            if (!this.LIZ.l4.getLoading()) {
                return;
            } else {
                this.LIZ.l4.setLoading(false);
            }
        }
        this.LIZ.V0 = 2;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILoadMore.ILoadMoreCallback
    public final void LIZ(int i, boolean z, boolean z2) {
        C271440Adf c271440Adf;
        LiveVerticalViewPager liveVerticalViewPager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySetupOverScrollLoadMoreCallback onSuccess size = ");
        sb.append(i);
        sb.append("， hasMore = ");
        sb.append(z);
        ALogger.i("LiveRoomInnerExtUtil", StringBuilderCache.release(sb));
        if (i > 0 && !z2) {
            this.LIZ.Q4.LIZ().LIZLLL();
        }
        VerticalOverScrollBounceEffectDecorator verticalOverScrollBounceEffectDecorator = this.LIZ.l4;
        if (verticalOverScrollBounceEffectDecorator != null && (verticalOverScrollBounceEffectDecorator.getFooterView() instanceof OverScrollFooterView)) {
            this.LIZ.l4.setLoadingEnable(z);
            if (!this.LIZ.l4.getLoading()) {
                return;
            }
            if (this.LIZ.l4.getAutoSlide() && C272560AfT.LIZ()) {
                C271440Adf c271440Adf2 = this.LIZ;
                c271440Adf2.getClass();
                if ((C272560AfT.LIZ.LIZIZ() != 1 || !C272560AfT.LIZIZ.LJ() || c271440Adf2.S4 == 0) && this.LIZ.zV()) {
                    C271440Adf c271440Adf3 = this.LIZ;
                    if (C272560AfT.LIZIZ(c271440Adf3.P0, c271440Adf3.L0, c271440Adf3.r) && (liveVerticalViewPager = (c271440Adf = this.LIZ).v2) != null && c271440Adf.V2 != null) {
                        final int currentItem = liveVerticalViewPager.getCurrentItem();
                        TimonTransmit.android_view_View_post(this.LIZ.v2, new Runnable() { // from class: X.0AeU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C271440Adf c271440Adf4 = this.b.LIZ;
                                LiveVerticalViewPager liveVerticalViewPager2 = c271440Adf4.v2;
                                if (liveVerticalViewPager2 != null && c271440Adf4.V2 != null && liveVerticalViewPager2.getCurrentItem() == currentItem) {
                                    int count = this.b.LIZ.V2.getCount();
                                    int i2 = currentItem;
                                    int i3 = i2 + 1;
                                    if (count > i3 && !this.b.LIZ.A.LIZJ(i2, i3)) {
                                        if (this.b.LIZ.N.LIZLLL()) {
                                            this.b.LIZ.yW(currentItem);
                                        } else {
                                            this.b.LIZ.v2.LJJII(currentItem + 1, true);
                                        }
                                        InterfaceC272740Afl interfaceC272740Afl = this.b.LIZ.P2;
                                        if ((interfaceC272740Afl instanceof ILiveRoomPersonalizedBackup) && ((ILiveRoomPersonalizedBackup) interfaceC272740Afl).getPersonalizedContext() != null) {
                                            ((ILiveRoomPersonalizedBackup) this.b.LIZ.P2).getPersonalizedContext().onItemShow(currentItem + 1);
                                        }
                                        ALogger.i("LiveRoomInnerExtUtil", "auto slide by request");
                                    }
                                }
                            }
                        });
                    }
                }
            }
            this.LIZ.l4.setLoading(false);
        }
        this.LIZ.V0 = 0;
    }
}
