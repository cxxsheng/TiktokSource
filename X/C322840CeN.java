package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv3.repository.dto.AttrItem;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormat;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormatGroup;
import com.bytedance.android.shopping.anchorv3.view.AnchorV4QualificationNewDesignView;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailSkuVO;
import com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4SubProduct;
import com.bytedance.android.shopping.anchorv4.voavhs.detailhead.DetailSkuPropertiesFragmentParams;
import com.bytedance.android.shopping.anchorv4.voavhs.detailhead.ExpandableLinearLayoutV4;
import com.bytedance.commerce.uikit.flowlayout.FlowLayout;
import com.bytedance.commerce.uikit.flowlayout.TagAdapter;
import com.bytedance.commerce.uikit.flowlayout.TagFlowLayout;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0CeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322840CeN extends AbstractC334300Cwr {

    /* renamed from: m, reason: collision with root package name */
    public static final C0CSC f1459m = new Object() { // from class: X.0CSC
    };
    public View d;
    public TextView e;
    public TextView f;
    public ExpandableLinearLayoutV4 g;
    public boolean k;
    public DetailSkuPropertiesFragmentParams h = new DetailSkuPropertiesFragmentParams(0, null, null);
    public final List<InterfaceC322930CeW> j = new ArrayList();
    public final int l = 5;

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/anchorv4/voavhs/detailhead/AnchorV4DetailSkuPropertiesFragment";
    }

    @Override // X.AbstractC334300Cwr, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorV4DetailSkuPropertiesFragment";
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.k = false;
    }

    public final boolean uV() {
        Boolean boolValueOf;
        CommonMeta commonMetaBl1;
        AnchorV4VM viewModel = this.h.getViewModel();
        if (viewModel != null && (commonMetaBl1 = viewModel.bl1()) != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
        } else {
            boolValueOf = null;
        }
        return C337620D5h.LJIIIIZZ(boolValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0CeP, X.0Cef] */
    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        int combineNum;
        List<ProductFormat> productFormat;
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        final String shopId;
        String desc;
        CommonMeta commonMetaBl1;
        String groupName;
        super.onResume();
        if (!this.k) {
            this.k = true;
            AnchorV4DetailSkuVO vo = this.h.getVo();
            if (vo != null && vo.getSubProducts() != null && !vo.getSubProducts().isEmpty()) {
                ((ArrayList) this.j).clear();
                AnchorV4SubProduct anchorV4SubProduct = vo.getSubProducts().get(0);
                TextView textView = this.e;
                if (textView != null) {
                    ProductFormatGroup productFormatGroup = anchorV4SubProduct.getProductFormatGroup();
                    if (productFormatGroup != null) {
                        groupName = productFormatGroup.getGroupName();
                    } else {
                        groupName = null;
                    }
                    textView.setText(groupName);
                }
                StringBuilder sb = new StringBuilder("x ");
                if (anchorV4SubProduct.getCombineNum() <= 0) {
                    combineNum = 1;
                } else {
                    combineNum = anchorV4SubProduct.getCombineNum();
                }
                sb.append(combineNum);
                TextView textView2 = this.f;
                if (textView2 != null) {
                    textView2.setText(sb.toString());
                }
                ProductFormatGroup productFormatGroup2 = anchorV4SubProduct.getProductFormatGroup();
                if (productFormatGroup2 != null) {
                    productFormat = productFormatGroup2.getProductFormat();
                } else {
                    productFormat = null;
                }
                ExpandableLinearLayoutV4 expandableLinearLayoutV4 = this.g;
                if (expandableLinearLayoutV4 != null) {
                    if (expandableLinearLayoutV4.getChildCount() > 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(expandableLinearLayoutV4);
                    }
                    if (productFormat != null) {
                        int size = productFormat.size();
                        int size2 = this.l;
                        if (size <= size2) {
                            size2 = productFormat.size();
                        }
                        for (int i = 0; i < size2; i++) {
                            final ProductFormat productFormat2 = productFormat.get(i);
                            Context context = expandableLinearLayoutV4.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            View view2 = ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0cd1, this.g, false);
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_title)).setText(productFormat2.getName());
                            TagFlowLayout tagFlowLayout = (TagFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u7x);
                            AnchorV4QualificationNewDesignView anchorV4QualificationNewDesignView = (AnchorV4QualificationNewDesignView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u___res_0x7f0a8bad);
                            AnchorV4VM viewModel = this.h.getViewModel();
                            if (viewModel != null && (commonMetaBl1 = viewModel.bl1()) != null) {
                                shopId = commonMetaBl1.getShopId();
                            } else {
                                shopId = null;
                            }
                            final ?? r13 = new InterfaceC323020Cef() { // from class: X.0CeP
                                @Override // X.InterfaceC323020Cef
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC323020Cef
                                public final void LIZJ() {
                                }

                                @Override // X.InterfaceC323020Cef
                                public final void LIZIZ(String str, String str2, String str3) {
                                    C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                                    AnchorV4VM viewModel2 = this.LIZ.h.getViewModel();
                                    c326810Ckm.getClass();
                                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(viewModel2);
                                    if (anchorV4TrackerImplLIZIZ != null) {
                                        anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("label_name", str2), TuplesKt.to("shop_id", str), TuplesKt.to("character_type", str3));
                                        anchorV4TrackerImplLIZIZ.LIZ("info_explanation_entrance_click", true, "", false, null);
                                    }
                                }
                            };
                            if (Intrinsics.areEqual(productFormat2.getNewDesign(), Boolean.TRUE)) {
                                Intrinsics.checkNotNull(anchorV4QualificationNewDesignView);
                                C0DU9.LJII(anchorV4QualificationNewDesignView, true);
                                Intrinsics.checkNotNull(tagFlowLayout);
                                C0DU9.LJII(tagFlowLayout, false);
                                AttrItem attrItem = (AttrItem) CollectionsKt___CollectionsKt.getOrNull(productFormat2.getMessage(), 0);
                                if (attrItem == null || (desc = attrItem.getDesc()) == null) {
                                    desc = "";
                                }
                                anchorV4QualificationNewDesignView.LIZLLL(desc, productFormat2, shopId, r13);
                                ((ArrayList) this.j).add(anchorV4QualificationNewDesignView);
                            } else {
                                Intrinsics.checkNotNull(tagFlowLayout);
                                C0DU9.LJII(tagFlowLayout, true);
                                Intrinsics.checkNotNull(anchorV4QualificationNewDesignView);
                                C0DU9.LJII(anchorV4QualificationNewDesignView, false);
                                final List<AttrItem> message = productFormat2.getMessage();
                                tagFlowLayout.setTagAdapter(new TagAdapter<AttrItem>(message) { // from class: X.0CeT
                                    @Override // com.bytedance.commerce.uikit.flowlayout.TagAdapter
                                    public final View getView(FlowLayout flowLayout, int i2, AttrItem attrItem2) {
                                        AttrItem attrItem3 = attrItem2;
                                        if (flowLayout != null) {
                                            ProductFormat productFormat3 = productFormat2;
                                            String str = shopId;
                                            C322860CeP c322860CeP = r13;
                                            C322840CeN c322840CeN = this;
                                            Context context2 = flowLayout.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                            C323000Ced c323000Ced = new C323000Ced(context2);
                                            c323000Ced.LIZLLL(attrItem3, productFormat3, str, c322860CeP);
                                            ((ArrayList) c322840CeN.j).add(c323000Ced);
                                            return c323000Ced;
                                        }
                                        return null;
                                    }
                                });
                            }
                            expandableLinearLayoutV4.LIZ(view2);
                        }
                    }
                    AnchorV4DetailSkuVO vo2 = this.h.getVo();
                    if (vo2 != null && vo2.getShowBottomView()) {
                        Boolean boolValueOf = Boolean.valueOf(uV());
                        if (boolValueOf != null) {
                            boolValueOf.booleanValue();
                            expandableLinearLayoutV4.i = boolValueOf.booleanValue();
                        }
                        if (!expandableLinearLayoutV4.b) {
                            expandableLinearLayoutV4.addView(expandableLinearLayoutV4.LIZLLL(expandableLinearLayoutV4.i));
                            expandableLinearLayoutV4.b = true;
                        }
                    }
                    TimonTransmit.android_view_View_post(expandableLinearLayoutV4, new Runnable() { // from class: X.0CeJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ExpandableLinearLayoutV4 expandableLinearLayoutV42 = this.a.g;
                            if (expandableLinearLayoutV42 != null) {
                                expandableLinearLayoutV42.LIZIZ();
                            }
                        }
                    });
                }
                ExpandableLinearLayoutV4 expandableLinearLayoutV42 = this.g;
                if (expandableLinearLayoutV42 != null) {
                    expandableLinearLayoutV42.setStateChangeListener(new InterfaceC318490CTs() { // from class: X.0CeK
                        @Override // X.InterfaceC318490CTs
                        public final void LIZ(C0CU3 state) throws JSONException {
                            int size3;
                            List<AnchorV4SubProduct> subProducts;
                            String jumpUrl;
                            String skuId;
                            String promotionId;
                            Intrinsics.checkNotNullParameter(state, "state");
                            if (!(state instanceof C0CU4) && !(state instanceof C0CU5)) {
                                if (state instanceof C0CU6) {
                                    C322840CeN c322840CeN = this.LIZ;
                                    c322840CeN.getClass();
                                    Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                                    if (currentActivity != null) {
                                        C322820CeL c322820CeL = C322820CeL.LIZ;
                                        AnchorV4DetailSkuVO vo3 = c322840CeN.h.getVo();
                                        if (vo3 != null) {
                                            jumpUrl = vo3.getJumpUrl();
                                        } else {
                                            jumpUrl = null;
                                        }
                                        AnchorV4VM viewModel2 = c322840CeN.h.getViewModel();
                                        AnchorV4DetailSkuVO vo4 = c322840CeN.h.getVo();
                                        if (vo4 == null || (skuId = vo4.getSkuId()) == null) {
                                            skuId = "";
                                        }
                                        c322820CeL.getClass();
                                        if (jumpUrl != null) {
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            linkedHashMap.put(C322820CeL.LIZIZ, skuId);
                                            if (viewModel2 != null) {
                                                CommonMeta commonMetaBl12 = viewModel2.bl1();
                                                if (commonMetaBl12 != null && (promotionId = commonMetaBl12.getPromotionId()) != null) {
                                                    linkedHashMap.put(C322820CeL.LIZLLL, promotionId);
                                                }
                                                CommonMeta commonMetaBl13 = viewModel2.bl1();
                                                if (commonMetaBl13 != null) {
                                                    String str = C322820CeL.LIZJ;
                                                    C334650CxQ c334650CxQ = C334650CxQ.LIZ;
                                                    LinkedTreeMap<String, Object> linkedTreeMapIm1 = viewModel2.im1();
                                                    c334650CxQ.getClass();
                                                    linkedHashMap.put(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C334650CxQ.LIZ(commonMetaBl13, linkedTreeMapIm1)));
                                                }
                                            }
                                            String strAppendOrReplaceParamsToSchema = ECUrlUtil.INSTANCE.appendOrReplaceParamsToSchema(jumpUrl, linkedHashMap);
                                            if (strAppendOrReplaceParamsToSchema != null || (strAppendOrReplaceParamsToSchema = jumpUrl) != null) {
                                                ECLiveHybridUtil.LIZLLL(currentActivity, strAppendOrReplaceParamsToSchema, null, false, false);
                                            }
                                        }
                                    }
                                    C322850CeO c322850CeO = C322850CeO.LIZ;
                                    AnchorV4VM viewModel3 = c322840CeN.h.getViewModel();
                                    AnchorV4DetailSkuVO vo5 = c322840CeN.h.getVo();
                                    boolean showBottomView = false;
                                    if (vo5 != null && (subProducts = vo5.getSubProducts()) != null) {
                                        size3 = subProducts.size();
                                    } else {
                                        size3 = 0;
                                    }
                                    AnchorV4DetailSkuVO vo6 = c322840CeN.h.getVo();
                                    if (vo6 != null) {
                                        showBottomView = vo6.getShowBottomView();
                                    }
                                    c322850CeO.getClass();
                                    C322850CeO.LIZ(viewModel3, size3, showBottomView, "");
                                    return;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    });
                }
                if (uV() && (view = this.d) != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(11);
                        marginLayoutParams.leftMargin = C357840Dtj.LIZIZ(12);
                        marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(12);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    }
                    view.setBackgroundResource(R.drawable.__res_0x7f085a5f);
                    return;
                }
                return;
            }
            View view3 = this.d;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zed);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f0n);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f0m);
        this.g = (ExpandableLinearLayoutV4) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h23);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return C2162908Sq.LIZ(requireContext(), R.layout.__res_0x7f0d0cc4, viewGroup, false);
    }
}
