package com.bytedance.android.live.broadcast.dialog;

import X.AbstractC212786188v;
import X.AnonymousClass1890;
import X.AnonymousClass1897;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C212783188s;
import X.C289270BFi;
import X.C289790BHi;
import X.C830130Wae;
import X.C951570alE;
import X.InterfaceC1616790s4A;
import X.InterfaceC212643183i;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS130S0100000_43;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS266S0300000_43;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class AnnounceChooseDialog extends AnnounceBaseDialog {
    public static final C212783188s Companion = new C212783188s();
    public static final String tag = "AnnounceChooseDialogOpt";
    public C289790BHi adapter;
    public ConstraintLayout announceChooseContainer;
    public final int backIvVisible;
    public OpenAnnounceChooseConfig chooseConfig;
    public Long chosenLinkAnnounceId;
    public View createAnnounce;
    public AnonymousClass1890 dialogCallback;
    public View emptyDataPrompt;
    public boolean hasRenderAnnouncementAnim;
    public RecyclerView.LayoutManager layoutManager;
    public Button linkBtn;
    public Button linkCreateBtn;
    public View linkTypeLayout;
    public LiveDoubleColorBallAnimationView loadingView;
    public Long outerChosenAnnouncementId;
    public RecyclerView recyclerView;
    public final int settingImageViewVisible;
    public final int titleLayoutVisible;
    public final int closeButtonVisible = 8;
    public final int yesTextViewVisible = 8;
    public final int backTextViewVisible = 8;
    public final boolean labelLayoutEnableVisible = true;
    public final Drawable backgroundWithCornor = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862cd);

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackIvVisible() {
        return this.backIvVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackTextViewVisible() {
        return this.backTextViewVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public Drawable getBackgroundWithCornor() {
        return this.backgroundWithCornor;
    }

    public final Long getChosenLinkAnnounceId() {
        return this.chosenLinkAnnounceId;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getCloseButtonVisible() {
        return this.closeButtonVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public boolean getLabelLayoutEnableVisible() {
        return this.labelLayoutEnableVisible;
    }

    public final Long getOuterChosenAnnouncementId() {
        return this.outerChosenAnnouncementId;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getSettingImageViewVisible() {
        return this.settingImageViewVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getTitleLayoutVisible() {
        return this.titleLayoutVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getYesTextViewVisible() {
        return this.yesTextViewVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    /* renamed from: getTitle */
    public String mo292getTitle() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e17);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        if (getAnnounceVM() instanceof AnnounceChooseViewModel) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel");
            announceVM.el1(new C289270BFi());
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void renderConfig() {
        /*
            r5 = this;
            com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig r0 = r5.chooseConfig
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L7a
            java.util.Map<java.lang.String, java.lang.String> r1 = r0.LJJ
            if (r1 == 0) goto L78
            java.lang.String r0 = "hide_setting_info_area"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
        L12:
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            if (r0 != r4) goto L7a
            r0 = 1
        L19:
            r2 = 8
            if (r0 == 0) goto L29
            android.widget.ImageView r0 = r5.getSettingButton()
            if (r0 == 0) goto L26
            r0.setVisibility(r2)
        L26:
            r5.setSettingButton(r3)
        L29:
            com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig r0 = r5.chooseConfig
            if (r0 == 0) goto L51
            java.util.Map<java.lang.String, java.lang.String> r1 = r0.LJJ
            if (r1 == 0) goto L76
            java.lang.String r0 = "hide_create_button"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
        L39:
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            if (r0 != r4) goto L51
            android.view.View r0 = r5.createAnnounce
            if (r0 == 0) goto L46
            r0.setVisibility(r2)
        L46:
            r5.createAnnounce = r3
            android.widget.Button r0 = r5.linkCreateBtn
            if (r0 == 0) goto L4f
            r0.setVisibility(r2)
        L4f:
            r5.linkCreateBtn = r3
        L51:
            com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig r0 = r5.chooseConfig
            if (r0 == 0) goto L73
            java.util.Map<java.lang.String, java.lang.String> r1 = r0.LJJ
            if (r1 == 0) goto L74
            java.lang.String r0 = "hide_question_button"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
        L61:
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            if (r0 != 0) goto L73
            android.widget.ImageView r0 = r5.getQuestionButton()
            if (r0 == 0) goto L70
            r0.setVisibility(r2)
        L70:
            r5.setQuestionButton(r3)
        L73:
            return
        L74:
            r0 = r3
            goto L61
        L76:
            r0 = r3
            goto L39
        L78:
            r0 = r3
            goto L12
        L7a:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.AnnounceChooseDialog.renderConfig():void");
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void createViewModel() {
        Pair pairLIZ = C183P.LIZ(new ALambdaS874S0100000_43(this, 17));
        setAnnounceVM((AbstractC212786188v) pairLIZ.getFirst());
        Disposable announceVMDisposable = getAnnounceVMDisposable();
        if (announceVMDisposable != null && (!announceVMDisposable.isDisposed())) {
            announceVMDisposable.dispose();
        }
        setAnnounceVMDisposable((Disposable) pairLIZ.getSecond());
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        AnnounceChooseViewModel.f5657J.getClass();
        C183P.LIZLLL(AnnounceChooseViewModel.L, c1627510sLS);
        if (getAnnounceVM() instanceof AnnounceChooseViewModel) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel");
            AnnounceChooseViewModel announceChooseViewModel = (AnnounceChooseViewModel) announceVM;
            int enterFromType = getEnterFromType();
            Long l = this.outerChosenAnnouncementId;
            Long l2 = this.chosenLinkAnnounceId;
            OpenAnnounceChooseConfig openAnnounceChooseConfig = this.chooseConfig;
            announceChooseViewModel.i = enterFromType;
            announceChooseViewModel.x = l;
            AnonymousClass1897 anonymousClass1897 = new AnonymousClass1897();
            anonymousClass1897.LIZ = l2;
            anonymousClass1897.LIZIZ = l2;
            announceChooseViewModel.D = anonymousClass1897;
            announceChooseViewModel.H = openAnnounceChooseConfig;
            announceChooseViewModel.ll1();
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void afterOnViewCreated() {
        RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Button button;
        Button button2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
        if (getContext() == null) {
            return;
        }
        View contentView = getContentView();
        ConstraintLayout constraintLayout = null;
        if (contentView != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.az__res_0x7f0a0ab1);
        } else {
            recyclerView = null;
        }
        this.recyclerView = recyclerView;
        View contentView2 = getContentView();
        if (contentView2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.cgv);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.createAnnounce = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View contentView3 = getContentView();
        if (contentView3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView3, R.id.az9);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.linkTypeLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View contentView4 = getContentView();
        if (contentView4 != null) {
            button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView4, R.id.ovs);
        } else {
            button = null;
        }
        this.linkCreateBtn = button;
        View contentView5 = getContentView();
        if (contentView5 != null) {
            button2 = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView5, R.id.ou__res_0x7f0a631f);
        } else {
            button2 = null;
        }
        this.linkBtn = button2;
        View contentView6 = getContentView();
        if (contentView6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView6, R.id.obx);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.emptyDataPrompt = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View contentView7 = getContentView();
        if (contentView7 != null) {
            liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView7, R.id.pwz);
        } else {
            liveDoubleColorBallAnimationView = null;
        }
        this.loadingView = liveDoubleColorBallAnimationView;
        View contentView8 = getContentView();
        if (contentView8 != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView8, R.id.azz);
        }
        this.announceChooseContainer = constraintLayout;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.layoutManager = linearLayoutManager;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new C830130Wae(C1621630sBy.LIZJ(8.0f)));
        }
        View view = this.createAnnounce;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 44));
        }
        ImageView settingButton = getSettingButton();
        if (settingButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(settingButton, new ACListenerS43S0100000_6(this, 45));
        }
        Button button3 = this.linkCreateBtn;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS43S0100000_6(this, 46));
        }
        Button button4 = this.linkBtn;
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS43S0100000_6(this, 47));
        }
        ImageView backIv = getBackIv();
        if (backIv != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backIv, new ACListenerS43S0100000_6(this, 48));
        }
        renderConfig();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void observeViewModel() {
        super.observeViewModel();
        if (getAnnounceVM() instanceof AnnounceChooseViewModel) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel");
            AnnounceChooseViewModel announceChooseViewModel = (AnnounceChooseViewModel) announceVM;
            C951570alE c951570alE = announceChooseViewModel.f5659t;
            KProperty<?>[] kPropertyArr = AnnounceChooseViewModel.K;
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c951570alE.LIZ(announceChooseViewModel, kPropertyArr[8])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(announceChooseViewModel, 52), 79)), announceChooseViewModel.f);
            RxUtilKt.LIZIZ(announceChooseViewModel.ml1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS266S0300000_43(this, announceChooseViewModel, announceChooseViewModel, 2), 79)), announceChooseViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceChooseViewModel.v.LIZ(announceChooseViewModel, kPropertyArr[10])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS890S0100000_6(this, 19), 79)), announceChooseViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceChooseViewModel.u.LIZ(announceChooseViewModel, kPropertyArr[9])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 53), 79)), announceChooseViewModel.f);
            RxUtilKt.LIZIZ(announceChooseViewModel.ol1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 54), 79)), announceChooseViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceChooseViewModel.o.LIZ(announceChooseViewModel, kPropertyArr[3])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS503S0200000_30(announceChooseViewModel, this, 5), 79)), announceChooseViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceChooseViewModel.q.LIZ(announceChooseViewModel, kPropertyArr[5])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(announceChooseViewModel, this, 6), 79)), announceChooseViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceChooseViewModel.r.LIZ(announceChooseViewModel, kPropertyArr[6])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS253S0300000_30(announceChooseViewModel, announceChooseViewModel, this, 4), 79)), announceChooseViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceChooseViewModel.n.LIZ(announceChooseViewModel, kPropertyArr[2])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 55), 79)), announceChooseViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceChooseViewModel.p.LIZ(announceChooseViewModel, kPropertyArr[4])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS503S0200000_30(announceChooseViewModel, this, 4), 79)), announceChooseViewModel.f);
            RxUtilKt.LIZIZ(announceChooseViewModel.pl1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 51), 79)), announceChooseViewModel.f);
            Disposable disposableSubscribe = announceChooseViewModel.nl1().onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS266S0300000_43(announceChooseViewModel, this, announceChooseViewModel, 1), 79));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, announceChooseViewModel.f);
            }
        }
    }

    public final void setChosenLinkAnnounceId(Long l) {
        this.chosenLinkAnnounceId = l;
    }

    public final void setOuterChosenAnnouncementId(Long l) {
        this.outerChosenAnnouncementId = l;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public View onCreateContentView(FrameLayout frameLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d391f, frameLayout, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        LiveBottomSheetDialog liveBottomSheetDialog;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if ((dialogOnCreateDialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialogOnCreateDialog) != null) {
            liveBottomSheetDialog.setLiveBottomSheetOutsideListener(new InterfaceC212643183i() { // from class: X.0BFj
                @Override // X.InterfaceC212643183i
                public final void LIZ(boolean z) {
                    AbstractC212786188v announceVM = this.LIZ.getAnnounceVM();
                    if (announceVM != null) {
                        announceVM.el1(new C289270BFi());
                    }
                }
            });
        }
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }
}
