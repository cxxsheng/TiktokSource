package com.bytedance.android.live.effect;

import X.C071K;
import X.C07IB;
import X.C1431860nFt;
import X.C1435040nL1;
import X.C1437330nOi;
import X.C1437370nOm;
import X.InterfaceC1432320nGd;
import X.InterfaceC1435140nLB;
import X.InterfaceC1435550nLq;
import X.InterfaceC1461790o2A;
import X.InterfaceC939680aS3;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS67S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.LiveBeautifyDialogFragment;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.beauty.LiveBeautifyFragmentNew;
import com.bytedance.android.live.effect.beauty.feedback.PreviewBeautyFeedbackManager;
import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.config.LIVE_BLOCK_CODE_OPT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class LiveBeautifyDialogFragment extends LiveDialogFragment {
    public static final C1437370nOm Companion = new Object() { // from class: X.0nOm
    };
    public HybridCard feedbackLynxView;
    public PreviewBeautyFeedbackManager feedbackManager;
    public boolean isFeedbackShow;
    public LiveBeautifyFragmentNew liveBeautifyFragmentNew;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public LiveEffectContextFactoryDelegate$Type type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
    public final Lazy beautyModeManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 456));
    public String eventPage = "";
    public boolean enableNewStyle = LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().LIZ();
    public final C1437330nOi beautyModeChangeListener = new InterfaceC1435550nLq() { // from class: X.0nOi
        @Override // X.InterfaceC1435550nLq
        public final void LIZ() {
            LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.uje);
            if (loadingStatusView != null) {
                loadingStatusView.LIZ();
            }
            View view_$_findCachedViewById = this.LIZ._$_findCachedViewById(R.id.tj__res_0x7f0a80b7);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.performClick();
            }
        }

        @Override // X.InterfaceC1435550nLq
        public final void onChange() {
            TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id._1r5_res_0x7f0ab49a);
            if (textView != null) {
                textView.setText((CharSequence) InterfaceC1432320nGd.LJJJJZ.LIZ(this.LIZ.type).second);
            }
            LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.uje);
            if (loadingStatusView != null) {
                loadingStatusView.LIZLLL();
            }
        }
    };

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/effect/LiveBeautifyDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveBeautifyDialogFragment";
    }

    public final void updateEffectEnterContext(long j) {
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void initFeedback() {
        PreviewBeautyFeedbackManager previewBeautyFeedbackManager = this.feedbackManager;
        if (previewBeautyFeedbackManager != null) {
            previewBeautyFeedbackManager.LJIILL = new InterfaceC939680aS3() { // from class: X.0nOk
                @Override // X.InterfaceC939680aS3
                public final void LIZIZ() {
                    this.LIZ.doHideFeedback();
                }

                @Override // X.InterfaceC939680aS3
                public final void LIZ(FeedbackCard feedbackCard) {
                    Intrinsics.checkNotNullParameter(feedbackCard, "feedbackCard");
                    this.LIZ.doShowFeedback(feedbackCard);
                }
            };
            previewBeautyFeedbackManager.LIZ();
        }
    }

    public final InterfaceC1435140nLB getBeautyModeManager() {
        return (InterfaceC1435140nLB) this.beautyModeManager$delegate.getValue();
    }

    private final boolean canShowBeautyModeSelector() {
        if (getBeautyModeManager().LIZ() && Intrinsics.areEqual(this.eventPage, "live_take_page")) {
            return true;
        }
        return false;
    }

    public final void doHideFeedback() {
        Dialog dialog;
        View viewFindViewById;
        View viewFindViewById2;
        ViewGroup viewGroup;
        this.isFeedbackShow = false;
        HybridCard hybridCard = this.feedbackLynxView;
        if (hybridCard != null) {
            hybridCard.release();
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (viewGroup = (ViewGroup) dialog2.findViewById(R.id.gtj)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (viewFindViewById2 = dialog3.findViewById(R.id.gtj)) != null) {
            viewFindViewById2.setVisibility(4);
        }
        if (canShowBeautyModeSelector() && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id.gtj)) != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    private final void initView() throws Resources.NotFoundException {
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.f9a)) != null) {
            viewFindViewById.setFocusable(true);
            viewFindViewById.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 74));
        }
        LiveBeautifyFragmentNew liveBeautifyFragmentNew = this.liveBeautifyFragmentNew;
        if (liveBeautifyFragmentNew != null && !liveBeautifyFragmentNew.isAdded() && getChildFragmentManager().findFragmentByTag(getTag()) == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(R.id.content_layout, liveBeautifyFragmentNew, getTag());
            if (LIVE_BLOCK_CODE_OPT.INSTANCE.getValue().booleanValue()) {
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } else {
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
        if (canShowBeautyModeSelector()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.pdg);
            if (view_$_findCachedViewById != null) {
                TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.0nOj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view_$_findCachedViewById2;
                        LiveBeautifyDialogFragment liveBeautifyDialogFragment = this.a;
                        if (!liveBeautifyDialogFragment.isFeedbackShow && (view_$_findCachedViewById2 = liveBeautifyDialogFragment._$_findCachedViewById(R.id.pdg)) != null) {
                            view_$_findCachedViewById2.setVisibility(0);
                        }
                    }
                }, 500L);
            }
            if (getBeautyModeManager().LJI()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getBeautyModeManager().LJII());
                sb.append("测试已结束");
                ToastUtil.centerToast(StringBuilderCache.release(sb));
            }
            getBeautyModeManager().LIZIZ(this.beautyModeChangeListener, "");
            TextView textView = (TextView) _$_findCachedViewById(R.id._1r5_res_0x7f0ab49a);
            if (textView != null) {
                textView.setText((CharSequence) InterfaceC1432320nGd.LJJJJZ.LIZ(this.type).second);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.pdg);
            if (view_$_findCachedViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS67S0100000_30(this, 15));
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.tj__res_0x7f0a80b7);
            if (view_$_findCachedViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 315));
            }
            Context context = getContext();
            if (context != null) {
                liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context);
                int dimensionPixelSize = liveDoubleColorBallAnimationView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView, layoutParams);
            } else {
                liveDoubleColorBallAnimationView = null;
            }
            LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.uje);
            if (loadingStatusView != null) {
                C07IB c07ibLIZ = C07IB.LIZ(loadingStatusView.getContext());
                c07ibLIZ.LIZIZ = liveDoubleColorBallAnimationView;
                loadingStatusView.setBuilder(c07ibLIZ);
            }
        }
        initFeedback();
    }

    public final void doShowFeedback(final FeedbackCard feedbackCard) {
        View viewFindViewById;
        this.isFeedbackShow = true;
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.gtj)) != null) {
            TimonTransmit.android_view_View_postDelayed(viewFindViewById, new Runnable() { // from class: X.0nOh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewById2;
                    ViewGroup viewGroup;
                    ViewGroup viewGroup2;
                    View viewFindViewById3;
                    Dialog dialog2 = this.a.getDialog();
                    if (dialog2 != null && (viewFindViewById3 = dialog2.findViewById(R.id.pdg)) != null) {
                        viewFindViewById3.setVisibility(4);
                    }
                    Dialog dialog3 = this.a.getDialog();
                    if (dialog3 != null && (viewGroup2 = (ViewGroup) dialog3.findViewById(R.id.gtj)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                    }
                    this.a.initFeedbackLynxView(feedbackCard);
                    Dialog dialog4 = this.a.getDialog();
                    if (dialog4 != null && (viewGroup = (ViewGroup) dialog4.findViewById(R.id.gtj)) != null) {
                        viewGroup.addView(this.a.feedbackLynxView, new FrameLayout.LayoutParams(-1, -1));
                    }
                    Dialog dialog5 = this.a.getDialog();
                    if (dialog5 != null && (viewFindViewById2 = dialog5.findViewById(R.id.gtj)) != null) {
                        viewFindViewById2.setVisibility(0);
                    }
                }
            }, 300L);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        if (this.type == LiveEffectContextFactoryDelegate$Type.DEFAULT) {
            z = true;
        } else {
            z = false;
        }
        this.enableNewStyle = z;
        setStyle(1, R.style.__res_0x7f120bcf);
        setCancelable(true);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog != null) {
            dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        }
        dialogOnCreateDialog.requestWindowFeature(1);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(3);
        }
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        Dialog dialog;
        Window window;
        Window window2;
        Window window3;
        Window window4;
        super.onActivityCreated(bundle);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window4 = dialog2.getWindow()) != null) {
            window4.setLayout(-1, -1);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window3 = dialog3.getWindow()) != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, Integer.MIN_VALUE);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window2 = dialog4.getWindow()) != null) {
            window2.setStatusBarColor(0);
        }
        if (this.enableNewStyle && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
        }
        Dialog dialog5 = getDialog();
        if (dialog5 != null && (viewFindViewById = dialog5.findViewById(R.id._1fo_res_0x7f0ab2a4)) != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        PreviewBeautyFeedbackManager previewBeautyFeedbackManager = this.feedbackManager;
        if (previewBeautyFeedbackManager != null) {
            if (!previewBeautyFeedbackManager.LJIIIZ) {
                ALogger.e("PreviewBeautyFeedbackManager", "onBeautyFragmentHide: not show");
            } else {
                ALogger.d("PreviewBeautyFeedbackManager", "onBeautyFragmentHide");
                if (previewBeautyFeedbackManager.LJIILJJIL) {
                    previewBeautyFeedbackManager.LJIILJJIL = false;
                    InterfaceC939680aS3 interfaceC939680aS3 = previewBeautyFeedbackManager.LJIILL;
                    if (interfaceC939680aS3 != null) {
                        interfaceC939680aS3.LIZIZ();
                    }
                }
                previewBeautyFeedbackManager.LJIIIZ = false;
                Disposable disposable = previewBeautyFeedbackManager.LJIIJJI;
                if (disposable != null) {
                    disposable.dispose();
                }
                previewBeautyFeedbackManager.LJIIJJI = null;
                Disposable disposable2 = previewBeautyFeedbackManager.LJIILIIL;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                previewBeautyFeedbackManager.LJIILIIL = null;
                previewBeautyFeedbackManager.LIZ.clear();
                if (previewBeautyFeedbackManager.LJIIL) {
                    previewBeautyFeedbackManager.LJ += System.currentTimeMillis() - previewBeautyFeedbackManager.LJIIJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("calculateShowTimeWhenHide: beautyFragmentShowTotalTime: ");
                    sb.append(previewBeautyFeedbackManager.LJ);
                    ALogger.d("PreviewBeautyFeedbackManager", StringBuilderCache.release(sb));
                    previewBeautyFeedbackManager.LJIIL = false;
                    previewBeautyFeedbackManager.LJIIJ = 0L;
                }
            }
        }
        super.onDismiss(dialog);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initFeedbackLynxView(com.bytedance.android.live.base.model.feedback.FeedbackCard r10) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.LiveBeautifyDialogFragment.initFeedbackLynxView(com.bytedance.android.live.base.model.feedback.FeedbackCard):void");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0nOn
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3afe, viewGroup, false);
    }

    @JvmStatic
    public static final LiveBeautifyDialogFragment newInstance(BeautifyTemplate template, String eventPage, LiveEffectContextFactoryDelegate$Type type, PreviewBeautyFeedbackManager previewBeautyFeedbackManager) {
        boolean z;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(type, "type");
        LiveBeautifyDialogFragment liveBeautifyDialogFragment = new LiveBeautifyDialogFragment();
        liveBeautifyDialogFragment.eventPage = eventPage;
        if (LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().LIZ() && type == LiveEffectContextFactoryDelegate$Type.DEFAULT) {
            z = true;
        } else {
            z = false;
        }
        liveBeautifyDialogFragment.enableNewStyle = z;
        Map<BeautifyTemplate.BeautifyContentType, Integer> map = LiveBeautifyFragmentNew.x;
        liveBeautifyDialogFragment.liveBeautifyFragmentNew = C1435040nL1.LIZIZ(template, eventPage, type, null, C1431860nFt.LIZJ, 0L, z);
        liveBeautifyDialogFragment.feedbackManager = previewBeautyFeedbackManager;
        return liveBeautifyDialogFragment;
    }
}
