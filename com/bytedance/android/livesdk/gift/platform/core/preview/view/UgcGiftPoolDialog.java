package com.bytedance.android.livesdk.gift.platform.core.preview.view;

import X.AbstractC21232717wI;
import X.C0Q6N;
import X.C21232317wE;
import X.C21232817wJ;
import X.C21234017wV;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS130S0100000_43;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftPoolViewModel;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcPoolPanelScope;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class UgcGiftPoolDialog extends BaseUgcGiftDialog {
    public static final C21232817wJ Companion = new Object() { // from class: X.17wJ
    };
    public UgcPoolPanelScope scope;
    public UgcGiftPoolViewModel viewModel;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        doOnDismiss();
    }

    private final void registerDataRefreshEvent() {
        PropertyOwner propertyOwner;
        Observable observableLJ;
        UgcGiftPoolViewModel ugcGiftPoolViewModel = this.viewModel;
        if (ugcGiftPoolViewModel != null && (propertyOwner = ugcGiftPoolViewModel.c) != null && (observableLJ = RxUtilKt.LJ(propertyOwner)) != null) {
            observableLJ.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 343), CameraPositionSearchWaitTime.DEFAULT));
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.preview.view.BaseUgcGiftDialog
    public AbstractC21232717wI<? extends RecyclerView.ViewHolder> createAdapter() {
        RecyclerView recyclerView = getRecyclerView();
        UgcGiftPoolViewModel ugcGiftPoolViewModel = this.viewModel;
        if (recyclerView != null && ugcGiftPoolViewModel != null) {
            return new UgcGiftPoolAdapter(recyclerView, ugcGiftPoolViewModel);
        }
        return null;
    }

    public final void doOnDismiss() {
        UgcPoolPanelScope ugcPoolPanelScope = this.scope;
        if (ugcPoolPanelScope != null && C21234017wV.LIZIZ(ugcPoolPanelScope)) {
            C21234017wV.LIZJ(ugcPoolPanelScope);
        }
        C21232317wE.LIZ().LIZ();
        DialogInterface.OnDismissListener dismissListener = getDismissListener();
        if (dismissListener != null) {
            dismissListener.onDismiss(null);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.preview.view.BaseUgcGiftDialog, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c7e);
        ScopeManager.LIZ.getClass();
        UgcPoolPanelScope.__ScopeImpl __scopeimpl = new UgcPoolPanelScope.__ScopeImpl(ScopeManager.LJ);
        __scopeimpl.setClickFrom(getClickFrom());
        __scopeimpl.setSourceFrom(getSourceFrom());
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        this.scope = __scopeimpl;
        Intrinsics.checkNotNull(__scopeimpl);
        this.viewModel = (UgcGiftPoolViewModel) ScopeManager.LJFF(__scopeimpl, UgcGiftPoolViewModel.class);
        registerDataRefreshEvent();
    }

    private final void initView(View view) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        TextView textView2 = null;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText((String) C0Q6N.LIZIZ.getValue(null, C0Q6N.LIZ[0]));
        } else {
            textView = null;
        }
        setSubTitleView(textView);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        if (textView3 != null) {
            textView3.setText(getString(R.string.__res_0x7f119b45));
            textView2 = textView3;
        }
        setTitleView(textView2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 266));
        setBackBtn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dkl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS43S0100000_6(this, 267));
        setCloseView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View cameraContainer = getCameraContainer();
        if (cameraContainer != null) {
            cameraContainer.setVisibility(8);
        }
        if (getCameraAction() != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0Br7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View cameraContainer2 = this.a.getCameraContainer();
                    if (cameraContainer2 != null) {
                        cameraContainer2.setVisibility(0);
                    }
                }
            }, 500L);
        }
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftPoolDialog$initView$1$6
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    UgcGiftPoolDialog ugcGiftPoolDialog;
                    UgcGiftPoolViewModel ugcGiftPoolViewModel;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    if (i == 0) {
                        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && (ugcGiftPoolViewModel = (ugcGiftPoolDialog = this.a).viewModel) != null) {
                            ugcGiftPoolViewModel.LIZIZ().LIZJ(ugcGiftPoolDialog.getSourceFrom(), new ALambdaS980S0100000_43(this.a, 60));
                        }
                    }
                    super.onScrollStateChanged(recyclerView2, i);
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.core.preview.view.BaseUgcGiftDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }
}
