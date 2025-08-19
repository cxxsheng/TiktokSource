package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.overscroll.IOverScrollDecor;
import com.bytedance.android.livesdk.overscroll.view.OverScrollFooterView;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.feed.ILiveRoomPersonalizedBackup;
import com.bytedance.android.livesdkapi.feed.ILoadMore;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0AeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271750AeA implements ILoadMore.ILoadMoreCallback {
    public final /* synthetic */ IOverScrollDecor LIZ;
    public final /* synthetic */ C271670Ae2 LIZIZ;
    public final /* synthetic */ C1161304Zk LIZJ;

    @Override // com.bytedance.android.livesdkapi.feed.ILoadMore.ILoadMoreCallback
    public final void onError(Throwable th, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySetupOverScrollLoadMoreCallback onError, hasMore = ");
        sb.append(z);
        ALogger.i("LiveRoomInnerExtUtil", StringBuilderCache.release(sb));
        IOverScrollDecor iOverScrollDecor = this.LIZ;
        if (iOverScrollDecor != null && (iOverScrollDecor.getFooterView() instanceof OverScrollFooterView)) {
            this.LIZ.setLoadingEnable(z);
            if (!this.LIZ.getLoading()) {
                return;
            } else {
                this.LIZ.setLoading(false);
            }
        }
        this.LIZIZ.LJIIJJI = 2;
    }

    public C271750AeA(C271670Ae2 c271670Ae2, IOverScrollDecor iOverScrollDecor, C1161304Zk c1161304Zk) {
        this.LIZ = iOverScrollDecor;
        this.LIZIZ = c271670Ae2;
        this.LIZJ = c1161304Zk;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILoadMore.ILoadMoreCallback
    public final void LIZ(int i, boolean z, boolean z2) {
        C271670Ae2 c271670Ae2;
        LiveVerticalViewPager liveVerticalViewPager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySetupOverScrollLoadMoreCallback onSuccess size = ");
        sb.append(i);
        sb.append("， hasMore = ");
        sb.append(z);
        ALogger.i("LiveRoomInnerExtUtil", StringBuilderCache.release(sb));
        if (i > 0 && !z2) {
            this.LIZIZ.LJJII.LIZ();
            this.LIZIZ.LJJII.LIZ().LIZLLL();
        }
        IOverScrollDecor iOverScrollDecor = this.LIZ;
        if (iOverScrollDecor != null && (iOverScrollDecor.getFooterView() instanceof OverScrollFooterView)) {
            this.LIZ.setLoadingEnable(z);
            if (!this.LIZ.getLoading()) {
                return;
            }
            if (this.LIZ.getAutoSlide() && C272560AfT.LIZ()) {
                C271670Ae2 c271670Ae22 = this.LIZIZ;
                if ((C272560AfT.LIZ.LIZIZ() != 1 || !C272560AfT.LIZIZ.LJ() || c271670Ae22.LJJ == 0) && C271570Ads.LIZ(this.LIZIZ, this.LIZJ)) {
                    C1161304Zk c1161304Zk = this.LIZJ;
                    if (C272560AfT.LIZIZ(c1161304Zk.LJ, c1161304Zk.LJFF, false) && (liveVerticalViewPager = (c271670Ae2 = this.LIZIZ).LJ) != null && c271670Ae2.LJII != null) {
                        final int currentItem = liveVerticalViewPager.getCurrentItem();
                        TimonTransmit.android_view_View_post(this.LIZIZ.LJ, new Runnable() { // from class: X.0AeL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C271670Ae2 c271670Ae23 = this.b.LIZIZ;
                                LiveVerticalViewPager liveVerticalViewPager2 = c271670Ae23.LJ;
                                if (liveVerticalViewPager2 != null && c271670Ae23.LJII != null && liveVerticalViewPager2.getCurrentItem() == currentItem) {
                                    int count = this.b.LIZIZ.LJII.getCount();
                                    int i2 = currentItem;
                                    int i3 = i2 + 1;
                                    if (count > i3 && !this.b.LIZIZ.LJIJJ.LIZJ(i2, i3)) {
                                        C272800Afr value = C273080AgJ.LIZ.getValue();
                                        if (value.LIZLLL()) {
                                            int iLIZJ = value.LIZJ();
                                            boolean zLIZIZ = value.LIZIZ();
                                            boolean zLJ = value.LJ();
                                            int i4 = currentItem;
                                            if (i4 == 0 && !zLIZIZ) {
                                                if (zLJ) {
                                                    ToastUtil.bottomToastBySdk("已完成加载,下滑切换直播间。", 1000);
                                                }
                                            } else if (iLIZJ > 0) {
                                                LiveVerticalViewPager liveVerticalViewPager3 = this.b.LIZIZ.LJ;
                                                liveVerticalViewPager3.M = false;
                                                liveVerticalViewPager3.p4 = iLIZJ;
                                                liveVerticalViewPager3.LJJIII(i4 + 1, true, false, 0);
                                                liveVerticalViewPager3.p4 = 0;
                                            } else {
                                                this.b.LIZIZ.LJ.LJJII(i4 + 1, true);
                                            }
                                        } else {
                                            this.b.LIZIZ.LJ.LJJII(currentItem + 1, true);
                                        }
                                        InterfaceC272740Afl interfaceC272740Afl = this.b.LIZIZ.LIZJ;
                                        if ((interfaceC272740Afl instanceof ILiveRoomPersonalizedBackup) && ((ILiveRoomPersonalizedBackup) interfaceC272740Afl).getPersonalizedContext() != null) {
                                            ((ILiveRoomPersonalizedBackup) this.b.LIZIZ.LIZJ).getPersonalizedContext().onItemShow(currentItem + 1);
                                        }
                                        ALogger.i("LiveRoomInnerExtUtil", "auto slide by request");
                                    }
                                }
                            }
                        });
                    }
                }
            }
            this.LIZ.setLoading(false);
        }
        this.LIZIZ.LJIIJJI = 0;
    }
}
