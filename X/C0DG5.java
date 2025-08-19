package X;

import Y.ACallableS11S1300000_7;
import Y.ACallableS46S0300000_7;
import Y.ACallableS9S0500000_7;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.utils.EventPostUtils;
import com.bytedance.android.shopping.feed.fullproductinflow.view.cartview.InflowFullCartView;
import com.bytedance.android.shopping.feed.fullproductinflow.view.combinationview.topview.TopView;
import com.bytedance.android.shopping.feed.fullproductinflow.view.indicator.NumberIndicatorView;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils;
import com.bytedance.android.shopping.feed.repository.api.ReqFeedbackPanelDataViewType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DG5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DG5 extends FrameLayout implements IECInflowFullProductCard {
    public final RecyclerView a;
    public final LinearLayout b;
    public final TopView c;
    public final NumberIndicatorView d;
    public C339620DCz e;
    public int f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public int j;
    public boolean k;

    @Override // com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard
    public C0DG5 getProductCard() {
        return this;
    }

    @Override // com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard
    public final void productCardUnSelected() {
    }

    @Override // com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard
    public /* bridge */ /* synthetic */ ViewGroup getProductCard() {
        getProductCard();
        return this;
    }

    private final C0DGB getImageListAdapter() {
        return (C0DGB) this.g.getValue();
    }

    private final C340550DGo getImageListSnapHelper() {
        return (C340550DGo) this.h.getValue();
    }

    private final LinearLayoutManager getLinearLayoutManager() {
        return (LinearLayoutManager) this.i.getValue();
    }

    @Override // com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard
    public final void productCardSelected() {
        String strLIZIZ;
        Fragment fragment;
        PromotionProductStruct promotionProductStruct;
        String strLIZIZ2;
        PromotionProductStruct promotionInfo;
        Fragment fragment2;
        C0DE8 c0de8LIZIZ;
        ProductCardViewModel productCardViewModel;
        AnchorV3Param anchorV3ParamLIZ;
        String enterFrom;
        String strLIZ;
        String enterFrom2;
        String strOptString;
        JSONObject jSONObjectOrNull;
        C0DE8 c0de8LIZIZ2;
        ProductCardViewModel productCardViewModel2;
        AnchorV3Param anchorV3ParamLIZ2;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo2;
        PromotionProductPrivilegesStruct privilegeInfo;
        List<JSONObject> tagInfoShowList;
        C0DE8 c0de8;
        String str;
        String productId;
        String eComEntranceForm;
        String enterFrom3;
        String enterFrom4;
        String str2;
        C0DD0 c0dd0LIZJ;
        ProductCardViewModel productCardViewModel3;
        AnchorV3Param anchorV3ParamLIZ3;
        String newMonitorName;
        InterfaceC338530D8u interfaceC338530D8u;
        ProductCardViewModel productCardViewModel4;
        List list;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ProductCardView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("productCardSelect——");
        sb.append(hashCode());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        C339620DCz c339620DCz = this.e;
        if (c339620DCz != null && (productCardViewModel4 = c339620DCz.LJIJI) != null && (list = (List) productCardViewModel4.LIZ.getValue()) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C0DDQ) it.next()).LIZIZ();
            }
        }
        InflowFullProductTracker inflowFullProductTracker = InflowFullProductTracker.LIZ;
        C339620DCz c339620DCz2 = this.e;
        inflowFullProductTracker.getClass();
        if (c339620DCz2 != null && (productCardViewModel3 = c339620DCz2.LJIJI) != null && (anchorV3ParamLIZ3 = productCardViewModel3.LIZ()) != null && (newMonitorName = anchorV3ParamLIZ3.getNewMonitorName()) != null && (interfaceC338530D8u = C0E5M.LIZ.get(newMonitorName)) != null) {
            interfaceC338530D8u.LIZIZ(1, "is_immersive");
            interfaceC338530D8u.LIZ("render_end");
            interfaceC338530D8u.report();
        }
        C339620DCz c339620DCz3 = this.e;
        if (c339620DCz3 != null) {
            C0DE8 c0de8LIZIZ3 = c339620DCz3.LIZIZ();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C339620DCz c339620DCz4 = this.e;
            if (c339620DCz4 != null && (c0dd0LIZJ = c339620DCz4.LIZJ()) != null) {
                strLIZIZ = c0dd0LIZJ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            C339620DCz c339620DCz5 = this.e;
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm(C338910DAg.LIZ(Integer.valueOf(c0de8LIZIZ3.LJIL), "c998135.d52782"));
            ProductCardViewModel productCardViewModel5 = c0de8LIZIZ3.LJIJI;
            if (productCardViewModel5 != null) {
                fragment = productCardViewModel5.LJIIJ;
            } else {
                fragment = null;
            }
            PageFinder pageFinderVia = PageFinder.via(fragment);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            InflowFullProductTracker.LJIIL(inflowFullProductTracker, context, strLIZIZ, c339620DCz5, btmModel);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C339620DCz c339620DCz6 = this.e;
            String str3 = "";
            if (c339620DCz6 != null && (productCardViewModel2 = (c0de8LIZIZ2 = c339620DCz6.LIZIZ()).LJIJI) != null && (anchorV3ParamLIZ2 = productCardViewModel2.LIZ()) != null && (promotionLJFF = c0de8LIZIZ2.LJFF()) != null && (promotionInfo2 = promotionLJFF.getPromotionInfo()) != null && (privilegeInfo = promotionInfo2.getPrivilegeInfo()) != null && (tagInfoShowList = privilegeInfo.getTagInfoShowList()) != null) {
                for (JSONObject jSONObject : tagInfoShowList) {
                    InflowFullProductTracker inflowFullProductTracker2 = InflowFullProductTracker.LIZ;
                    if (!C0DCA.LJIJJ()) {
                        c0de8 = c0de8LIZIZ2;
                        Single.fromCallable(new ACallableS9S0500000_7(c339620DCz6, jSONObject, c0de8, promotionInfo2, anchorV3ParamLIZ2, 3)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                    } else {
                        c0de8 = c0de8LIZIZ2;
                        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context2);
                        if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
                            C0DGW c0dgw = new C0DGW();
                            c0dgw.appendParam("product_tag", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            c0dgw.appendParam("tag_show_scene", UGCMonitor.TYPE_VIDEO);
                            if (c0de8.LJIJJLI) {
                                str = "video_flow_card";
                            } else {
                                str = "video_flow_first_card";
                            }
                            c0dgw.appendParam("tag_show_page_position", str);
                            PromotionProductBaseStruct baseInfo = promotionInfo2.getBaseInfo();
                            if (baseInfo != null) {
                                productId = baseInfo.getProductId();
                            } else {
                                productId = null;
                            }
                            c0dgw.appendParam("product_id", productId);
                            c0dgw.appendParam("ecom_group_type", UGCMonitor.TYPE_VIDEO);
                            if (c0de8.LJIJJLI) {
                                eComEntranceForm = "guess_you_like";
                            } else {
                                ECLogExtraData logExtraData = anchorV3ParamLIZ2.getLogExtraData();
                                if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                                    eComEntranceForm = "";
                                }
                            }
                            c0dgw.appendParam("ecom_entrance_form", eComEntranceForm);
                            c0dgw.appendParam("page_name", "product_flow_page");
                            ECLogExtraData logExtraData2 = anchorV3ParamLIZ2.getLogExtraData();
                            if (logExtraData2 == null || (enterFrom3 = logExtraData2.getEnterFrom()) == null) {
                                enterFrom3 = "";
                            }
                            c0dgw.appendParam("carrier_source", enterFrom3);
                            ECLogExtraData logExtraData3 = anchorV3ParamLIZ2.getLogExtraData();
                            if (logExtraData3 == null || (enterFrom4 = logExtraData3.getEnterFrom()) == null) {
                                enterFrom4 = "";
                            }
                            c0dgw.appendParam("source_page", enterFrom4);
                            if (!c0de8.LJIJJLI) {
                                str2 = "";
                            } else {
                                str2 = "guess_you_like_product";
                            }
                            c0dgw.appendParam("module_label", str2);
                            inflowFullProductTracker2.getClass();
                            c0dgw.appendParam("entrance_info", InflowFullProductTracker.LIZIZ(c339620DCz6, InflowFullProductTracker.LIZLLL()));
                            c0dgw.appendParam(InflowFullProductTracker.LIZ(c339620DCz6.LIZIZ()));
                            EventPostUtils.LIZ(c0dgw, InflowFullProductTracker.LIZIZ.get(activityFindActivity), false, null);
                            c0de8LIZIZ2 = c0de8;
                        } else {
                            Single.fromCallable(new ACallableS9S0500000_7(c339620DCz6, jSONObject, c0de8, promotionInfo2, anchorV3ParamLIZ2, 4)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                        }
                    }
                    c0de8LIZIZ2 = c0de8;
                }
            }
            InflowFullProductTracker inflowFullProductTracker3 = InflowFullProductTracker.LIZ;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            C339620DCz c339620DCz7 = this.e;
            inflowFullProductTracker3.getClass();
            if (c339620DCz7 != null && (productCardViewModel = (c0de8LIZIZ = c339620DCz7.LIZIZ()).LJIJI) != null && (anchorV3ParamLIZ = productCardViewModel.LIZ()) != null) {
                if (!C0DCA.LJIJJ()) {
                    Single.fromCallable(new ACallableS46S0300000_7(c339620DCz7, anchorV3ParamLIZ, c0de8LIZIZ, 6)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                } else {
                    Activity activityFindActivity2 = ECUIExtensionsKt.findActivity(context3);
                    if ((activityFindActivity2 instanceof LifecycleOwner) && activityFindActivity2 != null) {
                        ECLogExtraData logExtraData4 = anchorV3ParamLIZ.getLogExtraData();
                        if (logExtraData4 == null || (enterFrom = logExtraData4.getEnterFrom()) == null) {
                            enterFrom = "";
                        }
                        String strLIZJ = c0de8LIZIZ.LIZJ();
                        String strValueOf = String.valueOf(c0de8LIZIZ.LJIL);
                        C0DBP c0dbpLIZLLL = c0de8LIZIZ.LIZLLL();
                        if (c0dbpLIZLLL == null || (strLIZ = c0dbpLIZLLL.LIZ()) == null) {
                            strLIZ = "";
                        }
                        String str4 = c0de8LIZIZ.LJIJJ;
                        String videoId = anchorV3ParamLIZ.getVideoId();
                        ECLogExtraData logExtraData5 = anchorV3ParamLIZ.getLogExtraData();
                        if (logExtraData5 != null) {
                            enterFrom2 = logExtraData5.getEnterFrom();
                        } else {
                            enterFrom2 = null;
                        }
                        if (c0de8LIZIZ.LJIJJLI) {
                            str3 = "guess_you_like_product";
                        }
                        String entranceInfo = anchorV3ParamLIZ.getEntranceInfo();
                        if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                            strOptString = jSONObjectOrNull.optString("previous_page");
                        } else {
                            strOptString = null;
                        }
                        C341070DIo c341070DIo = new C341070DIo(enterFrom, strLIZJ, strValueOf, strLIZ, str4, strOptString, videoId, str3, enterFrom2);
                        c341070DIo.appendParam("entrance_info", InflowFullProductTracker.LIZIZ(c339620DCz7, InflowFullProductTracker.LIZLLL()));
                        c341070DIo.appendParam(InflowFullProductTracker.LIZ(c339620DCz7.LIZIZ()));
                        EventPostUtils.LIZ(c341070DIo, InflowFullProductTracker.LIZIZ.get(activityFindActivity2), false, null);
                    } else {
                        Single.fromCallable(new ACallableS46S0300000_7(c339620DCz7, anchorV3ParamLIZ, c0de8LIZIZ, 5)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                    }
                }
            }
            C339620DCz c339620DCz8 = this.e;
            if (c339620DCz8 != null) {
                promotionProductStruct = c339620DCz8.LJIILLIIL;
            } else {
                promotionProductStruct = null;
            }
            if (C339470DCk.LIZIZ(promotionProductStruct)) {
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                C339620DCz c339620DCz9 = this.e;
                if (c339620DCz9 != null) {
                    ProductCardViewModel productCardViewModel6 = c339620DCz9.LJIJI;
                    if (productCardViewModel6 != null && (fragment2 = productCardViewModel6.LJIIJ) != null) {
                        strLIZIZ2 = C338990DAo.LIZIZ(fragment2, "a1.b7365.c4701.d5727");
                    } else {
                        strLIZIZ2 = null;
                        if (c339620DCz9 == null) {
                            return;
                        }
                    }
                    C0DE8 c0de8LIZIZ4 = c339620DCz9.LIZIZ();
                    Promotion promotionLJFF2 = c0de8LIZIZ4.LJFF();
                    if (promotionLJFF2 != null && (promotionInfo = promotionLJFF2.getPromotionInfo()) != null) {
                        if (!C0DCA.LJIJJ()) {
                            Single.fromCallable(new ACallableS11S1300000_7(promotionInfo, c0de8LIZIZ4, c339620DCz9, strLIZIZ2, 4)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                            return;
                        }
                        Activity activityFindActivity3 = ECUIExtensionsKt.findActivity(context4);
                        if ((activityFindActivity3 instanceof LifecycleOwner) && activityFindActivity3 != null) {
                            C0DGE c0dge = new C0DGE();
                            c0dge.a = C339470DCk.LIZIZ(promotionInfo) ? 1 : 0;
                            c0dge.b = C339470DCk.LIZ(promotionInfo);
                            if (c0de8LIZIZ4.LJIJJLI) {
                                c0dge.c = "guess_you_like_product";
                            }
                            c0dge.appendParam("btm_id", strLIZIZ2);
                            c0dge.appendParam("entrance_info", InflowFullProductTracker.LIZIZ(c339620DCz9, InflowFullProductTracker.LIZLLL()));
                            c0dge.appendParam(InflowFullProductTracker.LIZ(c339620DCz9.LIZIZ()));
                            EventPostUtils.LIZ(c0dge, InflowFullProductTracker.LIZIZ.get(activityFindActivity3), false, null);
                            return;
                        }
                        Single.fromCallable(new ACallableS11S1300000_7(promotionInfo, c0de8LIZIZ4, c339620DCz9, strLIZIZ2, 5)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard
    public void setCartView(View view) {
        InflowFullCartView inflowFullCartView;
        C339620DCz c339620DCz;
        if ((view instanceof InflowFullCartView) && (inflowFullCartView = (InflowFullCartView) view) != null && (c339620DCz = this.e) != null && c339620DCz.LJIIL() != null) {
            inflowFullCartView.D1(c339620DCz);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.pro104.inf60", "com_bytedance_android_shopping_feed_fullproductinflow_view_productcard_InflowFullProductCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard
    public void setCardTranslationY(int i) {
        if (i > 0) {
            float f = -C357840Dtj.LIZIZ(Integer.valueOf(i));
            LinearLayout linearLayout = this.b;
            if (linearLayout != null) {
                linearLayout.setTranslationY(f);
            }
            TopView topView = this.c;
            if (topView != null) {
                topView.setTranslationY(f);
            }
            NumberIndicatorView numberIndicatorView = this.d;
            if (numberIndicatorView != null) {
                numberIndicatorView.setTranslationY(f);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.b;
        if (linearLayout2 != null) {
            linearLayout2.setTranslationY(0.0f);
        }
        TopView topView2 = this.c;
        if (topView2 != null) {
            topView2.setTranslationY(0.0f);
        }
        NumberIndicatorView numberIndicatorView2 = this.d;
        if (numberIndicatorView2 == null) {
            return;
        }
        numberIndicatorView2.setTranslationY(0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DG5(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(378));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(379));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(context, 568));
        this.k = true;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0df3, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls__res_0x7f0a4fd7);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jn__res_0x7f0a420a);
        this.a = recyclerView;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a8u);
        this.c = (TopView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v7d);
        this.d = (NumberIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lqv);
        if (FeedbackBoardDataUtils.LIZ == null) {
            FeedbackBoardDataUtils.LJFF(ReqFeedbackPanelDataViewType.VIDEO_INNER_FLOW.getType());
        }
    }

    @Override // com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard
    public final void setProductCardHeightAndStatus(int i, boolean z) {
        ProductCardViewModel productCardViewModel;
        LiveData liveData;
        LiveData liveData2;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ProductCardView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setProductCardHeight ");
        sb.append(hashCode());
        sb.append(" height = ");
        sb.append(i);
        sb.append(" isExpand = ");
        sb.append(z);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        boolean z2 = !z;
        this.k = z2;
        C339620DCz c339620DCz = this.e;
        if (c339620DCz != null) {
            ProductCardViewModel productCardViewModel2 = c339620DCz.LJIJI;
            if (productCardViewModel2 != null) {
                productCardViewModel2.LJIILIIL = !z2;
            }
            ProductCardViewModel productCardViewModel3 = c339620DCz.LJIJI;
            if (productCardViewModel3 != null && (liveData2 = (LiveData) productCardViewModel3.LIZLLL.getValue()) != null) {
                liveData2.setValue(Boolean.valueOf(!z2));
            }
        }
        if (this.j == 0) {
            this.j = i;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, i));
        }
        C339620DCz c339620DCz2 = this.e;
        if (c339620DCz2 != null && (productCardViewModel = c339620DCz2.LJIJI) != null && (liveData = (LiveData) productCardViewModel.LJ.getValue()) != null) {
            liveData.setValue(new C0DGI(this.k, i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0191  */
    @Override // com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindProductCardData(int r26, androidx.fragment.app.Fragment r27, androidx.fragment.app.Fragment r28, java.lang.String r29, java.lang.String r30, final java.util.Map<java.lang.String, java.lang.String> r31) {
        /*
            Method dump skipped, instructions count: 1407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DG5.bindProductCardData(int, androidx.fragment.app.Fragment, androidx.fragment.app.Fragment, java.lang.String, java.lang.String, java.util.Map):void");
    }
}
