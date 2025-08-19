package X;

import X.C322830CeM;
import X.C322890CeS;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.widget.RoundedLinearLayout;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.repository.dto.DetailCombinePropertiesComponent;
import com.bytedance.android.shopping.anchorv3.repository.dto.DetailCombinePropertiesSkusStruct;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormat;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormatGroup;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailSkuVO;
import com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4SubProduct;
import com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AutoHeightViewPager;
import com.bytedance.android.shopping.anchorv4.voavhs.detailhead.ExpandableLinearLayoutV4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322830CeM extends RelativeLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public TabLayout j;
    public AutoHeightViewPager k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public String f1457m;
    public AnchorV4VM n;
    public C0CWZ o;
    public final List<InterfaceC322930CeW> p;
    public C326650CkW q;
    public ArrayList<AnchorV4DetailSkuVO> r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f1458t;
    public boolean u;
    public boolean v;
    public final Lazy w;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c7  */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.0Ci2] */
    /* JADX WARN: Type inference failed for: r11v2, types: [X.0CeQ, X.0Cef] */
    /* JADX WARN: Type inference failed for: r4v33, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v53, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v73, types: [X.0CeU] */
    /* JADX WARN: Type inference failed for: r5v14, types: [android.view.View, com.bytedance.android.shopping.anchorv3.view.AnchorV4QualificationNewDesignView, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C0CWZ r25, java.lang.String r26, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C322830CeM.LIZ(X.0CWZ, java.lang.String, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM):void");
    }

    static {
        new Object() { // from class: X.0CR1
        };
    }

    private final View getCombineDetailContentOptView() {
        return (View) this.i.getValue();
    }

    private final View getCombineDetailContentView() {
        return (View) this.h.getValue();
    }

    private final View getExpandableLayoutArea() {
        return (View) this.g.getValue();
    }

    private final RoundedLinearLayout getExpandableLayoutContainer() {
        return (RoundedLinearLayout) this.d.getValue();
    }

    private final TextView getGoodDetailTitle() {
        return (TextView) this.e.getValue();
    }

    private final FrameLayout getHeaderContainer() {
        return (FrameLayout) this.b.getValue();
    }

    private final LinearLayout getLlBannerItems() {
        return (LinearLayout) this.l.getValue();
    }

    private final SimpleDraweeView getTagCardView() {
        return (SimpleDraweeView) this.c.getValue();
    }

    private final C322890CeS getUpdateCombineProductTabJsEventSubscriber() {
        return (C322890CeS) this.w.getValue();
    }

    public final ExpandableLinearLayoutV4 getExpandableLayout() {
        return (ExpandableLinearLayoutV4) this.f.getValue();
    }

    @Override // android.view.View
    public final LinearLayout getRootView() {
        return (LinearLayout) this.a.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ECLiveHybridUtil.unregisterJsEventSubscriber("SKU_TAG_CHANGE_IN_PRODUCT_PARAMS_SUPERNATANT", getUpdateCombineProductTabJsEventSubscriber());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        DetailCombinePropertiesComponent detailCombinePropertiesComponent;
        int size;
        super.onAttachedToWindow();
        C0CWZ c0cwz = this.o;
        if (c0cwz != null && (detailCombinePropertiesComponent = c0cwz.f) != null) {
            List<DetailCombinePropertiesSkusStruct> skus = detailCombinePropertiesComponent.getSkus();
            if (skus != null) {
                size = skus.size();
            } else {
                size = 0;
            }
            if (Integer.valueOf(size).intValue() > 1) {
                ECLiveHybridUtil.registerJsEventSubscriber("SKU_TAG_CHANGE_IN_PRODUCT_PARAMS_SUPERNATANT", getUpdateCombineProductTabJsEventSubscriber());
            }
        }
    }

    private final List<String> getShowParamsList() {
        List<ProductFormatGroup> list;
        ArrayList arrayList = new ArrayList();
        C0CWZ c0cwz = this.o;
        if (c0cwz != null && (list = c0cwz.c) != null) {
            Iterator<T> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                List<ProductFormat> productFormat = ((ProductFormatGroup) it.next()).getProductFormat();
                if (productFormat != null) {
                    for (ProductFormat productFormat2 : productFormat) {
                        if (i < getExpandableLayout().getMaxItemCount()) {
                            i++;
                            arrayList.add(productFormat2.getName());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void LIZJ() {
        C0CWZ c0cwz;
        String str;
        Object objCreateFailure;
        String promotionId;
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (c0cwz = this.o) != null && (str = c0cwz.g) != null) {
            C322820CeL c322820CeL = C322820CeL.LIZ;
            AnchorV4VM anchorV4VM = this.n;
            c322820CeL.getClass();
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(C322820CeL.LIZIZ, "");
                if (anchorV4VM != null) {
                    CommonMeta commonMetaBl1 = anchorV4VM.bl1();
                    if (commonMetaBl1 != null && (promotionId = commonMetaBl1.getPromotionId()) != null) {
                        linkedHashMap.put(C322820CeL.LIZLLL, promotionId);
                    }
                    CommonMeta commonMetaBl12 = anchorV4VM.bl1();
                    if (commonMetaBl12 != null) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        String str2 = C322820CeL.LIZJ;
                        C334650CxQ c334650CxQ = C334650CxQ.LIZ;
                        LinkedTreeMap<String, Object> linkedTreeMapIm1 = anchorV4VM.im1();
                        c334650CxQ.getClass();
                        linkedHashMap2.put(str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C334650CxQ.LIZ(commonMetaBl12, linkedTreeMapIm1)));
                        linkedHashMap.put("mega_object", linkedHashMap2.toString());
                    }
                }
                String strAppendOrReplaceParamsToSchema = ECUrlUtil.INSTANCE.appendOrReplaceParamsToSchema(str, linkedHashMap);
                if (strAppendOrReplaceParamsToSchema == null) {
                    strAppendOrReplaceParamsToSchema = str;
                }
                ECLiveHybridUtil.LIZLLL(currentActivity, strAppendOrReplaceParamsToSchema, null, false, false);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.det20.anc102", "opdetpan", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
        List<String> showParamsList = getShowParamsList();
        int size = showParamsList.size();
        C322850CeO c322850CeO = C322850CeO.LIZ;
        AnchorV4VM anchorV4VM2 = this.n;
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(showParamsList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        c322850CeO.getClass();
        C322850CeO.LIZ(anchorV4VM2, size, true, strJoinToString$default);
    }

    public final void LIZIZ() {
        AutoHeightViewPager autoHeightViewPager;
        FragmentPagerAdapter fragmentPagerAdapter;
        C322840CeN c322840CeN;
        CharSequence text;
        String shopId;
        CommonMeta commonMetaBl1;
        String shopId2;
        CommonMeta commonMetaBl12;
        boolean showBottomView;
        int size;
        AnchorV4TrackerImpl anchorV4TrackerImplLJFF;
        List<AnchorV4SubProduct> subProducts;
        DetailCombinePropertiesComponent detailCombinePropertiesComponent;
        List<DetailCombinePropertiesSkusStruct> skus;
        DetailCombinePropertiesComponent detailCombinePropertiesComponent2;
        CharSequence text2;
        AnchorV4TrackerImpl anchorV4TrackerImplLJFF2;
        Object obj;
        AnchorV4TrackerImpl anchorV4TrackerImplLJFF3;
        Object obj2;
        AnchorV4TrackerImpl anchorV4TrackerImplLJFF4;
        C0CWZ c0cwz;
        C0CWZ c0cwz2;
        DetailCombinePropertiesComponent detailCombinePropertiesComponent3;
        List<DetailCombinePropertiesSkusStruct> skus2;
        Object obj3;
        List<ProductFormatGroup> list;
        List<String> showParamsList = getShowParamsList();
        int size2 = showParamsList.size();
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.n;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        String str = ProfileManager.VERSION;
        if (anchorV4TrackerImplLIZIZ != null && (anchorV4TrackerImplLJFF4 = anchorV4TrackerImplLIZIZ.LJFF("show_product_feature")) != null && (((c0cwz = this.o) != null && (list = c0cwz.c) != null && (!list.isEmpty()) && C0D1R.LIZ(getExpandableLayout())) || ((c0cwz2 = this.o) != null && (detailCombinePropertiesComponent3 = c0cwz2.f) != null && (skus2 = detailCombinePropertiesComponent3.getSkus()) != null && (!skus2.isEmpty()) && C0D1R.LIZ(this.k)))) {
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("params_cnt", Integer.valueOf(size2));
            if (size2 < 5) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("is_fold", obj3);
            pairArr[2] = TuplesKt.to("params_list", CollectionsKt___CollectionsKt.joinToString$default(showParamsList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            pairArr[3] = TuplesKt.to("btm", "a1.b8094.c747297.0");
            anchorV4TrackerImplLJFF4.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            AnchorV4TrackerImpl.LJ(anchorV4TrackerImplLJFF4, "pdp_module_show");
            anchorV4TrackerImplLJFF4.LIZ("show_product_feature", false, "", false, null);
        }
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(this.n);
        if (anchorV4TrackerImplLIZIZ2 != null && (anchorV4TrackerImplLJFF3 = anchorV4TrackerImplLIZIZ2.LJFF("show_product_feature_unfold")) != null) {
            ExpandableLinearLayoutV4 expandableLayout = getExpandableLayout();
            boolean z = this.u;
            expandableLayout.i = z;
            View viewLIZLLL = expandableLayout.LIZLLL(z);
            if (viewLIZLLL != null && C0D1R.LIZ(viewLIZLLL)) {
                Pair[] pairArr2 = new Pair[3];
                pairArr2[0] = TuplesKt.to("params_cnt", Integer.valueOf(size2));
                if (size2 < 5) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                pairArr2[1] = TuplesKt.to("is_fold", obj2);
                pairArr2[2] = TuplesKt.to("params_list", CollectionsKt___CollectionsKt.joinToString$default(showParamsList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                anchorV4TrackerImplLJFF3.LIZLLL = MapsKt__MapsKt.mapOf(pairArr2);
                anchorV4TrackerImplLJFF3.LIZ("show_product_feature_unfold", false, "", false, null);
            }
        }
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(this.n);
        if (anchorV4TrackerImplLIZIZ3 != null && (anchorV4TrackerImplLJFF2 = anchorV4TrackerImplLIZIZ3.LJFF("pdp_module_show_product_feature_show")) != null) {
            ExpandableLinearLayoutV4 expandableLayout2 = getExpandableLayout();
            boolean z2 = this.u;
            expandableLayout2.i = z2;
            View viewLIZLLL2 = expandableLayout2.LIZLLL(z2);
            if (viewLIZLLL2 != null && C0D1R.LIZ(viewLIZLLL2)) {
                Pair[] pairArr3 = new Pair[3];
                pairArr3[0] = TuplesKt.to("params_cnt", Integer.valueOf(size2));
                if (size2 < 5) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr3[1] = TuplesKt.to("is_fold", obj);
                pairArr3[2] = TuplesKt.to("params_list", CollectionsKt___CollectionsKt.joinToString$default(showParamsList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                anchorV4TrackerImplLJFF2.LIZLLL = MapsKt__MapsKt.mapOf(pairArr3);
                anchorV4TrackerImplLJFF2.LIZ("pdp_module_show", false, "", false, null);
            }
        }
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            InterfaceC322930CeW interfaceC322930CeW = (InterfaceC322930CeW) it.next();
            C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM2 = this.n;
            c326810Ckm2.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ4 = C326810Ckm.LIZIZ(anchorV4VM2);
            if (anchorV4TrackerImplLIZIZ4 != null && C0D1R.LIZ(interfaceC322930CeW.LIZIZ())) {
                anchorV4TrackerImplLIZIZ4.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("shop_id", this.f1457m), TuplesKt.to("character_type", interfaceC322930CeW.LIZ()));
                anchorV4TrackerImplLIZIZ4.LIZ("brand_logo_show", false, "", false, null);
            }
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ5 = C326810Ckm.LIZIZ(this.n);
            if (anchorV4TrackerImplLIZIZ5 != null && C0D1R.LIZ(interfaceC322930CeW.LIZJ())) {
                Pair[] pairArr4 = new Pair[3];
                TextView textViewLIZJ = interfaceC322930CeW.LIZJ();
                if (textViewLIZJ != null) {
                    text2 = textViewLIZJ.getText();
                } else {
                    text2 = null;
                }
                pairArr4[0] = TuplesKt.to("label_name", text2);
                pairArr4[1] = TuplesKt.to("shop_id", this.f1457m);
                pairArr4[2] = TuplesKt.to("character_type", interfaceC322930CeW.LIZ());
                anchorV4TrackerImplLIZIZ5.LIZLLL = MapsKt__MapsKt.mapOf(pairArr4);
                anchorV4TrackerImplLIZIZ5.LIZ("info_explanation_entrance_show", false, "", false, null);
            }
        }
        String strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f1105e8);
        C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM3 = this.n;
        c326810Ckm3.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ6 = C326810Ckm.LIZIZ(anchorV4VM3);
        if (anchorV4TrackerImplLIZIZ6 != null && C0D1R.LIZ(this.q)) {
            anchorV4TrackerImplLIZIZ6.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("label_name", strLIZJ));
            anchorV4TrackerImplLIZIZ6.LIZ("info_explanation_entrance_show", false, "", false, null);
        }
        C0CWZ c0cwz3 = this.o;
        if (c0cwz3 != null && (detailCombinePropertiesComponent = c0cwz3.f) != null && (skus = detailCombinePropertiesComponent.getSkus()) != null && skus.size() > 1 && C0D1R.LIZ(this.j) && CollectionsKt___CollectionsKt.getOrNull(skus, 0) != null) {
            C322850CeO c322850CeO = C322850CeO.LIZ;
            AnchorV4VM anchorV4VM4 = this.n;
            C0CWZ c0cwz4 = this.o;
            if (c0cwz4 != null) {
                detailCombinePropertiesComponent2 = c0cwz4.f;
            } else {
                detailCombinePropertiesComponent2 = null;
            }
            c322850CeO.getClass();
            String tabType = C322850CeO.LIZIZ(detailCombinePropertiesComponent2);
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ7 = C326810Ckm.LIZIZ(anchorV4VM4);
            if (anchorV4TrackerImplLIZIZ7 != null) {
                anchorV4TrackerImplLIZIZ7.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_type", tabType));
                anchorV4TrackerImplLIZIZ7.LIZ("product_feature_tab_show", false, "", false, null);
            }
        }
        AutoHeightViewPager autoHeightViewPager2 = this.k;
        if (autoHeightViewPager2 != null && autoHeightViewPager2.getVisibility() == 0 && (autoHeightViewPager = this.k) != null) {
            PagerAdapter adapter = autoHeightViewPager.getAdapter();
            if ((adapter instanceof C322910CeU) && (fragmentPagerAdapter = (FragmentPagerAdapter) adapter) != null) {
                Fragment item = fragmentPagerAdapter.getItem(autoHeightViewPager.getCurrentItem());
                if ((item instanceof C322840CeN) && (c322840CeN = (C322840CeN) item) != null) {
                    ExpandableLinearLayoutV4 expandableLinearLayoutV4 = c322840CeN.g;
                    if (expandableLinearLayoutV4 != null) {
                        boolean zUV = c322840CeN.uV();
                        expandableLinearLayoutV4.i = zUV;
                        View viewLIZLLL3 = expandableLinearLayoutV4.LIZLLL(zUV);
                        if (viewLIZLLL3 != null && C0D1R.LIZ(viewLIZLLL3)) {
                            AnchorV4DetailSkuVO vo = c322840CeN.h.getVo();
                            if (vo != null) {
                                showBottomView = vo.getShowBottomView();
                            } else {
                                showBottomView = false;
                            }
                            C322850CeO c322850CeO2 = C322850CeO.LIZ;
                            AnchorV4VM viewModel = c322840CeN.h.getViewModel();
                            AnchorV4DetailSkuVO vo2 = c322840CeN.h.getVo();
                            if (vo2 != null && (subProducts = vo2.getSubProducts()) != null) {
                                size = subProducts.size();
                            } else {
                                size = 0;
                            }
                            c322850CeO2.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ8 = C326810Ckm.LIZIZ(viewModel);
                            if (anchorV4TrackerImplLIZIZ8 != null && (anchorV4TrackerImplLJFF = anchorV4TrackerImplLIZIZ8.LJFF("show_product_feature_unfold")) != null) {
                                Pair[] pairArr5 = new Pair[2];
                                pairArr5[0] = TuplesKt.to("params_cnt", Integer.valueOf(size));
                                if (!showBottomView) {
                                    str = "0";
                                }
                                pairArr5[1] = TuplesKt.to("is_fold", str);
                                anchorV4TrackerImplLJFF.LIZLLL = MapsKt__MapsKt.mapOf(pairArr5);
                                anchorV4TrackerImplLJFF.LIZ("show_product_feature_unfold", false, "", false, null);
                            }
                        }
                    }
                    Iterator it2 = ((ArrayList) c322840CeN.j).iterator();
                    while (it2.hasNext()) {
                        InterfaceC322930CeW interfaceC322930CeW2 = (InterfaceC322930CeW) it2.next();
                        C326810Ckm c326810Ckm4 = C326810Ckm.LIZ;
                        AnchorV4VM viewModel2 = c322840CeN.h.getViewModel();
                        c326810Ckm4.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ9 = C326810Ckm.LIZIZ(viewModel2);
                        if (anchorV4TrackerImplLIZIZ9 != null && C0D1R.LIZ(interfaceC322930CeW2.LIZIZ())) {
                            AnchorV4VM viewModel3 = c322840CeN.h.getViewModel();
                            if (viewModel3 != null && (commonMetaBl12 = viewModel3.bl1()) != null) {
                                shopId2 = commonMetaBl12.getShopId();
                            } else {
                                shopId2 = null;
                            }
                            anchorV4TrackerImplLIZIZ9.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("shop_id", shopId2));
                            anchorV4TrackerImplLIZIZ9.LIZ("brand_logo_show", false, "", false, null);
                        }
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ10 = C326810Ckm.LIZIZ(c322840CeN.h.getViewModel());
                        if (anchorV4TrackerImplLIZIZ10 != null && C0D1R.LIZ(interfaceC322930CeW2.LIZJ())) {
                            Pair[] pairArr6 = new Pair[2];
                            TextView textViewLIZJ2 = interfaceC322930CeW2.LIZJ();
                            if (textViewLIZJ2 != null) {
                                text = textViewLIZJ2.getText();
                            } else {
                                text = null;
                            }
                            pairArr6[0] = TuplesKt.to("label_name", text);
                            AnchorV4VM viewModel4 = c322840CeN.h.getViewModel();
                            if (viewModel4 != null && (commonMetaBl1 = viewModel4.bl1()) != null) {
                                shopId = commonMetaBl1.getShopId();
                            } else {
                                shopId = null;
                            }
                            pairArr6[1] = TuplesKt.to("shop_id", shopId);
                            anchorV4TrackerImplLIZIZ10.LIZLLL = MapsKt__MapsKt.mapOf(pairArr6);
                            anchorV4TrackerImplLIZIZ10.LIZ("info_explanation_entrance_show", false, "", false, null);
                        }
                    }
                }
            }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.det20.AnchorV4DetailHeadView", "com_bytedance_android_shopping_anchorv4_voavhs_detailhead_AnchorV4DetailHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C322830CeM(Context context) {
        super(context, null, 0);
        if (context != null) {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0cc6, this, true);
        }
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 429));
        this.b = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView$headerContainer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.asr);
            }
        });
        this.c = LazyKt__LazyJVMKt.lazy(new Function0<SimpleDraweeView>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView$tagCardView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimpleDraweeView invoke() {
                return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.asw);
            }
        });
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<RoundedLinearLayout>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView$expandableLayoutContainer$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ RoundedLinearLayout invoke() {
                return (RoundedLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.h25);
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView$goodDetailTitle$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.j6l);
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy(new Function0<ExpandableLinearLayoutV4>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView$expandableLayout$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ExpandableLinearLayoutV4 invoke() {
                return (ExpandableLinearLayoutV4) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.h23);
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView$expandableLayoutArea$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.h24);
            }
        });
        this.h = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView$combineDetailContentView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.d8k);
            }
        });
        this.i = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView$combineDetailContentOptView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.d8l);
            }
        });
        this.l = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView$llBannerItems$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LinearLayout invoke() {
                return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.aou);
            }
        });
        this.p = new ArrayList();
        this.r = new ArrayList<>();
        this.s = 154;
        this.f1458t = 22;
        this.w = LazyKt__LazyJVMKt.lazy(new Function0<C322890CeS>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.detailhead.AnchorV4DetailHeadView$updateCombineProductTabJsEventSubscriber$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0CeS] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C322890CeS invoke() {
                final C322830CeM c322830CeM = this.this$0;
                return new IECJsEventSubscriber() { // from class: X.0CeS
                    @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                    public void onReceiveJsEvent(JSONObject params) {
                        TabLayout.Tab tabAt;
                        Intrinsics.checkNotNullParameter(params, "params");
                        C322820CeL.LIZ.getClass();
                        String string = JSONObjectProtectorUtils.getString(params, C322820CeL.LIZIZ);
                        C322830CeM c322830CeM2 = c322830CeM;
                        Iterator<AnchorV4DetailSkuVO> it = c322830CeM2.r.iterator();
                        int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                AnchorV4DetailSkuVO next = it.next();
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                if (Intrinsics.areEqual(string, next.getSkuId())) {
                                    break;
                                } else {
                                    i = i2;
                                }
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        TabLayout tabLayout = c322830CeM2.j;
                        if (tabLayout != null && (tabAt = tabLayout.getTabAt(i)) != null) {
                            tabAt.select();
                        }
                    }
                };
            }
        });
    }
}
