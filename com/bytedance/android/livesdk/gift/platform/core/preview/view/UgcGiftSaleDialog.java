package com.bytedance.android.livesdk.gift.platform.core.preview.view;

import X.AbstractC21232717wI;
import X.C0Q6L;
import X.C10951049y;
import X.C1646170spY;
import X.C17HX;
import X.C21232317wE;
import X.C21234017wV;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AUListenerS226S0100000_43;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.PanelOperationState;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftDialogViewModel;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcSalePanelScope;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class UgcGiftSaleDialog extends BaseUgcGiftDialog {
    public static final C1646170spY Companion = new Object() { // from class: X.0spY
    };
    public View addContainer;
    public boolean hasLocated;
    public Long locationGiftId;
    public View noticeConfirmView;
    public View noticeContainer;
    public TextView noticeText;
    public View saveContainer;
    public UgcSalePanelScope scope;
    public View setTopContainer;
    public View sortContainer;
    public View topRemindDot;
    public UgcGiftDialogViewModel viewModel;

    @Override // com.bytedance.android.livesdk.gift.platform.core.preview.view.BaseUgcGiftDialog
    public AbstractC21232717wI<? extends RecyclerView.ViewHolder> createAdapter() {
        RecyclerView recyclerView = getRecyclerView();
        Context context = getContext();
        UgcGiftDialogViewModel ugcGiftDialogViewModel = this.viewModel;
        if (recyclerView != null && context != null && ugcGiftDialogViewModel != null) {
            return new UgcGiftSaleAdapter(context, recyclerView, ugcGiftDialogViewModel);
        }
        return null;
    }

    private final void registerDataRefreshEvent() {
        PropertyOwner propertyOwner;
        Observable observableLJ;
        UgcGiftDialogViewModel ugcGiftDialogViewModel = this.viewModel;
        if (ugcGiftDialogViewModel != null && (propertyOwner = ugcGiftDialogViewModel.c) != null && (observableLJ = RxUtilKt.LJ(propertyOwner)) != null) {
            observableLJ.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 344), 199));
        }
        View cameraContainer = getCameraContainer();
        if (cameraContainer != null) {
            UtilityKotlinExtentionsKt.LJIL(cameraContainer);
        }
    }

    public final void startNoticeViewFoldAnim() {
        View view = this.noticeContainer;
        if (view != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), 0);
            valueAnimatorOfInt.setDuration(500L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS226S0100000_43(view, 7));
            C10951049y.LIZIZ(valueAnimatorOfInt, new ALambdaS888S0100000_4(view, 48));
            valueAnimatorOfInt.start();
        }
    }

    public final void updatePanelState(PanelOperationState state) {
        UgcGiftDialogViewModel ugcGiftDialogViewModel = this.viewModel;
        if (ugcGiftDialogViewModel != null) {
            Intrinsics.checkNotNullParameter(state, "state");
            ugcGiftDialogViewModel.d.LIZJ(state);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        DialogInterface.OnDismissListener dismissListener = getDismissListener();
        if (dismissListener != null) {
            dismissListener.onDismiss(null);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.preview.view.BaseUgcGiftDialog, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ScopeManager.LIZ.getClass();
        UgcSalePanelScope.__ScopeImpl __scopeimpl = new UgcSalePanelScope.__ScopeImpl(ScopeManager.LJ);
        __scopeimpl.setClickFrom(getClickFrom());
        __scopeimpl.setLocationGiftId(this.locationGiftId);
        __scopeimpl.setSourceFrom(getSourceFrom());
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        this.scope = __scopeimpl;
        Intrinsics.checkNotNull(__scopeimpl);
        this.viewModel = (UgcGiftDialogViewModel) ScopeManager.LJFF(__scopeimpl, UgcGiftDialogViewModel.class);
        registerDataRefreshEvent();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        View cameraContainer = getCameraContainer();
        if (cameraContainer != null) {
            UtilityKotlinExtentionsKt.LJIJI(cameraContainer);
        }
        UgcSalePanelScope ugcSalePanelScope = this.scope;
        if (ugcSalePanelScope != null && C21234017wV.LIZIZ(ugcSalePanelScope)) {
            C21234017wV.LIZJ(ugcSalePanelScope);
        }
        C21232317wE.LIZ().LIZ();
    }

    public final void updateSubTitle(int i) {
        TextView subTitleView = getSubTitleView();
        if (subTitleView != null) {
            subTitleView.setVisibility(0);
        }
        TextView subTitleView2 = getSubTitleView();
        if (subTitleView2 != null) {
            subTitleView2.setText(getString(R.string.__res_0x7f119b3f, String.valueOf(i)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initView(View view) {
        String string;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4u_res_0x7f0a0525);
        TextView textView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.addContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xwb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.setTopContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wso);
        int i2 = 8;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.saveContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            if (((Boolean) C17HX.LIZJ.getValue(null, C17HX.LIZ[1])).booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.noticeContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vy0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            if (((Boolean) C17HX.LIZIZ.getValue(null, C17HX.LIZ[0])).booleanValue()) {
                i2 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(i2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        }
        this.topRemindDot = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        if (textView2 != null) {
            textView2.setText(getString(R.string.__res_0x7f119b40));
        } else {
            textView2 = null;
        }
        setTitleView(textView2);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sda);
        if (textView3 != null) {
            textView3.setText((String) C0Q6L.LIZIZ.getValue(null, C0Q6L.LIZ[0]));
        } else {
            textView3 = null;
        }
        this.noticeText = textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sbx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS43S0100000_6(this, 268));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        }
        this.noticeConfirmView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        if (textView4 != null) {
            textView4.setVisibility(0);
            Object[] objArr = new Object[1];
            AbstractC21232717wI<? extends RecyclerView.ViewHolder> giftAdapter = getGiftAdapter();
            if (giftAdapter == null || (string = Integer.valueOf(giftAdapter.getItemCount()).toString()) == null) {
                string = "0";
            }
            objArr[0] = string;
            textView4.setText(getString(R.string.__res_0x7f119b3f, objArr));
            textView = textView4;
        }
        setSubTitleView(textView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dkl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS40S0100000_2(this, 709));
        setCloseView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS40S0100000_2(this, 710));
        setBackBtn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        View view2 = this.addContainer;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS80S0100000_43(this, 15));
        }
        View view3 = this.setTopContainer;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS80S0100000_43(this, 16));
        }
        View view4 = this.saveContainer;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS80S0100000_43(this, 17));
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.preview.view.BaseUgcGiftDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        updatePanelState(PanelOperationState.Remove);
    }
}
