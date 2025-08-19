package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BstBindBuilder;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.bst.models.ShoppingModel;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.model.InnerFlowAdRawData;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.enumeration.GoodPriceCardOrStripType;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DEK, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DEK extends C0DEN<C0DCT<C0DE8>> implements InterfaceC340530DGm {
    public boolean i;
    public boolean j;

    @Override // X.C0DEN, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    @Override // X.C0DEN, com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void attachToWindow() {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DEK.attachToWindow():void");
    }

    public final void k2() {
        ProductFeedViewModel productFeedViewModel;
        PromotionProductStruct promotionInfo;
        String productId;
        int i;
        PromotionProductStruct promotionInfo2;
        BtmModel btmModel = new BtmModel();
        btmModel.setBtm("a1.b7365.c3865.d5531");
        PageFinder pageFinderVia = PageFinder.via(this.a);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        btmModel.setPageFinder(pageFinderVia);
        final BaseCardDetailView view = this.c;
        final C0DE8 c0de8 = this.e;
        Intrinsics.checkNotNullParameter(view, "view");
        if (c0de8 != null) {
            if (C0DCR.LIZIZ()) {
                String btm = btmModel.getBtm();
                Promotion promotionLJFF = c0de8.LJFF();
                if (promotionLJFF != null && (promotionInfo2 = promotionLJFF.getPromotionInfo()) != null) {
                    BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
                    bstItemBuilder.setEvent("show_product");
                    bstItemBuilder.setRuleKey("like_shopping");
                    bstItemBuilder.setUniqueKey(promotionInfo2);
                    bstItemBuilder.setBtm(btm);
                    bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0DD8
                        @Override // com.bytedance.android.bst.api.IBstReporter
                        public final void report(String eventName, Map<Object, ? extends Object> params) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            Intrinsics.checkNotNullParameter(params, "params");
                            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                            Context context = view.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            FeedProductEventTracker.LJIL(feedProductEventTracker, context, c0de8, null, false, C0DFV.LIZIZ(params), 8);
                        }
                    });
                    BstSDK.INSTANCE.autoShowTrack(bstItemBuilder.build());
                    return;
                }
                return;
            }
            if (BstSDK.getABPageControl().isBstBindEnable("video_product_list")) {
                String btm2 = btmModel.getBtm();
                if (!BstSDK.getABPageControl().isBstBindEnable("video_product_list") || (productFeedViewModel = c0de8.LJIJ) == null) {
                    return;
                }
                AnchorV3Param anchorV3ParamAl1 = productFeedViewModel.al1();
                Promotion promotionLJFF2 = c0de8.LJFF();
                if (promotionLJFF2 == null || (promotionInfo = promotionLJFF2.getPromotionInfo()) == null) {
                    return;
                }
                PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
                if (baseInfo == null || (productId = baseInfo.getProductId()) == null) {
                    productId = "";
                }
                if (anchorV3ParamAl1 != null && anchorV3ParamAl1.isLuban()) {
                    i = 1;
                } else {
                    i = 0;
                }
                ShoppingModel shoppingModel = new ShoppingModel(productId, i, "product", 1);
                HashMap<String, Object> extraInfo = shoppingModel.getExtraInfo();
                FeedProductEventTracker.LIZ.getClass();
                C340700DHd c340700DHdLIZLLL = FeedProductEventTracker.LIZLLL(anchorV3ParamAl1, c0de8, promotionInfo, null, false, null);
                C0D93.LIZIZ(c340700DHdLIZLLL, view.getContext());
                extraInfo.putAll(c340700DHdLIZLLL.m260getParams());
                BstBindBuilder bstBindBuilder = new BstBindBuilder();
                bstBindBuilder.setView(view);
                bstBindBuilder.setBtm(btm2);
                bstBindBuilder.setModel(shoppingModel);
                bstBindBuilder.setUniqueKey(promotionInfo);
                bstBindBuilder.addForbidAutoEvent(EventType.INSTANCE.getCLICK());
                if (!BstSDK.getABPageControl().isOriginReportEnable("video_product_list")) {
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder("", Boolean.FALSE);
                    btmItemBuilder.withView(view);
                    bstBindBuilder.withBtmBindBuilder(btmItemBuilder);
                }
                BstBindItem bstBindItemBuild = bstBindBuilder.build();
                if (bstBindItemBuild == null) {
                    return;
                }
                BstSDK.bindView(bstBindItemBuild);
                return;
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(btmModel.getBtm(), Boolean.FALSE);
            btmItemBuilder2.withPageFinder(btmModel.getPageFinder());
            String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder2.build());
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FeedProductEventTracker.LJIL(feedProductEventTracker, context, c0de8, strCreateBtmId, true, null, 16);
        }
    }

    public final void j2(String str) {
        String strOptString;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductExtraStruct extraInfo;
        String logExtra;
        JSONObject jsonObject;
        this.i = true;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) this.c);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        C0DE8 c0de8 = this.e;
        InnerFlowAdRawData innerFlowAdRawData = null;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null && (logExtra = extraInfo.getLogExtra()) != null && (jsonObject = JsonUtilKt.toJsonObject(logExtra)) != null) {
            strOptString = jsonObject.optString("standard_chain_param");
        } else {
            strOptString = null;
        }
        C338990DAo.LIZ(bcmParams, strOptString);
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c3865.d5531", pageFinderVia, bcmParams);
        C0DE8 c0de82 = this.e;
        if (c0de82 != null) {
            innerFlowAdRawData = c0de82.LJIILLIIL;
        }
        if (innerFlowAdRawData != null) {
            Context context = this.c.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ProductFeedActionHelper.LJFF(context, this.e, false, strCreateJumpSourceBtmToken, str)) {
                return;
            }
        }
        Context context2 = this.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ProductFeedActionHelper.LJ(context2, this.e, strCreateJumpSourceBtmToken, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        BaseCardDetailView baseCardDetailView;
        Promotion promotionLJFF;
        C0DCT item = (C0DCT) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        C0DE8 c0de8 = (C0DE8) item.LIZIZ;
        this.e = c0de8;
        PromotionProductStruct promotionInfo = null;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null) {
            promotionInfo = promotionLJFF.getPromotionInfo();
        }
        View view = this.itemView;
        if ((view instanceof C0DEQ) && (baseCardDetailView = (BaseCardDetailView) view) != null) {
            baseCardDetailView.LIZIZ(this.g, this.e);
        }
        k2();
        if (!this.j && C339470DCk.LIZIZ(promotionInfo)) {
            this.j = true;
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context = this.c.getContext();
            C0DE8 c0de82 = this.e;
            String strLIZIZ = C338990DAo.LIZIZ(this.a, "a1.b7365.c3865.d5531");
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJJIJIIJI(context, c0de82, strLIZIZ);
        }
        FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
        C0DE8 c0de83 = this.e;
        feedProductEventTracker2.getClass();
        FeedProductEventTracker.LJJIJLIJ(c0de83);
        if (this.b.H) {
            C0DE8 c0de84 = this.e;
            if (c0de84 != null && (productFeedViewModel = c0de84.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null) {
                C0E5M c0e5m = C0E5M.LIZ;
                InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZ("guess_u_like_render_end");
                }
                InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                if (interfaceC338530D8u2 != null) {
                    interfaceC338530D8u2.LIZIZ("guess_u_like", "guess_u_like_type");
                }
                if (!this.b.G) {
                    InterfaceC338530D8u interfaceC338530D8u3 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                    if (interfaceC338530D8u3 != null) {
                        interfaceC338530D8u3.LIZ("render_end");
                    }
                    InterfaceC338530D8u interfaceC338530D8u4 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                    if (interfaceC338530D8u4 != null) {
                        interfaceC338530D8u4.report();
                    }
                }
            }
            this.b.H = false;
        }
    }

    @Override // X.InterfaceC340530DGm
    public final void LLLLIIIILLL(float f, boolean z) {
        BaseCardDetailView baseCardDetailView = this.c;
        if ((baseCardDetailView instanceof BaseCardDetailView) && baseCardDetailView != null) {
            baseCardDetailView.setTransitionFactor(f);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0DEK(RecyclerView viewGroup, AbstractC334310Cws fragment, ProductFeedAdapter adapter) throws Exception {
        BaseCardDetailView c0deq;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (C337190D3q.LIZ()) {
            View view = ShoppingAsyncCacheInflater.Companion.get(context).getView("ec_commerce_guessulike_feed_product_detail_card_view", new ICachedAsyncInflater.ViewCreator() { // from class: X.0DFs
                @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.ViewCreator
                public final View createView(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return new C0DEQ(activity);
                }
            });
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.GuessULikeProductCardDetailView");
            c0deq = (BaseCardDetailView) view;
        } else {
            c0deq = new C0DEQ(context);
        }
        super(fragment, adapter, c0deq);
        fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0DER
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                C0DE8 c0de8;
                Promotion promotionLJFF;
                PromotionProductStruct promotionInfo;
                PromotionProductBaseStruct baseInfo;
                String productId;
                C0DE8 c0de82;
                ProductFeedViewModel productFeedViewModel;
                ProductFeedViewModel productFeedViewModel2;
                String str;
                C0DE8 c0de83;
                ProductFeedViewModel productFeedViewModel3;
                Set<String> set;
                ProductFeedViewModel productFeedViewModel4;
                Set<String> set2;
                ProductFeedViewModel productFeedViewModel5;
                ProductFeedViewModel productFeedViewModel6;
                Set<String> set3;
                C0DEK c0dek = this.a;
                if (c0dek.i && (c0de8 = (C0DE8) ((C0DCT) c0dek.getItem()).LIZIZ) != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (productId = baseInfo.getProductId()) != null && productId.length() > 0) {
                    String str2 = null;
                    if (1 != 0 && ((c0de82 = c0dek.e) == null || (productFeedViewModel6 = c0de82.LJIJ) == null || (set3 = productFeedViewModel6.U) == null || !set3.contains(productId))) {
                        C0DE8 c0de84 = c0dek.e;
                        if (c0de84 != null && (productFeedViewModel5 = c0de84.LJIJ) != null) {
                            str2 = productFeedViewModel5.V;
                        }
                        if (Intrinsics.areEqual(str2, productId)) {
                            C0DE8 c0de85 = c0dek.e;
                            if (c0de85 != null && (productFeedViewModel4 = c0de85.LJIJ) != null && (set2 = productFeedViewModel4.U) != null) {
                                set2.add(productId);
                            }
                        } else {
                            C0DE8 c0de86 = c0dek.e;
                            if (c0de86 != null && (productFeedViewModel2 = c0de86.LJIJ) != null && (str = productFeedViewModel2.V) != null && str.length() > 0 && (c0de83 = c0dek.e) != null && (productFeedViewModel3 = c0de83.LJIJ) != null && (set = productFeedViewModel3.U) != null) {
                                set.add(str);
                            }
                            C0DE8 c0de87 = c0dek.e;
                            if (c0de87 != null && (productFeedViewModel = c0de87.LJIJ) != null) {
                                productFeedViewModel.V = productId;
                            }
                            c0dek.b.f7110t.tl1((C0DE8) ((C0DCT) c0dek.getItem()).LIZIZ, GoodPriceCardOrStripType.GOOD_PRICE_CARD_2.getType());
                        }
                    }
                }
                this.a.i = false;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0DEN, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj, int i, List list) {
        int size;
        int size2;
        ProductFeedViewModel productFeedViewModel;
        List<? extends Object> list2;
        List<? extends Object> list3;
        C0DCT item = (C0DCT) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        C0DE8 c0de8 = (C0DE8) item.LIZIZ;
        if (c0de8 != null) {
            ProductFeedViewModel productFeedViewModel2 = c0de8.LJIJ;
            if (productFeedViewModel2 != null && (list3 = productFeedViewModel2.b) != null) {
                size = list3.size();
            } else {
                size = 1;
            }
            int i2 = i - size;
            C0DE8 c0de82 = (C0DE8) item.LIZIZ;
            int i3 = 0;
            if (c0de82 != null && (productFeedViewModel = c0de82.LJIJ) != null && (list2 = productFeedViewModel.f) != null) {
                size2 = list2.size();
            } else {
                size2 = 0;
            }
            int iEl1 = (i2 - size2) - h2().el1(getAdapterPosition());
            ProductFeedViewModel productFeedViewModelH2 = h2();
            int adapterPosition = getAdapterPosition();
            Iterator it = ((ArrayList) productFeedViewModelH2.S).iterator();
            while (it.hasNext()) {
                if (((C0DE8) it.next()).LJIL < adapterPosition) {
                    i3++;
                }
            }
            c0de8.LJIL = iEl1 - i3;
        }
        C0DE8 c0de83 = (C0DE8) item.LIZIZ;
        if (c0de83 != null) {
            c0de83.LJJ = Integer.valueOf(getLayoutPosition());
        }
        super.onBind(item, i, list);
    }

    @Override // X.C0DEN
    public final void i2(final View view, String str, final String str2, String str3) {
        Map<String, String> map;
        Integer numLJIIIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de8 = this.e;
        Boolean bool = Boolean.FALSE;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJIIJJI(c0de8, str2, null, null, bool, null, null);
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1377687758) {
                if (iHashCode != 110986) {
                    if (iHashCode != 93819220 || !str2.equals("blank")) {
                        return;
                    }
                } else if (!str2.equals("pic")) {
                    return;
                }
                BtmModel btmModel = new BtmModel();
                btmModel.setBtm("a1.b7365.c3865.d5531");
                PageFinder pageFinderVia = PageFinder.via(this.a);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                btmModel.setPageFinder(pageFinderVia);
                final C0DE8 c0de82 = this.e;
                if (c0de82 != null) {
                    if (C0DCR.LIZIZ()) {
                        String btm = btmModel.getBtm();
                        if (c0de82.LJFF() != null) {
                            BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
                            bstItemBuilder.setEvent("click_product");
                            bstItemBuilder.setRuleKey("like_shopping");
                            bstItemBuilder.setUniqueKey(c0de82.LJFF());
                            bstItemBuilder.setBtm(btm);
                            bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0DES
                                @Override // com.bytedance.android.bst.api.IBstReporter
                                public final void report(String eventName, Map<Object, ? extends Object> params) {
                                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
                                    Context context = view.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    C0DE8 c0de83 = c0de82;
                                    String str4 = str2;
                                    Map<String, String> map2 = c0de83.LJJIII;
                                    Map mapLIZIZ = C0DFV.LIZIZ(params);
                                    feedProductEventTracker2.getClass();
                                    C340730DHg c340730DHgLIZJ = FeedProductEventTracker.LIZJ(c0de83, str4, null, false, map2, mapLIZIZ);
                                    if (c340730DHgLIZJ != null) {
                                        C0D93.LIZLLL(c340730DHgLIZJ, context);
                                    }
                                }
                            });
                            BstSDK.INSTANCE.clickTrack(bstItemBuilder.build());
                        }
                    } else if (BstSDK.getABPageControl().isBstBindEnable("video_product_list")) {
                        String btm2 = btmModel.getBtm();
                        Intrinsics.checkNotNullParameter(btm2, "btm");
                        C340730DHg c340730DHgLIZJ = FeedProductEventTracker.LIZJ(c0de82, str2, null, false, c0de82.LJJIII, null);
                        if (c340730DHgLIZJ != null) {
                            C0D93.LIZIZ(c340730DHgLIZJ, view.getContext());
                            BstSDK.sendEvent(view, EventType.INSTANCE.getCLICK(), c340730DHgLIZJ.m260getParams(), true);
                        }
                    } else {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btmModel.getBtm(), Boolean.FALSE);
                        btmItemBuilder.withPageFinder(btmModel.getPageFinder());
                        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        FeedProductEventTracker.LJIJJLI(feedProductEventTracker, context, c0de82, str2, strCreateBtmId, true, c0de82.LJJIII, 64);
                    }
                }
                C0DE8 c0de83 = this.e;
                if (c0de83 == null || (numLJIIIZ = c0de83.LJIIIZ()) == null || numLJIIIZ.intValue() != 2) {
                    return;
                }
                j2(str);
                return;
            }
            if (!str2.equals("button")) {
                return;
            }
            BtmSDK btmSDK2 = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder("a1.b7365.c3865.d60364", Boolean.FALSE);
            btmItemBuilder2.withView(view);
            String strCreateBtmId2 = btmSDK2.createBtmId(btmItemBuilder2.build());
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C0DE8 c0de84 = this.e;
            if (c0de84 != null) {
                map = c0de84.LJJIII;
            } else {
                map = null;
            }
            FeedProductEventTracker.LJIJJ(feedProductEventTracker, context2, c0de84, str3, strCreateBtmId2, map, 8);
            return;
        }
        j2(str);
    }
}
