package X;

import Y.AObjectS147S0100000_7;
import android.content.Context;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuLimit;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuAddCartGuideInfo;
import com.bytedance.android.ec.common.impl.sku.view.SpecItemOptimizeGroupLayout;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ProductPriceInfo;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348420DeX extends QFragmentPresenter {
    public SkuViewModel a;
    public LinearLayout b;
    public SpecItemOptimizeGroupLayout c;
    public String d;

    /* JADX WARN: Removed duplicated region for block: B:136:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x087a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLILLLLZIIL(boolean r23) {
        /*
            Method dump skipped, instructions count: 2535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348420DeX.LLJLILLLLZIIL(boolean):void");
    }

    public final void LLJJL() {
        Map<String, String> showTrackParams;
        SkuItemInfoVO skuItemInfoVO;
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout = this.c;
        SkuViewModel skuViewModel = null;
        if (specItemOptimizeGroupLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            specItemOptimizeGroupLayout = null;
        }
        String checkedId = specItemOptimizeGroupLayout.getCheckedId();
        SkuViewModel skuViewModel2 = this.a;
        if (skuViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel2 = null;
        }
        SkuInfoVO value = skuViewModel2.a.getValue();
        if (value != null) {
            Map<String, SkuItemInfoVO> skuList = value.getSkuList();
            if (skuList == null || (skuItemInfoVO = skuList.get(checkedId)) == null || (showTrackParams = skuItemInfoVO.getShowEventTrack()) == null) {
                showTrackParams = value.getShowTrackParams();
            }
        } else {
            showTrackParams = null;
        }
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel = skuViewModel3;
        }
        SkuViewModel.hl1(skuViewModel, "sku_panel_module_show", new Pair[]{TuplesKt.to("module_name", "price")}, null, null, showTrackParams, 12);
    }

    public final void LLJL() {
        this.b = (LinearLayout) getQuery().find(R.id.pr9).view();
        Context context = getQContext().context();
        SkuViewModel skuViewModel = this.a;
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout2 = new SpecItemOptimizeGroupLayout(context, skuViewModel.Q4);
        this.c = specItemOptimizeGroupLayout2;
        specItemOptimizeGroupLayout2.setSpecGroupLogEventLogger(new InterfaceC2262408mx() { // from class: X.0Der
            @Override // X.InterfaceC2262408mx
            public final void LIZIZ() {
                String str;
                SkuViewModel skuViewModel2 = this.LIZ.a;
                SkuViewModel skuViewModel3 = null;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                C348150De6 c348150De6Ql1 = skuViewModel2.ql1();
                SkuViewModel skuViewModel4 = this.LIZ.a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel4 = null;
                }
                Pair[] pairArr = new Pair[4];
                SkuViewModel skuViewModel5 = this.LIZ.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel3 = skuViewModel5;
                }
                if (skuViewModel3.b.isFromAnchorV3()) {
                    str = "product_detail";
                } else {
                    str = "live_room_sku";
                }
                pairArr[0] = TuplesKt.to("page_name", str);
                pairArr[1] = TuplesKt.to("is_product_recommand", String.valueOf(c348150De6Ql1.LIZIZ));
                pairArr[2] = TuplesKt.to("is_user_input", String.valueOf(c348150De6Ql1.LIZJ));
                pairArr[3] = TuplesKt.to("is_size_recommand", String.valueOf(c348150De6Ql1.LIZLLL));
                SkuViewModel.hl1(skuViewModel4, "pd_size_chart_tab_click", pairArr, null, null, null, 28);
            }

            @Override // X.InterfaceC2262408mx
            public final void LIZ(int i) {
                Object obj;
                String str;
                SkuViewModel skuViewModel2 = this.LIZ.a;
                SkuViewModel skuViewModel3 = null;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                boolean zYl1 = skuViewModel2.yl1();
                String str2 = ProfileManager.VERSION;
                if (!zYl1) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                SkuViewModel skuViewModel4 = this.LIZ.a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel4 = null;
                }
                SkuInfoVO value = skuViewModel4.a.getValue();
                if (value == null || value.getSkuBanner() == null) {
                    str2 = "0";
                }
                SkuViewModel skuViewModel5 = this.LIZ.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel5 = null;
                }
                Pair[] pairArr = new Pair[5];
                SkuViewModel skuViewModel6 = this.LIZ.a;
                if (skuViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel6 = null;
                }
                pairArr[0] = TuplesKt.to("previous_page", skuViewModel6.getPreviousPage());
                pairArr[1] = TuplesKt.to("is_exist_size_tab", obj);
                SkuViewModel skuViewModel7 = this.LIZ.a;
                if (skuViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel7 = null;
                }
                pairArr[2] = TuplesKt.to("source_3d", skuViewModel7.b.getEventParams().get("source_3d"));
                pairArr[3] = TuplesKt.to("with_comment", str2);
                SkuViewModel skuViewModel8 = this.LIZ.a;
                if (skuViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel3 = skuViewModel8;
                }
                if (skuViewModel3.xl1(i)) {
                    str = "true";
                } else {
                    str = "false";
                }
                pairArr[4] = TuplesKt.to("with_presell_sku", str);
                SkuViewModel.hl1(skuViewModel5, "params_sku_click", pairArr, null, null, null, 28);
            }
        });
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout3 = this.c;
        if (specItemOptimizeGroupLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            specItemOptimizeGroupLayout3 = null;
        }
        specItemOptimizeGroupLayout3.setCheckedChangeListener(new InterfaceC349240Dfr() { // from class: X.0Deo
            @Override // X.InterfaceC349240Dfr
            public final void LIZ(boolean z, String[] checkIdArray) throws JSONException {
                long jLongValue;
                boolean z2;
                long jLongValue2;
                Intrinsics.checkNotNullParameter(checkIdArray, "checkIdArray");
                this.LIZ.LLJLILLLLZIIL(z);
                SkuViewModel skuViewModel2 = this.LIZ.a;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                SkuRestoreState skuRestoreState = skuViewModel2.p1;
                if (skuRestoreState != null) {
                    skuRestoreState.setSelectSkuKeys(checkIdArray);
                }
                SkuViewModel skuViewModel3 = this.LIZ.a;
                if (skuViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel3 = null;
                }
                skuViewModel3.Al1();
                SkuViewModel skuViewModel4 = this.LIZ.a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel4 = null;
                }
                Function1<? super SkuProductDetailInfo, Unit> function1 = skuViewModel4.L1;
                if (function1 != null) {
                    SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout4 = this.LIZ.c;
                    if (specItemOptimizeGroupLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        specItemOptimizeGroupLayout4 = null;
                    }
                    String checkSkuImageUrl = specItemOptimizeGroupLayout4.getCheckSkuImageUrl();
                    SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout5 = this.LIZ.c;
                    if (specItemOptimizeGroupLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        specItemOptimizeGroupLayout5 = null;
                    }
                    Long checkSkuPrice = specItemOptimizeGroupLayout5.getCheckSkuPrice();
                    SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout6 = this.LIZ.c;
                    if (specItemOptimizeGroupLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        specItemOptimizeGroupLayout6 = null;
                    }
                    Long checkSkuOriginPrice = specItemOptimizeGroupLayout6.getCheckSkuOriginPrice();
                    SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout7 = this.LIZ.c;
                    if (specItemOptimizeGroupLayout7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        specItemOptimizeGroupLayout7 = null;
                    }
                    Long checkSkuDiscountPrice = specItemOptimizeGroupLayout7.getCheckSkuDiscountPrice();
                    if (checkSkuDiscountPrice != null) {
                        jLongValue2 = checkSkuDiscountPrice.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    Long lValueOf = Long.valueOf(jLongValue2);
                    SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout8 = this.LIZ.c;
                    if (specItemOptimizeGroupLayout8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        specItemOptimizeGroupLayout8 = null;
                    }
                    String checkSkuDiscountPriceText = specItemOptimizeGroupLayout8.getCheckSkuDiscountPriceText();
                    if (checkSkuDiscountPriceText == null) {
                        checkSkuDiscountPriceText = "";
                    }
                    ProductPriceInfo productPriceInfo = new ProductPriceInfo(checkSkuPrice, checkSkuOriginPrice, new PromotionDiscountPrice(lValueOf, null, checkSkuDiscountPriceText, ""), null, null, 24, null);
                    SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout9 = this.LIZ.c;
                    if (specItemOptimizeGroupLayout9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        specItemOptimizeGroupLayout9 = null;
                    }
                    Object selectEPInfo = specItemOptimizeGroupLayout9.getSelectEPInfo();
                    String str = this.LIZ.d;
                    Object[] objArrCopyOf = Arrays.copyOf(checkIdArray, checkIdArray.length);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    function1.invoke(new SkuProductDetailInfo(checkSkuImageUrl, productPriceInfo, selectEPInfo, str, false, (String[]) objArrCopyOf, false, 64, null));
                }
                SkuViewModel skuViewModel5 = this.LIZ.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel5 = null;
                }
                SkuViewModel skuViewModel6 = this.LIZ.a;
                if (skuViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel6 = null;
                }
                Long value = skuViewModel6.g.getValue();
                if (value != null) {
                    jLongValue = value.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jLongValue > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                skuViewModel5.P1 = z2;
                JSONArray jSONArray = new JSONArray();
                for (String str2 : checkIdArray) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONArray.put(str2);
                }
                JSONObject jSONObject = new JSONObject();
                C348420DeX c348420DeX = this.LIZ;
                SkuViewModel skuViewModel7 = c348420DeX.a;
                if (skuViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel7 = null;
                }
                jSONObject.put("sku_session_id", skuViewModel7.b.getSkuSessionId());
                SkuViewModel skuViewModel8 = c348420DeX.a;
                if (skuViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel8 = null;
                }
                jSONObject.put("combo_num", skuViewModel8.q.getValue());
                jSONObject.put("select_spec_ids", jSONArray);
                ECLiveHybridUtil.enqueueEvent("ecom.sku.spec.change", jSONObject);
                SkuViewModel skuViewModel9 = this.LIZ.a;
                if (skuViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel9 = null;
                }
                SkuRestoreState skuRestoreState2 = skuViewModel9.p1;
                if (skuRestoreState2 != null) {
                    skuRestoreState2.setSelectSkuKeys(checkIdArray);
                }
            }
        });
        LinearLayout linearLayout = this.b;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skuBox");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        LinearLayout linearLayout2 = this.b;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skuBox");
            linearLayout2 = null;
        }
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout4 = this.c;
        if (specItemOptimizeGroupLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
        } else {
            specItemOptimizeGroupLayout = specItemOptimizeGroupLayout4;
        }
        linearLayout2.addView(specItemOptimizeGroupLayout);
    }

    public final void LLJLIL() {
        SkuAddCartGuideInfo addCartGuideInfo;
        int iIntValue;
        SkuRestoreState skuRestoreState;
        String cover;
        int count;
        SkuViewModel skuViewModel = this.a;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuRestoreState skuRestoreState2 = skuViewModel.p1;
        int count2 = 1;
        if (skuRestoreState2 != null) {
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout = this.c;
            if (specItemOptimizeGroupLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                specItemOptimizeGroupLayout = null;
            }
            String[] checkedIdArray = specItemOptimizeGroupLayout.getCheckedIdArray();
            SkuViewModel skuViewModel2 = this.a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            Long lValueOf = Long.valueOf(skuViewModel2.il1());
            SkuViewModel skuViewModel3 = this.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            String str = skuViewModel3.A;
            SkuViewModel skuViewModel4 = this.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            String value = skuViewModel4.D.getValue();
            SkuViewModel skuViewModel5 = this.a;
            if (skuViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel5 = null;
            }
            String value2 = skuViewModel5.e.getValue();
            if (value2 == null || (cover = StringUtilsKt.takeIfNotEmpty(value2)) == null) {
                SkuViewModel skuViewModel6 = this.a;
                if (skuViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel6 = null;
                }
                SkuInfoVO value3 = skuViewModel6.a.getValue();
                if (value3 != null) {
                    cover = value3.getCover();
                } else {
                    cover = null;
                }
            }
            SkuViewModel skuViewModel7 = this.a;
            if (skuViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel7 = null;
            }
            Boolean bool = skuViewModel7.C;
            SkuViewModel skuViewModel8 = this.a;
            if (skuViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel8 = null;
            }
            SkuLimit value4 = skuViewModel8.s.getValue();
            if (value4 != null) {
                count = (int) value4.getCount();
            } else {
                count = 1;
            }
            skuRestoreState2.saveSelectedSpec(checkedIdArray, lValueOf, str, value, cover, bool, count);
        }
        SkuViewModel skuViewModel9 = this.a;
        if (skuViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel9 = null;
        }
        SkuInfoVO value5 = skuViewModel9.a.getValue();
        if (value5 != null && (addCartGuideInfo = value5.getAddCartGuideInfo()) != null) {
            Integer guideType = addCartGuideInfo.getGuideType();
            if (guideType != null && guideType.intValue() == 1) {
                return;
            }
            SkuLimit value6 = skuViewModel9.s.getValue();
            if (value6 != null) {
                count2 = (int) value6.getCount();
            }
            Integer countQuota = addCartGuideInfo.getCountQuota();
            if (countQuota != null) {
                iIntValue = countQuota.intValue();
            } else {
                iIntValue = 0;
            }
            if (count2 > iIntValue || (skuRestoreState = skuViewModel9.p1) == null) {
                return;
            }
            skuRestoreState.saveAddCartGuideInfo(addCartGuideInfo.getGuideType(), addCartGuideInfo.getGuideText());
        }
    }

    public final void LLJLLL() {
        boolean z;
        String limitText;
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        String value = skuViewModel.E.getValue();
        if (value != null && value.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            SkuViewModel skuViewModel3 = this.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            QLiveData<String> qLiveData = skuViewModel3.f5294t;
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout2 = this.c;
            if (specItemOptimizeGroupLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            } else {
                specItemOptimizeGroupLayout = specItemOptimizeGroupLayout2;
            }
            qLiveData.setValue(specItemOptimizeGroupLayout.getLimitText());
            return;
        }
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout3 = this.c;
        if (specItemOptimizeGroupLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            specItemOptimizeGroupLayout3 = null;
        }
        if (specItemOptimizeGroupLayout3.getLimitText().length() == 0) {
            SkuViewModel skuViewModel4 = this.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            SkuInfoVO value2 = skuViewModel4.a.getValue();
            if (value2 == null || (limitText = value2.getLimitText()) == null) {
                limitText = "";
            }
        } else {
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout4 = this.c;
            if (specItemOptimizeGroupLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                specItemOptimizeGroupLayout4 = null;
            }
            limitText = specItemOptimizeGroupLayout4.getLimitText();
        }
        SkuViewModel skuViewModel5 = this.a;
        if (skuViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel5;
        }
        skuViewModel2.f5294t.setValue(limitText);
    }

    public final void LLJZ() {
        SkuLimit upperLimit;
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout = null;
        SkuViewModel skuViewModel = null;
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout2 = null;
        if (ECExperiments.LJJIJL()) {
            SkuLimit skuLimit = new SkuLimit(Long.MAX_VALUE, PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f118314, Long.MAX_VALUE));
            SkuViewModel skuViewModel2 = this.a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            String value = skuViewModel2.E.getValue();
            if (value != null && value.length() != 0) {
                SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout3 = this.c;
                if (specItemOptimizeGroupLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                    specItemOptimizeGroupLayout3 = null;
                }
                if (specItemOptimizeGroupLayout3.getCheckSkuMaxPurchaseCount() == null) {
                    SkuViewModel skuViewModel3 = this.a;
                    if (skuViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel3 = null;
                    }
                    SkuInfoVO value2 = skuViewModel3.a.getValue();
                    if (value2 != null && (upperLimit = value2.getUpperLimit()) != null) {
                        skuLimit = upperLimit;
                    }
                } else {
                    SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout4 = this.c;
                    if (specItemOptimizeGroupLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        specItemOptimizeGroupLayout4 = null;
                    }
                    skuLimit = specItemOptimizeGroupLayout4.getCheckSkuMaxPurchaseCount();
                }
                SkuViewModel skuViewModel4 = this.a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel = skuViewModel4;
                }
                skuViewModel.r.setValue(skuLimit);
                return;
            }
            SkuViewModel skuViewModel5 = this.a;
            if (skuViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel5 = null;
            }
            QLiveData<SkuLimit> qLiveData = skuViewModel5.r;
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout5 = this.c;
            if (specItemOptimizeGroupLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            } else {
                specItemOptimizeGroupLayout2 = specItemOptimizeGroupLayout5;
            }
            SkuLimit checkSkuMaxPurchaseCount = specItemOptimizeGroupLayout2.getCheckSkuMaxPurchaseCount();
            if (checkSkuMaxPurchaseCount != null) {
                skuLimit = checkSkuMaxPurchaseCount;
            }
            qLiveData.setValue(skuLimit);
            return;
        }
        SkuViewModel skuViewModel6 = this.a;
        if (skuViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel6 = null;
        }
        QLiveData<SkuLimit> qLiveData2 = skuViewModel6.r;
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout6 = this.c;
        if (specItemOptimizeGroupLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
        } else {
            specItemOptimizeGroupLayout = specItemOptimizeGroupLayout6;
        }
        qLiveData2.setValue(specItemOptimizeGroupLayout.getCheckSkuMaxPurchaseCount());
    }

    public final void LLJZIJLIL() {
        SkuLimit lowerLimit;
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout = null;
        SkuViewModel skuViewModel = null;
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout2 = null;
        if (ECExperiments.LJJIJL()) {
            SkuLimit skuLimit = new SkuLimit(0L, getQContext().context().getString(R.string.__res_0x7f118321));
            SkuViewModel skuViewModel2 = this.a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            String value = skuViewModel2.E.getValue();
            if (value != null && value.length() != 0) {
                SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout3 = this.c;
                if (specItemOptimizeGroupLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                    specItemOptimizeGroupLayout3 = null;
                }
                if (specItemOptimizeGroupLayout3.getCheckSkuLeastPurchaseCount() == null) {
                    SkuViewModel skuViewModel3 = this.a;
                    if (skuViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel3 = null;
                    }
                    SkuInfoVO value2 = skuViewModel3.a.getValue();
                    if (value2 != null && (lowerLimit = value2.getLowerLimit()) != null) {
                        skuLimit = lowerLimit;
                    }
                } else {
                    SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout4 = this.c;
                    if (specItemOptimizeGroupLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        specItemOptimizeGroupLayout4 = null;
                    }
                    skuLimit = specItemOptimizeGroupLayout4.getCheckSkuLeastPurchaseCount();
                }
                SkuViewModel skuViewModel4 = this.a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel = skuViewModel4;
                }
                skuViewModel.s.setValue(skuLimit);
                return;
            }
            SkuViewModel skuViewModel5 = this.a;
            if (skuViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel5 = null;
            }
            QLiveData<SkuLimit> qLiveData = skuViewModel5.s;
            SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout5 = this.c;
            if (specItemOptimizeGroupLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            } else {
                specItemOptimizeGroupLayout2 = specItemOptimizeGroupLayout5;
            }
            qLiveData.setValue(specItemOptimizeGroupLayout2.getCheckSkuLeastPurchaseCount());
            return;
        }
        SkuViewModel skuViewModel6 = this.a;
        if (skuViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel6 = null;
        }
        QLiveData<SkuLimit> qLiveData2 = skuViewModel6.s;
        SpecItemOptimizeGroupLayout specItemOptimizeGroupLayout6 = this.c;
        if (specItemOptimizeGroupLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
        } else {
            specItemOptimizeGroupLayout = specItemOptimizeGroupLayout6;
        }
        qLiveData2.setValue(specItemOptimizeGroupLayout.getCheckSkuLeastPurchaseCount());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348420DeX(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        LLJL();
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        skuViewModel.a.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 56));
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        skuViewModel3.q.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 59));
        SkuViewModel skuViewModel4 = this.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel4 = null;
        }
        skuViewModel4.g1.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 63));
        SkuViewModel skuViewModel5 = this.a;
        if (skuViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel5 = null;
        }
        skuViewModel5.V3.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 65));
        SkuViewModel skuViewModel6 = this.a;
        if (skuViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel6 = null;
        }
        skuViewModel6.E.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 67));
        SkuViewModel skuViewModel7 = this.a;
        if (skuViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel7 = null;
        }
        skuViewModel7.h.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 70));
        SkuViewModel skuViewModel8 = this.a;
        if (skuViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel8;
        }
        skuViewModel2.x.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 73));
    }

    /* JADX WARN: Removed duplicated region for block: B:330:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLL(boolean r14) {
        /*
            Method dump skipped, instructions count: 1776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348420DeX.LLL(boolean):void");
    }
}
