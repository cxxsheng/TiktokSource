package X;

import Y.ASListenerS14S0100000_23;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLoadMoreOptSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPrePrequestAfterSlideExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984560bcR extends AbstractC982700bZR {
    public final C934270aJK j;
    public final C984950bd4 k;

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onDestroy() {
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null) {
            c2Feed.LJJ(this.k);
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        C2Feed c2Feed = this.a.LJIILJJIL;
        if (c2Feed != null) {
            c2Feed.LIZIZ(this.k);
        }
        C2Feed c2Feed2 = this.a.LJIILJJIL;
        if (c2Feed2 != null) {
            c2Feed2.LIZIZ(new ASListenerS14S0100000_23(this, 17));
        }
        C2Feed c2Feed3 = this.a.LJIILJJIL;
        if (c2Feed3 != null) {
            c2Feed3.LJJI(new ILoadListener() { // from class: X.0bck
                @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                public final void onRefresh() {
                }

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                public final void onLoadMoreFooterShow() {
                    ILoadListener.DefaultImpls.onLoadMoreFooterShow(this);
                }

                @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
                public final void onLoadMore() {
                    if (((Boolean) NearbyC2FeedPrePrequestAfterSlideExp.LIZ.getValue()).booleanValue()) {
                        C984560bcR c984560bcR = this.LIZ;
                        if (!c984560bcR.k.b && c984560bcR.c.size() >= 4) {
                            C2Feed c2Feed4 = this.LIZ.a.LJIILJJIL;
                            if (c2Feed4 != null) {
                                c2Feed4.LJIIIZ();
                                return;
                            }
                            return;
                        }
                        this.LIZ.LJJLIIIJILLIZJL();
                        return;
                    }
                    this.LIZ.LJJLIIIJILLIZJL();
                }
            }, C2Feed.LoadMoreOrRefresh.LoadMore, !((Boolean) NearbyC2FeedLoadMoreOptSetting.LIZ.getValue()).booleanValue(), false);
        }
    }

    public final void LJJLIIIJILLIZJL() {
        C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.LOAD_MORE, null, null, Integer.valueOf(this.a.LJI), null, false, null, 0, 492), this.f.getPageType());
        if (NearbyC2FeedSlowMethodExp.LIZ()) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bdO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLIIIJJI();
                }
            });
        } else {
            LJJLIIIJJI();
        }
    }

    public final void LJJLIIIJJI() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-nearby_fullscreen_loadmore_trytolocate_getcache_first", "");
        try {
            SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-nearby_fullscreen_loadmore_trytolocate_getcache_first"), null);
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C984560bcR(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new C934270aJK();
        this.k = new C984950bd4();
    }
}
