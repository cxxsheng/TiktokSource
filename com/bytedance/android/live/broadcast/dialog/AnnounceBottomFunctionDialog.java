package com.bytedance.android.live.broadcast.dialog;

import X.AnonymousClass1890;
import X.C071K;
import X.C1484810odI;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C189G;
import X.C951570alE;
import X.InterfaceC1461790o2A;
import X.InterfaceC1616790s4A;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceBottomFuncViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class AnnounceBottomFunctionDialog extends LiveDialogFragment {
    public static final C1484810odI Companion = new Object() { // from class: X.0odI
    };
    public static final String tag = "AnnounceBottomFunctionDialog";
    public AnnounceBottomFuncViewModel announceVM;
    public Disposable announceVMDisposable;
    public TextView cancelBtn;
    public AnnouncementInfo curAnnouncementInfo;
    public AnonymousClass1890 dialogCallback;
    public TextView editBtn;
    public boolean hasRenderAnnouncementAnim;
    public TextView stickBtn;
    public boolean stickerShowSwitch;
    public CompositeDisposable cd = new CompositeDisposable();
    public int enterFromType = OpenAnnounceBaseConfig.LIZLLL.getError();

    public final AnnounceBottomFuncViewModel getAnnounceVM() {
        return this.announceVM;
    }

    public final Disposable getAnnounceVMDisposable() {
        return this.announceVMDisposable;
    }

    public final TextView getCancelBtn() {
        return this.cancelBtn;
    }

    public final CompositeDisposable getCd() {
        return this.cd;
    }

    public final AnnouncementInfo getCurAnnouncementInfo() {
        return this.curAnnouncementInfo;
    }

    public final AnonymousClass1890 getDialogCallback() {
        return this.dialogCallback;
    }

    public final TextView getEditBtn() {
        return this.editBtn;
    }

    public final int getEnterFromType() {
        return this.enterFromType;
    }

    public final TextView getStickBtn() {
        return this.stickBtn;
    }

    public final boolean getStickerShowSwitch() {
        return this.stickerShowSwitch;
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

    private final void createViewModel() {
        Pair pairLIZ = C183P.LIZ(new ALambdaS861S0100000_30(this, 118));
        this.announceVM = (AnnounceBottomFuncViewModel) pairLIZ.getFirst();
        Disposable disposable = this.announceVMDisposable;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.announceVMDisposable = (Disposable) pairLIZ.getSecond();
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        AnnounceBottomFuncViewModel.s.getClass();
        C183P.LIZLLL(AnnounceBottomFuncViewModel.u, c1627510sLS);
        AnnounceBottomFuncViewModel announceBottomFuncViewModel = this.announceVM;
        if (announceBottomFuncViewModel != null) {
            Intrinsics.checkNotNull(announceBottomFuncViewModel, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceBottomFuncViewModel");
            int i = this.enterFromType;
            AnnouncementInfo announcementInfo = this.curAnnouncementInfo;
            boolean z = this.stickerShowSwitch;
            announceBottomFuncViewModel.j = i;
            announceBottomFuncViewModel.k = announcementInfo;
            announceBottomFuncViewModel.l = Boolean.valueOf(z);
        }
    }

    public final void observeViewModel() {
        AnnounceBottomFuncViewModel announceBottomFuncViewModel = this.announceVM;
        if (announceBottomFuncViewModel != null) {
            Intrinsics.checkNotNull(announceBottomFuncViewModel, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceBottomFuncViewModel");
            C951570alE c951570alE = announceBottomFuncViewModel.e;
            KProperty<?>[] kPropertyArr = AnnounceBottomFuncViewModel.f5655t;
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c951570alE.LIZ(announceBottomFuncViewModel, kPropertyArr[1])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(announceBottomFuncViewModel, this, 3), 83)), announceBottomFuncViewModel.o);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceBottomFuncViewModel.h.LIZ(announceBottomFuncViewModel, kPropertyArr[4])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 132), 83)), announceBottomFuncViewModel.o);
            RxUtilKt.LIZIZ(announceBottomFuncViewModel.al1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(42), 83)), announceBottomFuncViewModel.o);
            RxUtilKt.LIZIZ(announceBottomFuncViewModel.Zk1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 133), 83)), announceBottomFuncViewModel.o);
            RxUtilKt.LIZIZ(announceBottomFuncViewModel.bl1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(43), 83)), announceBottomFuncViewModel.o);
        }
    }

    public final void setAnnounceVM(AnnounceBottomFuncViewModel announceBottomFuncViewModel) {
        this.announceVM = announceBottomFuncViewModel;
    }

    public final void setAnnounceVMDisposable(Disposable disposable) {
        this.announceVMDisposable = disposable;
    }

    public final void setCancelBtn(TextView textView) {
        this.cancelBtn = textView;
    }

    public final void setCd(CompositeDisposable compositeDisposable) {
        this.cd = compositeDisposable;
    }

    public final void setCurAnnouncementInfo(AnnouncementInfo announcementInfo) {
        this.curAnnouncementInfo = announcementInfo;
    }

    public final void setDialogCallback(AnonymousClass1890 anonymousClass1890) {
        this.dialogCallback = anonymousClass1890;
    }

    public final void setEditBtn(TextView textView) {
        this.editBtn = textView;
    }

    public final void setEnterFromType(int i) {
        this.enterFromType = i;
    }

    public final void setStickBtn(TextView textView) {
        this.stickBtn = textView;
    }

    public final void setStickerShowSwitch(boolean z) {
        this.stickerShowSwitch = z;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.requestFeature(1);
        }
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb7);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog;
        if (getContext() == null || (dialogOnCreateDialog = super.onCreateDialog(bundle)) == null) {
            dialogOnCreateDialog = super.onCreateDialog(bundle);
        }
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0odK
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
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
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        createViewModel();
        observeViewModel();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        TextView textView;
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3923, viewGroup, false);
        this.stickBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ch5);
        this.editBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cn8);
        this.cancelBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b5b);
        TextView textView2 = this.stickBtn;
        if (textView2 != null) {
            AnnouncementInfo announcementInfo = this.curAnnouncementInfo;
            if (announcementInfo != null && Intrinsics.areEqual(announcementInfo.highestPriority, Boolean.TRUE)) {
                str = "取消优先展示";
            } else {
                str = "设为优先展示";
            }
            textView2.setText(str);
        }
        if (C189G.LIZJ(Integer.valueOf(this.enterFromType)) && (textView = this.stickBtn) != null) {
            textView.setText("发送到群内");
        }
        TextView textView3 = this.stickBtn;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS43S0100000_6(this, 41));
        }
        TextView textView4 = this.editBtn;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS43S0100000_6(this, 42));
        }
        TextView textView5 = this.cancelBtn;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS43S0100000_6(this, 43));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
