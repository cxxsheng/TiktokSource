package X;

import Y.ACListenerS5S0201000_7;
import Y.AObjectS147S0100000_7;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.module.TradeModeModule;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.model.sku.TradeModeComponent;
import com.bytedance.android.ec.model.sku.TradeModeSelection;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Df0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348710Df0 extends QFragmentPresenter {
    public SkuViewModel a;
    public LinearLayout b;
    public boolean c;

    public final void LLJJL() {
        TradeModeComponent tradeModeComponent;
        List<TradeModeSelection> selections;
        Object next;
        if (!this.c) {
            Rect rect = new Rect();
            LinearLayout linearLayout = this.b;
            SkuViewModel skuViewModel = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                linearLayout = null;
            }
            if (linearLayout.getLocalVisibleRect(rect)) {
                SkuViewModel skuViewModel2 = this.a;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                SkuInfoVO value = skuViewModel2.a.getValue();
                if (value != null && (tradeModeComponent = value.getTradeModeComponent()) != null && (selections = tradeModeComponent.getSelections()) != null) {
                    Iterator<T> it = selections.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            Integer type = ((TradeModeSelection) next).getType();
                            if (type != null && type.intValue() == 2) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    TradeModeSelection tradeModeSelection = (TradeModeSelection) next;
                    if (tradeModeSelection != null) {
                        SkuViewModel skuViewModel3 = this.a;
                        if (skuViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            skuViewModel3 = null;
                        }
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("trade_in_page", "sku");
                        SkuViewModel skuViewModel4 = this.a;
                        if (skuViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            skuViewModel = skuViewModel4;
                        }
                        pairArr[1] = TuplesKt.to("product_id", skuViewModel.b.getProductId());
                        pairArr[2] = TuplesKt.to("trade_benefit_id", String.valueOf(tradeModeSelection.getBenefitType()));
                        pairArr[3] = TuplesKt.to("trade_benefit_text", tradeModeSelection.getSubContent());
                        SkuViewModel.hl1(skuViewModel3, "show_product_trade_in", pairArr, null, null, null, 28);
                    }
                }
                this.c = true;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348710Df0(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        TradeModeComponent tradeModeComponent;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Integer numValueOf;
        this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        this.b = (LinearLayout) getQuery().find(R.id.psj).view();
        SkuViewModel skuViewModel = this.a;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        if (value != null) {
            tradeModeComponent = value.getTradeModeComponent();
        } else {
            tradeModeComponent = null;
        }
        if (tradeModeComponent != null) {
            List<TradeModeSelection> selections = tradeModeComponent.getSelections();
            if (!TextUtils.isEmpty(tradeModeComponent.getTitle())) {
                ((TextView) getQuery().find(R.id._2___res_0x7f0abe3d).view()).setText(tradeModeComponent.getTitle());
            }
            if (selections == null) {
                selections = CollectionsKt__CollectionsKt.emptyList();
            }
            int iIntValue = 0;
            if (selections.isEmpty()) {
                getQContext().getUiManager().setVisibility(TradeModeModule.class, 8);
            } else {
                for (TradeModeSelection selection : selections) {
                    LinearLayout linearLayout = this.b;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        linearLayout = null;
                    }
                    SkuViewModel skuViewModel2 = this.a;
                    if (skuViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel2 = null;
                    }
                    C348720Df1 c348720Df1 = new C348720Df1(skuViewModel2, getQContext().context());
                    int iIndexOf = selections.indexOf(selection);
                    int size = selections.size();
                    Intrinsics.checkNotNullParameter(selection, "selection");
                    String content = selection.getContent();
                    if (content != null) {
                        c348720Df1.c.setText(content);
                    }
                    String subContent = selection.getSubContent();
                    if (subContent != null) {
                        c348720Df1.d.setText(subContent);
                    }
                    String cornerText = selection.getCornerText();
                    if (cornerText != null) {
                        c348720Df1.e.setText(cornerText);
                    }
                    C348120De3.LIZLLL(c348720Df1.d, C348120De3.LIZ(selection.getSubContent()));
                    C348120De3.LIZLLL(c348720Df1.e, C348120De3.LIZ(selection.getCornerText()));
                    if (iIndexOf == 0) {
                        ViewGroup.LayoutParams layoutParams = c348720Df1.f.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams2.leftMargin = 0;
                        }
                    } else if (iIndexOf == size - 1) {
                        ViewGroup.LayoutParams layoutParams2 = c348720Df1.f.getLayoutParams();
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            marginLayoutParams.rightMargin = 0;
                        }
                    }
                    c348720Df1.setClipChildren(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c348720Df1.f, new ACListenerS5S0201000_7(iIndexOf, selection, c348720Df1, 0));
                    linearLayout.addView(c348720Df1);
                }
            }
            SkuViewModel skuViewModel3 = this.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel3 = null;
            }
            skuViewModel3.J4.observe(getQContext().lifecycleOwner(), new AObjectS147S0100000_7(this, 71));
            SkuViewModel skuViewModel4 = this.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            skuViewModel4.f5291X.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 74));
            SkuViewModel skuViewModel5 = this.a;
            if (skuViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel5 = null;
            }
            skuViewModel5.r4.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 77));
            SkuViewModel skuViewModel6 = this.a;
            if (skuViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel6 = null;
            }
            QLiveData<Integer> qLiveData = skuViewModel6.f5291X;
            C349220Dfp c349220Dfp = C349320Dfz.LIZ;
            SkuViewModel skuViewModel7 = this.a;
            if (skuViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel7 = null;
            }
            String promotionId = skuViewModel7.b.getPromotionId();
            Intrinsics.checkNotNullParameter(promotionId, "promotionId");
            C2019807ov c2019807ov = C349320Dfz.LIZ.get(promotionId);
            if (c2019807ov != null && System.currentTimeMillis() - c2019807ov.LIZIZ <= 1800000 && (numValueOf = Integer.valueOf(c2019807ov.LIZ)) != null) {
                iIntValue = numValueOf.intValue();
            }
            qLiveData.setValue(Integer.valueOf(iIntValue));
            return;
        }
        getQContext().getUiManager().setVisibility(TradeModeModule.class, 8);
    }
}
