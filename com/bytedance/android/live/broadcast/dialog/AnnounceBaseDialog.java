package com.bytedance.android.live.broadcast.dialog;

import X.AbstractC212786188v;
import X.C04YG;
import X.C071K;
import X.C1621630sBy;
import X.C902540ZMb;
import X.InterfaceC1162204Zt;
import X.InterfaceC1461790o2A;
import X.InterfaceC1702306eo;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS130S0100000_43;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Maybe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class AnnounceBaseDialog extends LiveDialogFragment {
    public AbstractC212786188v announceVM;
    public Disposable announceVMDisposable;
    public ImageView backIv;
    public TextView backTextView;
    public ImageView closeButton;
    public FrameLayout contentContainer;
    public View contentView;
    public Disposable dismissDisposable;
    public final boolean isFullscreen;
    public View labelLayout;
    public final boolean labelLayoutEnableVisible;
    public ImageView labelLeftIconView;
    public ImageView labelRightArrowIconView;
    public TextView labelTextView;
    public ImageView questionButton;
    public ImageView settingButton;
    public TextView title;
    public View titleLayout;
    public final int titleLayoutVisible;
    public TextView yesTextView;
    public int enterFromType = OpenAnnounceBaseConfig.LIZLLL.getError();
    public final int subtitleVis = 8;
    public final int settingImageViewVisible = 8;
    public final Drawable backgroundWithCornor = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862cf);
    public final Drawable background = C1621630sBy.LJIIJJI(R.color.white);
    public CompositeDisposable cd = new CompositeDisposable();

    public abstract void afterOnViewCreated();

    public abstract void createViewModel();

    public abstract int getBackIvVisible();

    public abstract int getBackTextViewVisible();

    public abstract int getCloseButtonVisible();

    /* renamed from: getTitle, reason: collision with other method in class */
    public abstract String mo292getTitle();

    public abstract int getYesTextViewVisible();

    public abstract View onCreateContentView(FrameLayout frameLayout);

    public final AbstractC212786188v getAnnounceVM() {
        return this.announceVM;
    }

    public final Disposable getAnnounceVMDisposable() {
        return this.announceVMDisposable;
    }

    public final ImageView getBackIv() {
        return this.backIv;
    }

    public final TextView getBackTextView() {
        return this.backTextView;
    }

    public Drawable getBackground() {
        return this.background;
    }

    public Drawable getBackgroundWithCornor() {
        return this.backgroundWithCornor;
    }

    public final CompositeDisposable getCd() {
        return this.cd;
    }

    public final ImageView getCloseButton() {
        return this.closeButton;
    }

    public final FrameLayout getContentContainer() {
        return this.contentContainer;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final Disposable getDismissDisposable() {
        return this.dismissDisposable;
    }

    public final int getEnterFromType() {
        return this.enterFromType;
    }

    public boolean getLabelLayoutEnableVisible() {
        return this.labelLayoutEnableVisible;
    }

    public final ImageView getQuestionButton() {
        return this.questionButton;
    }

    public final ImageView getSettingButton() {
        return this.settingButton;
    }

    public int getSettingImageViewVisible() {
        return this.settingImageViewVisible;
    }

    public int getSubtitleVis() {
        return this.subtitleVis;
    }

    public final TextView getTitle() {
        return this.title;
    }

    public final View getTitleLayout() {
        return this.titleLayout;
    }

    public int getTitleLayoutVisible() {
        return this.titleLayoutVisible;
    }

    public final TextView getYesTextView() {
        return this.yesTextView;
    }

    public boolean isFullscreen() {
        return this.isFullscreen;
    }

    public void initViewModel() {
        createViewModel();
        observeViewModel();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.announceVMDisposable;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.announceVMDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.dismissDisposable;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public AnnounceBaseDialog() {
        setNoTitleAndCancelOutside(true);
    }

    public void configDialog() {
        Window window;
        setShouldUseNewPanel(true);
        if (isFullscreen()) {
            setStyle(1, R.style.__res_0x7f120bbd);
            return;
        }
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.requestFeature(1);
        C071K.LIZJ.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        int iLJIL = -1;
        attributes.width = -1;
        if (!isFullscreen()) {
            iLJIL = C1621630sBy.LJIL() - C1621630sBy.LJJII();
        }
        attributes.height = iLJIL;
        window.setAttributes(attributes);
        window.setSoftInputMode(32);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
        window.setDimAmount(0.5f);
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    public void observeViewModel() {
        AbstractC212786188v abstractC212786188v = this.announceVM;
        if (abstractC212786188v != null) {
            Disposable disposableSubscribe = abstractC212786188v.Zk1().onEvent().subscribe(new AConsumerS130S0100000_43((Function1) AFLambdaS388S0000000_30.get$arr$(41), 78));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, abstractC212786188v.f);
            }
            if (getLabelLayoutEnableVisible()) {
                RxUtilKt.LIZIZ(abstractC212786188v.al1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 49), 78)), abstractC212786188v.f);
                RxUtilKt.LIZIZ(((InterfaceC1162204Zt) abstractC212786188v.e.LIZ(abstractC212786188v, AbstractC212786188v.j[1])).onValueChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 50), 78)), abstractC212786188v.f);
            }
        }
    }

    public final void setAnnounceVM(AbstractC212786188v abstractC212786188v) {
        this.announceVM = abstractC212786188v;
    }

    public final void setAnnounceVMDisposable(Disposable disposable) {
        this.announceVMDisposable = disposable;
    }

    public final void setBackIv(ImageView imageView) {
        this.backIv = imageView;
    }

    public final void setBackTextView(TextView textView) {
        this.backTextView = textView;
    }

    public final void setCd(CompositeDisposable compositeDisposable) {
        this.cd = compositeDisposable;
    }

    public final void setCloseButton(ImageView imageView) {
        this.closeButton = imageView;
    }

    public final void setContentContainer(FrameLayout frameLayout) {
        this.contentContainer = frameLayout;
    }

    public final void setContentView(View view) {
        this.contentView = view;
    }

    public final void setDismissDisposable(Disposable disposable) {
        this.dismissDisposable = disposable;
    }

    public final void setEnterFromType(int i) {
        this.enterFromType = i;
    }

    public final void setQuestionButton(ImageView imageView) {
        this.questionButton = imageView;
    }

    public final void setSettingButton(ImageView imageView) {
        this.settingButton = imageView;
    }

    public final void setTitle(TextView textView) {
        this.title = textView;
    }

    public final void setTitleLayout(View view) {
        this.titleLayout = view;
    }

    public final void setYesTextView(TextView textView) {
        this.yesTextView = textView;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.requestFeature(1);
        }
        super.onCreate(bundle);
        if (isFullscreen()) {
            setStyle(1, R.style.__res_0x7f120bbd);
        } else {
            setStyle(1, R.style.__res_0x7f120bb7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.app.Dialog onCreateDialog(android.os.Bundle r4) {
        /*
            r3 = this;
            android.content.Context r1 = r3.getContext()
            if (r1 == 0) goto L26
            boolean r0 = r3.isFullscreen()
            if (r0 == 0) goto L20
            android.app.Dialog r2 = new android.app.Dialog
            int r0 = r3.getTheme()
            r2.<init>(r1, r0)
        L15:
            android.view.Window r1 = r2.getWindow()
            if (r1 == 0) goto L1f
            r0 = 1
            r1.requestFeature(r0)
        L1f:
            return r2
        L20:
            android.app.Dialog r2 = super.onCreateDialog(r4)
            if (r2 != 0) goto L15
        L26:
            android.app.Dialog r2 = super.onCreateDialog(r4)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog.onCreateDialog(android.os.Bundle):android.app.Dialog");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.188t
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            int iLJIL = -1;
            attributes.width = -1;
            if (!isFullscreen()) {
                iLJIL = C1621630sBy.LJIL() - C1621630sBy.LJJII();
            }
            attributes.height = iLJIL;
            window.setAttributes(attributes);
            window.setSoftInputMode(32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            window.setDimAmount(0.5f);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn1;
        Maybe<Boolean> maybeLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        afterOnViewCreated();
        initViewModel();
        int i = this.enterFromType;
        OpenAnnounceBaseConfig.Companion companion = OpenAnnounceBaseConfig.LIZLLL;
        if (i == companion.getLiveMore() || this.enterFromType == companion.getLiveSticker()) {
            Disposable disposableSubscribe = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702306eoFn1 = roomContextLIZLLL.Fn1()) != null && (maybeLIZIZ = interfaceC1702306eoFn1.LIZIZ()) != null) {
                disposableSubscribe = maybeLIZIZ.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS890S0100000_6(this, 18), 78));
            }
            this.dismissDisposable = disposableSubscribe;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d391e, viewGroup, false);
        if (isFullscreen()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(getBackground());
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(getBackgroundWithCornor());
        }
        this.titleLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mb8);
        this.title = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        this.closeButton = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mrd);
        this.questionButton = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nep);
        this.settingButton = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nia);
        this.labelLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n_e_res_0x7f0a5f82);
        this.labelLeftIconView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kw5);
        this.labelTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1rg_res_0x7f0ab481);
        this.labelRightArrowIconView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kxr);
        this.yesTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3l0_res_0x7f0ac03f);
        this.backTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1q9_res_0x7f0ab476);
        this.backIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mmj);
        this.contentContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kok);
        View view = this.titleLayout;
        if (view != null) {
            view.setVisibility(getTitleLayoutVisible());
        }
        ImageView imageView = this.closeButton;
        if (imageView != null) {
            imageView.setVisibility(getCloseButtonVisible());
        }
        TextView textView = this.yesTextView;
        if (textView != null) {
            textView.setVisibility(getYesTextViewVisible());
        }
        ImageView imageView2 = this.settingButton;
        if (imageView2 != null) {
            imageView2.setVisibility(getSettingImageViewVisible());
        }
        ImageView imageView3 = this.backIv;
        if (imageView3 != null) {
            imageView3.setVisibility(getBackIvVisible());
        }
        LiveAccessibilityHelper.LIZIZ(this.backIv, "返回", true);
        LiveAccessibilityHelper.LIZIZ(this.closeButton, "关闭", true);
        TextView textView2 = this.backTextView;
        if (textView2 != null) {
            textView2.setVisibility(getBackTextViewVisible());
        }
        TextView textView3 = this.title;
        if (textView3 != null) {
            textView3.setText(mo292getTitle());
        }
        Integer value = C902540ZMb.LIZ.getValue();
        if (value != null) {
            value.intValue();
        }
        this.contentView = onCreateContentView(this.contentContainer);
        View view2 = this.labelLayout;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 39));
        }
        ImageView imageView4 = this.questionButton;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS43S0100000_6(this, 40));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
