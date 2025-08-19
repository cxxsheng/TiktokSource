package X;

import Y.ACallableS0S1510000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.ProductFeedAbilityBarView;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339010DAq {
    public final ProductFeedAdapter LIZ;
    public final ProductFeedAbilityBarView LIZIZ;

    public final void LIZ(C0DE8 anchorInflowFeedItem) {
        String productId;
        boolean z;
        String str;
        String str2;
        PromotionProductStruct promotionInfo;
        String strOptString;
        String productId2;
        PromotionProductBaseStruct baseInfo;
        JSONObject jSONObjectOrNull;
        String str3;
        PromotionProductStruct promotionInfo2;
        String strOptString2;
        String str4;
        String productId3;
        PromotionProductBaseStruct baseInfo2;
        JSONObject jSONObjectOrNull2;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo3;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        Promotion promotionLJFF = anchorInflowFeedItem.LJFF();
        if (promotionLJFF != null && (promotionInfo3 = promotionLJFF.getPromotionInfo()) != null && (baseInfo3 = promotionInfo3.getBaseInfo()) != null) {
            productId = baseInfo3.getProductId();
        } else {
            productId = null;
        }
        if (!this.LIZ.x.contains(productId)) {
            this.LIZ.x.add(productId);
            if (this.LIZIZ.getCommentAbilityView().getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            String str5 = "guess_you_like_product";
            if (z) {
                if (anchorInflowFeedItem.LJIJJLI) {
                    str3 = "c3865.d14712";
                } else {
                    str3 = "c4701.d348477";
                }
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str3, Boolean.FALSE);
                btmItemBuilder.withView(this.LIZIZ.getCommentAbilityView());
                String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                Context context = this.LIZIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                feedProductEventTracker.getClass();
                ProductFeedViewModel productFeedViewModel = anchorInflowFeedItem.LJIJ;
                if (productFeedViewModel != null) {
                    Promotion promotionLJFF2 = anchorInflowFeedItem.LJFF();
                    if (promotionLJFF2 != null) {
                        promotionInfo2 = promotionLJFF2.getPromotionInfo();
                    } else {
                        promotionInfo2 = null;
                    }
                    boolean z2 = anchorInflowFeedItem.LJIJJLI;
                    AnchorV3Param anchorV3ParamAl1 = productFeedViewModel.al1();
                    if (anchorV3ParamAl1 != null) {
                        if (anchorV3ParamAl1.isOptInflowCode()) {
                            Single.fromCallable(new ACallableS0S1510000_7(2, context, anchorV3ParamAl1, promotionInfo2, strCreateBtmId, z2, anchorInflowFeedItem, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
                        } else {
                            C339020DAr c339020DAr = new C339020DAr();
                            String entranceInfo = anchorV3ParamAl1.getEntranceInfo();
                            if (entranceInfo != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                                strOptString2 = jSONObjectOrNull2.optString("carrier_source");
                            } else {
                                strOptString2 = null;
                            }
                            c339020DAr.a = strOptString2;
                            c339020DAr.d = anchorV3ParamAl1.getRequestParam().getItemId();
                            c339020DAr.b = "product_flow_page";
                            if (z2) {
                                str4 = "guess_you_like_product";
                            } else {
                                str4 = null;
                            }
                            c339020DAr.e = str4;
                            if (promotionInfo2 != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
                                productId3 = baseInfo2.getProductId();
                            } else {
                                productId3 = null;
                            }
                            c339020DAr.c = productId3;
                            c339020DAr.f = "product_comment";
                            c339020DAr.g = anchorInflowFeedItem.LJJIIJZLJL;
                            if (strCreateBtmId != null && StringUtilsKt.takeIfNotEmpty(strCreateBtmId) != null) {
                                InterfaceC330220CqH.LIZ.getClass();
                                c339020DAr.appendParam("btm_id", strCreateBtmId, C330200CqF.LIZIZ);
                            }
                            C0D93.LIZLLL(c339020DAr, context);
                        }
                    }
                }
            }
            if (this.LIZIZ.getShareAbilityView().getVisibility() == 0) {
                if (anchorInflowFeedItem.LJIJJLI) {
                    str2 = "c3865.d3257";
                } else {
                    str2 = "c4701.d559069";
                }
                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(str2, Boolean.FALSE);
                btmItemBuilder2.withView(this.LIZIZ.getShareAbilityView());
                String strCreateBtmId2 = btmSDK2.createBtmId(btmItemBuilder2.build());
                FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
                Context context2 = this.LIZIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                feedProductEventTracker2.getClass();
                ProductFeedViewModel productFeedViewModel2 = anchorInflowFeedItem.LJIJ;
                if (productFeedViewModel2 != null) {
                    Promotion promotionLJFF3 = anchorInflowFeedItem.LJFF();
                    if (promotionLJFF3 != null) {
                        promotionInfo = promotionLJFF3.getPromotionInfo();
                    } else {
                        promotionInfo = null;
                    }
                    boolean z3 = anchorInflowFeedItem.LJIJJLI;
                    AnchorV3Param anchorV3ParamAl12 = productFeedViewModel2.al1();
                    if (anchorV3ParamAl12 != null) {
                        if (anchorV3ParamAl12.isOptInflowCode()) {
                            Single.fromCallable(new ACallableS0S1510000_7(2, context2, anchorV3ParamAl12, promotionInfo, strCreateBtmId2, z3, anchorInflowFeedItem, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
                        } else {
                            C339030DAs c339030DAs = new C339030DAs();
                            String entranceInfo2 = anchorV3ParamAl12.getEntranceInfo();
                            if (entranceInfo2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo2)) != null) {
                                strOptString = jSONObjectOrNull.optString("carrier_source");
                            } else {
                                strOptString = null;
                            }
                            c339030DAs.a = strOptString;
                            c339030DAs.d = anchorV3ParamAl12.getRequestParam().getItemId();
                            c339030DAs.b = "product_flow_page";
                            if (!z3) {
                                str5 = null;
                            }
                            c339030DAs.f = str5;
                            if (promotionInfo != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                                productId2 = baseInfo.getProductId();
                            } else {
                                productId2 = null;
                            }
                            c339030DAs.c = productId2;
                            c339030DAs.e = anchorV3ParamAl12.getAuthorId();
                            c339030DAs.g = anchorInflowFeedItem.LJJIIJZLJL;
                            if (strCreateBtmId2 != null && StringUtilsKt.takeIfNotEmpty(strCreateBtmId2) != null) {
                                InterfaceC330220CqH.LIZ.getClass();
                                c339030DAs.appendParam("btm_id", strCreateBtmId2, C330200CqF.LIZIZ);
                            }
                            C0D93.LIZLLL(c339030DAs, context2);
                        }
                    }
                }
            }
            if (this.LIZIZ.getCollectionAbilityView().getVisibility() == 0) {
                FeedProductEventTracker feedProductEventTracker3 = FeedProductEventTracker.LIZ;
                Context context3 = this.LIZIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                feedProductEventTracker3.getClass();
                FeedProductEventTracker.LJJJJLI(context3, anchorInflowFeedItem, "show_wish_button");
            }
            if (this.LIZIZ.getShopAbilityView().getVisibility() == 0) {
                if (anchorInflowFeedItem.LJIJJLI) {
                    str = "c3865.d1098";
                } else {
                    str = "c4701.d801643";
                }
                BtmSDK btmSDK3 = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder3 = new BtmItemBuilder(str, Boolean.FALSE);
                btmItemBuilder3.withView(this.LIZIZ.getShopAbilityView());
                String strCreateBtmId3 = btmSDK3.createBtmId(btmItemBuilder3.build());
                FeedProductEventTracker feedProductEventTracker4 = FeedProductEventTracker.LIZ;
                Context context4 = this.LIZIZ.getContext();
                feedProductEventTracker4.getClass();
                FeedProductEventTracker.LJJJJL(anchorInflowFeedItem, context4, strCreateBtmId3, "", null);
            }
        }
    }

    public C339010DAq(ProductFeedAdapter adapter, ProductFeedAbilityBarView abilityBarView) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(abilityBarView, "abilityBarView");
        this.LIZ = adapter;
        this.LIZIZ = abilityBarView;
    }
}
