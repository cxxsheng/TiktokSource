package X;

import Y.AObjectS147S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo;
import com.bytedance.android.ec.common.impl.sku.module.SkuPoiInfoOptimizeModule;
import com.bytedance.android.ec.core.hybrid.utils.SchemaOpenHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECLocationHelper;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.sku.DisplayConfig;
import com.bytedance.android.ec.model.sku.SkuPoiInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0DdL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347680DdL extends QFragmentPresenter {
    public SkuViewModel a;
    public TextView b;
    public View c;
    public TextView d;
    public String e;
    public String f;
    public View g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C347680DdL(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void LLJL(SkuPoiInfo skuPoiInfo) {
        Long total;
        SkuPoiInfo poiInfo;
        String navLink = null;
        if (skuPoiInfo != null) {
            total = skuPoiInfo.getTotal();
        } else {
            total = null;
        }
        SkuViewModel skuViewModel = this.a;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        if (value != null && (poiInfo = value.getPoiInfo()) != null) {
            navLink = poiInfo.getNavLink();
        }
        this.f = navLink;
        if (total != null && total.longValue() > 0) {
            LLJJL(skuPoiInfo.getSelectedPoiInfo());
        } else {
            getQuery().find(R.id.es_).view().setVisibility(8);
        }
    }

    public final void LLJLIL(SkuInstallmentItemInfo skuInstallmentItemInfo) {
        DisplayConfig displayConfig;
        SkuViewModel skuViewModel = this.a;
        View view = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        int i = 0;
        if (value == null || (displayConfig = value.getDisplayConfig()) == null || !Intrinsics.areEqual(displayConfig.getShowDouInstallment(), Boolean.TRUE) || skuInstallmentItemInfo == null || (skuInstallmentItemInfo.getTermInfo() == null && (skuInstallmentItemInfo == null || skuInstallmentItemInfo.getDiscountInfo() == null))) {
            i = 8;
        }
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("divierView");
            view2 = null;
        }
        if (view2.getVisibility() != i) {
            View view3 = this.c;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("divierView");
            } else {
                view = view3;
            }
            view.setVisibility(i);
        }
    }

    public final void LLJJL(ProductSelectPoiInfo productSelectPoiInfo) {
        String poiId;
        SkuViewModel skuViewModel = this.a;
        SkuInstallmentItemInfo installmentInfo = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuViewModel.hl1(skuViewModel, "show_offline_store_entrance", new Pair[]{TuplesKt.to("entrance_location", "sku")}, null, null, null, 28);
        if (productSelectPoiInfo != null) {
            poiId = productSelectPoiInfo.getPoiId();
        } else {
            poiId = null;
        }
        this.e = poiId;
        getQuery().find(R.id.es_).view().setVisibility(0);
        if (productSelectPoiInfo != null && StringUtilsKt.isNonNullOrEmpty(productSelectPoiInfo.getPoiName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已选：");
            sb.append(productSelectPoiInfo.getPoiName());
            String strRelease = StringBuilderCache.release(sb);
            TextView textView = this.b;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView = null;
            }
            textView.setText(strRelease);
            TextView textView2 = this.b;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.b;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView3 = null;
            }
            TextView textView4 = this.b;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView4 = null;
            }
            Context context = textView4.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context), R.color.__res_0x7f060a46));
            if (StringUtilsKt.isNonNullOrEmpty(productSelectPoiInfo.getAddress())) {
                TextView textView5 = this.d;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvShopAddress");
                    textView5 = null;
                }
                textView5.setText(productSelectPoiInfo.getAddress());
                TextView textView6 = this.d;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvShopAddress");
                    textView6 = null;
                }
                textView6.setVisibility(0);
            } else {
                TextView textView7 = this.d;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvShopAddress");
                    textView7 = null;
                }
                textView7.setVisibility(8);
            }
        } else {
            TextView textView8 = this.b;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView8 = null;
            }
            textView8.setVisibility(0);
            TextView textView9 = this.d;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopAddress");
                textView9 = null;
            }
            textView9.setVisibility(8);
            TextView textView10 = this.b;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView10 = null;
            }
            TextView textView11 = this.b;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView11 = null;
            }
            Context context2 = textView11.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context2), R.color.__res_0x7f060a9f));
            ECLocationHelper eCLocationHelper = ECLocationHelper.INSTANCE;
            TextView textView12 = this.b;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView12 = null;
            }
            if (!eCLocationHelper.isLocationEnabled(textView12.getContext())) {
                TextView textView13 = this.b;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                    textView13 = null;
                }
                TextView textView14 = this.b;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                    textView14 = null;
                }
                Context context3 = textView14.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView13.setText(PluginResourcesKt.pluginResources(context3).getString(R.string.__res_0x7f11831a));
            } else {
                TextView textView15 = this.b;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                    textView15 = null;
                }
                TextView textView16 = this.b;
                if (textView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                    textView16 = null;
                }
                Context context4 = textView16.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView15.setText(PluginResourcesKt.pluginResources(context4).getString(R.string.__res_0x7f118320));
            }
        }
        SkuViewModel skuViewModel2 = this.a;
        if (skuViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel2 = null;
        }
        SkuInfoVO value = skuViewModel2.a.getValue();
        if (value != null) {
            installmentInfo = value.getInstallmentInfo();
        }
        LLJLIL(installmentInfo);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        Long total;
        SkuPoiInfo poiInfo;
        SkuPoiInfo poiInfo2;
        SkuPoiInfo anchorApiSkuPoiInfo;
        SkuPoiInfo poiInfo3;
        SkuViewModel skuViewModel = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        this.a = skuViewModel;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        if (skuViewModel.b.isFromInsuranceApply()) {
            getQContext().getUiManager().setVisibility(SkuPoiInfoOptimizeModule.class, 8);
            return;
        }
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        SkuViewModel.hl1(skuViewModel3, "sku_panel_module_show", new Pair[]{TuplesKt.to("module_name", "shop_choose")}, null, null, null, 28);
        this.b = (TextView) getQuery().find(R.id.eta).view();
        this.d = (TextView) getQuery().find(R.id.es__res_0x7f0a236e).view();
        this.g = getQuery().find(R.id.es__res_0x7f0a236b).view();
        this.c = getQuery().find(R.id.es8).view();
        AbstractViewOnClickListenerC324150CgU abstractViewOnClickListenerC324150CgU = new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DdK
            {
                super(null, null, 3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Context context;
                String str;
                Intrinsics.checkNotNullParameter(v, "v");
                C347680DdL c347680DdL = this.g;
                String str2 = c347680DdL.f;
                if (str2 != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ECLocationHelper eCLocationHelper = ECLocationHelper.INSTANCE;
                    View view = c347680DdL.g;
                    if (view != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    if (eCLocationHelper.isLocationEnabled(context)) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    ?? LIZIZ = C028Z.LIZIZ(str2, "gpsOn", str);
                    String str3 = c347680DdL.e;
                    if (str3 == null) {
                        str3 = "";
                    }
                    C028Z.LIZIZ(LIZIZ, "selectedShopId", str3);
                    objectRef.element = LIZIZ;
                    Activity activityLIZ = C0B57.LIZ(v.getContext());
                    if (activityLIZ != null) {
                        SchemaOpenHelper.openLiveLynxContainer((String) objectRef.element, activityLIZ);
                    }
                    SkuViewModel skuViewModel4 = c347680DdL.a;
                    if (skuViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel4 = null;
                    }
                    SkuViewModel.hl1(skuViewModel4, "click_offline_store_entrance", new Pair[]{TuplesKt.to("entrance_location", "sku")}, null, null, null, 28);
                }
                SkuViewModel skuViewModel5 = this.g.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel5 = null;
                }
                SkuViewModel.hl1(skuViewModel5, "sku_panel_module_click", new Pair[]{TuplesKt.to("module_name", "shop_choose")}, null, null, null, 28);
            }
        };
        View view = this.g;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, abstractViewOnClickListenerC324150CgU);
        }
        ProductPoiInfoHelper productPoiInfoHelper = ProductPoiInfoHelper.INSTANCE;
        ProductSelectPoiInfo poiData = productPoiInfoHelper.getPoiData();
        if (poiData != null || ((anchorApiSkuPoiInfo = productPoiInfoHelper.getAnchorApiSkuPoiInfo()) != null && (poiData = anchorApiSkuPoiInfo.getSelectedPoiInfo()) != null)) {
            SkuViewModel skuViewModel4 = this.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            SkuInfoVO value = skuViewModel4.a.getValue();
            if (value != null && (poiInfo2 = value.getPoiInfo()) != null) {
                poiInfo2.setSelectedPoiInfo(poiData);
            }
            SkuPoiInfo skuPoiInfo = new SkuPoiInfo();
            SkuViewModel skuViewModel5 = this.a;
            if (skuViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel5 = null;
            }
            SkuInfoVO value2 = skuViewModel5.a.getValue();
            if (value2 != null && (poiInfo = value2.getPoiInfo()) != null) {
                total = poiInfo.getTotal();
            } else {
                total = null;
            }
            skuPoiInfo.setTotal(total);
            skuPoiInfo.setSelectedPoiInfo(poiData);
            LLJL(skuPoiInfo);
        } else {
            SkuViewModel skuViewModel6 = this.a;
            if (skuViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel6 = null;
            }
            SkuInfoVO value3 = skuViewModel6.a.getValue();
            if (value3 != null) {
                poiInfo3 = value3.getPoiInfo();
            } else {
                poiInfo3 = null;
            }
            LLJL(poiInfo3);
        }
        SkuViewModel skuViewModel7 = this.a;
        if (skuViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel7 = null;
        }
        skuViewModel7.u1.observe(getQContext().lifecycleOwner(), new AObjectS147S0100000_7(this, 51));
        SkuViewModel skuViewModel8 = this.a;
        if (skuViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel8;
        }
        skuViewModel2.a.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 53));
    }
}
