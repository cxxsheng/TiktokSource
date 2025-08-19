package X;

import Y.AObjectS147S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.module.SkuPoiInfoModule;
import com.bytedance.android.ec.core.hybrid.utils.SchemaOpenHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECLocationHelper;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.sku.SkuPoiInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0DdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347650DdI extends QFragmentPresenter {
    public SkuViewModel a;
    public TextView b;
    public TextView c;
    public View d;
    public String e;
    public String f;
    public View g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C347650DdI(Fragment fragment) {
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

    public final void LLJJL(ProductSelectPoiInfo productSelectPoiInfo) {
        String poiId;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        SkuViewModel skuViewModel = this.a;
        TextView textView = null;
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
            TextView textView2 = this.b;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView2 = null;
            }
            textView2.setText(productSelectPoiInfo.getPoiName());
            getQuery().find(R.id.es__res_0x7f0a236b).view().setBackgroundResource(R.drawable.__res_0x7f085a9f);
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
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context), R.color.__res_0x7f060a55));
            TextView textView5 = this.b;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView5 = null;
            }
            ViewGroup.LayoutParams layoutParams3 = textView5.getLayoutParams();
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.gravity = 0;
                TextView textView6 = this.b;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                    textView6 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView6, layoutParams2);
            }
            TextView textView7 = this.b;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView7 = null;
            }
            textView7.setVisibility(0);
            if (StringUtilsKt.isNonNullOrEmpty(productSelectPoiInfo.getAddress())) {
                TextView textView8 = this.c;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvShopAddress");
                    textView8 = null;
                }
                textView8.setText(productSelectPoiInfo.getAddress());
                TextView textView9 = this.c;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvShopAddress");
                } else {
                    textView = textView9;
                }
                textView.setVisibility(0);
                return;
            }
            TextView textView10 = this.c;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopAddress");
            } else {
                textView = textView10;
            }
            textView.setVisibility(8);
            return;
        }
        getQuery().find(R.id.es__res_0x7f0a236b).view().setBackgroundResource(R.drawable.__res_0x7f085aa1);
        TextView textView11 = this.b;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
            textView11 = null;
        }
        ViewGroup.LayoutParams layoutParams4 = textView11.getLayoutParams();
        if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
            layoutParams.gravity = 16;
            TextView textView12 = this.b;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView12 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView12, layoutParams);
        }
        TextView textView13 = this.b;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
            textView13 = null;
        }
        textView13.setVisibility(0);
        TextView textView14 = this.b;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
            textView14 = null;
        }
        TextView textView15 = this.b;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
            textView15 = null;
        }
        Context context2 = textView15.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView14.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context2), R.color.__res_0x7f06197b));
        TextView textView16 = this.c;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShopAddress");
            textView16 = null;
        }
        textView16.setVisibility(8);
        ECLocationHelper eCLocationHelper = ECLocationHelper.INSTANCE;
        TextView textView17 = this.b;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
            textView17 = null;
        }
        if (!eCLocationHelper.isLocationEnabled(textView17.getContext())) {
            TextView textView18 = this.b;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
                textView18 = null;
            }
            TextView textView19 = this.b;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
            } else {
                textView = textView19;
            }
            Context context3 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView18.setText(PluginResourcesKt.pluginResources(context3).getString(R.string.__res_0x7f118319));
            return;
        }
        TextView textView20 = this.b;
        if (textView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
            textView20 = null;
        }
        TextView textView21 = this.b;
        if (textView21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShopName");
        } else {
            textView = textView21;
        }
        Context context4 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView20.setText(PluginResourcesKt.pluginResources(context4).getString(R.string.__res_0x7f11831f));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        SkuPoiInfo poiInfo;
        Long total;
        SkuPoiInfo poiInfo2;
        SkuPoiInfo poiInfo3;
        SkuViewModel skuViewModel = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        this.a = skuViewModel;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        if (skuViewModel.b.isFromInsuranceApply()) {
            getQContext().getUiManager().setVisibility(SkuPoiInfoModule.class, 8);
            return;
        }
        this.b = (TextView) getQuery().find(R.id.eta).view();
        this.c = (TextView) getQuery().find(R.id.es__res_0x7f0a236e).view();
        this.d = getQuery().find(R.id.es__res_0x7f0a236d).view();
        this.g = getQuery().find(R.id.es__res_0x7f0a236b).view();
        AbstractViewOnClickListenerC324150CgU abstractViewOnClickListenerC324150CgU = new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DdJ
            {
                super(null, null, 3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                String str;
                Intrinsics.checkNotNullParameter(v, "v");
                C347650DdI c347650DdI = this.g;
                String str2 = c347650DdI.f;
                if (str2 != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ECLocationHelper eCLocationHelper = ECLocationHelper.INSTANCE;
                    View view = c347650DdI.d;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectPoiView");
                        view = null;
                    }
                    if (eCLocationHelper.isLocationEnabled(view.getContext())) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    ?? LIZIZ = C028Z.LIZIZ(str2, "gpsOn", str);
                    String str3 = c347650DdI.e;
                    if (str3 == null) {
                        str3 = "";
                    }
                    C028Z.LIZIZ(LIZIZ, "selectedShopId", str3);
                    objectRef.element = LIZIZ;
                    Activity activityLIZ = C0B57.LIZ(v.getContext());
                    if (activityLIZ != null) {
                        SchemaOpenHelper.openLiveLynxContainer((String) objectRef.element, activityLIZ);
                    }
                    SkuViewModel skuViewModel3 = c347650DdI.a;
                    if (skuViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel3 = null;
                    }
                    SkuViewModel.hl1(skuViewModel3, "click_offline_store_entrance", new Pair[]{TuplesKt.to("entrance_location", "sku")}, null, null, null, 28);
                }
            }
        };
        View view = this.d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectPoiView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, abstractViewOnClickListenerC324150CgU);
        View view2 = this.g;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, abstractViewOnClickListenerC324150CgU);
        }
        ProductSelectPoiInfo selectPoiInfo = ProductPoiInfoHelper.INSTANCE.getSelectPoiInfo();
        if (selectPoiInfo != null) {
            SkuViewModel skuViewModel3 = this.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            SkuInfoVO value = skuViewModel3.a.getValue();
            if (value != null && (poiInfo3 = value.getPoiInfo()) != null) {
                poiInfo3.setSelectedPoiInfo(selectPoiInfo);
            }
            SkuPoiInfo skuPoiInfo = new SkuPoiInfo();
            SkuViewModel skuViewModel4 = this.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            SkuInfoVO value2 = skuViewModel4.a.getValue();
            if (value2 != null && (poiInfo2 = value2.getPoiInfo()) != null) {
                total = poiInfo2.getTotal();
            } else {
                total = null;
            }
            skuPoiInfo.setTotal(total);
            skuPoiInfo.setSelectedPoiInfo(selectPoiInfo);
            LLJL(skuPoiInfo);
        } else {
            SkuViewModel skuViewModel5 = this.a;
            if (skuViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel5 = null;
            }
            SkuInfoVO value3 = skuViewModel5.a.getValue();
            if (value3 != null) {
                poiInfo = value3.getPoiInfo();
            } else {
                poiInfo = null;
            }
            LLJL(poiInfo);
        }
        SkuViewModel skuViewModel6 = this.a;
        if (skuViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel6;
        }
        skuViewModel2.u1.observe(getQContext().lifecycleOwner(), new AObjectS147S0100000_7(this, 60));
    }
}
