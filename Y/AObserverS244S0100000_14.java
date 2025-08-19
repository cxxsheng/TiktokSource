package Y;

import X.C0N7H;
import X.C0NLG;
import X.C0OBG;
import X.C0OBI;
import X.C0OR7;
import X.C0ORT;
import X.C0OV6;
import X.C0XNL;
import X.C1886380z4z;
import X.C1AJ2;
import X.C2345511Gks;
import X.C592500N5p;
import X.C592580N5x;
import X.C592830N6w;
import X.C602860Ndx;
import X.InterfaceC584600Mpb;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.paging.PagedList;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionCountdownAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionDigitalAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionInfo;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.AuctionV2CardAtmosphereHelper;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module.AuctionV2CardUIModule;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AuctionV2CardPresenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.widget.newauction.AuctionBidPriceAreaView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage;
import com.bytedance.android.shopping.api.mall.multitab.SourceType;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager;
import com.bytedance.android.shopping.store.shopfeed.presenter.ECShopFlowShopListPresenter;
import com.bytedance.android.shopping.store.shopfeed.presenter.ECShopMomentFlowGuidePresenter;
import com.bytedance.android.shopping.store.shopfeed.presenter.ECShopMomentFlowListPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabItemData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter.MultiTabAnchorPendantPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter.MultiTabHeaderCardPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter.MultiTabViewPagerPresenter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.common.ECSearchHistoryViewModel;
import com.ss.android.ugc.aweme.search.common.view.HistoryBanner;
import com.ss.android.ugc.aweme.search.common.view.HistoryView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class AObserverS244S0100000_14 implements Observer {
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
        }
    }

    public AObserverS244S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0NLG c0nlg = (C0NLG) aObserverS244S0100000_14.l0;
            if (!c0nlg.e || c0nlg.f) {
                c0nlg.LLJJL();
            }
        }
    }

    public static final void onChanged$13(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        HistoryView historyView;
        if (!((Boolean) obj).booleanValue() && (historyView = ((C0OBG) aObserverS244S0100000_14.l0).c) != null && historyView.b) {
            historyView.LIZIZ();
        }
    }

    public static final void onChanged$3(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        ((C1AJ2) ((ECShopFlowShopListPresenter) aObserverS244S0100000_14.l0).d.getValue()).LLLLLIL((PagedList) obj);
    }

    public static final void onChanged$4(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        ((C1AJ2) ((ECShopMomentFlowListPresenter) aObserverS244S0100000_14.l0).d.getValue()).LLLLLIL((PagedList) obj);
    }

    public static final void onChanged$5(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        AnchorPendantManager anchorPendantManager = ((MultiTabAnchorPendantPresenter) aObserverS244S0100000_14.l0).e;
        if (anchorPendantManager != null) {
            AnchorPendantManager.LJIIIIZZ(anchorPendantManager, zBooleanValue, ECLynxCard.Companion.getPageSource("page", false, zBooleanValue));
        }
    }

    public static final void onChanged$6(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        ((MultiTabHeaderCardPresenter) aObserverS244S0100000_14.l0).LLLFFI("page", ECLynxCard.Companion.getPageSource("page", false, true), ((Boolean) obj).booleanValue(), false);
    }

    public static final void onChanged$8(AObserverS244S0100000_14 aObserverS244S0100000_14, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C0N7H c0n7h = ((MultiTabViewPagerPresenter) aObserverS244S0100000_14.l0).b;
        if (c0n7h != null) {
            ((ArrayList) c0n7h.g).clear();
            ((ArrayList) c0n7h.g).addAll(c0n7h.b.k);
            c0n7h.notifyDataSetChanged();
        }
    }

    public static final void onChanged$9(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((C592830N6w) aObserverS244S0100000_14.l0).LIZLLL(zBooleanValue, SourceType.SWITCH_BOTTOM_TAB);
        if (zBooleanValue) {
            ((C592830N6w) aObserverS244S0100000_14.l0).LJFF();
            ThreadUtils.LIZJ(100L, ((C592830N6w) aObserverS244S0100000_14.l0).k);
            ((C592830N6w) aObserverS244S0100000_14.l0).j = false;
        } else {
            ((C592830N6w) aObserverS244S0100000_14.l0).LJ("change_tab");
            ((C592830N6w) aObserverS244S0100000_14.l0).a.A = false;
        }
    }

    public static final void onChanged$11(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        IECMultiTabPage iECMultiTabPage;
        HashMap<String, Object> mapRa;
        Set<Map.Entry<String, Fragment>> setEntrySet = ((C592830N6w) aObserverS244S0100000_14.l0).c.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        C592830N6w c592830N6w = (C592830N6w) aObserverS244S0100000_14.l0;
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Intrinsics.checkNotNull(entry);
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            String str = (String) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            ActivityResultCaller activityResultCaller = (Fragment) value;
            if ((activityResultCaller instanceof IECMultiTabPage) && (iECMultiTabPage = (IECMultiTabPage) activityResultCaller) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(c592830N6w.a.i);
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC584600Mpb interfaceC584600MpbLJII = EzMallMultiTab.LJII();
                if (interfaceC584600MpbLJII != null) {
                    mapRa = interfaceC584600MpbLJII.ra(str);
                } else {
                    mapRa = null;
                }
                if (mapRa != null && !mapRa.isEmpty()) {
                    linkedHashMap.put("skin_info", mapRa);
                }
                iECMultiTabPage.setMultiTabContext(linkedHashMap, false, null);
            }
        }
    }

    public static final void onChanged$12(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0OBG) aObserverS244S0100000_14.l0).onResume();
        C0OBG c0obg = (C0OBG) aObserverS244S0100000_14.l0;
        if (!c0obg.e) {
            ECSearchHistoryViewModel eCSearchHistoryViewModel = c0obg.b;
            if (eCSearchHistoryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                eCSearchHistoryViewModel = null;
            }
            eCSearchHistoryViewModel.Yk1("show", null, null);
        }
        C0OBG c0obg2 = (C0OBG) aObserverS244S0100000_14.l0;
        c0obg2.e = true;
        int i = 0;
        for (Object obj2 : it) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0OBI c0obi = (C0OBI) obj2;
            HistoryView historyView = c0obg2.c;
            if (historyView != null) {
                historyView.LIZ(c0obi, i);
            }
            HistoryBanner historyBanner = c0obg2.d;
            if (historyBanner != null) {
                historyBanner.setVisibility(0);
            }
            HistoryView historyView2 = c0obg2.c;
            if (historyView2 != null) {
                historyView2.setVisibility(0);
            }
            ECSearchHistoryViewModel eCSearchHistoryViewModel2 = c0obg2.b;
            if (eCSearchHistoryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                eCSearchHistoryViewModel2 = null;
            }
            eCSearchHistoryViewModel2.Yk1("show_single", String.valueOf(i), c0obi.LIZLLL);
            i = i2;
        }
    }

    public static final void onChanged$7(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        IECMultiTabPage iECMultiTabPage;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue > 0) {
            C592500N5p c592500N5p = ((MultiTabViewPagerPresenter) aObserverS244S0100000_14.l0).a;
            if (c592500N5p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p = null;
            }
            List<TabItemData> list = c592500N5p.k;
            MultiTabViewPagerPresenter multiTabViewPagerPresenter = (MultiTabViewPagerPresenter) aObserverS244S0100000_14.l0;
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ActivityResultCaller activityResultCallerLJLLL = multiTabViewPagerPresenter.LJLLL(((TabItemData) it.next()).getTabId());
                if ((activityResultCallerLJLLL instanceof IECMultiTabPage) && (iECMultiTabPage = (IECMultiTabPage) activityResultCallerLJLLL) != null) {
                    iECMultiTabPage.updateMainPanelLayout(iIntValue);
                }
            }
        }
    }

    public static final void onChanged$10(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        IECMultiTabPage iECMultiTabPage;
        HashMap<String, Object> mapRa;
        String strEl1;
        ((Boolean) obj).booleanValue();
        Set<Map.Entry<String, Fragment>> setEntrySet = ((C592830N6w) aObserverS244S0100000_14.l0).c.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        C592830N6w c592830N6w = (C592830N6w) aObserverS244S0100000_14.l0;
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Intrinsics.checkNotNull(entry);
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            String str = (String) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            ActivityResultCaller activityResultCaller = (Fragment) value;
            if ((activityResultCaller instanceof IECMultiTabPage) && (iECMultiTabPage = (IECMultiTabPage) activityResultCaller) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(c592830N6w.a.i);
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC584600Mpb interfaceC584600MpbLJII = EzMallMultiTab.LJII();
                if (interfaceC584600MpbLJII != null) {
                    mapRa = interfaceC584600MpbLJII.ra(str);
                } else {
                    mapRa = null;
                }
                if (mapRa != null && !mapRa.isEmpty()) {
                    linkedHashMap.put("skin_info", mapRa);
                }
                C592580N5x c592580N5x = (C592580N5x) ((LinkedHashMap) c592830N6w.a.q).get(str);
                if (c592580N5x != null && (strEl1 = c592830N6w.a.el1(c592580N5x.LJ)) != null && strEl1.length() != 0) {
                    linkedHashMap.put("routerParams", strEl1);
                    c592580N5x.LJ = null;
                }
                iECMultiTabPage.setMultiTabContext(linkedHashMap, false, null);
            }
        }
    }

    public static final void onChanged$2(AObserverS244S0100000_14 aObserverS244S0100000_14, Object loadStatus) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        if (loadStatus == LoadStatus.InitializeSuccess) {
            final ECShopMomentFlowGuidePresenter eCShopMomentFlowGuidePresenter = (ECShopMomentFlowGuidePresenter) aObserverS244S0100000_14.l0;
            eCShopMomentFlowGuidePresenter.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ECSPService eCSPService = ECSPService.INSTANCE;
            long longForUid = eCSPService.getLongForUid("shop_moment_flow_guide_last_show_time", 0L);
            if (eCSPService.getLongForUid("shop_moment_flow_guide_show_count", 0L) < 3 && Math.abs(jCurrentTimeMillis - longForUid) > 86400000) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long longForUid2 = eCSPService.getLongForUid("shop_moment_flow_guide_show_count", 0L);
                eCSPService.setLongForUid("shop_moment_flow_guide_last_show_time", jCurrentTimeMillis2);
                eCSPService.setLongForUid("shop_moment_flow_guide_show_count", longForUid2 + 1);
                FrameLayout frameLayout = eCShopMomentFlowGuidePresenter.d;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                final View viewInflate = PluginResourcesKt.inflate(eCShopMomentFlowGuidePresenter.getQContext().context(), R.layout.__res_0x7f0d0e8f, eCShopMomentFlowGuidePresenter.d, false);
                LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x9i);
                if (lottieAnimationView != null) {
                    lottieAnimationView.addAnimatorListener((C602860Ndx) eCShopMomentFlowGuidePresenter.g.getValue());
                    lottieAnimationView.setRepeatCount(1);
                } else {
                    lottieAnimationView = null;
                }
                eCShopMomentFlowGuidePresenter.e = lottieAnimationView;
                eCShopMomentFlowGuidePresenter.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x9j);
                eCShopMomentFlowGuidePresenter.c.postDelayed(new Runnable() { // from class: X.0Ndw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout frameLayout2 = eCShopMomentFlowGuidePresenter.d;
                        if (frameLayout2 != null) {
                            View view = viewInflate;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
                            frameLayout2.addView(view);
                        }
                        final ECShopMomentFlowGuidePresenter eCShopMomentFlowGuidePresenter2 = eCShopMomentFlowGuidePresenter;
                        eCShopMomentFlowGuidePresenter2.getClass();
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(3500L);
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Ndz
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                TextView textView = eCShopMomentFlowGuidePresenter2.f;
                                if (textView != null) {
                                    textView.setVisibility(4);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                TextView textView = eCShopMomentFlowGuidePresenter2.f;
                                if (textView != null) {
                                    textView.setVisibility(0);
                                }
                            }
                        });
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat2.setDuration(0L);
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0Ndy
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                LottieAnimationView lottieAnimationView2 = eCShopMomentFlowGuidePresenter2.e;
                                if (lottieAnimationView2 != null) {
                                    lottieAnimationView2.playAnimation();
                                }
                            }
                        });
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.start();
                    }
                }, 1500L);
            }
        }
    }

    public static final void onChanged$1(AObserverS244S0100000_14 aObserverS244S0100000_14, Object obj) {
        boolean z;
        QLiveData<C0ORT<Unit>> qLiveData;
        PromotionParams promotionParamsYk1;
        ECAuctionDigitalAtmosphere digital;
        boolean z2;
        String strRoomId;
        String strLJJIIZI;
        C0OV6 c0ov6;
        ILiveRoomInfo iLiveRoomInfo;
        PromotionParams promotionParamsYk12;
        ECUIPromotion eCUIPromotion = (ECUIPromotion) obj;
        boolean z3 = false;
        if (eCUIPromotion != null && eCUIPromotion.isAuctionV2()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((AuctionV2CardPresenter) aObserverS244S0100000_14.l0).getQContext().getUiManager().setVisibility(AuctionV2CardUIModule.class, 0);
            AuctionV2CardPresenter auctionV2CardPresenter = (AuctionV2CardPresenter) aObserverS244S0100000_14.l0;
            if (!auctionV2CardPresenter.c) {
                PluginResourcesKt.inflate(((AuctionV2CardPresenter) aObserverS244S0100000_14.l0).getQContext().context(), R.layout.__res_0x7f0d0daa, (ViewGroup) auctionV2CardPresenter.getQuery().view(), true);
                ((AuctionV2CardPresenter) aObserverS244S0100000_14.l0).c = true;
            }
            final AuctionV2CardPresenter auctionV2CardPresenter2 = (AuctionV2CardPresenter) aObserverS244S0100000_14.l0;
            auctionV2CardPresenter2.getClass();
            String str = eCUIPromotion.imageUrl;
            if (str != null) {
                GenericDraweeView genericDraweeView = (GenericDraweeView) auctionV2CardPresenter2.getQuery().find(R.id.c5j).view();
                float fLIZIZ = UtilityKotlinExtentionsKt.LIZIZ(8);
                genericDraweeView.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadii(fLIZIZ, fLIZIZ, 0.0f, 0.0f));
                ImageHelper.LJ(genericDraweeView, str, new C1886380z4z("ec_live", "auction_card_view"), null, null, 120);
            }
            auctionV2CardPresenter2.X(eCUIPromotion.auctionV2);
            auctionV2CardPresenter2.W(eCUIPromotion.auctionV2);
            ECAuctionInfo eCAuctionInfo = eCUIPromotion.auctionV2;
            if (eCAuctionInfo != null) {
                AuctionBidPriceAreaView auctionBidPriceAreaView = (AuctionBidPriceAreaView) auctionV2CardPresenter2.getQuery().find(R.id.c4a).view();
                auctionBidPriceAreaView.getClass();
                auctionBidPriceAreaView.e.getValue().LIZJ(Long.valueOf(eCAuctionInfo.getPrice()));
                auctionBidPriceAreaView.f.getValue().LIZJ(eCAuctionInfo);
            }
            AuctionHotAtmosphereView auctionHotAtmosphereView = (AuctionHotAtmosphereView) auctionV2CardPresenter2.getQuery().find(R.id.c40).view();
            ECAuctionAtmosphere eCAuctionAtmosphere = eCUIPromotion.auctionAtmosphere;
            if (eCAuctionAtmosphere != null) {
                AuctionV2CardAtmosphereHelper auctionV2CardAtmosphereHelper = auctionV2CardPresenter2.d;
                ECAuctionCountdownAtmosphere countDown = null;
                if (auctionV2CardAtmosphereHelper == null) {
                    String str2 = auctionV2CardPresenter2.f;
                    String str3 = auctionV2CardPresenter2.g;
                    ExplainCardViewModel explainCardViewModel = auctionV2CardPresenter2.b;
                    if (explainCardViewModel != null) {
                        promotionParamsYk12 = explainCardViewModel.Yk1(eCUIPromotion);
                    } else {
                        promotionParamsYk12 = null;
                    }
                    auctionV2CardPresenter2.d = new AuctionV2CardAtmosphereHelper(str2, str3, auctionHotAtmosphereView, BaseParamsKt.orEmpty(promotionParamsYk12));
                } else {
                    ExplainCardViewModel explainCardViewModel2 = auctionV2CardPresenter2.b;
                    if (explainCardViewModel2 != null) {
                        promotionParamsYk1 = explainCardViewModel2.Yk1(eCUIPromotion);
                    } else {
                        promotionParamsYk1 = null;
                    }
                    AbsBaseParams absBaseParamsOrEmpty = BaseParamsKt.orEmpty(promotionParamsYk1);
                    Intrinsics.checkNotNullParameter(absBaseParamsOrEmpty, "<set-?>");
                    auctionV2CardAtmosphereHelper.d = absBaseParamsOrEmpty;
                }
                AuctionV2CardAtmosphereHelper auctionV2CardAtmosphereHelper2 = auctionV2CardPresenter2.d;
                if (auctionV2CardAtmosphereHelper2 != null) {
                    C0OR7.LIZ.LIZIZ(auctionV2CardAtmosphereHelper2);
                }
                if (eCAuctionAtmosphere.getDigital() == null && eCAuctionAtmosphere.getCountDown() == null) {
                    ExplainCardViewModel explainCardViewModel3 = auctionV2CardPresenter2.b;
                    if (explainCardViewModel3 != null && (iLiveRoomInfo = explainCardViewModel3.d) != null) {
                        strRoomId = iLiveRoomInfo.roomId();
                    } else {
                        strRoomId = null;
                    }
                    ExplainCardViewModel explainCardViewModel4 = auctionV2CardPresenter2.b;
                    if (explainCardViewModel4 != null && (c0ov6 = explainCardViewModel4.g) != null) {
                        strLJJIIZI = c0ov6.LJJIIZI();
                    } else {
                        strLJJIIZI = null;
                    }
                    C2345511Gks.LIZ(strRoomId, strLJJIIZI, Action.GOODS_CARD_HOT_ATMOSPHERE_DATA_ERR, null);
                }
                AuctionV2CardAtmosphereHelper auctionV2CardAtmosphereHelper3 = auctionV2CardPresenter2.d;
                if (auctionV2CardAtmosphereHelper3 != null) {
                    auctionV2CardAtmosphereHelper3.e = eCAuctionAtmosphere;
                    auctionV2CardAtmosphereHelper3.g = false;
                    Runnable runnable = auctionV2CardAtmosphereHelper3.h;
                    if (runnable != null) {
                        QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnable);
                    }
                    auctionV2CardAtmosphereHelper3.h = null;
                    auctionV2CardAtmosphereHelper3.c.setVisibility(4);
                    ECAuctionAtmosphere eCAuctionAtmosphere2 = auctionV2CardAtmosphereHelper3.e;
                    if (eCAuctionAtmosphere2 != null) {
                        digital = eCAuctionAtmosphere2.getDigital();
                    } else {
                        digital = null;
                    }
                    ECAuctionAtmosphere eCAuctionAtmosphere3 = auctionV2CardAtmosphereHelper3.e;
                    if (eCAuctionAtmosphere3 != null) {
                        countDown = eCAuctionAtmosphere3.getCountDown();
                    }
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("AuctionV2");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show auction atmosphere, has digital=");
                    if (digital != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb.append(z2);
                    sb.append(", has count down=");
                    if (countDown != null) {
                        z3 = true;
                    }
                    sb.append(z3);
                    eCLoggerTag.i(StringBuilderCache.release(sb));
                    if (digital == null) {
                        if (countDown == null) {
                            auctionV2CardAtmosphereHelper3.c.setVisibility(4);
                        }
                    } else if (countDown == null) {
                        auctionV2CardAtmosphereHelper3.LIZIZ(digital);
                    } else {
                        auctionV2CardAtmosphereHelper3.LIZIZ(digital);
                    }
                }
            } else {
                AuctionV2CardAtmosphereHelper auctionV2CardAtmosphereHelper4 = auctionV2CardPresenter2.d;
                if (auctionV2CardAtmosphereHelper4 != null) {
                    auctionV2CardAtmosphereHelper4.c.setVisibility(4);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(auctionV2CardPresenter2.getQuery().find(R.id.mo7).view(), new View.OnClickListener() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AuctionV2CardPresenter$bindClick$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AuctionV2CardPresenter$bindClick$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AuctionV2CardPresenter$bindClick$1 auctionV2CardPresenter$bindClick$1, View view) {
                    ILiveRoomInfo iLiveRoomInfo2;
                    ECUIPromotion value;
                    QLiveData<C0ORT<Unit>> qLiveData2;
                    ExplainCardViewModel explainCardViewModel5 = auctionV2CardPresenter2.b;
                    if (explainCardViewModel5 != null && (qLiveData2 = explainCardViewModel5.k) != null) {
                        qLiveData2.setValue(new C0ORT<>(Unit.INSTANCE));
                    }
                    ExplainCardViewModel explainCardViewModel6 = auctionV2CardPresenter2.b;
                    String simpleName = null;
                    try {
                        if (explainCardViewModel6 != null) {
                            iLiveRoomInfo2 = explainCardViewModel6.d;
                            QLiveData<ECUIPromotion> qLiveData3 = explainCardViewModel6.j;
                            if (qLiveData3 != null) {
                                value = qLiveData3.getValue();
                            }
                            UtilityKotlinExtentionsKt.LIZLLL(iLiveRoomInfo2, value, new ALambdaS951S0100000_14(auctionV2CardPresenter2, 24));
                            if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(auctionV2CardPresenter$bindClick$1.toString());
                                sb2.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                                return;
                            }
                            return;
                        }
                        iLiveRoomInfo2 = null;
                        if (!ReplayContext.LJFF.LIZIZ) {
                            return;
                        } else {
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.pre.AuctionV2CardPresenter$bindClick$1", "com_bytedance_android_livesdk_livecommerce_room_widgets_promotion_card_refactor_presenter_AuctionV2CardPresenter$bindClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                    value = null;
                    UtilityKotlinExtentionsKt.LIZLLL(iLiveRoomInfo2, value, new ALambdaS951S0100000_14(auctionV2CardPresenter2, 24));
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(auctionV2CardPresenter2.getQuery().find(R.id.c4c).view(), new ACListenerS51S0100000_14(auctionV2CardPresenter2, 11));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(auctionV2CardPresenter2.getQuery().view(), new ACListenerS51S0100000_14(auctionV2CardPresenter2, 12));
            if (auctionV2CardPresenter2.U(eCUIPromotion.auctionV2)) {
                auctionV2CardPresenter2.X(eCUIPromotion.auctionV2);
                auctionV2CardPresenter2.W(eCUIPromotion.auctionV2);
            }
            ExplainCardViewModel explainCardViewModel5 = ((AuctionV2CardPresenter) aObserverS244S0100000_14.l0).b;
            if (explainCardViewModel5 != null && (qLiveData = explainCardViewModel5.s) != null) {
                qLiveData.setValue(new C0ORT<>(Unit.INSTANCE));
                return;
            }
            return;
        }
        ((AuctionV2CardPresenter) aObserverS244S0100000_14.l0).getQContext().getUiManager().setVisibility(AuctionV2CardUIModule.class, 8);
        ((AuctionV2CardPresenter) aObserverS244S0100000_14.l0).clear();
    }
}
