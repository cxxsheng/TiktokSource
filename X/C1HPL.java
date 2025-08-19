package X;

import Y.ACListenerS37S0200000_24;
import Y.AObjectS186S0100000_51;
import android.app.Activity;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.productcard.Extra;
import com.ss.android.ugc.aweme.feed.model.productcard.ProductCard;
import com.ss.android.ugc.aweme.feed.model.productcard.ProductPrice;
import com.ss.android.ugc.aweme.feed.model.productcard.Tag;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.widget.price.PriceView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS52S0200100_49;
import kotlin.jvm.internal.ALambdaS70S0100100_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HPL, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HPL extends C818150VwQ implements ByteXGenericLifecycleObserver {
    public final InterfaceC1653220t0v a;
    public final Activity b;
    public FeedItemFragmentVM c;
    public VideoItemParams d;
    public C20073713Zk e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public String j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.h = true;
        T();
    }

    public final void T() {
        C20073713Zk c20073713Zk = this.e;
        if (c20073713Zk != null) {
            c20073713Zk.LJIJI(false);
        }
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        C1025120cfr c1025120cfr;
        Lifecycle lifecycle;
        super.unBindSafe();
        EventBusWrapper.unregister(this);
        C20073713Zk c20073713Zk = this.e;
        if (c20073713Zk != null) {
            c20073713Zk.stopPlay();
        }
        C20073713Zk c20073713Zk2 = this.e;
        if (c20073713Zk2 != null) {
            c20073713Zk2.release();
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (lifecycle = c1025120cfr.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V() {
        /*
            r6 = this;
            X.13Zk r0 = r6.e
            r5 = 0
            r4 = 1
            if (r0 == 0) goto Ld
            boolean r0 = r0.isPlaying()
            if (r0 != r4) goto Ld
            return
        Ld:
            boolean r0 = r6.f
            if (r0 == 0) goto La2
            java.lang.String r1 = r6.j
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r3 = "feed_product_card"
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.d
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.feed.model.productcard.ProductCard r0 = r0.productCard
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.feed.model.productcard.Extra r0 = r0.getExtra()
            if (r0 == 0) goto L76
            java.lang.String r0 = r0.getMusic()
        L35:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L78
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.d
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.productcard.ProductCard r0 = r0.productCard
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.productcard.Extra r0 = r0.getExtra()
            if (r0 == 0) goto L73
            java.lang.String r1 = r0.getMusic()
            if (r1 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r2 = new com.ss.android.ugc.aweme.feed.model.VideoUrlModel
            r2.<init>()
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
            r2.setUrlList(r0)
            r2.setUrlKey(r1)
            X.13Zk r1 = r6.e
            if (r1 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.Video r0 = new com.ss.android.ugc.aweme.feed.model.Video
            r0.<init>()
            r0.setPlayAddr(r2)
            r1.LJJ(r0, r4, r3)
        L73:
            r6.f = r5
        L75:
            return
        L76:
            r0 = 0
            goto L35
        L78:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.d
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.productcard.ProductCard r0 = r0.productCard
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.productcard.Extra r0 = r0.getExtra()
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r2 = r0.getVideo()
            if (r2 == 0) goto L73
            X.13Zk r1 = r6.e
            if (r1 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.Video r0 = new com.ss.android.ugc.aweme.feed.model.Video
            r0.<init>()
            r0.setPlayAddr(r2)
            r1.LJJ(r0, r4, r3)
            goto L73
        La2:
            X.13Zk r0 = r6.e
            if (r0 == 0) goto L75
            r0.resumePlay()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HPL.V():void");
    }

    public final boolean U(String str) {
        String aid;
        Aweme aweme;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return TextUtils.equals(aid, str);
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<String> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        QLiveData<String> qLiveData5;
        QLiveData<Integer> qLiveData6;
        QLiveData<Boolean> qLiveData7;
        QLiveData<Integer> qLiveData8;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        fragment.getLifecycle().addObserver(this);
        FeedItemFragmentVM feedItemFragmentVM = this.c;
        if (feedItemFragmentVM != null && (qLiveData8 = feedItemFragmentVM.f) != null) {
            qLiveData8.observe(fragment, new AObjectS186S0100000_51(this, 9));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.c;
        if (feedItemFragmentVM2 != null && (qLiveData7 = feedItemFragmentVM2.b) != null) {
            qLiveData7.observe(fragment, new AObjectS186S0100000_51(this, 10));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.c;
        if (feedItemFragmentVM3 != null && (qLiveData6 = feedItemFragmentVM3.e) != null) {
            qLiveData6.observe(fragment, new AObjectS186S0100000_51(this, 11));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.c;
        if (feedItemFragmentVM4 != null && (qLiveData5 = feedItemFragmentVM4.i) != null) {
            qLiveData5.observe(fragment, new AObjectS186S0100000_51(this, 12));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.c;
        if (feedItemFragmentVM5 != null && (qLiveData4 = feedItemFragmentVM5.S) != null) {
            qLiveData4.observe(fragment, new AObjectS186S0100000_51(this, 13));
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.c;
        if (feedItemFragmentVM6 != null && (qLiveData3 = feedItemFragmentVM6.k) != null) {
            qLiveData3.observe(fragment, new AObjectS186S0100000_51(this, 14));
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.c;
        if (feedItemFragmentVM7 != null && (qLiveData2 = feedItemFragmentVM7.j) != null) {
            qLiveData2.observe(fragment, new AObjectS186S0100000_51(this, 15));
        }
        FeedItemFragmentVM feedItemFragmentVM8 = this.c;
        if (feedItemFragmentVM8 != null && (qLiveData = feedItemFragmentVM8.h) != null) {
            qLiveData.observe(fragment, new AObjectS186S0100000_51(this, 16));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Surface surface;
        Aweme aweme;
        ProductCard productCard;
        Long marketPrice;
        Long minPrice;
        Aweme aweme2;
        ProductCard productCard2;
        Extra extra;
        BaseFeedPlayerView baseFeedPlayerView;
        super.onBindSafe(qModel);
        if (qModel == null) {
            return;
        }
        this.f = true;
        this.d = (VideoItemParams) qModel;
        C20073713Zk c20073713ZkLIZ = C1690690tzM.LIZ(true, false);
        this.e = c20073713ZkLIZ;
        VideoItemParams videoItemParams = this.d;
        String goodsCardStyle = null;
        if (videoItemParams != null && (baseFeedPlayerView = videoItemParams.mProductFeedPlayerView) != null) {
            surface = baseFeedPlayerView.getSurface();
        } else {
            surface = null;
        }
        c20073713ZkLIZ.setSurface(surface);
        VideoItemParams videoItemParams2 = this.d;
        if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null && (productCard2 = aweme2.productCard) != null && (extra = productCard2.getExtra()) != null) {
            goodsCardStyle = extra.getGoodsCardStyle();
        }
        this.j = goodsCardStyle;
        int i = 8;
        getQuery().find(R.id.ndf).view().setVisibility(8);
        getQuery().find(R.id.sq1).view().setVisibility(8);
        ((TextView) getQuery().find(R.id.usp).view()).setText("");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id._4ql_res_0x7f0ac745).view(), new View.OnClickListener() { // from class: X.04j8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1219504j8.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1219504j8 viewOnClickListenerC1219504j8, View view) {
                String simpleName;
                viewOnClickListenerC1219504j8.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1219504j8.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.pro104.FeedProductCardPresenter$initCardInfo$1", "com_ss_android_ugc_aweme_feed_quick_presenter_productcard_FeedProductCardPresenter$initCardInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        getQuery().find(R.id.u_o).view().setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(getQuery().find(R.id._4ql_res_0x7f0ac745).view(), new View.OnLongClickListener() { // from class: X.050t
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13260050t.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13260050t viewOnLongClickListenerC13260050t, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13260050t.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.pro104.FeedProductCardPresenter$initCardInfo$2", "com_ss_android_ugc_aweme_feed_quick_presenter_productcard_FeedProductCardPresenter$initCardInfo$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC13260050t.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        VideoItemParams videoItemParams3 = this.d;
        if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null && (productCard = aweme.productCard) != null) {
            ProductPrice priceModel = productCard.getPriceModel();
            if (priceModel != null && (minPrice = priceModel.getMinPrice()) != null) {
                long jLongValue = minPrice.longValue();
                PriceView priceView = (PriceView) getQuery().find(R.id.ndf).view();
                priceView.setVisibility(0);
                priceView.updatePrice(new ALambdaS52S0200100_49(jLongValue, this, productCard, 1));
            }
            ProductPrice priceModel2 = productCard.getPriceModel();
            if (priceModel2 != null && (marketPrice = priceModel2.getMarketPrice()) != null) {
                long jLongValue2 = marketPrice.longValue();
                PriceView priceView2 = (PriceView) getQuery().find(R.id.sq1).view();
                priceView2.updatePrice(new ALambdaS70S0100100_49(jLongValue2, this, 4));
                if (jLongValue2 > 0) {
                    i = 0;
                }
                priceView2.setVisibility(i);
            }
            ((TextView) getQuery().find(R.id.usp).view()).setText(productCard.getTitle());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id._4ql_res_0x7f0ac745).view(), new ACListenerS37S0200000_24(this, productCard, 38));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(getQuery().find(R.id._4ql_res_0x7f0ac745).view(), new View.OnLongClickListener() { // from class: X.08QD
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C08QD.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C08QD c08qd, View view) {
                    int iLJI;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c08qd.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.pro104.FeedProductCardPresenter$initCardInfo$3$4", "com_ss_android_ugc_aweme_feed_quick_presenter_productcard_FeedProductCardPresenter$initCardInfo$3$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c08qd.getClass();
                    VideoItemParams videoItemParams4 = c08qd.a.d;
                    if (videoItemParams4 != null) {
                        iLJI = videoItemParams4.LJI();
                    } else {
                        iLJI = -1;
                    }
                    EventBusWrapper.post(new C1351460lAD(true, iLJI, c08qd.a.b.hashCode()));
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            List<Tag> tags = productCard.getTags();
            if (tags != null && (true ^ tags.isEmpty())) {
                getQuery().find(R.id.u_o).view().setVisibility(0);
                ((TextView) getQuery().find(R.id.u_o).view()).setText(tags.get(0).getContent());
                if (Intrinsics.areEqual(this.j, "2")) {
                    int type = tags.get(0).getType();
                    if (type != 13) {
                        if (type == 14) {
                            ((AppCompatTextView) getQuery().find(R.id.u_o).view()).setBackgroundResource(R.drawable.__res_0x7f08132c);
                        }
                    } else {
                        ((AppCompatTextView) getQuery().find(R.id.u_o).view()).setBackgroundResource(R.drawable.__res_0x7f08132d);
                    }
                } else {
                    ((AppCompatTextView) getQuery().find(R.id.u_o).view()).setBackgroundResource(R.drawable.__res_0x7f08132c);
                }
            }
        }
        EventBusWrapper.register(this);
    }

    public C1HPL(InterfaceC1653220t0v videoPlayView, Activity context) {
        Intrinsics.checkNotNullParameter(videoPlayView, "videoPlayView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = videoPlayView;
        this.b = context;
        this.f = true;
    }
}
