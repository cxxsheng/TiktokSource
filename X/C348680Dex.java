package X;

import Y.ACListenerS3S0201000_4;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo;
import com.bytedance.android.ec.common.impl.sku.model.SkuTermInfo;
import com.bytedance.android.ec.common.impl.sku.model.SkuTermInfoItem;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348680Dex extends FrameLayout {
    public final SkuViewModel a;
    public final View b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public SkuViewModel g;
    public SkuTermInfoItem h;
    public List<Integer> i;

    public final boolean getSelectedStatus() {
        return this.f.isSelected();
    }

    private final void setItemSelectBackground(boolean z) {
        if (z) {
            this.f.setBackgroundResource(R.drawable.__res_0x7f085a9b);
        } else {
            this.f.setBackgroundResource(R.drawable.__res_0x7f085a9c);
        }
        this.f.setSelected(z);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.SkuInstallmentItemView", "com_bytedance_android_ec_common_impl_sku_view_SkuInstallmentItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectedStatus(boolean z) {
        if (!z) {
            TextView textView = this.c;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a4e));
            TextView textView2 = this.d;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f061a4e));
        } else {
            TextView textView3 = this.c;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setTextColor(PluginResourcesKt.color(context3, R.color.__res_0x7f061a21));
            TextView textView4 = this.d;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView4.setTextColor(PluginResourcesKt.color(context4, R.color.__res_0x7f061a21));
        }
        setItemSelectBackground(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348680Dex(SkuViewModel viewModel, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = viewModel;
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d34ae, this, true);
        this.b = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_x_res_0x7f0abe2d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_y_res_0x7f0abe2e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_u_res_0x7f0abe2a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dsk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(int i, C348690Dey c348690Dey) {
        Integer termCount;
        SkuInfoVO value;
        SkuInstallmentItemInfo installmentInfo;
        SkuTermInfo termInfo;
        String selectionTip;
        Object orNull;
        SkuTermInfo termInfo2;
        List<SkuTermInfoItem> itemList;
        setSelectedStatus(!this.f.isSelected());
        String string = null;
        if (this.f.isSelected()) {
            LinearLayout linearLayout = c348690Dey.b;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                linearLayout = null;
            }
            int childCount = linearLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i != i2) {
                    LinearLayout linearLayout2 = c348690Dey.b;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        linearLayout2 = null;
                    }
                    View childAt = linearLayout2.getChildAt(i2);
                    Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                    if (childAt instanceof C348680Dex) {
                        C348680Dex c348680Dex = (C348680Dex) childAt;
                        if (c348680Dex.getSelectedStatus()) {
                            c348680Dex.setSelectedStatus(false);
                        }
                    }
                }
            }
            SkuViewModel skuViewModel = c348690Dey.a;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            long jJl1 = skuViewModel.jl1();
            SkuViewModel skuViewModel2 = c348690Dey.a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            if (skuViewModel2.il1() <= 0 || jJl1 <= 0) {
                SkuViewModel skuViewModel3 = c348690Dey.a;
                if (skuViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel3 = null;
                }
                QLiveData<SkuInfoVO> qLiveData = skuViewModel3.a;
                if (qLiveData != null && (value = qLiveData.getValue()) != null && (installmentInfo = value.getInstallmentInfo()) != null && (termInfo = installmentInfo.getTermInfo()) != null && (selectionTip = termInfo.getSelectionTip()) != null) {
                    TextView textView = (TextView) c348690Dey.getQuery().find(R.id._2_w_res_0x7f0abe2c).view();
                    textView.setText(selectionTip);
                    textView.setVisibility(0);
                }
            }
            SkuViewModel skuViewModel4 = c348690Dey.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel4 = null;
            }
            if (i != skuViewModel4.W) {
                SkuViewModel skuViewModel5 = c348690Dey.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel5 = null;
                }
                SkuInstallmentItemInfo value2 = skuViewModel5.T.getValue();
                if (value2 != null && (termInfo2 = value2.getTermInfo()) != null && (itemList = termInfo2.getItemList()) != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(itemList, i);
                } else {
                    orNull = null;
                }
                SkuViewModel skuViewModel6 = c348690Dey.a;
                if (skuViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel6 = null;
                }
                skuViewModel6.U.setValue(orNull);
            }
            SkuViewModel skuViewModel7 = c348690Dey.a;
            if (skuViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel7 = null;
            }
            skuViewModel7.W = i;
        } else {
            SkuViewModel skuViewModel8 = c348690Dey.a;
            if (skuViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel8 = null;
            }
            skuViewModel8.U.setValue(null);
            c348690Dey.getQuery().find(R.id._2_w_res_0x7f0abe2c).gone();
            SkuViewModel skuViewModel9 = c348690Dey.a;
            if (skuViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel9 = null;
            }
            skuViewModel9.W = -1;
        }
        if (this.f.isSelected()) {
            SkuViewModel skuViewModel10 = this.g;
            if (skuViewModel10 != null) {
                SkuTermInfoItem skuTermInfoItem = this.h;
                if (skuTermInfoItem != null && (termCount = skuTermInfoItem.getTermCount()) != null) {
                    string = termCount.toString();
                }
                skuViewModel10.S = string;
                return;
            }
            return;
        }
        SkuViewModel skuViewModel11 = this.g;
        if (skuViewModel11 == null) {
            return;
        }
        skuViewModel11.S = null;
    }

    public final void LIZJ(boolean z, int i, int i2, C348690Dey installmentInfoPresenter) {
        Intrinsics.checkNotNullParameter(installmentInfoPresenter, "installmentInfoPresenter");
        if (z) {
            setSelectedStatus(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS3S0201000_4(i, this, installmentInfoPresenter, 2));
            TextView textView = this.e;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a21));
            this.e.setBackgroundResource(R.drawable.__res_0x7f085a97);
            if (i2 > -1 && i2 == i) {
                LIZIZ(i, installmentInfoPresenter);
                return;
            }
            return;
        }
        this.f.setSelected(false);
        TextView textView2 = this.c;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f061a28));
        TextView textView3 = this.d;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView3.setTextColor(PluginResourcesKt.color(context3, R.color.__res_0x7f061a28));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, null);
        setItemSelectBackground(false);
        SkuViewModel skuViewModel = this.g;
        if (skuViewModel == null) {
            return;
        }
        skuViewModel.S = null;
    }

    public final void LIZ(SkuTermInfoItem termInfo, int i, List<Integer> termCountList, SkuViewModel viewModel) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        String serviceLabel;
        Intrinsics.checkNotNullParameter(termInfo, "termInfo");
        Intrinsics.checkNotNullParameter(termCountList, "termCountList");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ArrayList arrayList = (ArrayList) termCountList;
        int size = arrayList.size();
        String termDetail = termInfo.getTermDetail();
        if (termDetail != null) {
            this.c.setText(termDetail);
        }
        String serviceLabel2 = termInfo.getServiceLabel();
        if (serviceLabel2 != null) {
            this.d.setText(serviceLabel2);
        }
        String topTag = termInfo.getTopTag();
        if (topTag != null) {
            this.e.setText(topTag);
        }
        C348120De3.LIZLLL(this.d, C348120De3.LIZ(termInfo.getServiceLabel()));
        C348120De3.LIZLLL(this.e, Intrinsics.areEqual(termInfo.getShowTopTag(), Boolean.TRUE));
        if (C348120De3.LIZ(termInfo.getTermDetail()) && ((serviceLabel = termInfo.getServiceLabel()) == null || serviceLabel.length() == 0)) {
            TextView textView = this.c;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.topToTop = 0;
            layoutParams2.bottomToBottom = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        }
        if (i == 0) {
            ViewGroup.LayoutParams layoutParams3 = this.f.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams2.leftMargin = 0;
            }
        } else if (i == size - 1) {
            ViewGroup.LayoutParams layoutParams4 = this.f.getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                marginLayoutParams.rightMargin = 0;
            }
        }
        this.g = viewModel;
        this.h = termInfo;
        this.i = arrayList;
    }
}
