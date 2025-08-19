package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg;

import X.AbstractC1443570nYm;
import X.AnonymousClass0701;
import X.C07JV;
import X.C1608130rqC;
import X.C1608230rqM;
import X.InterfaceC1162704Zy;
import X.InterfaceC383401Uf;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.CompositeImagePreviewDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.pannel.view.RadiusLayout;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class CompositeImagePreviewDialog extends CommonStandardBottomDialog implements InterfaceC383401Uf {
    public static final C1608230rqM Companion = new C1608230rqM();
    public IImageModel backGround;
    public Function0<Unit> cancelAction;
    public CompositeDisposable cd;
    public View closeBtn;
    public Function1<? super String, Unit> confirmAction;
    public DataCenter dataCenter;
    public RadiusLayout designBottomSheet;
    public View dialogContainer;
    public boolean hasCreated;
    public boolean hasDismissed;
    public boolean hasZoomedIn;
    public View loadingAnimView;
    public TextView loadingTip;
    public TextView mCancelBtn;
    public View mClickOutSide;
    public View mCloseIcon;
    public TextView mConfirmBtn;
    public Animator mCurrentAnimator;
    public HSImageView mDialogRoot;
    public TextView mDialogTitle;
    public String mImagePath;
    public View mNetworkErrorView;
    public TextView mNetworkRetryButton;
    public HSImageView mPreviewImage;
    public View mShadow;
    public Animator onShowAnimator;
    public Function0<Unit> retryAction;
    public String title;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public boolean shouldDisableSlide() {
        return true;
    }

    @Override // X.InterfaceC383401Uf
    public void dismissDialog() {
        dismiss();
    }

    public final boolean getHasCreated() {
        return this.hasCreated;
    }

    public final boolean getHasDismissed() {
        return this.hasDismissed;
    }

    @Override // X.InterfaceC383401Uf
    public void onCompositeFail() {
        onLoadFailed();
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_CompositeImagePreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        refreshImageView();
    }

    private final void onLoadFailed() {
        ALogger.d("CompositeImagePreviewDialog", "onLoadFailed");
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0rqS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextView textView = this.a.mDialogTitle;
                if (textView != null) {
                    UtilityKotlinExtentionsKt.LJJII(textView, false);
                }
                HSImageView hSImageView = this.a.mPreviewImage;
                if (hSImageView != null) {
                    UtilityKotlinExtentionsKt.LJJII(hSImageView, false);
                }
                TextView textView2 = this.a.mConfirmBtn;
                if (textView2 != null) {
                    UtilityKotlinExtentionsKt.LJJII(textView2, false);
                }
                TextView textView3 = this.a.mCancelBtn;
                if (textView3 != null) {
                    UtilityKotlinExtentionsKt.LJJII(textView3, false);
                }
                View view = this.a.loadingAnimView;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJJII(view, false);
                }
                TextView textView4 = this.a.loadingTip;
                if (textView4 != null) {
                    UtilityKotlinExtentionsKt.LJJII(textView4, false);
                }
                View view2 = this.a.mNetworkErrorView;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJJII(view2, true);
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        if (PadConfigUtils.LIZJ()) {
            return R.layout.__res_0x7f0d3eee;
        }
        return R.layout.__res_0x7f0d3eed;
    }

    public final void refreshImageView() {
        if (this.mImagePath.length() > 0) {
            ImageLoader.LJIJJLI(this.mPreviewImage, this.mImagePath);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        C1608130rqC.LIZIZ("livesdk_vs_photo_defined_cancel", new LinkedHashMap());
        if (!this.hasDismissed) {
            this.hasDismissed = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("likeEggDialogCount decrement: ");
            EasterEggAnimationDialog.Companion.getClass();
            sb.append(EasterEggAnimationDialog.likeEggDialogCount.decrementAndGet());
            ALogger.d("CompositeImagePreviewDialog", StringBuilderCache.release(sb));
        }
        this.cd.dispose();
        super.dismiss();
    }

    public final void onLoadSuccess() {
        ALogger.d("CompositeImagePreviewDialog", "onLoadSuccess");
        TextView textView = this.mDialogTitle;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJJII(textView, true);
        }
        HSImageView hSImageView = this.mPreviewImage;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJJII(hSImageView, true);
        }
        TextView textView2 = this.mConfirmBtn;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJJII(textView2, true);
        }
        TextView textView3 = this.mCancelBtn;
        if (textView3 != null) {
            UtilityKotlinExtentionsKt.LJJII(textView3, true);
        }
        View view = this.loadingAnimView;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJII(view, false);
        }
        TextView textView4 = this.loadingTip;
        if (textView4 != null) {
            UtilityKotlinExtentionsKt.LJJII(textView4, false);
        }
        View view2 = this.mNetworkErrorView;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJJII(view2, false);
        }
    }

    public final void onStateLoading() {
        ALogger.d("CompositeImagePreviewDialog", "onStateLoading");
        TextView textView = this.mDialogTitle;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJJII(textView, true);
        }
        HSImageView hSImageView = this.mPreviewImage;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJJII(hSImageView, false);
        }
        TextView textView2 = this.mConfirmBtn;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJJII(textView2, false);
        }
        TextView textView3 = this.mCancelBtn;
        if (textView3 != null) {
            UtilityKotlinExtentionsKt.LJJII(textView3, false);
        }
        View view = this.loadingAnimView;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJII(view, true);
        }
        TextView textView4 = this.loadingTip;
        if (textView4 != null) {
            UtilityKotlinExtentionsKt.LJJII(textView4, true);
        }
        View view2 = this.mNetworkErrorView;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJJII(view2, false);
        }
    }

    public final void resetAnimation() {
        Animator animator = this.mCurrentAnimator;
        if (animator != null) {
            animator.cancel();
        }
        this.mCurrentAnimator = null;
        this.hasZoomedIn = false;
        View view = this.mShadow;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJII(view, false);
        }
        View view2 = this.mClickOutSide;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJJII(view2, true);
        }
        View view3 = this.mCloseIcon;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJJII(view3, false);
        }
        TextView textView = this.mConfirmBtn;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJJII(textView, true);
        }
        TextView textView2 = this.mCancelBtn;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJJII(textView2, true);
        }
        HSImageView hSImageView = this.mPreviewImage;
        if (hSImageView != null) {
            hSImageView.setTranslationX(0.0f);
            hSImageView.setTranslationY(0.0f);
            hSImageView.setScaleX(1.0f);
            hSImageView.setScaleY(1.0f);
        }
        View view4 = this.mShadow;
        if (view4 != null) {
            view4.setAlpha(0.0f);
        }
        TextView textView3 = this.mConfirmBtn;
        if (textView3 != null) {
            textView3.setAlpha(1.0f);
        }
        TextView textView4 = this.mCancelBtn;
        if (textView4 != null) {
            textView4.setAlpha(1.0f);
        }
    }

    @Override // X.InterfaceC383401Uf
    public void startShowAnim() {
        if (this.loadingAnimView == null) {
            return;
        }
        Animator animator = this.onShowAnimator;
        if (animator != null) {
            animator.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.loadingAnimView, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new AccelerateInterpolator());
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0rqT
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = this.a.loadingAnimView;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = this.a.loadingAnimView;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
            }
        });
        animatorSet.start();
        this.onShowAnimator = animatorSet;
    }

    public final void initViewParams() {
        int iLJIIIIZZ;
        RadiusLayout radiusLayout = this.designBottomSheet;
        if (radiusLayout != null) {
            int iLJII = LayoutParamExtensionsKt.LJII(radiusLayout);
            HSImageView hSImageView = this.mDialogRoot;
            if (hSImageView != null) {
                LayoutParamExtensionsKt.LJIILJJIL(iLJII, hSImageView);
            }
        }
        RadiusLayout radiusLayout2 = this.designBottomSheet;
        if (radiusLayout2 != null) {
            int iLJI = LayoutParamExtensionsKt.LJI(radiusLayout2);
            HSImageView hSImageView2 = this.mDialogRoot;
            if (hSImageView2 != null) {
                LayoutParamExtensionsKt.LJIILIIL(hSImageView2, iLJI);
            }
        }
        RadiusLayout radiusLayout3 = this.designBottomSheet;
        if (radiusLayout3 != null) {
            int iLJ = LayoutParamExtensionsKt.LJ(radiusLayout3);
            HSImageView hSImageView3 = this.mDialogRoot;
            if (hSImageView3 != null) {
                LayoutParamExtensionsKt.LJIIJJI(hSImageView3, iLJ);
            }
        }
        RadiusLayout radiusLayout4 = this.designBottomSheet;
        if (radiusLayout4 != null) {
            LayoutParamExtensionsKt.LJIIL(radiusLayout4, 0);
        }
        RadiusLayout radiusLayout5 = this.designBottomSheet;
        if (radiusLayout5 != null) {
            LayoutParamExtensionsKt.LJIILJJIL(0, radiusLayout5);
        }
        RadiusLayout radiusLayout6 = this.designBottomSheet;
        if (radiusLayout6 != null) {
            LayoutParamExtensionsKt.LJIILIIL(radiusLayout6, 0);
        }
        RadiusLayout radiusLayout7 = this.designBottomSheet;
        if (radiusLayout7 != null) {
            LayoutParamExtensionsKt.LJIIJJI(radiusLayout7, 0);
        }
        RadiusLayout radiusLayout8 = this.designBottomSheet;
        if (radiusLayout8 != null) {
            iLJIIIIZZ = LayoutParamExtensionsKt.LJIIIIZZ(radiusLayout8);
        } else {
            iLJIIIIZZ = -1;
        }
        HSImageView hSImageView4 = this.mDialogRoot;
        if (hSImageView4 != null) {
            LayoutParamExtensionsKt.LJIILL(hSImageView4, iLJIIIIZZ);
        }
        RadiusLayout radiusLayout9 = this.designBottomSheet;
        if (radiusLayout9 != null) {
            LayoutParamExtensionsKt.LJIILL(radiusLayout9, -1);
        }
        TokenCert tokenCert = LikeEggHelper.LIZ;
        int iLIZ = LikeEggHelper.LIZ(this.dataCenter);
        int iLJIIJ = iLIZ - UtilityKotlinExtentionsKt.LJIIJ(180);
        int i = (int) (iLJIIJ * 0.66d);
        HSImageView hSImageView5 = this.mDialogRoot;
        if (hSImageView5 != null) {
            LayoutParamExtensionsKt.LJIIJ(hSImageView5, iLIZ);
        }
        HSImageView hSImageView6 = this.mPreviewImage;
        if (hSImageView6 != null) {
            LayoutParamExtensionsKt.LJIIJ(hSImageView6, iLJIIJ);
        }
        HSImageView hSImageView7 = this.mPreviewImage;
        if (hSImageView7 != null) {
            LayoutParamExtensionsKt.LJIILL(hSImageView7, i);
        }
        RadiusLayout radiusLayout10 = this.designBottomSheet;
        if (radiusLayout10 != null) {
            LayoutParamExtensionsKt.LJIIJ(radiusLayout10, -1);
        }
        RadiusLayout radiusLayout11 = this.designBottomSheet;
        if (radiusLayout11 != null) {
            radiusLayout11.setMaxHeight(0);
        }
    }

    public final void startZoomOutAnim() {
        if (!this.hasZoomedIn) {
            return;
        }
        this.hasZoomedIn = false;
        View view = this.mCloseIcon;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJII(view, false);
        }
        TextView textView = this.mConfirmBtn;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJJII(textView, true);
        }
        TextView textView2 = this.mCancelBtn;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJJII(textView2, true);
        }
        Animator animator = this.mCurrentAnimator;
        if (animator != null) {
            animator.cancel();
        }
        HSImageView hSImageView = this.mPreviewImage;
        if (hSImageView != null) {
            float scaleX = hSImageView.getScaleX();
            float translationY = hSImageView.getTranslationY();
            float translationX = hSImageView.getTranslationX();
            AnimatorSet animatorSet = new AnimatorSet();
            AnimatorSet.Builder builderPlay = animatorSet.play(ObjectAnimator.ofFloat(hSImageView, (Property<HSImageView, Float>) View.TRANSLATION_Y, translationY, 0.0f));
            builderPlay.with(ObjectAnimator.ofFloat(hSImageView, (Property<HSImageView, Float>) View.TRANSLATION_X, translationX, 0.0f));
            builderPlay.with(ObjectAnimator.ofFloat(hSImageView, (Property<HSImageView, Float>) View.SCALE_X, scaleX, 1.0f));
            builderPlay.with(ObjectAnimator.ofFloat(hSImageView, (Property<HSImageView, Float>) View.SCALE_Y, scaleX, 1.0f));
            builderPlay.with(ObjectAnimator.ofFloat(this.mShadow, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f));
            builderPlay.with(ObjectAnimator.ofFloat(this.mConfirmBtn, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f));
            builderPlay.with(ObjectAnimator.ofFloat(this.mCancelBtn, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f));
            animatorSet.setDuration(500L);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0rqR
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CompositeImagePreviewDialog compositeImagePreviewDialog = this.a;
                    compositeImagePreviewDialog.mCurrentAnimator = null;
                    View view2 = compositeImagePreviewDialog.mShadow;
                    if (view2 != null) {
                        UtilityKotlinExtentionsKt.LJJII(view2, false);
                    }
                    View view3 = this.a.mClickOutSide;
                    if (view3 != null) {
                        UtilityKotlinExtentionsKt.LJJII(view3, true);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = this.a.mCloseIcon;
                    if (view2 != null) {
                        UtilityKotlinExtentionsKt.LJJII(view2, true);
                    }
                    TextView textView3 = this.a.mConfirmBtn;
                    if (textView3 != null) {
                        UtilityKotlinExtentionsKt.LJJII(textView3, false);
                    }
                    TextView textView4 = this.a.mCancelBtn;
                    if (textView4 != null) {
                        UtilityKotlinExtentionsKt.LJJII(textView4, false);
                    }
                    this.a.mCurrentAnimator = null;
                }
            });
            animatorSet.start();
            this.mCurrentAnimator = animatorSet;
        }
    }

    private final void initViews() {
        String string;
        this.designBottomSheet = (RadiusLayout) findViewById(R.id._0_p_res_0x7f0ab13d);
        this.dialogContainer = findViewById(R.id.ev5);
        this.mPreviewImage = (HSImageView) findViewById(R.id.tm__res_0x7f0a8132);
        this.mConfirmBtn = (TextView) findViewById(R.id.be9);
        this.mCancelBtn = (TextView) findViewById(R.id.btn_cancel);
        this.mDialogRoot = (HSImageView) findViewById(R.id.dialog_root);
        this.mShadow = findViewById(R.id.tj__res_0x7f0a80b7);
        this.mCloseIcon = findViewById(R.id.uhi);
        this.mClickOutSide = findViewById(R.id.dvu);
        this.mDialogTitle = (TextView) findViewById(R.id.eny);
        this.mNetworkRetryButton = (TextView) findViewById(R.id.r3__res_0x7f0a775a);
        this.mNetworkErrorView = findViewById(R.id.px0);
        this.closeBtn = findViewById(R.id.bex);
        this.loadingAnimView = findViewById(R.id.pw5);
        this.loadingTip = (TextView) findViewById(R.id.pyw);
        HSImageView hSImageView = this.mPreviewImage;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS40S0100000_2(this, 772));
        }
        View view = this.mCloseIcon;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 773));
        }
        TextView textView = this.mConfirmBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 774));
        }
        TextView textView2 = this.mCancelBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 775));
        }
        View view2 = this.mClickOutSide;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04ey
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1193704ey.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1193704ey viewOnClickListenerC1193704ey, View view3) {
                    String simpleName;
                    viewOnClickListenerC1193704ey.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1193704ey.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.lik2.CompositeImagePreviewDialog$initViews$5", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_CompositeImagePreviewDialog$initViews$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view3 = this.closeBtn;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 776));
        }
        TextView textView3 = this.mNetworkRetryButton;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 777));
        }
        IImageModel iImageModel = this.backGround;
        if (iImageModel != null && iImageModel.isValid()) {
            ImageLoader.LJFF(this.mDialogRoot, this.backGround);
        }
        TextView textView4 = this.mDialogTitle;
        if (textView4 != null) {
            String str = this.title;
            if (str != null && str.length() > 0) {
                string = this.title;
            } else {
                string = getContext().getString(R.string.__res_0x7f119f51);
            }
            textView4.setText(string);
        }
        onStateLoading();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startZoomInAnim() {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.CompositeImagePreviewDialog.startZoomInAnim():void");
    }

    public final void setHasCreated(boolean z) {
        this.hasCreated = z;
    }

    public final void setHasDismissed(boolean z) {
        this.hasDismissed = z;
    }

    @Override // X.InterfaceC383401Uf
    public void setCancelAction(Function0<Unit> cancelAction) {
        Intrinsics.checkNotNullParameter(cancelAction, "cancelAction");
        this.cancelAction = cancelAction;
    }

    @Override // X.InterfaceC383401Uf
    public void setConfirmAction(Function1<? super String, Unit> confirmAction) {
        Intrinsics.checkNotNullParameter(confirmAction, "confirmAction");
        this.confirmAction = confirmAction;
    }

    @Override // X.InterfaceC383401Uf
    public void setRetryAction(Function0<Unit> retryAction) {
        Intrinsics.checkNotNullParameter(retryAction, "retryAction");
        this.retryAction = retryAction;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_CompositeImagePreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(commonStandardBottomDialog);
        }
        super.onStart();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositeImagePreviewDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cd = new CompositeDisposable();
        this.mImagePath = "";
    }

    @Override // X.InterfaceC383401Uf
    public void updateImage(final String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        if (imagePath.length() > 0) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0rqU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CompositeImagePreviewDialog compositeImagePreviewDialog = this.a;
                    compositeImagePreviewDialog.mImagePath = imagePath;
                    compositeImagePreviewDialog.refreshImageView();
                    this.a.onLoadSuccess();
                }
            });
        } else {
            onLoadFailed();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        C07JV c07jvLJIJI;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setLayout(-1, -1);
            window.setType(1);
        }
        setCanceledOnTouchOutside(false);
        View viewFindViewById = findViewById(R.id._0_p_res_0x7f0ab13d);
        if (viewFindViewById != null) {
            LayoutParamExtensionsKt.LJIIJ(viewFindViewById, -1);
        }
        initViews();
        initViewParams();
        if (PadConfigUtils.LIZJ() && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null)) != null && (interfaceC1162704ZyLJII = c07jvLJIJI.LJII()) != null && (observableOnValueChanged = interfaceC1162704ZyLJII.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 878), 382))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
        C1608130rqC.LIZIZ("livesdk_vs_photo_defined_show", new LinkedHashMap());
        if (!this.hasCreated) {
            this.hasCreated = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("likeEggDialogCount increment: ");
            EasterEggAnimationDialog.Companion.getClass();
            sb.append(EasterEggAnimationDialog.likeEggDialogCount.incrementAndGet());
            ALogger.d("CompositeImagePreviewDialog", StringBuilderCache.release(sb));
        }
    }
}
