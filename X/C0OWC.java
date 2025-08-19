package X;

import Y.AConsumerS102S0100000_15;
import Y.AObjectS108S0000000_14;
import Y.AObjectS305S0100000_14;
import Y.ARunnableS149S0000000_14;
import Y.ARunnableS350S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IECLivePlayFragmentCreatedEnv;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.base.router.ECRouterManager;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.IBottomRightCardManager;
import com.bytedance.android.ec.common.api.IExplainChangeListener;
import com.bytedance.android.ec.common.api.IGetExplainPromotion;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.RoomInfo;
import com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.ECBridgeProviderInjector;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.Json;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.live.api.commerce.IHostCommerceService;
import com.bytedance.android.ec.live.api.commerce.ISendCoupon;
import com.bytedance.android.ec.live.api.commerce.buynow.IECBuyNowService;
import com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerCommonFragment;
import com.bytedance.android.ec.live.api.commerce.drawer.Router;
import com.bytedance.android.ec.live.api.commerce.event.ModifiedPromotionEvent;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayService;
import com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams;
import com.bytedance.android.ec.live.api.commerce.playback.IExplainPlaybackFragment;
import com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLogAbility;
import com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowWidgetAbility;
import com.bytedance.android.ec.live.api.commerce.smallwindow.model.EcomLiveBizWindowAbilityEnv;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionLiveListConfig;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.ec.model.response.action.ECBizParamsChangeStore;
import com.bytedance.android.ec.model.response.action.ECJumpData;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveRoomCouponListFragment;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility;
import com.bytedance.android.livesdk.livecommerce.hybrid.LiveCommerceBridgeProvider;
import com.bytedance.android.livesdk.livecommerce.messagev2.MessageV2Controller;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackActivity;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2;
import com.bytedance.android.livesdk.livecommerce.promotioncard.dynamic.dynamicslotcarry.view.SearchCarryView;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.FlashController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.LynxAnchorPromotionListUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.room.smallwindow.enums.LabelType;
import com.bytedance.android.livesdk.livecommerce.room.smallwindow.view.carouseview.CarouselView;
import com.bytedance.android.livesdk.livecommerce.room.utils.ECLiveClearScreenHelper;
import com.bytedance.android.livesdk.livecommerce.room.utils.LiveRoomRedirectInfo;
import com.bytedance.android.livesdk.livecommerce.room.utils.LiveRoomRedirectPriority;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right.BottomRightCardManager;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.PromotionCardLoadOptUtils;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ECToolbarHandler;
import com.bytedance.android.livesdk.livecommerce.router.ECLiveSchemaBuilder;
import com.bytedance.android.livesdk.livecommerce.router.RedirectType;
import com.bytedance.android.livesdk.livecommerce.utils.ECPreloadGeckoChannelUtil;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.LiveCommerceMessageProvider;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.address.AddressUtil;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewComponent;
import com.bytedance.android.shopping.ligo.context.LigoComponentRegistry;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import dagger.internal.Preconditions;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS133S0400000_14;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OWC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OWC implements IHostCommerceService, ILiveCommerceService {
    public static final C0OWC LIZLLL = new C0OWC();
    public C0OKE LIZ;
    public C0OH3 LIZIZ;
    public C0OWM LIZJ;

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final boolean enableFullLiveCommerce() {
        return true;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final IECBuyNowService getBuyNowService() {
        return new IECBuyNowService() { // from class: X.0OWJ
            @Override // com.bytedance.android.ec.live.api.commerce.buynow.IECBuyNowService
            public final void appendParams(Map map, String str) {
                com.bytedance.android.shopping.data.api.IECBuyNowService buyNowService;
                IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
                    buyNowService.appendParams(map, str);
                }
            }
        };
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final IECLiveSchemaBuilder getECLiveSchemaBuilder() {
        return new ECLiveSchemaBuilder();
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final int getListCardImageHeight() {
        return EComABUtils.getLiveListCardImageHeight();
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final int getListCardTitleStyle() {
        return EComABUtils.getLiveListCardTitleStyle();
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final int getListContentMargin() {
        return EComABUtils.getLiveListCardContentMargin();
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final AbsLiveBizWindowLayoutAbility getLiveBizWindowLayoutAbility() {
        return new AbsLiveBizWindowLayoutAbility() { // from class: X.0OWW
            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
            public final String getBizTag() {
                return "ec_live_small_window";
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
            public final boolean enable() {
                boolean z = C1354860lFh.LIZ;
                return C1354860lFh.LIZ(getAbilityEnv());
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLayoutAbility
            public final FrameLayout.LayoutParams getCloseBtnLayoutParams(FrameLayout.LayoutParams layoutParams) {
                ECLogService.INSTANCE.tag("LiveBizWindowLayoutAbility").d("getCloseBtnLayoutParams");
                if (layoutParams != null) {
                    layoutParams.gravity = 8388611;
                    return layoutParams;
                }
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLayoutAbility
            public final FrameLayout.LayoutParams getMuteBtnLayoutParams(FrameLayout.LayoutParams layoutParams) {
                ECLogService.INSTANCE.tag("LiveBizWindowLayoutAbility").d("getMuteBtnLayoutParams");
                if (layoutParams != null) {
                    layoutParams.gravity = 8388613;
                    return layoutParams;
                }
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLayoutAbility
            public final RelativeLayout.LayoutParams getBizWindowLayoutParams(int i, int i2, RelativeLayout.LayoutParams layoutParams) {
                Object objCreateFailure;
                int iDoubleValue;
                try {
                    objCreateFailure = Double.valueOf(((i2 * 1.0d) / i) * UtilityKotlinExtentionsKt.LIZJ(100));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.sma16.abi.liv363", "gbizwilayp", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Double d = (Double) objCreateFailure;
                if (d == null || (iDoubleValue = (int) d.doubleValue()) <= 0 || layoutParams == null) {
                    return null;
                }
                layoutParams.width = UtilityKotlinExtentionsKt.LIZJ(100);
                layoutParams.height = iDoubleValue;
                return layoutParams;
            }
        };
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final AbsLiveBizWindowLogAbility getLiveBizWindowLogAbility() {
        return new AbsLiveBizWindowLogAbility() { // from class: X.0OWX
            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
            public final String getBizTag() {
                return "ec_live_small_window";
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
            public final boolean enable() {
                boolean z = C1354860lFh.LIZ;
                return C1354860lFh.LIZ(getAbilityEnv());
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLogAbility
            public final Map<String, String> getBizExtra(boolean z) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("is_ecom_live_small_window", ProfileManager.VERSION);
                return linkedHashMap;
            }
        };
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final AbsLiveBizWindowWidgetAbility getLiveBizWindowWidgetAbility() {
        return new AbsLiveBizWindowWidgetAbility() { // from class: X.0zUk
            public C1902330zUi LIZIZ;

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
            public final String getBizTag() {
                return "ec_live_small_window";
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
            public final boolean enable() {
                boolean z = C1354860lFh.LIZ;
                return C1354860lFh.LIZ(getAbilityEnv());
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowWidgetAbility
            public final void onAttach() {
                ECLogService.INSTANCE.tag("LiveBizWindowWidgetAbility").d("onAttach");
                C1902330zUi c1902330zUi = this.LIZIZ;
                if (c1902330zUi != null) {
                    c1902330zUi.LIZIZ();
                }
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowWidgetAbility
            public final void onBizInteractViewClick() {
                C1902310zUg c1902310zUg;
                C1902330zUi c1902330zUi = this.LIZIZ;
                if (c1902330zUi != null) {
                    InterfaceC1902450zUu interfaceC1902450zUu = c1902330zUi.g;
                    if ((interfaceC1902450zUu instanceof C1902310zUg) && (c1902310zUg = (C1902310zUg) interfaceC1902450zUu) != null && c1902310zUg.b != null) {
                        c1902310zUg.LIZIZ("click");
                    }
                }
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowWidgetAbility
            public final void onDetach() {
                ECLogService.INSTANCE.tag("LiveBizWindowWidgetAbility").d("onDetach");
                C1902330zUi c1902330zUi = this.LIZIZ;
                if (c1902330zUi != null) {
                    c1902330zUi.LIZJ();
                }
            }

            @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowWidgetAbility
            public final View getBizInteractView(Context context, int i, int i2) {
                ECLogService.INSTANCE.tag("LiveBizWindowWidgetAbility").d("getBizInteractView");
                C1902330zUi c1902330zUi = null;
                EcomLiveBizWindowAbilityEnv ecomLiveBizWindowAbilityEnvInvoke = null;
                if (context != null) {
                    final C1902330zUi c1902330zUi2 = new C1902330zUi(context);
                    Function0<EcomLiveBizWindowAbilityEnv> abilityEnv = getAbilityEnv();
                    if (abilityEnv != null) {
                        ecomLiveBizWindowAbilityEnvInvoke = abilityEnv.invoke();
                    }
                    c1902330zUi2.a = ecomLiveBizWindowAbilityEnvInvoke;
                    CarouselView carouselView = c1902330zUi2.e;
                    if (carouselView != null) {
                        Context context2 = carouselView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C1902310zUg c1902310zUg = new C1902310zUg(context2);
                        Context context3 = carouselView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        C1902310zUg c1902310zUg2 = new C1902310zUg(context3);
                        carouselView.j = c1902310zUg;
                        carouselView.k = c1902310zUg2;
                        c1902310zUg.getView();
                        carouselView.addView(c1902310zUg);
                        c1902310zUg2.getView();
                        carouselView.addView(c1902310zUg2);
                        c1902310zUg2.getView();
                        c1902310zUg2.setTranslationY(carouselView.g);
                        c1902310zUg2.setAlpha(0.0f);
                        carouselView.setCarouseViewListener(new InterfaceC1902440zUt() { // from class: X.0zUl
                            @Override // X.InterfaceC1902440zUt
                            public final void LIZ() {
                                c1902330zUi2.LJ(false);
                            }

                            @Override // X.InterfaceC1902440zUt
                            public final void LIZLLL() {
                                c1902330zUi2.LJ(true);
                            }

                            @Override // X.InterfaceC1902440zUt
                            public final void LIZIZ(InterfaceC1902450zUu interfaceC1902450zUu) {
                                C1902330zUi c1902330zUi3 = c1902330zUi2;
                                c1902330zUi3.h = interfaceC1902450zUu;
                                c1902330zUi3.LIZLLL(false);
                            }

                            @Override // X.InterfaceC1902440zUt
                            public final void LIZJ(InterfaceC1902450zUu interfaceC1902450zUu) {
                                C1902310zUg c1902310zUg3;
                                c1902330zUi2.g = interfaceC1902450zUu;
                                Long lLIZJ = null;
                                if ((interfaceC1902450zUu instanceof C1902310zUg) && (c1902310zUg3 = (C1902310zUg) interfaceC1902450zUu) != null) {
                                    C1902320zUh data = c1902310zUg3.getData();
                                    if (data != null) {
                                        Integer numLIZLLL = data.LIZLLL();
                                        int type = LabelType.EXPLAIN.getType();
                                        if (numLIZLLL != null && numLIZLLL.intValue() == type) {
                                            return;
                                        }
                                    }
                                    Set<Long> hasSeeId = c1902330zUi2.getHasSeeId();
                                    C1902320zUh data2 = c1902310zUg3.getData();
                                    if (data2 != null) {
                                        lLIZJ = data2.LIZJ();
                                    }
                                    hasSeeId.add(lLIZJ);
                                }
                            }
                        });
                        carouselView.LIZLLL();
                    }
                    c1902330zUi = c1902330zUi2;
                }
                this.LIZIZ = c1902330zUi;
                return c1902330zUi;
            }
        };
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final int videoReplayABValue() {
        return ECSettingKeys.getLIVE_REPLAY_OPTIMIZE();
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void destroyTickManager() {
        C0OWD c0owd = C0OR7.LIZ;
        if (!c0owd.c.booleanValue()) {
            c0owd.LIZ();
        }
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void doPromotionListCartEntryIconMotion() {
        C0OWG c0owgLJJJJJL = PromotionListController.LJJJJJL();
        if (c0owgLJJJJJL != null && c0owgLJJJJJL.isDialogShowing()) {
            c0owgLJJJJJL.doPromotionListCartEntryIconMotion();
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final IECLiveReplayService getECLiveReplayService() {
        if (this.LIZIZ == null) {
            LIZIZ();
        }
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void injectMessage() {
        ECSdk.INSTANCE.getService(IAdapterService.class, new AObjectS108S0000000_14(1));
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final boolean isEnterLiveRoom() {
        C2271271DoQ c2271271DoQ = ControllerCenter.LIZ;
        return !ControllerCenter.LIZIZ.isEmpty();
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final boolean isProductDetailPageExpanded() {
        return ExtraController.LJJIJL().LJJJI();
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void pauseReplayVideo() {
        if (this.LIZ == null) {
            LIZIZ();
        }
        C0OKE c0oke = this.LIZ;
        if (c0oke != null) {
            c0oke.pauseReplayVideo();
        }
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void resumeReplayVideo() {
        if (this.LIZ == null) {
            LIZIZ();
        }
        C0OKE c0oke = this.LIZ;
        if (c0oke != null) {
            c0oke.resumeReplayVideo();
        }
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final boolean shouldUseClearScreenAbilityFromCard() {
        if (EComABUtils.useClearScreenAbilityFromCard() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void updatePromotionList() {
        C0OWG c0owgLJJJJJL = PromotionListController.LJJJJJL();
        if (c0owgLJJJJJL != null) {
            c0owgLJJJJJL.vA(false);
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void callInjection() {
        ECLiveEntranceMonitor.trace("callInjection", "ECLiveCommerceService", false);
        ECSdk.INSTANCE.getService(IAdapterService.class, new AObjectS108S0000000_14(0));
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final View getPromotionListCartEntryIconView() {
        C0OWG c0owgLJJJJJL = PromotionListController.LJJJJJL();
        if (c0owgLJJJJJL != null && c0owgLJJJJJL.isDialogShowing()) {
            return c0owgLJJJJJL.Z9();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final float[] getPromotionListCartLocalCartEntryLoc() {
        C0OWG c0owgLJJJJJL = PromotionListController.LJJJJJL();
        if (c0owgLJJJJJL != null && c0owgLJJJJJL.isDialogShowing()) {
            return c0owgLJJJJJL.xc();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final String getPromotionListEntranceInfo() {
        C0OWG c0owgLJJJJJL = PromotionListController.LJJJJJL();
        if (c0owgLJJJJJL != null) {
            return C622130OLo.LJIIL(c0owgLJJJJJL.gS(), "live_list_card", C622130OLo.LIZ);
        }
        return C622130OLo.LJ("live_list_card");
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final RoomInfo getRoomInfo() {
        C0OV6 c0ov6LJJIJIL = C0OV6.LJJIJIL();
        return new RoomInfo(c0ov6LJJIJIL.LJJJJJL(), c0ov6LJJIJIL.LJJJJI(), Boolean.valueOf(c0ov6LJJIJIL.LJJJLIIL()));
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final boolean isCartShow() {
        C2346411GmK c2346411GmKLJIILLIIL = C0OV6.LJJIJIL().LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null) {
            return c2346411GmKLJIILLIIL.sl1().getValue().booleanValue();
        }
        return false;
    }

    public final void LIZIZ() {
        if (this.LIZJ == null) {
            this.LIZJ = C2400341Ir7.LIZ();
        }
        C0OWM c0owm = this.LIZJ;
        c0owm.getClass();
        C0OWM c0owm2 = c0owm.LJII;
        c0owm2.LIZIZ.getClass();
        c0owm2.LIZJ.getClass();
        C0OFN c0ofn = new C0OKE() { // from class: X.0OFN
            @Override // X.C0OKE
            public final void resumeReplayVideo() {
                C0OFP c0ofp;
                WeakReference<C0OFP> weakReference = C0OFO.LIZ;
                if (weakReference != null && (c0ofp = weakReference.get()) != null) {
                    c0ofp.LIZLLL();
                }
            }

            @Override // X.C0OKE
            public final void pauseReplayVideo() {
                C0OFP c0ofp;
                WeakReference<C0OFP> weakReference = C0OFO.LIZ;
                if (weakReference != null && (c0ofp = weakReference.get()) != null) {
                    C620210OEe.LIZIZ("VideoPlayBackPlayController", "playVideo");
                    c0ofp.LIZIZ.playVideo();
                }
            }

            @Override // X.C0OKE
            public final C0OFM getExplainPlaybackFragment(Bundle bundle) {
                String str = C0OFM.k;
                return C0OFE.LIZ(bundle);
            }

            @Override // X.C0OKE
            public final void LIZ(Context context, Uri uri) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Intent intent = new Intent(context, (Class<?>) ExplainPlaybackActivity.class);
                intent.putExtra("key_explain_play_back_schema", string);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                C620210OEe.LIZIZ("ExplainPlaybackService", "open new shopping playback");
            }
        };
        Preconditions.checkNotNullFromProvides(c0ofn);
        this.LIZ = c0ofn;
        c0owm2.LIZLLL.getClass();
        C620920OGx c620920OGx = new C620920OGx();
        Preconditions.checkNotNullFromProvides(c620920OGx);
        this.LIZIZ = c620920OGx;
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final boolean hideListExplainingAnimForLowDevice() {
        if (!C0OWY.LIZIZ() && !C0OWY.LIZ()) {
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) EComABUtils.getLiveSettingValue("list_cell_explaining_anim_degrade_enable", bool);
            Boolean bool3 = (Boolean) EComABUtils.getLiveSettingValue("live_ecom_animation_degrade_strategy_switch", bool);
            if (bool2.booleanValue() && bool3.booleanValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void startTickManager() {
        C0OWD c0owd = C0OR7.LIZ;
        C0OWF c0owf = c0owd.b;
        if (c0owf != null && c0owf.LIZIZ()) {
            return;
        }
        c0owd.c = Boolean.FALSE;
        ((CopyOnWriteArrayList) c0owd.a).clear();
        C0OWF c0owf2 = new C0OWF(c0owd);
        c0owd.b = c0owf2;
        synchronized (c0owf2) {
            c0owf2.a = false;
            c0owf2.b = true;
            C0ISU c0isu = c0owf2.c;
            c0isu.sendMessage(c0isu.obtainMessage(1));
        }
    }

    public C0OWC() {
        ECRouterManager eCRouterManager = ECRouterManager.INSTANCE;
        eCRouterManager.addRouter(new IECRouter() { // from class: X.0OKD
            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final String schema() {
                return "shopping/playback";
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean supportDeepLink() {
                return IECRouter.DefaultImpls.supportDeepLink(this);
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean open(Context context, Uri uri, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                C0OWC c0owc = C0OWC.LIZLLL;
                Boolean boolValueOf = Boolean.valueOf(z);
                if (c0owc.LIZ == null) {
                    c0owc.LIZIZ();
                }
                C0OKE c0oke = c0owc.LIZ;
                if (c0oke != null) {
                    boolValueOf.booleanValue();
                    c0oke.LIZ(context, uri);
                    return true;
                }
                return true;
            }
        });
        eCRouterManager.addRouter(new IECRouter() { // from class: X.0OND
            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final String schema() {
                return "shopping_live_redirect_router";
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean supportDeepLink() {
                return IECRouter.DefaultImpls.supportDeepLink(this);
            }

            @Override // com.bytedance.android.ec.base.router.IECRouter
            public final boolean open(Context context, Uri uri, boolean z) throws JSONException {
                String strLIZ;
                String strOptString;
                String strOptString2;
                String roomAnchorId;
                String roomId;
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                String queryParameter = uri.getQueryParameter("source_btm_token");
                String queryParameter2 = uri.getQueryParameter("url");
                if (queryParameter2 == null || (strLIZ = C5804027z.LIZ(queryParameter2, "source_btm_token", queryParameter)) == null) {
                    return false;
                }
                int iLJIILJJIL = C337620D5h.LJIILJJIL(uri.getQueryParameter("type"), 0);
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(uri.getQueryParameter(MiPushMessage.KEY_EXTRA));
                if (iLJIILJJIL == RedirectType.SEARCH.getValue()) {
                    Object obj = null;
                    if (jSONObjectOrNull != null) {
                        strOptString = jSONObjectOrNull.optString("room_id");
                    } else {
                        strOptString = null;
                    }
                    if (jSONObjectOrNull == null || (strOptString2 = jSONObjectOrNull.optString("ecom_entrance_form")) == null) {
                        strOptString2 = "";
                    }
                    ECRoomState eCRoomStateLJJJJZ = ControllerCenter.LIZLLL(strOptString, null).LJJJJZ();
                    if (eCRoomStateLJJJJZ != null) {
                        roomAnchorId = eCRoomStateLJJJJZ.getRoomAnchorId();
                        roomId = eCRoomStateLJJJJZ.getRoomId();
                        eCRoomStateLJJJJZ.getRoomUniqueKey();
                    } else {
                        roomAnchorId = null;
                        roomId = null;
                    }
                    ECEventUtilsV2.LIZ.getClass();
                    JSONObject jSONObjectLJFF = ECEventUtilsV2.LJFF(strOptString2, null, null);
                    jSONObjectLJFF.put("ecom_entrance_form", strOptString2);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF);
                    try {
                        objCreateFailure = Json.INSTANCE.toJson(new ECUIPromotionLiveListConfig(EComABUtils.shouldShowFindSimilar(), EComABUtils.getSimilarConfig().getTitle(), true, null));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ro.ecl39", "op", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    ECRouterService.INSTANCE.openSchema(context, C621340OIn.LIZ(strLIZ, roomAnchorId, roomId, null, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, (String) obj));
                    return true;
                }
                ECRouterService.INSTANCE.openSchema(context, strLIZ);
                return true;
            }
        });
        LiveCommerceBridgeProvider liveCommerceBridgeProvider = LiveCommerceBridgeProvider.LIZ;
        liveCommerceBridgeProvider.getClass();
        ECBridgeProviderInjector.Companion.getINSTANCE().injectExternalBridges(liveCommerceBridgeProvider);
        LiveCommerceMessageProvider.LIZ.LIZLLL();
        C2345741GlF c2345741GlF = new InterfaceC624900OWf() { // from class: X.1GlF
            @Override // X.InterfaceC624900OWf
            public final Map<String, AbstractC624930OWi<?>> LIZ() {
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("tab_resort", new LiveListTabResortAbility()), TuplesKt.to("show_dialog", new C2345821GlN()), TuplesKt.to("biz_change_store", new AbstractC624930OWi<ECBizParamsChangeStore>() { // from class: X.0OYF
                    @Override // X.AbstractC624930OWi
                    public final void LIZ(Context context, ECBizParamsChangeStore eCBizParamsChangeStore, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
                        ECBizParamsChangeStore eCBizParamsChangeStore2 = eCBizParamsChangeStore;
                        if (context != null && eCBizParamsChangeStore2 != null) {
                            ALambdaS133S0400000_14 aLambdaS133S0400000_14 = new ALambdaS133S0400000_14(this, context, eCBizParamsChangeStore2, interfaceC2346711Gmo, 0);
                            C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
                            FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                            filterNullArrayList.add(new C19884812kN("store_id", eCBizParamsChangeStore2.getStoreId()));
                            String str = C0OYD.LJJJJLI;
                            String strLJJJJJL = c0ov6LIZLLL.LJJJJJL();
                            String strLJJJJI = c0ov6LIZLLL.LJJJJI();
                            String strLJJJJIZL = c0ov6LIZLLL.LJJJJIZL();
                            InterfaceC621870OKo interfaceC621870OKo = new InterfaceC621870OKo() { // from class: X.0WN5
                                @Override // X.InterfaceC621870OKo
                                public final void LIZ(SsResponse<String> response) {
                                    Intrinsics.checkNotNullParameter(response, "response");
                                }
                            };
                            String str2 = C0OY9.LIZ;
                            filterNullArrayList.add(C19884912kO.LIZ("room_id", strLJJJJJL));
                            if (ECAppInfoService.INSTANCE.isSaas()) {
                                filterNullArrayList.add(C19884912kO.LIZ("author_open_id", strLJJJJI));
                            } else {
                                filterNullArrayList.add(C19884912kO.LIZ("author_id", strLJJJJI));
                            }
                            filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", strLJJJJIZL));
                            Disposable disposableSubscribe = C0OY9.LIZIZ(str, new C19887512ko(filterNullArrayList, interfaceC621870OKo, C778930UaG.class, str)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS903S0100000_19(aLambdaS133S0400000_14, (Function0<? extends ArrayList<C0A26>>) 49), 312), new AConsumerS102S0100000_15((Function1) AFLambdaS377S0000000_19.get$arr$(87), 312));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                            C0OGU.LIZIZ(disposableSubscribe);
                            return;
                        }
                        if (interfaceC2346711Gmo == null) {
                            return;
                        }
                        interfaceC2346711Gmo.onFail(0, null);
                    }
                }), TuplesKt.to("open_schema", new AbstractC624930OWi<ECJumpData>() { // from class: X.0OLe
                    @Override // X.AbstractC624930OWi
                    public final void LIZ(Context context, ECJumpData eCJumpData, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) throws JSONException {
                        String url;
                        IECHostRouterManager iECHostRouterManager;
                        AbsBaseParams absBaseParams;
                        LiveRoomParams liveRoomParams;
                        AbsBaseParams absBaseParams2;
                        PageParams pageParams;
                        ECJumpData eCJumpData2 = eCJumpData;
                        if (eCJumpData2 != null) {
                            url = eCJumpData2.getUrl();
                        } else {
                            url = null;
                        }
                        if (url != null && url.length() != 0) {
                            UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(url);
                            boolean z = obj instanceof AbsBaseParams;
                            if (z && (absBaseParams2 = (AbsBaseParams) obj) != null && (pageParams = (PageParams) absBaseParams2.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class))) != null) {
                                BtmUtilsKt.LIZJ(urlBuilderV2, BtmUtilsKt.LIZLLL(PageFinder.via(pageParams.getBtmPageId()), pageParams.getBtm()));
                            }
                            if (eCJumpData2.getAppendParamsType() == 1 && z && (absBaseParams = (AbsBaseParams) obj) != null && (liveRoomParams = (LiveRoomParams) absBaseParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class))) != null) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    String groupId = liveRoomParams.getGroupId();
                                    if (groupId != null) {
                                        jSONObject.put("group_id", groupId);
                                    }
                                    jSONObject.put("room_id", liveRoomParams.getRoomId());
                                    jSONObject.put("request_id", liveRoomParams.getRequestId());
                                    jSONObject.put("action_type", liveRoomParams.getActionType());
                                    jSONObject.put("enter_from_merge", liveRoomParams.getEnterFromMerge());
                                    jSONObject.put("enter_method", liveRoomParams.getEnterMethod());
                                    String strIsOtherChannel = liveRoomParams.isOtherChannel();
                                    if (strIsOtherChannel != null) {
                                        jSONObject.put("is_other_channel", strIsOtherChannel);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.eve.abi.liv398", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                    ECExceptionMonitor.ensureNotReachHere(e);
                                }
                                urlBuilderV2.addOrReplaceParam("source_info", jSONObject);
                            }
                            if (Intrinsics.areEqual(eCJumpData2.getUseHostRouter(), Boolean.TRUE)) {
                                IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                                if (iECHostService != null && (iECHostRouterManager = iECHostService.getIECHostRouterManager()) != null) {
                                    iECHostRouterManager.openSchema(context, urlBuilderV2.build());
                                }
                            } else {
                                UtilityKotlinExtentionsKt.LIZLLL(context, eCJumpData2.getUrl(), new ALambdaS951S0100000_14(urlBuilderV2, 2));
                            }
                            if (interfaceC2346711Gmo != null) {
                                interfaceC2346711Gmo.onSuccess();
                                return;
                            }
                            return;
                        }
                        if (interfaceC2346711Gmo != null) {
                            interfaceC2346711Gmo.onFail(0, null);
                        }
                    }
                }), TuplesKt.to("showPopCard", new AbstractC624930OWi<JSONObject>() { // from class: X.0ONF
                    public static final String LIZ = C0ONF.class.getSimpleName();

                    @Override // X.AbstractC624930OWi
                    public final void LIZ(Context context, JSONObject jSONObject, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
                        int iOptInt;
                        C0OTA c0ota;
                        ECUIPromotion value;
                        String promotionId;
                        String str;
                        Object objFromJson;
                        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl1;
                        JSONObject jSONObject2 = jSONObject;
                        if (jSONObject2 != null) {
                            iOptInt = jSONObject2.optInt("enable_cache", 0);
                        } else {
                            iOptInt = 0;
                        }
                        IBottomRightCardManager iBottomRightCardManagerLJJIJLIJ = ControllerCenter.LJFF(null, null).LJJIJLIJ();
                        if (iBottomRightCardManagerLJJIJLIJ instanceof C0OTA) {
                            c0ota = (C0OTA) iBottomRightCardManagerLJJIJLIJ;
                        } else {
                            c0ota = null;
                        }
                        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                        if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyHl1 = c2346411GmKLJIILLIIL.hl1()) != null) {
                            value = interfaceC1162704ZyHl1.getValue();
                        } else {
                            value = null;
                        }
                        ECLogService eCLogService = ECLogService.INSTANCE;
                        String TAG = LIZ;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(TAG);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("execute ShowPopCard ability, params=");
                        sb.append(jSONObject2);
                        sb.append(", cachePromotionId=");
                        if (value != null) {
                            promotionId = value.getPromotionId();
                        } else {
                            promotionId = null;
                        }
                        sb.append(promotionId);
                        sb.append(", title=");
                        if (value != null) {
                            str = value.title;
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        eCLoggerTag.d(StringBuilderCache.release(sb));
                        if (iOptInt > 0 && value != null) {
                            if (c0ota != null) {
                                value.appendExtraEventParams("pop_card_show_type", "2");
                                try {
                                    Gson gson = new Gson();
                                    objFromJson = gson.fromJson(gson.toJson(value), ECUIPromotion.class);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.eve.abi.liv739", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                    ECExceptionMonitor.ensureNotReachHere(e);
                                    objFromJson = null;
                                }
                                ECUIPromotion eCUIPromotion = (ECUIPromotion) objFromJson;
                                if (eCUIPromotion != null) {
                                    eCUIPromotion.showTimestamp = Long.valueOf(System.currentTimeMillis());
                                    Map<String, String> extraEventParams = eCUIPromotion.getExtraEventParams();
                                    if (extraEventParams != null) {
                                        extraEventParams.remove("card_exposure_time");
                                    }
                                    c0ota.LJIIJ(eCUIPromotion, true, "auto_host", null);
                                }
                            }
                        } else if (c0ota != null) {
                            c0ota.LJI(null, false, null, null, null, null, null);
                        }
                        if (interfaceC2346711Gmo != null) {
                            interfaceC2346711Gmo.onSuccess();
                        }
                    }
                }), TuplesKt.to("add_cart", new C0OS9()), TuplesKt.to("show_toast", new AbstractC624930OWi<JSONObject>() { // from class: X.1GlY
                    @Override // X.AbstractC624930OWi
                    public final void LIZ(Context context, JSONObject jSONObject, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
                        JSONObject jSONObject2 = jSONObject;
                        if (context != null && jSONObject2 != null) {
                            String strOptString = jSONObject2.optString("toast");
                            int iOptInt = jSONObject2.optInt("toast_type", 0);
                            if (iOptInt != 1) {
                                if (iOptInt != 2) {
                                    if (iOptInt != 3) {
                                        C0OP7.LJIILLIIL(context, strOptString);
                                    } else {
                                        ECToast.INSTANCE.showToast(context, strOptString, null);
                                    }
                                } else {
                                    UIUtils.displayToast(context, strOptString);
                                }
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, strOptString, 0));
                            }
                            if (interfaceC2346711Gmo != null) {
                                interfaceC2346711Gmo.onSuccess();
                                return;
                            }
                            return;
                        }
                        if (interfaceC2346711Gmo == null) {
                            return;
                        }
                        interfaceC2346711Gmo.onFail(0, null);
                    }
                }), TuplesKt.to("live_list_show_add_cart_motion", new C2345761GlH()), TuplesKt.to("pop_card_show", new AbstractC624930OWi<JSONObject>() { // from class: X.0ONF
                    public static final String LIZ = C0ONF.class.getSimpleName();

                    @Override // X.AbstractC624930OWi
                    public final void LIZ(Context context, JSONObject jSONObject, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
                        int iOptInt;
                        C0OTA c0ota;
                        ECUIPromotion value;
                        String promotionId;
                        String str;
                        Object objFromJson;
                        InterfaceC1162704Zy<ECUIPromotion> interfaceC1162704ZyHl1;
                        JSONObject jSONObject2 = jSONObject;
                        if (jSONObject2 != null) {
                            iOptInt = jSONObject2.optInt("enable_cache", 0);
                        } else {
                            iOptInt = 0;
                        }
                        IBottomRightCardManager iBottomRightCardManagerLJJIJLIJ = ControllerCenter.LJFF(null, null).LJJIJLIJ();
                        if (iBottomRightCardManagerLJJIJLIJ instanceof C0OTA) {
                            c0ota = (C0OTA) iBottomRightCardManagerLJJIJLIJ;
                        } else {
                            c0ota = null;
                        }
                        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
                        if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyHl1 = c2346411GmKLJIILLIIL.hl1()) != null) {
                            value = interfaceC1162704ZyHl1.getValue();
                        } else {
                            value = null;
                        }
                        ECLogService eCLogService = ECLogService.INSTANCE;
                        String TAG = LIZ;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(TAG);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("execute ShowPopCard ability, params=");
                        sb.append(jSONObject2);
                        sb.append(", cachePromotionId=");
                        if (value != null) {
                            promotionId = value.getPromotionId();
                        } else {
                            promotionId = null;
                        }
                        sb.append(promotionId);
                        sb.append(", title=");
                        if (value != null) {
                            str = value.title;
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        eCLoggerTag.d(StringBuilderCache.release(sb));
                        if (iOptInt > 0 && value != null) {
                            if (c0ota != null) {
                                value.appendExtraEventParams("pop_card_show_type", "2");
                                try {
                                    Gson gson = new Gson();
                                    objFromJson = gson.fromJson(gson.toJson(value), ECUIPromotion.class);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.eve.abi.liv739", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                    ECExceptionMonitor.ensureNotReachHere(e);
                                    objFromJson = null;
                                }
                                ECUIPromotion eCUIPromotion = (ECUIPromotion) objFromJson;
                                if (eCUIPromotion != null) {
                                    eCUIPromotion.showTimestamp = Long.valueOf(System.currentTimeMillis());
                                    Map<String, String> extraEventParams = eCUIPromotion.getExtraEventParams();
                                    if (extraEventParams != null) {
                                        extraEventParams.remove("card_exposure_time");
                                    }
                                    c0ota.LJIIJ(eCUIPromotion, true, "auto_host", null);
                                }
                            }
                        } else if (c0ota != null) {
                            c0ota.LJI(null, false, null, null, null, null, null);
                        }
                        if (interfaceC2346711Gmo != null) {
                            interfaceC2346711Gmo.onSuccess();
                        }
                    }
                }), TuplesKt.to("pop_card_close", new C2345831GlO()), TuplesKt.to("live_list_open", new C2345781GlJ()), TuplesKt.to("live_list_close", new C2345811GlM()), TuplesKt.to("live_list_refresh", new C2345751GlG()), TuplesKt.to("live_list_back_top", new C2345911GlW()), TuplesKt.to("change_list_component_visibility", new C2345801GlL()), TuplesKt.to("card_jump_to_detail", new C2345841GlP()), TuplesKt.to("card_jump_to_order", new C2345851GlQ()), TuplesKt.to("live_guide", new C2345791GlK()), TuplesKt.to("live_report_log", new C2345901GlV()), TuplesKt.to("redirect_api_path", new AbstractC624930OWi<LiveRoomRedirectInfo>() { // from class: X.0OYA
                    @Override // X.AbstractC624930OWi
                    public final void LIZ(Context context, LiveRoomRedirectInfo liveRoomRedirectInfo, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
                        C0OV6 c0ov6LIZLLL;
                        Map<String, String> linkedHashMap;
                        LiveRoomRedirectPriority liveRoomRedirectPriority;
                        long j;
                        long j2;
                        LiveRoomRedirectPriority liveRoomRedirectPriority2;
                        LiveRoomRedirectInfo liveRoomRedirectInfo2 = liveRoomRedirectInfo;
                        if (!(obj instanceof C0OV6) || (c0ov6LIZLLL = (C0OV6) obj) == null) {
                            c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
                        }
                        if (liveRoomRedirectInfo2 == null || (linkedHashMap = liveRoomRedirectInfo2.LIZ) == null) {
                            linkedHashMap = new LinkedHashMap<>();
                        }
                        if (liveRoomRedirectInfo2 == null || (liveRoomRedirectPriority = liveRoomRedirectInfo2.LIZIZ) == null) {
                            liveRoomRedirectPriority = LiveRoomRedirectPriority.UNDEFINED;
                        }
                        if (liveRoomRedirectInfo2 != null) {
                            j = liveRoomRedirectInfo2.LIZJ;
                        } else {
                            j = 0;
                        }
                        LiveRoomRedirectInfo liveRoomRedirectInfoLJJJJ = c0ov6LIZLLL.LJJJJ();
                        if (liveRoomRedirectInfoLJJJJ != null) {
                            j2 = liveRoomRedirectInfoLJJJJ.LIZJ;
                        } else {
                            j2 = 0;
                        }
                        LiveRoomRedirectInfo liveRoomRedirectInfoLJJJJ2 = c0ov6LIZLLL.LJJJJ();
                        if (liveRoomRedirectInfoLJJJJ2 == null || (liveRoomRedirectPriority2 = liveRoomRedirectInfoLJJJJ2.LIZIZ) == null) {
                            liveRoomRedirectPriority2 = LiveRoomRedirectPriority.UNDEFINED;
                        }
                        ECLogService eCLogService = ECLogService.INSTANCE;
                        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("LiveRedirectAbility");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("current: ");
                        sb.append(c0ov6LIZLLL.LJJJJ());
                        sb.append(" params: ");
                        sb.append(liveRoomRedirectInfo2);
                        eCLoggerTag.d(StringBuilderCache.release(sb));
                        if (liveRoomRedirectPriority.compareTo(liveRoomRedirectPriority2) < 0) {
                            ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("LiveRedirectAbility");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("current: ");
                            sb2.append(c0ov6LIZLLL.LJJJJ());
                            sb2.append(" params: ");
                            sb2.append(liveRoomRedirectInfo2);
                            sb2.append(" priority < currPriority");
                            eCLoggerTag2.i(StringBuilderCache.release(sb2));
                            return;
                        }
                        if (j > 0 && j > j2) {
                            c0ov6LIZLLL.LJJLIIIJJI(linkedHashMap, liveRoomRedirectPriority, j);
                        } else {
                            c0ov6LIZLLL.LJJLIIIJJI(linkedHashMap, liveRoomRedirectPriority, 0L);
                        }
                        if (interfaceC2346711Gmo == null) {
                            return;
                        }
                        interfaceC2346711Gmo.onSuccess();
                    }
                }), TuplesKt.to("open_product_detail", new C2345861GlR()));
            }
        };
        Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
        C623880OSh.LIZ().LIZ = c2345741GlF;
        LigoComponentRegistry value = LigoComponentRegistry.LIZIZ.getValue();
        Uri uri = Uri.parse("led://ec_live_promotion_card");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        value.register(uri, new ILigoViewComponent() { // from class: X.0OIX
            public String LIZ;

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewComponent
            public final void unload(View view) {
                ILivePromotionCard iLivePromotionCard;
                Intrinsics.checkNotNullParameter(view, "view");
                Object tag = view.getTag(R.id.gyu);
                if ((tag instanceof ILivePromotionCard) && (iLivePromotionCard = (ILivePromotionCard) tag) != null) {
                    iLivePromotionCard.release();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:85:0x01d7  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.view.View LIZ(android.view.ViewGroup r35, com.bytedance.android.ec.model.live.ligo.DynamicRegion r36) {
                /*
                    Method dump skipped, instructions count: 481
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0OIX.LIZ(android.view.ViewGroup, com.bytedance.android.ec.model.live.ligo.DynamicRegion):android.view.View");
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewComponent
            public final void updateView(View view, DynamicRegion data) {
                ViewGroup viewGroup;
                JSONObject jSONObjectOrNull;
                String regionParams;
                int i;
                Object obj;
                String str;
                DynamicRegion dynamicRegion;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(data, "data");
                if (!(view instanceof ViewGroup) || (viewGroup = (ViewGroup) view) == null || (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(data.getRegionParams())) == null) {
                    return;
                }
                if (viewGroup.getChildCount() == 0) {
                    View viewLIZ = LIZ(viewGroup, data);
                    if (viewLIZ != null) {
                        viewGroup.addView(viewLIZ);
                        return;
                    }
                    return;
                }
                Object tag = view.getTag(R.id.gyv);
                if ((tag instanceof DynamicRegion) && (dynamicRegion = (DynamicRegion) tag) != null) {
                    regionParams = dynamicRegion.getRegionParams();
                } else {
                    regionParams = null;
                }
                JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(regionParams);
                if (jSONObjectOrNull2 != null) {
                    String strOptString = jSONObjectOrNull2.optString("room_id");
                    String strOptString2 = jSONObjectOrNull2.optString("author_id");
                    String strOptString3 = jSONObjectOrNull2.optString("sec_author_id");
                    JSONObject jSONObjectOptJSONObject = jSONObjectOrNull2.optJSONObject("entrance_info");
                    String strOptString4 = jSONObjectOrNull2.optString("ecom_entrance_from");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOrNull2.optJSONObject("btm");
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOrNull.optJSONObject("list_skin_helper");
                    String strOptString5 = jSONObjectOrNull.optString("room_id");
                    String strOptString6 = jSONObjectOrNull.optString("author_id");
                    String strOptString7 = jSONObjectOrNull.optString("sec_author_id");
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOrNull.optJSONObject("entrance_info");
                    String strOptString8 = jSONObjectOrNull.optString("ecom_entrance_from");
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOrNull.optJSONObject("btm");
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOrNull.optJSONObject("list_skin_helper");
                    if (!Intrinsics.areEqual(strOptString5, strOptString) || !Intrinsics.areEqual(strOptString6, strOptString2) || !Intrinsics.areEqual(strOptString7, strOptString3) || !Intrinsics.areEqual(jSONObjectOptJSONObject4, jSONObjectOptJSONObject) || !Intrinsics.areEqual(strOptString8, strOptString4) || !Intrinsics.areEqual(jSONObjectOptJSONObject5, jSONObjectOptJSONObject2) || !Intrinsics.areEqual(jSONObjectOptJSONObject3, jSONObjectOptJSONObject6)) {
                        View viewLIZ2 = LIZ(viewGroup, data);
                        if (viewLIZ2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                            viewGroup.addView(viewLIZ2);
                            return;
                        }
                        return;
                    }
                }
                View childAt = viewGroup.getChildAt(0);
                if (jSONObjectOrNull.optInt("visible") == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                childAt.setVisibility(i);
                try {
                    String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(jSONObjectOrNull.optString("promotion"));
                    if (strTakeIfNotEmpty != null) {
                        ECPromotion eCPromotion = (ECPromotion) GsonHelper.get().fromJson(strTakeIfNotEmpty, ECPromotion.class);
                        long jOptLong = jSONObjectOrNull.optLong("server_time");
                        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
                        str = strTakeIfNotEmpty;
                        if (iLiveCommerceService != null) {
                            ECUIPromotion eCUIPromotionConvertPromotion = iLiveCommerceService.convertPromotion(eCPromotion, ((ViewGroup) view).getContext(), jOptLong, Boolean.FALSE, 0L);
                            str = strTakeIfNotEmpty;
                            if (eCUIPromotionConvertPromotion != null) {
                                Object tag2 = childAt.getTag(R.id.gyu);
                                str = strTakeIfNotEmpty;
                                if (tag2 instanceof ILivePromotionCard) {
                                    ILivePromotionCard iLivePromotionCard = (ILivePromotionCard) tag2;
                                    str = strTakeIfNotEmpty;
                                    if (iLivePromotionCard != null) {
                                        PromotionParams promotion = iLivePromotionCard.getPromotion();
                                        str = strTakeIfNotEmpty;
                                        if (promotion != null) {
                                            AbsBaseParams parent = promotion.getParent();
                                            str = strTakeIfNotEmpty;
                                            if (parent != null) {
                                                PromotionParams promotionParams = (PromotionParams) parent.buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(eCUIPromotionConvertPromotion));
                                                str = strTakeIfNotEmpty;
                                                if (promotionParams != null) {
                                                    iLivePromotionCard.LLLIL(promotionParams, UpdateType.UPDATE_ALL);
                                                    str = strTakeIfNotEmpty;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        str = null;
                    }
                    Result.m1866constructorimpl(str);
                    obj = str;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv.dy.com28.ro.pro102", "uv", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
                if (thM1869exceptionOrNullimpl != null) {
                    ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewComponent
            public final View createView(ViewGroup parent, DynamicRegion data, ILigoComponentHandler<?> iLigoComponentHandler) {
                String str;
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(data, "data");
                if (iLigoComponentHandler != null) {
                    str = (String) iLigoComponentHandler.getGlobalProperty("room_unique_key");
                } else {
                    str = null;
                }
                this.LIZ = str;
                FrameLayout frameLayout = new FrameLayout(parent.getContext());
                frameLayout.setTag(R.id.gyv, data);
                View viewLIZ = LIZ(frameLayout, data);
                if (viewLIZ != null) {
                    frameLayout.addView(viewLIZ);
                }
                Context context = frameLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                frameLayout.setBackgroundColor(PluginResourcesKt.color(context, R.color.white));
                return frameLayout;
            }
        });
        Uri uri2 = Uri.parse("ligo://native_view/promotion_card/related_horizontal_module");
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        value.register(uri2, new ILigoViewComponent() { // from class: X.0OLB
            public ILigoComponentHandler<C0OLF> LIZ;

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewComponent
            public final void unload(View view) {
                SearchCarryView searchCarryView;
                Intrinsics.checkNotNullParameter(view, "view");
                if ((view instanceof SearchCarryView) && (searchCarryView = (SearchCarryView) view) != null) {
                    searchCarryView.a.LIZLLL();
                    searchCarryView.b.LIZLLL();
                }
                this.LIZ = null;
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewComponent
            public final void updateView(View view, DynamicRegion data) {
                SearchCarryView searchCarryView;
                ECEventHistoryMap eCEventHistoryMapLLJJIJI;
                IPromotionJumpDispatcher iPromotionJumpDispatcherLLIIII;
                C622090OLk c622090OLkLJJIII;
                C0OLF c0olf;
                ILivePromotionCardContainerHandler iLivePromotionCardContainerHandlerLJLLLL;
                C0OLF c0olf2;
                C0OLF c0olf3;
                C0OLF c0olf4;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(data, "data");
                JsonUtil jsonUtil = JsonUtil.INSTANCE;
                String regionParams = data.getRegionParams();
                if (regionParams == null) {
                    regionParams = "";
                }
                C0OLC c0olc = (C0OLC) jsonUtil.fromJson(regionParams, C0OLC.class);
                Map<String, String> mapLJIIJ = null;
                if (view instanceof SearchCarryView) {
                    searchCarryView = (SearchCarryView) view;
                } else {
                    searchCarryView = null;
                }
                if (c0olc != null && searchCarryView != null) {
                    ILigoComponentHandler<C0OLF> iLigoComponentHandler = this.LIZ;
                    if (iLigoComponentHandler != null && (c0olf4 = (C0OLF) iLigoComponentHandler.getAbility()) != null) {
                        eCEventHistoryMapLLJJIJI = c0olf4.LLJJIJI();
                    } else {
                        eCEventHistoryMapLLJJIJI = null;
                    }
                    ILigoComponentHandler<C0OLF> iLigoComponentHandler2 = this.LIZ;
                    if (iLigoComponentHandler2 != null && (c0olf3 = (C0OLF) iLigoComponentHandler2.getAbility()) != null) {
                        iPromotionJumpDispatcherLLIIII = c0olf3.LLIIII();
                    } else {
                        iPromotionJumpDispatcherLLIIII = null;
                    }
                    ILigoComponentHandler<C0OLF> iLigoComponentHandler3 = this.LIZ;
                    if (iLigoComponentHandler3 != null && (c0olf2 = (C0OLF) iLigoComponentHandler3.getAbility()) != null) {
                        c622090OLkLJJIII = c0olf2.LJJIII();
                    } else {
                        c622090OLkLJJIII = null;
                    }
                    ILigoComponentHandler<C0OLF> iLigoComponentHandler4 = this.LIZ;
                    if (iLigoComponentHandler4 != null && (c0olf = (C0OLF) iLigoComponentHandler4.getAbility()) != null && (iLivePromotionCardContainerHandlerLJLLLL = c0olf.LJLLLL()) != null) {
                        mapLJIIJ = iLivePromotionCardContainerHandlerLJLLLL.LJIIJ();
                    }
                    searchCarryView.LIZ(c0olc, eCEventHistoryMapLLJJIJI, iPromotionJumpDispatcherLLIIII, c622090OLkLJJIII, mapLJIIJ);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewComponent
            public final View createView(ViewGroup parent, DynamicRegion data, ILigoComponentHandler<?> iLigoComponentHandler) {
                ECEventHistoryMap eCEventHistoryMapLLJJIJI;
                IPromotionJumpDispatcher iPromotionJumpDispatcherLLIIII;
                C622090OLk c622090OLkLJJIII;
                C0OLF c0olf;
                ILivePromotionCardContainerHandler iLivePromotionCardContainerHandlerLJLLLL;
                C0OLF c0olf2;
                C0OLF c0olf3;
                C0OLF c0olf4;
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(data, "data");
                JsonUtil jsonUtil = JsonUtil.INSTANCE;
                String regionParams = data.getRegionParams();
                if (regionParams == null) {
                    regionParams = "";
                }
                C0OLC c0olc = (C0OLC) jsonUtil.fromJson(regionParams, C0OLC.class);
                Map<String, String> mapLJIIJ = null;
                ILigoComponentHandler iLigoComponentHandler2 = iLigoComponentHandler;
                if (c0olc == null) {
                    return null;
                }
                if (iLigoComponentHandler == null) {
                    iLigoComponentHandler2 = null;
                }
                this.LIZ = iLigoComponentHandler2;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                SearchCarryView searchCarryView = new SearchCarryView(context);
                ILigoComponentHandler<C0OLF> iLigoComponentHandler3 = this.LIZ;
                if (iLigoComponentHandler3 != null && (c0olf4 = (C0OLF) iLigoComponentHandler3.getAbility()) != null) {
                    eCEventHistoryMapLLJJIJI = c0olf4.LLJJIJI();
                } else {
                    eCEventHistoryMapLLJJIJI = null;
                }
                ILigoComponentHandler<C0OLF> iLigoComponentHandler4 = this.LIZ;
                if (iLigoComponentHandler4 != null && (c0olf3 = (C0OLF) iLigoComponentHandler4.getAbility()) != null) {
                    iPromotionJumpDispatcherLLIIII = c0olf3.LLIIII();
                } else {
                    iPromotionJumpDispatcherLLIIII = null;
                }
                ILigoComponentHandler<C0OLF> iLigoComponentHandler5 = this.LIZ;
                if (iLigoComponentHandler5 != null && (c0olf2 = (C0OLF) iLigoComponentHandler5.getAbility()) != null) {
                    c622090OLkLJJIII = c0olf2.LJJIII();
                } else {
                    c622090OLkLJJIII = null;
                }
                ILigoComponentHandler<C0OLF> iLigoComponentHandler6 = this.LIZ;
                if (iLigoComponentHandler6 != null && (c0olf = (C0OLF) iLigoComponentHandler6.getAbility()) != null && (iLivePromotionCardContainerHandlerLJLLLL = c0olf.LJLLLL()) != null) {
                    mapLJIIJ = iLivePromotionCardContainerHandlerLJLLLL.LJIIJ();
                }
                searchCarryView.LIZ(c0olc, eCEventHistoryMapLLJJIJI, iPromotionJumpDispatcherLLIIII, c622090OLkLJJIII, mapLJIIJ);
                return searchCarryView;
            }
        });
        LIZJ(5000L, new ARunnableS149S0000000_14(0));
        LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new ARunnableS149S0000000_14(1));
        LIZJ(12000L, new ARunnableS149S0000000_14(2));
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void LIZ(String str) {
        LiveRoomProvider.INSTANCE.clearCache(str);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final String generateAddToCartEntranceInfo(HashMap<String, String> map) {
        return C622130OLo.LIZJ(map);
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void handleWebcastInRoomSchema(Map<String, Object> map) {
        EntryController.LJJIZ().LJJZZI(map);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void registerTickListener(TickListener tickListener) {
        C0OR7.LIZ.LIZIZ(tickListener);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final boolean tryPreloadGeckoChannels(List<String> list) {
        return ECPreloadGeckoChannelUtil.LIZIZ(2, list);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void unRegisterTickListener(TickListener tickListener) {
        C0OR7.LIZ.LIZJ(tickListener);
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final IExplainPlaybackFragment getExplainPlaybackFragment(Bundle bundle) {
        if (this.LIZ == null) {
            LIZIZ();
        }
        return this.LIZ.getExplainPlaybackFragment(bundle);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final LiveRoomParams getLiveRoomParams(String str) {
        return C0OV6.LJJLI(str, null).LJJJIL();
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void notifyPromotionNum(int i) {
        C622400OMp c622400OMpLIZ = C622400OMp.LIZ();
        c622400OMpLIZ.LIZ.onNext(new ModifiedPromotionEvent(i));
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void showCurrentInteractionUIOrExitRoom(String str) {
        ((IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)).excActionBySetting(str);
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final boolean showEnterRoomTicketExpandDialog(boolean z) {
        return C2345771GlI.LJJIJIL().LJJJJZ(z);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void showInteractionAndEnterRoom(String str) {
        ((IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)).showInteractionAndEnterRoom(str);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void showInteractionMask(String str) {
        ((IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)).showInteractionMask(str);
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService, com.bytedance.android.ec.common.api.ILiveCommerceService
    public final JSONObject getLiveShoppingData(int i) {
        InterfaceC621790OKg interfaceC621790OKgLJJIJLIJ = C0OV6.LJJIJIL().LJJIJLIJ();
        if (interfaceC621790OKgLJJIJLIJ != null) {
            return interfaceC621790OKgLJJIJLIJ.LJI(i);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final boolean initPlayFragmentEnv(Object obj) {
        if (obj instanceof IECLivePlayFragmentCreatedEnv) {
            ((IECLivePlayFragmentCreatedEnv) obj).registerToolbarHandler("CommerceCart", new ECToolbarHandler());
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final ILiveDrawerCommonFragment routeToFragment(Router router) {
        String path = router.getPath();
        Locale locale = Locale.ROOT;
        if (path.toLowerCase(locale).contains("ec://liveDrawerCommonFragment".toLowerCase(locale))) {
            LIZIZ();
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void switchFlashConfig(boolean z) throws JSONException {
        FlashController.LJJIJIL().LJJJJJL(z);
        boolean z2 = LynxAnchorPromotionListUtils.LIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("switch_on", C337620D5h.LJIILIIL(Boolean.valueOf(z)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.lyn35", "ufla1sal2sw", "org/json/JSONException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ECExceptionMonitor.ensureNotReachHere(message);
        }
        ECLiveHybridUtil.enqueueEvent("ecom.anchor.updateFlashSaleSwitch", jSONObject);
        C0OWG c0owgLJJJJJL = PromotionListController.LJJJJJL();
        if (c0owgLJJJJJL != null) {
            c0owgLJJJJJL.switchFlashConfig(z);
        }
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final boolean checkCampaign(ECPromotionCampaign eCPromotionCampaign, long j) {
        return C0OP7.LIZ(eCPromotionCampaign, j);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final ECUIPromotionV2 convertPromotionV2(C0OPG c0opg, String str) {
        return C0OP9.LIZ(c0opg, str);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void showToast(Context context, String str) {
        if (context != null) {
            C0OP7.LJIILLIIL(context, str);
        }
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void addExplainChangeListener(IExplainChangeListener iExplainChangeListener, String str) {
        C0OUN.LJJJJL(str, null).LJJJ().add(iExplainChangeListener);
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void chooseCategory(String str, String str2) {
        C0OWQ c0owqLJJIJL = FlashController.LJJIJIL().LJJIJL();
        if (c0owqLJJIJL != null) {
            c0owqLJJIJL.setCategory(str, str2);
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void hookECOMLiveParams(String str, Bundle bundle) {
        new ECLiveSchemaBuilder().hookECOMLiveParams(str, bundle);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void registerLiveCommerceMessageListener(String str, InterfaceC624400OUh interfaceC624400OUh) {
        MessageV2Controller.LJJJJIZL(str, null).LJJJ().add(interfaceC624400OUh);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void removeExplainChangeListener(IExplainChangeListener iExplainChangeListener, String str) {
        C0OUN.LJJJJL(str, null).LJJJ().remove(iExplainChangeListener);
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final boolean showExitRoomTicketExpandDialog(boolean z, Runnable runnable) {
        return C2345771GlI.LJJIJIL().LJJJJZI(z, runnable);
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final DialogFragment showLiveFlashFragment(Context context, Bundle bundle) {
        return FlashController.LJJIJIL().LJJJJLL(context, bundle, 0L);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void showSystemToast(Context context, String str) {
        TransmitHandler transmitHandler = C0OP7.LIZ;
        ECToast.INSTANCE.showToast(context, str, Boolean.TRUE);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void unregisterLiveCommerceMessageListener(String str, InterfaceC624400OUh interfaceC624400OUh) {
        MessageV2Controller.LJJJJIZL(str, null).LJJJ().remove(interfaceC624400OUh);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void updateProductDetailStatus(boolean z, int i) {
        ECLivePerformanceMonitor eCLivePerformanceMonitorLIZ = C0OWI.LIZ();
        if (eCLivePerformanceMonitorLIZ != null) {
            eCLivePerformanceMonitorLIZ.LJIILJJIL(3, z);
        }
    }

    public static void LIZJ(long j, Runnable runnable) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECLiveCommerceService_postAsyncInitTasks");
        transmitHandler.postDelayed(new ARunnableS350S0100000_14(runnable, 1), j);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final <T> T getLiveSettingValue(String str, T t2) {
        T t3;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (t3 = (T) iAdapterService.getLiveSettingsValue(str, t2)) != null) {
            return t3;
        }
        return t2;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final Fragment showLivePromotionListFragment(Context context, IOpenPromotionListParams iOpenPromotionListParams) {
        Fragment[] fragmentArr = {null};
        PromotionListController.LJJIJL().LLJLILLLLZIIL(context, "other", iOpenPromotionListParams, null, false, null, null, new AObjectS305S0100000_14(fragmentArr, 0));
        return fragmentArr[0];
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void startShowFloatInNextLifecycle(Activity activity, String str) {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            FloatExtra floatExtra = new FloatExtra();
            floatExtra.setRequestPage(str);
            liveWindowService.startShowFloatInNextLifecycle(activity, floatExtra);
        }
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void clearScreenUpon(int i, String str) {
        C0OWG c0owgLJJJJJL;
        if (!C1354970lFs.LIZ(EntryController.LJJIZ().LJJLIIIIJ())) {
            ECLiveClearScreenHelper.LIZ(i, getRoomInfo().getRoomId(), C0OV6.LJJIJIL().LJJIIZI());
        }
        if (str == "clear_screen_upon_list" && (c0owgLJJJJJL = PromotionListController.LJJJJJL()) != null) {
            if (i == 2) {
                c0owgLJJJJJL.JA(true);
            } else {
                c0owgLJJJJJL.JA(false);
            }
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void sendMessage(JSONObject jSONObject, Function1<JSONObject, Unit> function1) {
        if (jSONObject == null) {
            return;
        }
        if (jSONObject.optBoolean("SendTextEvent", false)) {
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null) {
                iECUserTrackerService.getMarketingService().postAction("live_send_comment_in_room", PostActionType.DO, "live");
                return;
            }
            return;
        }
        if (!jSONObject.optBoolean("onExitRoom", false)) {
            if (!jSONObject.optBoolean("applyNormalCoupon", false)) {
                return;
            }
            try {
                C2345771GlI.LJJIJIL().LJJJJJ();
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ecl13", "oapp1cou1fogusce", "java/lang/Throwable", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(th);
                return;
            }
        }
        try {
            C2345771GlI.LJJIJIL().LJJJJJL();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.liv.ecl13", "oclolivro", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th2);
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void setEnterRoomInfo(Context context, String str, Bundle bundle) {
        LiveRoomProvider.INSTANCE.setEnterRoomInfo(str, bundle);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final ILivePromotionCard createPromotionCard(ViewGroup viewGroup, LivePromotionCardArgument livePromotionCardArgument, boolean z) {
        if (z) {
            return new LivePromotionCardV2(viewGroup, livePromotionCardArgument);
        }
        return new LivePromotionCard(viewGroup, livePromotionCardArgument);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void toFullScreen(Activity activity, String str, Window window) {
        C0OWP c0owpLJJJI = C0OV6.LJJIJIL().LJJJI();
        if (c0owpLJJJI != null) {
            c0owpLJJJI.toFullScreen(activity, str, window);
        }
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void toHalfScreen(Activity activity, String str, Window window) {
        C0OWP c0owpLJJJI = C0OV6.LJJIJIL().LJJJI();
        if (c0owpLJJJI != null) {
            c0owpLJJJI.toHalfScreen(activity, str, window);
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void tryShowLiveFlashFragment(Context context, Bundle bundle, Function1<DialogFragment, Unit> function1) {
        FlashController.LJJIJIL().LJJJJZI(context, bundle, 0L, function1);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void detachWindow(Activity activity, String str, Window window) {
        C0OWP c0owpLJJJI;
        if (EComABUtils.disableAnchorV4ReduceFrame() != 1 && (c0owpLJJJI = C0OV6.LJJIJIL().LJJJI()) != null) {
            c0owpLJJJI.detachWindow(activity, str, window);
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void setAddress(String str, int i, String str2) {
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService != null) {
            iAddressService.setAddress(AddressUtil.INSTANCE.buildAddress(str, i, str2), 1, true, null, null);
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void tryShowSaasCouponDialog(Context context, Bundle bundle, Function1<JSONObject, Unit> function1) {
        C2345771GlI c2345771GlILJJIII = ControllerCenter.LIZJ(bundle.getString("room_id", ""), null).LJJIII();
        if (c2345771GlILJJIII.LJJJI() == null) {
            new Object() { // from class: X.0OWL
                {
                    C2400341Ir7.LIZ().LJII.LJ.getClass();
                }
            };
            c2345771GlILJJIII.LJJJJLL(null);
        }
        C0OWR c0owrLJJJI = c2345771GlILJJIII.LJJJI();
        if (c0owrLJJJI != null) {
            c0owrLJJJI.LIZ();
        }
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2) {
        C0OWP c0owpLJJJI;
        if (EComABUtils.disableAnchorV4ReduceFrame() != 1 && (c0owpLJJJI = C0OV6.LJJIJIL().LJJJI()) != null) {
            c0owpLJJJI.attachWindow(activity, str, window, function2);
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void showSendCouponDialog(Context context, String str, Map<String, String> map, ISendCoupon iSendCoupon) {
        String str2;
        if (context instanceof FragmentActivity) {
            if (map != null && map.containsKey("conversation_id")) {
                str2 = map.get("conversation_id");
            } else {
                str2 = "0";
            }
            LiveRoomCouponListFragment liveRoomCouponListFragmentNewInstance = LiveRoomCouponListFragment.newInstance(str2, str);
            liveRoomCouponListFragmentNewInstance.setCallback(iSendCoupon);
            liveRoomCouponListFragmentNewInstance.setExtraArgs(map);
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            if (supportFragmentManager != null) {
                liveRoomCouponListFragmentNewInstance.show(supportFragmentManager, "live_coupon_list");
            }
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.IHostCommerceService
    public final void roomEnter(String roomId, String str, String str2, Map<String, String> map) {
        JSONObject jSONObjectOrNull;
        if (str2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str2)) != null) {
            String strOptString = jSONObjectOrNull.optString("show_cart");
            if (!strOptString.isEmpty()) {
                if ((!ProfileManager.VERSION.equals(strOptString) && !"true".equalsIgnoreCase(strOptString)) || str.isEmpty() || "0".equals(str)) {
                    return;
                }
                boolean z = C0OXB.LJIIIZ;
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                HashMap<String, C0OXB> map2 = C0OXB.LJIILIIL;
                C0OXB c0oxb = map2.get(roomId);
                if (c0oxb == null) {
                    c0oxb = new C0OXB();
                    map2.put(roomId, c0oxb);
                }
                c0oxb.LIZ(roomId, str, map, jSONObjectOrNull);
                HashMap<String, PromotionCardLoadOptUtils> map3 = PromotionCardLoadOptUtils.LJIILIIL;
                PromotionCardLoadOptUtils.Companion.LIZIZ(roomId).LIZIZ(roomId, str, map, jSONObjectOrNull);
            }
        }
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final ECUIPromotion convertPromotion(ECPromotion eCPromotion, Context context, long j, Boolean bool, long j2) {
        return C0OP7.LJFF(eCPromotion, context, j, bool, j2);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final void addCartMotionByPosition(Context context, float[] fArr, float[] fArr2, long j, String str, Function0<Unit> function0) {
        C2344991Gk2.LIZIZ(context, fArr, fArr2, j, str, function0);
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final IBottomRightCardManager getBottomRightCardManager(Context context, ILiveRoomInfo iLiveRoomInfo, LiveRoomParams liveRoomParams, int i, IGetExplainPromotion iGetExplainPromotion, IBottomRightCardBtmInfo iBottomRightCardBtmInfo) {
        return new BottomRightCardManager(context, iLiveRoomInfo, liveRoomParams, iGetExplainPromotion, i, iBottomRightCardBtmInfo, C0OV6.LJJIJIL());
    }

    @Override // com.bytedance.android.ec.common.api.ILiveCommerceService
    public final <T> void executeLiveAtomicAbility(Context context, String str, String str2, T t2, Object obj, final Function0<Unit> function0, final Function2<? super Integer, ? super String, Unit> function2) {
        Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
        C623880OSh.LIZ().LIZ().LIZ(context, new C0OSP<>(str, str2, t2), obj, null, new InterfaceC2346711Gmo() { // from class: X.0OWK
            @Override // X.InterfaceC2346711Gmo
            public final void onSuccess() {
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // X.InterfaceC2346711Gmo
            public final void onFail(int i, String str3) {
                Function2 function22 = function2;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(i), str3);
                }
            }
        });
    }
}
