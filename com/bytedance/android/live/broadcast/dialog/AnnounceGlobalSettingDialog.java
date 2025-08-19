package com.bytedance.android.live.broadcast.dialog;

import X.AbstractC212786188v;
import X.C1487900oiH;
import X.C1627510sLS;
import X.C183P;
import X.C189U;
import X.C212806189p;
import X.C2359291HGy;
import X.C959580ay9;
import X.InterfaceC1162204Zt;
import X.InterfaceC1621510sBm;
import X.InterfaceC212643183i;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceGlobalSettingViewModel;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.announce.AnnouncementAnchorGetResponseV2;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.paas.HostInfoPresenterKt;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnounceGlobalSettingDialog extends AnnounceBaseDialog {
    public static final C189U Companion = new C189U();
    public static final String TAG = "AnnounceGlobalSettingDialog";
    public final int backIvVisible;
    public LiveSwitchButton highLightSwitch;
    public View layoutPersonPageSetting;
    public final int titleLayoutVisible;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int closeButtonVisible = 8;
    public final int yesTextViewVisible = 8;
    public final int backTextViewVisible = 8;
    public final int settingImageViewVisible = 8;
    public final boolean labelLayoutEnableVisible = true;

    @JvmStatic
    public static final void open(C212806189p c212806189p) {
        Companion.getClass();
        C189U.LIZ(c212806189p);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    /* renamed from: getTitle */
    public String mo292getTitle() {
        return "展示设置";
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
    public int getCloseButtonVisible() {
        return this.closeButtonVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public boolean getLabelLayoutEnableVisible() {
        return this.labelLayoutEnableVisible;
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

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void observeViewModel() {
        super.observeViewModel();
        if (getAnnounceVM() instanceof AnnounceGlobalSettingViewModel) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceGlobalSettingViewModel");
            AnnounceGlobalSettingViewModel announceGlobalSettingViewModel = (AnnounceGlobalSettingViewModel) announceVM;
            RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ(announceGlobalSettingViewModel.jl1(), new ALambdaS927S0100000_43(this, 57)), announceGlobalSettingViewModel.f);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void createViewModel() {
        AnnouncementAnchorGetResponseV2 announcementAnchorGetResponseV2;
        Pair pairLIZ = C183P.LIZ(new ALambdaS874S0100000_43(this, 21));
        setAnnounceVM((AbstractC212786188v) pairLIZ.getFirst());
        Disposable announceVMDisposable = getAnnounceVMDisposable();
        boolean z = true;
        if (announceVMDisposable != null && (!announceVMDisposable.isDisposed())) {
            announceVMDisposable.dispose();
        }
        setAnnounceVMDisposable((Disposable) pairLIZ.getSecond());
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        AnnounceGlobalSettingViewModel.f5660m.getClass();
        C183P.LIZLLL(AnnounceGlobalSettingViewModel.o, c1627510sLS);
        if (getAnnounceVM() instanceof AnnounceGlobalSettingViewModel) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceGlobalSettingViewModel");
            AnnounceGlobalSettingViewModel announceGlobalSettingViewModel = (AnnounceGlobalSettingViewModel) announceVM;
            AnnouncementDataSource announcementDataSource = announceGlobalSettingViewModel.h;
            if (announcementDataSource != null && (announcementAnchorGetResponseV2 = announcementDataSource.g) != null) {
                z = announcementAnchorGetResponseV2.LJIIJJI;
            }
            InterfaceC1162204Zt<C959580ay9> interfaceC1162204ZtJl1 = announceGlobalSettingViewModel.jl1();
            announceGlobalSettingViewModel.jl1().getValue().getClass();
            interfaceC1162204ZtJl1.setValue(new C959580ay9(z));
            announceGlobalSettingViewModel.l = z;
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, kotlin.Unit] */
    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void afterOnViewCreated() {
        LiveSwitchButton liveSwitchButton;
        C2359291HGy.LIZLLL().sendLog("livesdk_live_more_show_set_panel_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", C1487900oiH.LIZLLL()), TuplesKt.to("enter_method", "live_room")), new Object[0]);
        View contentView = getContentView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (contentView != null) {
            liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.baz);
        } else {
            liveSwitchButton = null;
        }
        this.highLightSwitch = liveSwitchButton;
        if (liveSwitchButton != null) {
            liveSwitchButton.setEnableDrag(false);
        }
        LiveSwitchButton liveSwitchButton2 = this.highLightSwitch;
        if (liveSwitchButton2 != null) {
            liveSwitchButton2.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.189g
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton3, boolean z) {
                    AbstractC212786188v announceVM = this.a.getAnnounceVM();
                    if (announceVM != null) {
                        announceVM.el1(new C289320BFn() { // from class: X.189q
                        });
                    }
                }
            });
        }
        ImageView backIv = getBackIv();
        if (backIv != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backIv, new ACListenerS43S0100000_6(this, 50));
        }
        View contentView2 = getContentView();
        if (contentView2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.oey);
        }
        this.layoutPersonPageSetting = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        View view = this.layoutPersonPageSetting;
        if (view != null) {
            view.setVisibility(0);
        }
        ?? r2 = Unit.INSTANCE;
        callResult.value = r2;
        callScope.setHasMatched(true);
        HostInfoPresenterKt.onSaaS(callScope, new ALambdaS874S0100000_43(this, 20));
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r2;
        }
        callScope.getCallResult();
        View view2 = this.layoutPersonPageSetting;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 51));
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public View onCreateContentView(FrameLayout frameLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3924, frameLayout, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        LiveBottomSheetDialog liveBottomSheetDialog;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if ((dialogOnCreateDialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialogOnCreateDialog) != null) {
            liveBottomSheetDialog.setLiveBottomSheetOutsideListener(new InterfaceC212643183i() { // from class: X.0B4R
                @Override // X.InterfaceC212643183i
                public final void LIZ(boolean z) {
                    boolean zIsChecked;
                    LiveSwitchButton liveSwitchButton = this.LIZ.highLightSwitch;
                    if (liveSwitchButton != null) {
                        zIsChecked = liveSwitchButton.isChecked();
                    } else {
                        zIsChecked = false;
                    }
                    C1487900oiH.LJIIJJI(zIsChecked);
                    this.LIZ.dismiss();
                }
            });
        }
        return dialogOnCreateDialog;
    }
}
