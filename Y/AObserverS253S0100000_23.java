package Y;

import X.AbstractC1011380cJh;
import X.C09BC;
import X.C09E0;
import X.C0G4G;
import X.C0M4G;
import X.C1002310c54;
import X.C1003920c7f;
import X.C1004020c7p;
import X.C1004030c7q;
import X.C1004820c97;
import X.C1005600cAN;
import X.C1005610cAO;
import X.C1005620cAP;
import X.C1005630cAQ;
import X.C1005810cAi;
import X.C1007580cDZ;
import X.C1010620cIT;
import X.C1010650cIW;
import X.C1010680cIZ;
import X.C1010920cIx;
import X.C1015280cPz;
import X.C1015290cQ0;
import X.C1015720cQh;
import X.C1015770cQm;
import X.C1016990cSk;
import X.C1020630cYc;
import X.C1020750cYo;
import X.C1024440cel;
import X.C1024530ceu;
import X.C1232430i4E;
import X.C14HE;
import X.C1655810t56;
import X.C21337218Vj;
import X.C21629519e6;
import X.C547560LSt;
import X.C788130Up6;
import X.C987580bhJ;
import X.C989900bl3;
import X.C994350bsE;
import X.C994360bsF;
import X.C999310c0E;
import X.CallableC1010640cIV;
import X.InterfaceC1005800cAh;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import bolts.Task;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin;
import com.bytedance.locallife.pdp.plugin.GoodsFmpPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.perf.PoiPerfFmpPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.component.MPFCityChangeComponent;
import com.ss.android.ugc.aweme.basic.experiment.OfflineBubbleCacheExp;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.NearbyCommonCardViewHolder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.NearbyLifeServiceVideoCardViewHolder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiCardBgStyleHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiDetailCardModulePresenter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.PoiMallCardStyleNewCommonModulePresenter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.shopcard.FeedShopCardPresenter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.shopcard.FeedShopSpuNativePresenter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic.MultiCardRecorder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.MobCardPicLoadHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyPoiCardUnexposedMobHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardDislikeDialog;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardStyleNewInfoView;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.ContentBgAnimator;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.MainPoiViewHolder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard.ShopCardMainPoiContainer;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.multipoicard.MultiPoiDetailCardContainer;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.component.MFNearbyGeneralBubbleComponent;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.experiment.FeedCacheDelayOnSplashOpt;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.MallShopPoiStruct;
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler;
import com.ss.android.ugc.aweme.feed.quick.presenter.QuicklySwipeGuidePresenter;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelOptReverse;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelCacheDisposeAB;
import com.ss.android.ugc.aweme.hotspot.xtab.cache.produce.HotSpotChannelCacheComponent;
import com.ss.android.ugc.aweme.hotspot.xtab.cache.repository.HotSpotChannelDiskCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class AObserverS253S0100000_23 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObserverS253S0100000_23(Object obj, Observer<String> observer) {
        this.$t = observer;
        this.l0 = obj;
    }

    public static final void onChanged$17(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        ((Number) obj).intValue();
        ((C1024530ceu) aObserverS253S0100000_23.l0).V(true);
    }

    public static final void onChanged$18(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        ((Boolean) obj).booleanValue();
        ((C1024530ceu) aObserverS253S0100000_23.l0).V(false);
    }

    public static final void onChanged$0(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        ((AbsDitoFmpPlugin) aObserverS253S0100000_23.l0).f = ((JSONObject) obj).optString("biz_code");
        AbsDitoFmpPlugin absDitoFmpPlugin = (AbsDitoFmpPlugin) aObserverS253S0100000_23.l0;
        PoiChainDurationMonitor poiChainDurationMonitor = absDitoFmpPlugin.d;
        if (poiChainDurationMonitor != null) {
            poiChainDurationMonitor.LJII("biz_code", absDitoFmpPlugin.f);
        }
    }

    public static final void onChanged$1(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        PoiChainDurationMonitor poiChainDurationMonitor = ((AbsDitoFmpPlugin) aObserverS253S0100000_23.l0).d;
        if (poiChainDurationMonitor != null) {
            ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("is_retry", ProfileManager.VERSION);
        }
    }

    public static final void onChanged$20(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        C1016990cSk it = (C1016990cSk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Observer) aObserverS253S0100000_23.l0).onChanged(it.LIZIZ);
    }

    public static final void onChanged$3(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        PoiChainDurationMonitor poiChainDurationMonitor = ((GoodsFmpPlugin) aObserverS253S0100000_23.l0).d;
        if (poiChainDurationMonitor != null) {
            poiChainDurationMonitor.LJIIL = true;
            ((ArrayList) poiChainDurationMonitor.LJFF).clear();
            poiChainDurationMonitor.LJII = null;
        }
    }

    public static final void onChanged$5(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        MPFCityChangeComponent mPFCityChangeComponent = (MPFCityChangeComponent) aObserverS253S0100000_23.l0;
        Object obj2 = ((C09BC) obj).LIZIZ;
        if (obj2 == null) {
            obj2 = null;
        }
        mPFCityChangeComponent.LLFZ((String) obj2, false);
    }

    public static final void onChanged$9(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        ConstraintLayout constraintLayout;
        float f;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (C14HE.LJIJ <= 0 && (constraintLayout = ((NearbyMultiPoiDetailCardModulePresenter) aObserverS253S0100000_23.l0).e) != null) {
            if (zBooleanValue) {
                f = 0.3f;
            } else {
                f = 1.0f;
            }
            constraintLayout.setAlpha(f);
        }
    }

    public static final void onChanged$13(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        ((Number) obj).intValue();
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = ((MFNearbyGeneralBubbleComponent) aObserverS253S0100000_23.l0).getActivity();
        c788130Up6.getClass();
        InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity);
        if (interfaceC1005800cAh != null && interfaceC1005800cAh.isUnderRecommendFeed()) {
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleManager.LJIJJLI(((MFNearbyGeneralBubbleComponent) aObserverS253S0100000_23.l0).getActivity());
        }
    }

    public static final void onChanged$15(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        final FeedLoadCacheHandler feedLoadCacheHandler;
        final Pair<C1020630cYc, C1020750cYo<FeedItemList>> pair;
        C21337218Vj state = (C21337218Vj) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.LIZ() && (pair = (feedLoadCacheHandler = (FeedLoadCacheHandler) aObserverS253S0100000_23.l0).feedCacheDataOnSplash) != null) {
            feedLoadCacheHandler.getUiHandler().postDelayed(new Runnable() { // from class: X.0cYB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    feedLoadCacheHandler.execEmitOnSplash(pair.getFirst(), pair.getSecond());
                }
            }, ((Number) FeedCacheDelayOnSplashOpt.LJ.getValue()).longValue());
        }
    }

    public static final void onChanged$2(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        String duration = ((JSONObject) obj).optString("duration", "");
        PoiChainDurationMonitor poiChainDurationMonitor = ((AbsDitoFmpPlugin) aObserverS253S0100000_23.l0).d;
        if (poiChainDurationMonitor != null) {
            Intrinsics.checkNotNullExpressionValue(duration, "duration");
            C1015770cQm c1015770cQm = new C1015770cQm("poi_request_biz_data_handle");
            c1015770cQm.LIZ("biz_handle_duration", duration);
            c1015770cQm.LIZLLL = true;
            poiChainDurationMonitor.LJ(c1015770cQm.LIZIZ());
        }
    }

    public static final void onChanged$4(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        JSONObject it = (JSONObject) obj;
        PoiChainDurationMonitor poiChainDurationMonitor = ((PoiPerfFmpPlugin) aObserverS253S0100000_23.l0).d;
        if (poiChainDurationMonitor != null) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            C1015720cQh c1015720cQh = poiChainDurationMonitor.LJIIJJI;
            c1015720cQh.getClass();
            C1015280cPz.LIZIZ("poi_card_fill_timeline", new C1015290cQ0(it), c1015720cQh.LIZ, c1015720cQh.LIZIZ);
        }
    }

    public static final void onChanged$6(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        if (((Boolean) obj).booleanValue()) {
            C999310c0E c999310c0E = ((NearbyCommonCardViewHolder) aObserverS253S0100000_23.l0).f8739m;
            if (c999310c0E != null && (mutableLiveData2 = c999310c0E.b1) != null) {
                mutableLiveData2.setValue(2);
                return;
            }
            return;
        }
        C999310c0E c999310c0E2 = ((NearbyCommonCardViewHolder) aObserverS253S0100000_23.l0).f8739m;
        if (c999310c0E2 == null || (mutableLiveData = c999310c0E2.b1) == null) {
            return;
        }
        mutableLiveData.setValue(4);
    }

    public static final void onChanged$7(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        if (((Boolean) obj).booleanValue()) {
            C999310c0E c999310c0E = ((NearbyLifeServiceVideoCardViewHolder) aObserverS253S0100000_23.l0).p4;
            if (c999310c0E != null && (mutableLiveData2 = c999310c0E.b1) != null) {
                mutableLiveData2.setValue(2);
                return;
            }
            return;
        }
        C999310c0E c999310c0E2 = ((NearbyLifeServiceVideoCardViewHolder) aObserverS253S0100000_23.l0).p4;
        if (c999310c0E2 == null || (mutableLiveData = c999310c0E2.b1) == null) {
            return;
        }
        mutableLiveData.setValue(4);
    }

    public static final void onChanged$16(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        String aid;
        QLiveData<Aweme> qLiveData;
        Aweme aweme = (Aweme) obj;
        C1655810t56 c1655810t56 = ((QuicklySwipeGuidePresenter) aObserverS253S0100000_23.l0).f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.C) != null) {
            qLiveData.setValue(aweme);
        }
        Aweme awemeLJJJJI = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, ((QuicklySwipeGuidePresenter) aObserverS253S0100000_23.l0).W())) {
            View view = ((QuicklySwipeGuidePresenter) aObserverS253S0100000_23.l0).f2818m;
            if ((view != null && view.getVisibility() == 0) || C1024440cel.LIZJ) {
                return;
            }
            QuicklySwipeGuidePresenter quicklySwipeGuidePresenter = (QuicklySwipeGuidePresenter) aObserverS253S0100000_23.l0;
            VideoItemParams videoItemParams = quicklySwipeGuidePresenter.videoItemParams;
            if (videoItemParams != null) {
                awemeLJJJJI = videoItemParams.LJJJJI();
            }
            quicklySwipeGuidePresenter.Z(C21629519e6.LJJLIIIJLJLI(awemeLJJJJI));
        }
    }

    public static final void onChanged$19(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        FeedPlayBaseParam param = (FeedPlayBaseParam) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        String id = param.getId();
        if (id != null) {
            HotSpotChannelCacheComponent hotSpotChannelCacheComponent = (HotSpotChannelCacheComponent) aObserverS253S0100000_23.l0;
            hotSpotChannelCacheComponent.k.add(id);
            if (hotSpotChannelCacheComponent.j) {
                HotSpotChannelDiskCache hotSpotChannelDiskCache = HotSpotChannelDiskCache.LIZ;
                if (Intrinsics.areEqual(HotSpotChannelDiskCache.LIZIZ().getString("hot_spot_channel_aid_cache", ""), id)) {
                    Lazy lazy = HotSpotChannelCacheDisposeAB.LIZ;
                    if (HotSpotChannelOptReverse.LIZ() || (HotSpotChannelCacheDisposeAB.LIZ() != 1 && HotSpotChannelCacheDisposeAB.LIZ() != 3)) {
                        hotSpotChannelCacheComponent.j = false;
                        Task.callInBackground(new Callable() { // from class: X.0cbb
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                synchronized (HotSpotChannelDiskCache.LIZ) {
                                    HotSpotChannelDiskCache.LIZIZ().erase("hot_spot_channel_time_cache");
                                    HotSpotChannelDiskCache.LIZIZ().erase("hot_spot_channel_aid_cache");
                                    ((C705602iR) HotSpotChannelDiskCache.LIZJ.getValue()).LIZ();
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            }
        }
    }

    public static final void onChanged$14(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        C994360bsF c994360bsFLIZJ;
        NearbyHalfScreenStruct halfScreen;
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = (NearbyFullScreenFragmentPanel) aObserverS253S0100000_23.l0;
        Intrinsics.checkNotNull(obj);
        nearbyFullScreenFragmentPanel.getClass();
        if (obj instanceof DiamondPropsCacheData) {
            nearbyFullScreenFragmentPanel.a(C994350bsE.LIZ((DiamondPropsCacheData) obj, 0, null, nearbyFullScreenFragmentPanel.getContext()), C989900bl3.LIZLLL(nearbyFullScreenFragmentPanel.LLZ().getPageType()), C989900bl3.LJIIIZ(nearbyFullScreenFragmentPanel.LLZ().getPageType()), null, 0);
            return;
        }
        if (!(obj instanceof String) || (c994360bsFLIZJ = C994350bsE.LIZJ(null, nearbyFullScreenFragmentPanel.LLZ().getPageType(), nearbyFullScreenFragmentPanel.getContext(), (String) obj, 0, null)) == null) {
            return;
        }
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(nearbyFullScreenFragmentPanel.LLZ().getPageType());
        if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null && (halfScreen.getDataFrom() == 0 || halfScreen.getDataFrom() == 1)) {
            halfScreen.setDataFrom(5);
        }
        nearbyFullScreenFragmentPanel.a(c994360bsFLIZJ, C989900bl3.LIZLLL(nearbyFullScreenFragmentPanel.LLZ().getPageType()), C989900bl3.LJIIIZ(nearbyFullScreenFragmentPanel.LLZ().getPageType()), null, 0);
    }

    public static final void onChanged$11(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        Aweme aweme;
        NearbySyncData syncData;
        Integer cacheSource;
        String logId;
        SimplePoiInfoStruct poiInfoStruct;
        NearbySyncData syncData2;
        if (((Boolean) obj).booleanValue()) {
            final FeedShopCardPresenter feedShopCardPresenter = (FeedShopCardPresenter) aObserverS253S0100000_23.l0;
            feedShopCardPresenter.r = true;
            feedShopCardPresenter.w = false;
            ConstraintLayout constraintLayout = feedShopCardPresenter.e;
            if (constraintLayout != null) {
                TimonTransmit.android_view_View_post(constraintLayout, new Runnable() { // from class: X.0cHz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieAnimationView lottieAnimationView;
                        FeedShopCardPresenter feedShopCardPresenter2 = feedShopCardPresenter;
                        feedShopCardPresenter2.Y();
                        if (feedShopCardPresenter2.u && (lottieAnimationView = feedShopCardPresenter2.i) != null) {
                            lottieAnimationView.playAnimation();
                        }
                        if (!((Animator) feedShopCardPresenter2.A.getValue()).isStarted()) {
                            ((Animator) feedShopCardPresenter2.A.getValue()).start();
                        }
                        MainPoiViewHolder mainPoiViewHolder = feedShopCardPresenter2.n;
                        if (mainPoiViewHolder != null) {
                            C1010920cIx c1010920cIx = mainPoiViewHolder.LIZJ;
                            c1010920cIx.LIZIZ.addUpdateListener(c1010920cIx.LIZJ);
                            c1010920cIx.LIZIZ.start();
                        }
                        feedShopCardPresenter2.w = true;
                    }
                });
            }
            AbstractC1011380cJh abstractC1011380cJh = feedShopCardPresenter.d;
            String poiId = null;
            if (abstractC1011380cJh != null && (aweme = abstractC1011380cJh.b) != null) {
                Keva keva = C1003920c7f.LIZ;
                if (!CollectionsKt___CollectionsKt.contains(C1003920c7f.LIZLLL, aweme.getAid())) {
                    FeedShopCardStruct feedShopCardStruct = aweme.getFeedShopCardStruct();
                    if (feedShopCardStruct != null) {
                        syncData = feedShopCardStruct.getSyncData();
                    } else {
                        syncData = null;
                    }
                    String aid = aweme.getAid();
                    Boolean bool = Boolean.FALSE;
                    C1005610cAO c1005610cAO = new C1005610cAO("poi_shop_card_show_result", 1, null, syncData, null, aid, bool, 16);
                    String aid2 = aweme.getAid();
                    FeedShopCardStruct feedShopCardStruct2 = aweme.getFeedShopCardStruct();
                    if (feedShopCardStruct2 != null) {
                        cacheSource = feedShopCardStruct2.getCacheSource();
                    } else {
                        cacheSource = null;
                    }
                    C1005630cAQ.LJ(c1005610cAO, C1005630cAQ.LIZJ(syncData, aid2, C1005810cAi.LIZJ(cacheSource)));
                    aweme.getAid();
                    FeedShopCardStruct feedShopCardStruct3 = aweme.getFeedShopCardStruct();
                    if (feedShopCardStruct3 != null) {
                        feedShopCardStruct3.getSyncData();
                    }
                    MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_gecko_ready", C547560LSt.LIZ(bool)));
                    Context context = feedShopCardPresenter.getQContext().context();
                    String aid3 = aweme.getAid();
                    FeedShopCardStruct feedShopCardStruct4 = aweme.getFeedShopCardStruct();
                    if (feedShopCardStruct4 != null && (syncData2 = feedShopCardStruct4.getSyncData()) != null) {
                        logId = syncData2.getLogId();
                    } else {
                        logId = null;
                    }
                    C1010620cIT.LJI(context, 3, aid3, C547560LSt.LJFF(logId));
                    if (OfflineBubbleCacheExp.LIZ()) {
                        FeedShopCardStruct feedShopCardStruct5 = aweme.getFeedShopCardStruct();
                        if (feedShopCardStruct5 != null && (poiInfoStruct = feedShopCardStruct5.getPoiInfoStruct()) != null) {
                            poiId = poiInfoStruct.getPoiId();
                        }
                        if (poiId == null) {
                            poiId = "";
                        }
                        C1004820c97.LJ(poiId);
                    }
                }
                C1003920c7f.LIZIZ(C547560LSt.LJFF(aweme.getAid()));
                C0M4G.LIZ(feedShopCardPresenter.getQContext().activity()).i = aweme;
                MapModeKtxKt.runOnUiThread(feedShopCardPresenter, 0L, new ALambdaS835S0100000_4(aweme, 143));
                FeedShopCardStruct feedShopCardStruct6 = aweme.getFeedShopCardStruct();
                if (feedShopCardStruct6 != null) {
                    HashMap map = new HashMap();
                    C1010650cIW.LIZ(map, feedShopCardStruct6, 0);
                    C1002310c54.LIZJ("life_offline_module_show", map);
                }
                C1005600cAN.LIZ.LIZ();
                return;
            }
            C1005630cAQ.LJ(new C1005610cAO("poi_shop_card_show_result", 0, "aweme_card_disposed", null, null, null, null, 120), C1005630cAQ.LIZJ(null, null, null));
            return;
        }
        FeedShopCardPresenter feedShopCardPresenter2 = (FeedShopCardPresenter) aObserverS253S0100000_23.l0;
        feedShopCardPresenter2.r = false;
        feedShopCardPresenter2.w = false;
    }

    public static final void onChanged$12(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        Aweme aweme;
        NearbySyncData syncData;
        Integer cacheSource;
        String logId;
        SimplePoiInfoStruct poiInfoStruct;
        NearbySyncData syncData2;
        C1010920cIx c1010920cIx;
        if (((Boolean) obj).booleanValue()) {
            FeedShopSpuNativePresenter feedShopSpuNativePresenter = (FeedShopSpuNativePresenter) aObserverS253S0100000_23.l0;
            feedShopSpuNativePresenter.getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                ContentBgAnimator contentBgAnimator = feedShopSpuNativePresenter.z;
                if (contentBgAnimator != null) {
                    ((Animator) contentBgAnimator.LIZIZ.getValue()).start();
                }
                ShopCardMainPoiContainer shopCardMainPoiContainer = feedShopSpuNativePresenter.f8750m;
                if (shopCardMainPoiContainer != null && (c1010920cIx = shopCardMainPoiContainer.j) != null) {
                    c1010920cIx.LIZIZ.addUpdateListener(c1010920cIx.LIZJ);
                    c1010920cIx.LIZIZ.start();
                }
                SmartImageView smartImageView = feedShopSpuNativePresenter.n;
                if (smartImageView != null) {
                    smartImageView.setVisibility(8);
                }
                ConstraintLayout constraintLayout = feedShopSpuNativePresenter.e;
                if (constraintLayout != null) {
                    TimonTransmit.android_view_View_postDelayed(constraintLayout, feedShopSpuNativePresenter.C, 200L);
                }
            } else {
                SmartImageView smartImageView2 = feedShopSpuNativePresenter.n;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(0);
                }
            }
            AbstractC1011380cJh abstractC1011380cJh = feedShopSpuNativePresenter.d;
            String poiId = null;
            if (abstractC1011380cJh != null && (aweme = abstractC1011380cJh.b) != null) {
                Keva keva = C1003920c7f.LIZ;
                if (!CollectionsKt___CollectionsKt.contains(C1003920c7f.LIZLLL, aweme.getAid())) {
                    FeedShopCardStruct feedShopCardStruct = aweme.getFeedShopCardStruct();
                    if (feedShopCardStruct != null) {
                        syncData = feedShopCardStruct.getSyncData();
                    } else {
                        syncData = null;
                    }
                    C1005610cAO c1005610cAO = new C1005610cAO("poi_shop_card_show_result", 1, null, syncData, null, aweme.getAid(), null, 80);
                    String aid = aweme.getAid();
                    FeedShopCardStruct feedShopCardStruct2 = aweme.getFeedShopCardStruct();
                    if (feedShopCardStruct2 != null) {
                        cacheSource = feedShopCardStruct2.getCacheSource();
                    } else {
                        cacheSource = null;
                    }
                    C1005630cAQ.LJ(c1005610cAO, C1005630cAQ.LIZJ(syncData, aid, C1005810cAi.LIZJ(cacheSource)));
                    aweme.getAid();
                    FeedShopCardStruct feedShopCardStruct3 = aweme.getFeedShopCardStruct();
                    if (feedShopCardStruct3 != null) {
                        feedShopCardStruct3.getSyncData();
                    }
                    MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_gecko_ready", C547560LSt.LIZ(feedShopSpuNativePresenter.x)));
                    Context context = feedShopSpuNativePresenter.getQContext().context();
                    String aid2 = aweme.getAid();
                    FeedShopCardStruct feedShopCardStruct4 = aweme.getFeedShopCardStruct();
                    if (feedShopCardStruct4 != null && (syncData2 = feedShopCardStruct4.getSyncData()) != null) {
                        logId = syncData2.getLogId();
                    } else {
                        logId = null;
                    }
                    C1010620cIT.LJI(context, 3, aid2, C547560LSt.LJFF(logId));
                    if (OfflineBubbleCacheExp.LIZ()) {
                        FeedShopCardStruct feedShopCardStruct5 = aweme.getFeedShopCardStruct();
                        if (feedShopCardStruct5 != null && (poiInfoStruct = feedShopCardStruct5.getPoiInfoStruct()) != null) {
                            poiId = poiInfoStruct.getPoiId();
                        }
                        if (poiId == null) {
                            poiId = "";
                        }
                        C1004820c97.LJ(poiId);
                    }
                }
                C1003920c7f.LIZIZ(C547560LSt.LJFF(aweme.getAid()));
                C0M4G.LIZ(feedShopSpuNativePresenter.getQContext().activity()).i = aweme;
                MapModeKtxKt.runOnUiThread(feedShopSpuNativePresenter, 0L, new ALambdaS835S0100000_4(aweme, 144));
                FeedShopCardStruct feedShopCardStruct6 = aweme.getFeedShopCardStruct();
                if (feedShopCardStruct6 != null) {
                    HashMap map = new HashMap();
                    C1010650cIW.LIZ(map, feedShopCardStruct6, 1);
                    C1002310c54.LIZJ("life_offline_module_show", map);
                }
                C1005600cAN.LIZ.LIZ();
                return;
            }
            C1005630cAQ.LJ(new C1005610cAO("poi_shop_card_show_result", 0, "aweme_card_disposed", null, null, null, null, 120), C1005630cAQ.LIZJ(null, null, null));
            return;
        }
        ((FeedShopSpuNativePresenter) aObserverS253S0100000_23.l0).getClass();
    }

    public static final void onChanged$10(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        PoiMallCardDislikeDialog poiMallCardDislikeDialog;
        Aweme aweme;
        List<MallShopPoiStruct> mallShopPoiList;
        SimplePoiInfoStruct mainPoiInfo;
        NearbySyncData syncData;
        String mainPoiId;
        NearbySyncData syncData2;
        Integer cacheSource;
        String mainPoiId2;
        String mainPoiId3;
        String logId;
        String mainPoiId4;
        NearbySyncData syncData3;
        int i = 0;
        if (((Boolean) obj).booleanValue()) {
            PoiMallCardStyleNewCommonModulePresenter poiMallCardStyleNewCommonModulePresenter = (PoiMallCardStyleNewCommonModulePresenter) aObserverS253S0100000_23.l0;
            poiMallCardStyleNewCommonModulePresenter.u = true;
            poiMallCardStyleNewCommonModulePresenter.d0();
            AnimatorSet animatorSet = poiMallCardStyleNewCommonModulePresenter.C;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            ArrayList arrayList = new ArrayList();
            ImageView imageView = poiMallCardStyleNewCommonModulePresenter.i;
            if (imageView != null) {
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(imageView, "translationY", 56.0f, 0.0f));
            }
            View view = poiMallCardStyleNewCommonModulePresenter.q;
            if (view != null) {
                arrayList.add(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(view, "translationY", 56.0f, 0.0f));
            }
            if (!arrayList.isEmpty()) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                animatorSet2.setDuration(300L);
                poiMallCardStyleNewCommonModulePresenter.C = animatorSet2;
                animatorSet2.start();
            }
            PoiMallCardStyleNewInfoView poiMallCardStyleNewInfoView = poiMallCardStyleNewCommonModulePresenter.h;
            if (poiMallCardStyleNewInfoView != null) {
                poiMallCardStyleNewInfoView.e.setAlpha(0.0f);
                poiMallCardStyleNewInfoView.c.setAlpha(0.0f);
                poiMallCardStyleNewInfoView.d.setAlpha(0.0f);
            }
            LinearLayout linearLayout = poiMallCardStyleNewCommonModulePresenter.j;
            if (linearLayout != null) {
                linearLayout.setAlpha(0.0f);
            }
            QmiHandler.removeCallbacks2(poiMallCardStyleNewCommonModulePresenter.E, poiMallCardStyleNewCommonModulePresenter.G);
            poiMallCardStyleNewCommonModulePresenter.E.postDelayed(poiMallCardStyleNewCommonModulePresenter.G, 200L);
            QmiHandler.removeCallbacks2(poiMallCardStyleNewCommonModulePresenter.E, poiMallCardStyleNewCommonModulePresenter.H);
            poiMallCardStyleNewCommonModulePresenter.E.postDelayed(poiMallCardStyleNewCommonModulePresenter.H, 250L);
            AbstractC1011380cJh abstractC1011380cJh = poiMallCardStyleNewCommonModulePresenter.d;
            if (abstractC1011380cJh != null && (aweme = abstractC1011380cJh.b) != null) {
                Keva keva = C1003920c7f.LIZ;
                String aid = aweme.getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                if (!C1003920c7f.LIZJ.contains(aid)) {
                    PoiMallCardStruct poiMallCardStruct = poiMallCardStyleNewCommonModulePresenter.s;
                    if (poiMallCardStruct != null) {
                        syncData = poiMallCardStruct.getSyncData();
                    } else {
                        syncData = null;
                    }
                    PoiMallCardStruct poiMallCardStruct2 = poiMallCardStyleNewCommonModulePresenter.s;
                    if (poiMallCardStruct2 != null) {
                        mainPoiId = poiMallCardStruct2.getMainPoiId();
                    } else {
                        mainPoiId = null;
                    }
                    C1005610cAO c1005610cAO = new C1005610cAO("poi_mall_client_card_show_result", 1, null, syncData, null, mainPoiId, null, 80);
                    PoiMallCardStruct poiMallCardStruct3 = poiMallCardStyleNewCommonModulePresenter.s;
                    if (poiMallCardStruct3 != null) {
                        syncData2 = poiMallCardStruct3.getSyncData();
                    } else {
                        syncData2 = null;
                    }
                    PoiMallCardStruct poiMallCardStruct4 = poiMallCardStyleNewCommonModulePresenter.s;
                    if (poiMallCardStruct4 != null) {
                        cacheSource = poiMallCardStruct4.getCacheSource();
                    } else {
                        cacheSource = null;
                    }
                    String strLIZJ = C1005810cAi.LIZJ(cacheSource);
                    PoiMallCardStruct poiMallCardStruct5 = poiMallCardStyleNewCommonModulePresenter.s;
                    if (poiMallCardStruct5 != null) {
                        mainPoiId2 = poiMallCardStruct5.getMainPoiId();
                    } else {
                        mainPoiId2 = null;
                    }
                    C1005620cAP.LJ(c1005610cAO, C1005620cAP.LIZIZ(syncData2, strLIZJ, mainPoiId2));
                    PoiMallCardStruct poiMallCardStruct6 = poiMallCardStyleNewCommonModulePresenter.s;
                    if (poiMallCardStruct6 != null) {
                        poiMallCardStruct6.getSyncData();
                    }
                    Context context = poiMallCardStyleNewCommonModulePresenter.getQContext().context();
                    PoiMallCardStruct poiMallCardStruct7 = poiMallCardStyleNewCommonModulePresenter.s;
                    if (poiMallCardStruct7 != null) {
                        mainPoiId3 = poiMallCardStruct7.getMainPoiId();
                    } else {
                        mainPoiId3 = null;
                    }
                    PoiMallCardStruct poiMallCardStruct8 = poiMallCardStyleNewCommonModulePresenter.s;
                    if (poiMallCardStruct8 != null && (syncData3 = poiMallCardStruct8.getSyncData()) != null) {
                        logId = syncData3.getLogId();
                    } else {
                        logId = null;
                    }
                    C1010620cIT.LJI(context, 2, mainPoiId3, C547560LSt.LJFF(logId));
                    if (OfflineBubbleCacheExp.LIZ()) {
                        PoiMallCardStruct poiMallCardStruct9 = poiMallCardStyleNewCommonModulePresenter.s;
                        if (poiMallCardStruct9 != null) {
                            mainPoiId4 = poiMallCardStruct9.getMainPoiId();
                        } else {
                            mainPoiId4 = null;
                        }
                        if (mainPoiId4 == null) {
                            mainPoiId4 = "";
                        }
                        C1004820c97.LJ(mainPoiId4);
                    }
                }
                String aid2 = aweme.getAid();
                if (aid2 != null) {
                    str = aid2;
                }
                C1003920c7f.LJ(str);
                C0M4G.LIZ(poiMallCardStyleNewCommonModulePresenter.getQContext().activity()).i = aweme;
                EventBusWrapper.post(new C1232430i4E(aweme));
                C1010620cIT.LJ(poiMallCardStyleNewCommonModulePresenter.s, "life_offline_module_show", null);
                PoiMallCardStruct poiMallCardStruct10 = poiMallCardStyleNewCommonModulePresenter.s;
                if (poiMallCardStruct10 != null && (mallShopPoiList = poiMallCardStruct10.getMallShopPoiList()) != null && (true ^ mallShopPoiList.isEmpty())) {
                    for (MallShopPoiStruct mallShopPoiStruct : mallShopPoiList) {
                        if (i >= poiMallCardStyleNewCommonModulePresenter.v) {
                            break;
                        }
                        PoiMallCardStruct poiMallCardStruct11 = poiMallCardStyleNewCommonModulePresenter.s;
                        if (poiMallCardStruct11 != null) {
                            mainPoiInfo = poiMallCardStruct11.getMainPoiInfo();
                        } else {
                            mainPoiInfo = null;
                        }
                        C1010680cIZ.LIZ(new CallableC1010640cIV(i, mallShopPoiStruct, poiMallCardStyleNewCommonModulePresenter.s, mainPoiInfo, "life_offline_card_show", null, null));
                        i++;
                    }
                }
                C1005600cAN.LIZ.LJFF();
                return;
            }
            C1005620cAP.LJ(new C1005610cAO("poi_mall_client_card_show_result", 0, "aweme_card_disposed", null, null, null, null, 120), null);
            return;
        }
        PoiMallCardStyleNewCommonModulePresenter poiMallCardStyleNewCommonModulePresenter2 = (PoiMallCardStyleNewCommonModulePresenter) aObserverS253S0100000_23.l0;
        poiMallCardStyleNewCommonModulePresenter2.u = false;
        poiMallCardStyleNewCommonModulePresenter2.V();
        PoiMallCardDislikeDialog poiMallCardDislikeDialog2 = poiMallCardStyleNewCommonModulePresenter2.F;
        if (poiMallCardDislikeDialog2 != null && poiMallCardDislikeDialog2.isShowing() && (poiMallCardDislikeDialog = poiMallCardStyleNewCommonModulePresenter2.F) != null) {
            poiMallCardDislikeDialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$8(AObserverS253S0100000_23 aObserverS253S0100000_23, Object obj) {
        Aweme aweme;
        Aweme aweme2;
        NearbyLifeCardStruct nearbyLifeCardStruct;
        Object obj2;
        int i;
        String cardJson;
        Object objCreateFailure;
        if (((Boolean) obj).booleanValue()) {
            NearbyMultiPoiDetailCardModulePresenter nearbyMultiPoiDetailCardModulePresenter = (NearbyMultiPoiDetailCardModulePresenter) aObserverS253S0100000_23.l0;
            nearbyMultiPoiDetailCardModulePresenter.T = true;
            C1007580cDZ.LIZ(0.5f, nearbyMultiPoiDetailCardModulePresenter.getQContext().lifecycleOwner());
            AbstractC1011380cJh abstractC1011380cJh = nearbyMultiPoiDetailCardModulePresenter.d;
            String aid = null;
            if (abstractC1011380cJh != null && (aweme2 = abstractC1011380cJh.b) != null && (nearbyLifeCardStruct = aweme2.getNearbyLifeCardStruct()) != null) {
                NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
                int length = nearbyLifeCardTypeArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i2];
                    if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                        if (nearbyLifeCardType == NearbyLifeCardType.NOTHING || (cardJson = nearbyLifeCardStruct.getCardJson()) == null || cardJson.length() == 0) {
                            break;
                        }
                        Object obj3 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                        if (obj3 != null) {
                            if (!(obj3 instanceof NearbyMultiPoiDetailCard)) {
                                obj3 = null;
                            }
                            obj2 = (NearbyMultiPoiDetailCard) obj3;
                        } else {
                            try {
                                objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyMultiPoiDetailCard.class);
                                if (objCreateFailure != null) {
                                    nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                                } else {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.mod.nea50", "mcars", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            obj2 = (Serializable) objCreateFailure;
                        }
                    } else {
                        i2++;
                    }
                }
                obj2 = null;
                NearbyMultiPoiDetailCard nearbyMultiPoiDetailCard = (NearbyMultiPoiDetailCard) obj2;
                if (nearbyMultiPoiDetailCard != null) {
                    CopyOnWriteArrayList<C1004030c7q> copyOnWriteArrayList = C1004020c7p.LIZ;
                    String strLJ = C1004020c7p.LJ(nearbyMultiPoiDetailCard.getPoiCardId());
                    String poiCardId = nearbyMultiPoiDetailCard.getPoiCardId();
                    AbstractC1011380cJh abstractC1011380cJh2 = nearbyMultiPoiDetailCardModulePresenter.d;
                    if (abstractC1011380cJh2 != null) {
                        i = abstractC1011380cJh2.c;
                    } else {
                        i = -1;
                    }
                    C1004020c7p.LJFF(i, poiCardId);
                    HashMap map = new HashMap();
                    map.put("enter_from", "homepage_fresh");
                    StringBuilder sb = StringBuilderCache.get();
                    String firstTitle = nearbyMultiPoiDetailCard.getFirstTitle();
                    String str = "";
                    if (firstTitle == null) {
                        firstTitle = "";
                    }
                    sb.append(firstTitle);
                    String secondTitle = nearbyMultiPoiDetailCard.getSecondTitle();
                    if (secondTitle == null) {
                        secondTitle = "";
                    }
                    sb.append(secondTitle);
                    map.put("card_main_title", StringBuilderCache.release(sb));
                    String subtitle = nearbyMultiPoiDetailCard.getSubtitle();
                    if (subtitle == null) {
                        subtitle = "";
                    }
                    map.put("card_sub_title", subtitle);
                    String poiCardId2 = nearbyMultiPoiDetailCard.getPoiCardId();
                    if (poiCardId2 == null) {
                        poiCardId2 = "";
                    }
                    map.put("poi_card_id", poiCardId2);
                    String reqId = nearbyLifeCardStruct.getReqId();
                    if (reqId == null) {
                        reqId = "";
                    }
                    map.put("life_card_channel_req_id", reqId);
                    map.put("card_index_in_one_req", String.valueOf(nearbyLifeCardStruct.getInsertIndex()));
                    map.put("gecko_exist", String.valueOf(nearbyMultiPoiDetailCardModulePresenter.C));
                    map.put("gecko_channel", "nearby_resource_multi_poi_detail_card");
                    map.put("card_type", String.valueOf(NearbyLifeCardType.LIFE_CARD_MULTI_POI_DETAIL.getType()));
                    Long cardInsertTime = nearbyLifeCardStruct.getCardInsertTime();
                    if (cardInsertTime != null) {
                        map.put("dur_insert_card", String.valueOf(System.currentTimeMillis() - cardInsertTime.longValue()));
                    }
                    map.put("first_show_time_gap", String.valueOf(C1004020c7p.LIZ(nearbyMultiPoiDetailCard.getPoiCardId())));
                    map.put("real_show_time_gap", String.valueOf(C1004020c7p.LIZIZ(nearbyMultiPoiDetailCard.getPoiCardId())));
                    map.put("item_gap", String.valueOf(C1004020c7p.LIZJ(nearbyMultiPoiDetailCard.getPoiCardId())));
                    map.put("is_first", String.valueOf(C1004020c7p.LIZLLL(nearbyMultiPoiDetailCard.getPoiCardId())));
                    if (strLJ != null) {
                        map.put("is_first_show", strLJ);
                    }
                    map.put("has_leave_nearby", C987580bhJ.LIZ(NearbyPoiCardUnexposedMobHelper.LIZIZ));
                    Map<String, Boolean> map2 = NearbyMultiPoiDetailCardModulePresenter.P0;
                    C0G4G.LIZ(nearbyLifeCardStruct.getReports(), map);
                    C1002310c54.LIZJ("feed_poi_card_show", map);
                    String poiCardId3 = nearbyMultiPoiDetailCard.getPoiCardId();
                    if (poiCardId3 != null) {
                        str = poiCardId3;
                    }
                    NearbyPoiCardUnexposedMobHelper.LIZIZ(str);
                }
                MultiCardRecorder.LIZJ.LJIILL(nearbyMultiPoiDetailCardModulePresenter.E, nearbyLifeCardStruct);
            }
            MultiPoiDetailCardContainer multiPoiDetailCardContainer = nearbyMultiPoiDetailCardModulePresenter.h;
            if (multiPoiDetailCardContainer != null) {
                int i3 = 0;
                for (Object obj4 : multiPoiDetailCardContainer.f) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    multiPoiDetailCardContainer.LIZIZ(i4, (SimplePoiInfoStruct) obj4, true);
                    i3 = i4;
                }
            }
            Lazy lazy = NearbyMultiPoiCardBgStyleHelper.LIZ;
            if (NearbyMultiPoiCardBgStyleHelper.LJII(Integer.valueOf(nearbyMultiPoiDetailCardModulePresenter.w))) {
                nearbyMultiPoiDetailCardModulePresenter.i0(true);
                Animator animator = nearbyMultiPoiDetailCardModulePresenter.f8742X;
                if (animator != null) {
                    animator.cancel();
                }
                ImageView imageView = nearbyMultiPoiDetailCardModulePresenter.o;
                if (imageView != null) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationY", -UIUtils.dip2Px(nearbyMultiPoiDetailCardModulePresenter.getQContext().context(), 8.4f), 0.0f);
                    nearbyMultiPoiDetailCardModulePresenter.f8742X = objectAnimatorOfFloat;
                    if (objectAnimatorOfFloat != null) {
                        objectAnimatorOfFloat.setDuration(840L);
                    }
                }
                Animator animator2 = nearbyMultiPoiDetailCardModulePresenter.f8742X;
                if (animator2 != null) {
                    animator2.start();
                }
                QmiHandler.removeCallbacks2(nearbyMultiPoiDetailCardModulePresenter.f8743Y, nearbyMultiPoiDetailCardModulePresenter.Z);
                nearbyMultiPoiDetailCardModulePresenter.f8743Y.post(nearbyMultiPoiDetailCardModulePresenter.Z);
            } else if (nearbyMultiPoiDetailCardModulePresenter.D) {
                nearbyMultiPoiDetailCardModulePresenter.i0(false);
                QmiHandler.removeCallbacks2(nearbyMultiPoiDetailCardModulePresenter.f8743Y, nearbyMultiPoiDetailCardModulePresenter.Z);
                nearbyMultiPoiDetailCardModulePresenter.f8743Y.postDelayed(nearbyMultiPoiDetailCardModulePresenter.Z, 100L);
                LottieAnimationView lottieAnimationView = nearbyMultiPoiDetailCardModulePresenter.g;
                if (lottieAnimationView != null && lottieAnimationView.getVisibility() == 0 && nearbyMultiPoiDetailCardModulePresenter.S) {
                    lottieAnimationView.setProgress(0.0f);
                    lottieAnimationView.playAnimation();
                    nearbyMultiPoiDetailCardModulePresenter.y = true;
                }
            }
            Lazy lazy2 = MobCardPicLoadHelper.LIZ;
            AbstractC1011380cJh abstractC1011380cJh3 = nearbyMultiPoiDetailCardModulePresenter.d;
            if (abstractC1011380cJh3 != null && (aweme = abstractC1011380cJh3.b) != null) {
                aid = aweme.getAid();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (aid != null && aid.length() != 0) {
                ((LruCache) MobCardPicLoadHelper.LIZ.getValue()).put(aid, Long.valueOf(jCurrentTimeMillis));
                return;
            }
            return;
        }
        NearbyMultiPoiDetailCardModulePresenter nearbyMultiPoiDetailCardModulePresenter2 = (NearbyMultiPoiDetailCardModulePresenter) aObserverS253S0100000_23.l0;
        nearbyMultiPoiDetailCardModulePresenter2.getClass();
        C1007580cDZ.LIZ(1.0f, nearbyMultiPoiDetailCardModulePresenter2.getQContext().lifecycleOwner());
        nearbyMultiPoiDetailCardModulePresenter2.T = false;
        nearbyMultiPoiDetailCardModulePresenter2.y = false;
    }
}
