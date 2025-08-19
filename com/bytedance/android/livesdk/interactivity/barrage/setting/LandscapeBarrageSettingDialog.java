package com.bytedance.android.livesdk.interactivity.barrage.setting;

import X.C07F3;
import X.C07FE;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1283204tP;
import X.C1414580mo1;
import X.C1578090r3k;
import X.C1602260rgj;
import X.C1603180riD;
import X.C1603280riN;
import X.C1603390riY;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C274780Aj3;
import X.C289910BHu;
import X.C818860VxZ;
import X.C944420aZh;
import X.InterfaceC1584170rDY;
import X.InterfaceC1599400rc7;
import X.InterfaceC1674906aO;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS119S0100000_32;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
import com.bytedance.android.livesdk.interactivity.barrage.setting.LandscapeBarrageSettingDialog;
import com.bytedance.android.livesdk.interactivity.barrage.setting.vs.VSLiveLandscapeBarrageSettingDialog;
import com.bytedance.android.livesdk.interactivity.common.InterceptLinearLayout;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class LandscapeBarrageSettingDialog extends Dialog implements C07FE, InterfaceC1674906aO {
    public int DIALOG_WIDTH;
    public int MAX;
    public float MAX_F;
    public SeekBar alphaSeekBar;
    public RadioButton areaClose;
    public RadioButton areaFull;
    public RadioButton areaHalf;
    public RadioGroup areaRadioButton;
    public RadioButton areaTop;
    public Button defaultButton;
    public float disableComponentAlpha;
    public float disableFontAlpha;
    public Disposable disposable;
    public float enableAlpha;
    public boolean enableLotterySetting;
    public HashMap<String, String> extraParams;
    public RadioButton fontBig;
    public RadioButton fontMid;
    public RadioGroup fontRadioButton;
    public RadioButton fontSmall;
    public ToggleButton giftButton;
    public InterceptLinearLayout halfPanel;
    public BarrageSetting historySetting;
    public boolean inCarnival;
    public boolean isChanged;
    public ToggleButton lotteryButton;
    public View lotterySettingContainer;
    public View mRootView;
    public final int minAlpha;
    public SeekBar.OnSeekBarChangeListener onSeekBarChangeListener;
    public BarrageSetting setting;
    public BarrageSettingArea tmpArea;
    public TextView tvAlpha;
    public TextView tvAlphaNum;
    public TextView tvBlankArea;
    public TextView tvFontsize;
    public TextView tvGift;
    public TextView tvLottery;

    public void com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void disableBottomPanel() {
        disableBottomPanel(true);
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return C1621630sBy.LIZJ(248.0f);
    }

    public boolean isDialogShowing() {
        return isShowing();
    }

    @Override // android.app.Dialog, android.content.DialogInterface, X.InterfaceC1674906aO
    public void dismiss() {
        MatchRoomLandScapeAnimUtil.LIZ.LJI("LandscapeBarrageSettingDialog");
        C07F3.LIZLLL().LJFF();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        super.dismiss();
    }

    public BarrageSetting getDefaultSetting() {
        BarrageSetting barrageSetting = new BarrageSetting();
        barrageSetting.setBarrageArea(BarrageSettingArea.HALF);
        barrageSetting.setFontSize(BarrageSettingFont.MID);
        barrageSetting.setAlpha(75.0f);
        barrageSetting.setGiftOpen(true);
        barrageSetting.setChatChannelOpen(true);
        return barrageSetting;
    }

    public void sendBarrageSettingDefultClick() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_landscape_barrage_settings_default_setting_click", null, new C274780Aj3(), IRoom.class);
    }

    private void setClickListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.defaultButton, new C1603390riY(this));
        this.areaRadioButton.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.0riO
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (i == R.id.o19) {
                    this.LIZ.disableBottomPanel();
                    PluginProperty<Boolean> pluginProperty = InterfaceC1584170rDY.LJI;
                    Boolean bool = Boolean.TRUE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                    RxBus.LIZJ().LIZ(new C1722006hz(true, 0, "setting_landscape_dialog"));
                } else {
                    this.LIZ.enableBottomPanel();
                    PluginProperty<Boolean> pluginProperty2 = InterfaceC1584170rDY.LJI;
                    Boolean bool2 = Boolean.FALSE;
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, bool2);
                    RxBus.LIZJ().LIZ(new C1722006hz(false, 0, "setting_landscape_dialog"));
                    this.LIZ.setting.setNeedRollback(false);
                    if (i == R.id.o1__res_0x7f0a643b) {
                        this.LIZ.setting.setBarrageArea(BarrageSettingArea.TOP);
                    } else if (i == R.id.o1__res_0x7f0a643a) {
                        this.LIZ.setting.setBarrageArea(BarrageSettingArea.HALF);
                    } else if (i == R.id.o1_) {
                        this.LIZ.setting.setBarrageArea(BarrageSettingArea.FULL);
                    }
                    LandscapeBarrageSettingDialog landscapeBarrageSettingDialog = this.LIZ;
                    landscapeBarrageSettingDialog.setUIState(landscapeBarrageSettingDialog.setting);
                }
                LandscapeBarrageSettingDialog landscapeBarrageSettingDialog2 = this.LIZ;
                landscapeBarrageSettingDialog2.storeLocalSetting(landscapeBarrageSettingDialog2.setting);
                RxBus.LIZJ().LIZ(new C1603280riN(this.LIZ.setting));
            }
        });
        this.fontRadioButton.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.0riS
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (i == R.id.o16) {
                    this.LIZ.setting.setFontSize(BarrageSettingFont.SMALL);
                } else if (i == R.id.o15) {
                    this.LIZ.setting.setFontSize(BarrageSettingFont.MID);
                } else if (i == R.id.o14) {
                    this.LIZ.setting.setFontSize(BarrageSettingFont.BIG);
                }
                LandscapeBarrageSettingDialog landscapeBarrageSettingDialog = this.LIZ;
                landscapeBarrageSettingDialog.storeLocalSetting(landscapeBarrageSettingDialog.setting);
                RxBus.LIZJ().LIZ(new C1603280riN(this.LIZ.setting));
            }
        });
        this.alphaSeekBar.setOnSeekBarChangeListener(this.onSeekBarChangeListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.giftButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.0riT
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.setting.setGiftOpen(z);
                LandscapeBarrageSettingDialog landscapeBarrageSettingDialog = this.a;
                landscapeBarrageSettingDialog.storeLocalSetting(landscapeBarrageSettingDialog.setting);
                RxBus.LIZJ().LIZ(new C1603280riN(this.a.setting));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.lotteryButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.0riR
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                String strLJJIII;
                this.a.setting.setLotteryOpen(z);
                if (z) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a850);
                    C944420aZh.LIZ = true;
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1193ab);
                }
                ToastUtil.centerToast(strLJJIII);
                LandscapeBarrageSettingDialog landscapeBarrageSettingDialog = this.a;
                landscapeBarrageSettingDialog.storeLocalSetting(landscapeBarrageSettingDialog.setting);
                RxBus.LIZJ().LIZ(new C1603280riN(this.a.setting));
                this.a.sendLotteryButtonClick(z);
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        init();
        setClickListener();
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        MatchRoomLandScapeAnimUtil.LJIJI("LandscapeBarrageSettingDialog", this, -1);
        C07F3.LIZLLL().LIZ();
        sendBarragePanelShowInfo(this.setting);
    }

    public void com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog__onStop$___twin___() {
        if (this.setting.getBarrageArea() == this.historySetting.getBarrageArea() && this.setting.getFontSize() == this.historySetting.getFontSize() && this.setting.getAlpha() == this.historySetting.getAlpha() && this.setting.isGiftOpen() == this.historySetting.isGiftOpen() && this.setting.isNeedRollback() == this.historySetting.isNeedRollback()) {
            this.isChanged = false;
        } else {
            this.isChanged = true;
        }
        sendBarrageSettingChangeInfo(this.setting);
        storeLocalSetting(this.setting);
        super.onStop();
    }

    public void enableBottomPanel() {
        if (this.inCarnival) {
            return;
        }
        this.halfPanel.setIsIntercept(false);
        this.tvFontsize.setAlpha(this.enableAlpha);
        this.tvAlpha.setAlpha(this.enableAlpha);
        this.tvGift.setAlpha(this.enableAlpha);
        this.tvLottery.setAlpha(this.enableAlpha);
        this.tvAlphaNum.setAlpha(this.enableAlpha);
        this.alphaSeekBar.setAlpha(this.enableAlpha);
        this.fontRadioButton.setEnabled(true);
        this.giftButton.setAlpha(this.enableAlpha);
        this.lotteryButton.setAlpha(this.enableAlpha);
        for (int i = 0; i < this.fontRadioButton.getChildCount(); i++) {
            this.fontRadioButton.getChildAt(i).setEnabled(true);
        }
    }

    private void init() {
        BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
        this.setting = barrageSettingLIZ;
        if (barrageSettingLIZ == null || barrageSettingLIZ.getBarrageArea() == null || this.setting.getFontSize() == null) {
            this.setting = getDefaultSetting();
        }
        this.historySetting = copy(this.setting);
        if (InterfaceC1584170rDY.LJI.LIZ().booleanValue()) {
            this.tmpArea = this.setting.getBarrageArea();
            this.setting.setBarrageArea(BarrageSettingArea.CLOSE);
        } else if (this.setting.getBarrageArea().equals(BarrageSettingArea.CLOSE)) {
            this.setting.setBarrageArea(BarrageSettingArea.HALF);
        }
        InterfaceC1599400rc7 interfaceC1599400rc7LIZIZ = C1578090r3k.LIZIZ();
        if (interfaceC1599400rc7LIZIZ != null) {
            this.inCarnival = interfaceC1599400rc7LIZIZ.jZ0().getValue().booleanValue();
            this.disposable = interfaceC1599400rc7LIZIZ.jZ0().onValueChanged().subscribe(new AConsumerS119S0100000_32(this, 454));
        }
        setUIState(this.setting);
    }

    public void showDialog(Context context) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    private int alpha2seekbar(float f) {
        return (int) ((f - 20.0f) / ((this.MAX - 20) / this.MAX_F));
    }

    public static void com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LandscapeBarrageSettingDialog landscapeBarrageSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeBarrageSettingDialog, false);
        }
        landscapeBarrageSettingDialog.com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LandscapeBarrageSettingDialog landscapeBarrageSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeBarrageSettingDialog, true);
        }
        landscapeBarrageSettingDialog.com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LandscapeBarrageSettingDialog landscapeBarrageSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeBarrageSettingDialog, false);
        }
        landscapeBarrageSettingDialog.com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog__onStop$___twin___();
    }

    public float seekbar2alpha(int i) {
        return (((this.MAX - 20) / this.MAX_F) * i) + 20.0f;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(Boolean bool) {
        if (bool == null) {
            return;
        }
        this.inCarnival = bool.booleanValue();
        BarrageSetting barrageSetting = this.setting;
        if (barrageSetting != null) {
            setUIState(barrageSetting);
        }
    }

    private void sendBarragePanelShowInfo(BarrageSetting barrageSetting) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_landscape_barrage_settings_panel_show", getSettingInfo(barrageSetting), C274780Aj3.class, IRoom.class);
    }

    private void sendBarrageSettingChangeInfo(BarrageSetting barrageSetting) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_landscape_barrage_settings_change", getSettingInfo(barrageSetting), new C274780Aj3(), IRoom.class);
    }

    public void storeLocalSetting(BarrageSetting barrageSetting) {
        BarrageSettingArea barrageSettingArea;
        if (barrageSetting.isNeedRollback() && (barrageSettingArea = this.tmpArea) != null) {
            barrageSetting.setBarrageArea(barrageSettingArea);
        }
        PluginProperty<BarrageSetting> pluginProperty = InterfaceC1584170rDY.LIZLLL;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, barrageSetting);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    private BarrageSetting copy(BarrageSetting barrageSetting) {
        BarrageSetting barrageSetting2 = new BarrageSetting();
        barrageSetting2.setBarrageArea(barrageSetting.getBarrageArea());
        barrageSetting2.setFontSize(barrageSetting.getFontSize());
        barrageSetting2.setAlpha(barrageSetting.getAlpha());
        barrageSetting2.setGiftOpen(barrageSetting.isGiftOpen());
        barrageSetting2.setChatChannelOpen(barrageSetting.isChatChannelOpen());
        barrageSetting2.setNeedRollback(barrageSetting.isNeedRollback());
        return barrageSetting2;
    }

    public void sendLotteryButtonClick(boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("mute_barrage_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_landscape_mute_lottery_barrage_click", map, C274780Aj3.class, IRoom.class);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_barrage_setting_LandscapeBarrageSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    private void disableBottomPanel(boolean z) {
        if (z) {
            this.setting.setBarrageArea(BarrageSettingArea.CLOSE);
        }
        this.halfPanel.setIsIntercept(true);
        this.fontRadioButton.clearCheck();
        this.tvFontsize.setAlpha(this.disableFontAlpha);
        this.tvAlpha.setAlpha(this.disableFontAlpha);
        this.tvGift.setAlpha(this.disableFontAlpha);
        this.tvLottery.setAlpha(this.disableFontAlpha);
        this.tvAlphaNum.setAlpha(this.disableFontAlpha);
        this.alphaSeekBar.setAlpha(this.disableComponentAlpha);
        this.fontRadioButton.setEnabled(false);
        this.giftButton.setAlpha(this.disableComponentAlpha);
        this.lotteryButton.setAlpha(this.disableComponentAlpha);
        for (int i = 0; i < this.fontRadioButton.getChildCount(); i++) {
            this.fontRadioButton.getChildAt(i).setEnabled(false);
        }
    }

    public static void sendBarrageSettingClickInfo(HashMap<String, String> map) {
        HashMap map2 = new HashMap();
        if (ServiceManager.getService(IInteractivityInjectService.class) != null) {
            ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).appendCastSDKLogCommonParams(map2);
        }
        if (map != null) {
            map2.put("position", map.get("position"));
            map2.put("live_type", map.get("live_type"));
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_landscape_barrage_settings_click", map2, new C274780Aj3(), IRoom.class);
    }

    private Map<String, String> getSettingInfo(BarrageSetting barrageSetting) {
        String str;
        Object obj;
        String str2;
        HashMap map = new HashMap();
        if (this.setting == null) {
            return map;
        }
        int i = C1602260rgj.LIZ[barrageSetting.getBarrageArea().ordinal()];
        String str3 = "null";
        String str4 = "close";
        if (i == 1) {
            str = "close";
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    str = "null";
                } else {
                    str = "full_screen";
                }
            } else {
                str = "half";
            }
        } else {
            str = "top";
        }
        map.put("barrage_position", str);
        int i2 = C1602260rgj.LIZIZ[barrageSetting.getFontSize().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    str3 = "large";
                }
            } else {
                str3 = "medium";
            }
        } else {
            str3 = "small";
        }
        map.put("barrage_size", str3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(barrageSetting.getAlpha());
        sb.append("");
        map.put("opacity", StringBuilderCache.release(sb));
        if (!barrageSetting.isGiftOpen()) {
            obj = "close";
        } else {
            obj = "open";
        }
        map.put("gift_message", obj);
        if (this.isChanged) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_change", str2);
        if (this.enableLotterySetting) {
            if (barrageSetting.isLotteryOpen()) {
                str4 = "open";
            }
            map.put("lottery_message", str4);
        }
        return map;
    }

    public void setUIState(BarrageSetting barrageSetting) {
        BarrageSettingArea barrageArea = barrageSetting.getBarrageArea();
        int i = C1602260rgj.LIZ[barrageArea.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.areaFull.setChecked(true);
                    }
                } else {
                    this.areaHalf.setChecked(true);
                }
            } else {
                this.areaTop.setChecked(true);
            }
        } else {
            this.areaClose.setChecked(true);
        }
        int i2 = C1602260rgj.LIZIZ[barrageSetting.getFontSize().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    this.fontBig.setChecked(true);
                }
            } else {
                this.fontMid.setChecked(true);
            }
        } else {
            this.fontSmall.setChecked(true);
        }
        float alpha = barrageSetting.getAlpha();
        this.alphaSeekBar.setProgress(alpha2seekbar(alpha));
        TextView textView = this.tvAlphaNum;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((int) alpha);
        sb.append("%");
        textView.setText(StringBuilderCache.release(sb));
        this.giftButton.setChecked(barrageSetting.isGiftOpen());
        ToggleButton toggleButton = this.lotteryButton;
        if (C944420aZh.LIZ() || !barrageSetting.isLotteryOpen()) {
            z = false;
        }
        toggleButton.setChecked(z);
        BarrageSettingArea barrageSettingArea = BarrageSettingArea.CLOSE;
        if (!barrageArea.equals(barrageSettingArea) && !this.inCarnival) {
            enableBottomPanel();
        } else {
            disableBottomPanel(barrageArea.equals(barrageSettingArea));
        }
        RxBus.LIZJ().LIZ(new C1603280riN(barrageSetting));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.enableLotterySetting) {
            ScrollView scrollView = new ScrollView(getContext());
            scrollView.addView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3e18, (ViewGroup) null));
            this.mRootView = scrollView;
        } else {
            this.mRootView = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3e18, (ViewGroup) null);
        }
        if (Build.VERSION.SDK_INT > 23) {
            this.mRootView.setBackgroundResource(R.drawable.__res_0x7f08600e);
        } else {
            this.mRootView.setBackgroundResource(R.drawable.__res_0x7f0863a4);
        }
        setContentView(this.mRootView);
        getWindow().setLayout((int) UIUtils.dip2Px(getContext(), this.DIALOG_WIDTH), -1);
        getWindow().setGravity(8388613);
        this.fontRadioButton = (RadioGroup) findViewById(R.id.o6d);
        this.areaRadioButton = (RadioGroup) findViewById(R.id.o1j);
        this.defaultButton = (Button) findViewById(R.id.o1__res_0x7f0a6438);
        this.alphaSeekBar = (SeekBar) findViewById(R.id.o1z);
        this.giftButton = (ToggleButton) findViewById(R.id.o17);
        this.lotteryButton = (ToggleButton) findViewById(R.id.o18);
        this.fontBig = (RadioButton) findViewById(R.id.o14);
        this.fontMid = (RadioButton) findViewById(R.id.o15);
        this.fontSmall = (RadioButton) findViewById(R.id.o16);
        this.areaClose = (RadioButton) findViewById(R.id.o19);
        this.areaTop = (RadioButton) findViewById(R.id.o1__res_0x7f0a643b);
        this.areaHalf = (RadioButton) findViewById(R.id.o1__res_0x7f0a643a);
        this.areaFull = (RadioButton) findViewById(R.id.o1_);
        this.halfPanel = (InterceptLinearLayout) findViewById(R.id._0_j_res_0x7f0ab187);
        this.tvBlankArea = (TextView) findViewById(R.id._09c_res_0x7f0ab108);
        this.tvAlphaNum = (TextView) findViewById(R.id.o10);
        this.tvFontsize = (TextView) findViewById(R.id._09d_res_0x7f0ab109);
        this.tvAlpha = (TextView) findViewById(R.id._09b_res_0x7f0ab107);
        this.tvGift = (TextView) findViewById(R.id._09e_res_0x7f0ab10a);
        this.tvLottery = (TextView) findViewById(R.id._09g_res_0x7f0ab10c);
        View viewFindViewById = findViewById(R.id._09f_res_0x7f0ab10b);
        this.lotterySettingContainer = viewFindViewById;
        if (!this.enableLotterySetting) {
            viewFindViewById.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvBlankArea, new ACListenerS40S0100000_2(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
        C1283204tP.LIZ(this);
    }

    public LandscapeBarrageSettingDialog(Context context, Boolean bool) {
        super(context, R.style.__res_0x7f120ba2);
        this.DIALOG_WIDTH = 340;
        this.enableLotterySetting = C1414580mo1.LIZ.getValue().booleanValue();
        this.isChanged = false;
        this.minAlpha = 20;
        this.disableComponentAlpha = 0.5f;
        this.disableFontAlpha = 0.34f;
        this.enableAlpha = 1.0f;
        this.extraParams = null;
        this.MAX = 100;
        this.MAX_F = 100.0f;
        this.onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: X.0riP
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                LandscapeBarrageSettingDialog landscapeBarrageSettingDialog = this.a;
                landscapeBarrageSettingDialog.storeLocalSetting(landscapeBarrageSettingDialog.setting);
                RxBus.LIZJ().LIZ(new C1603280riN(this.a.setting));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                TextView textView = this.a.tvAlphaNum;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((int) this.a.seekbar2alpha(i));
                sb.append("%");
                textView.setText(StringBuilderCache.release(sb));
                LandscapeBarrageSettingDialog landscapeBarrageSettingDialog = this.a;
                landscapeBarrageSettingDialog.setting.setAlpha(landscapeBarrageSettingDialog.seekbar2alpha(i));
            }
        };
    }

    public LandscapeBarrageSettingDialog(Context context, Boolean bool, HashMap<String, String> map) {
        super(context, R.style.__res_0x7f120ba2);
        this.DIALOG_WIDTH = 340;
        this.enableLotterySetting = C1414580mo1.LIZ.getValue().booleanValue();
        this.isChanged = false;
        this.minAlpha = 20;
        this.disableComponentAlpha = 0.5f;
        this.disableFontAlpha = 0.34f;
        this.enableAlpha = 1.0f;
        this.MAX = 100;
        this.MAX_F = 100.0f;
        this.onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: X.0riP
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                LandscapeBarrageSettingDialog landscapeBarrageSettingDialog = this.a;
                landscapeBarrageSettingDialog.storeLocalSetting(landscapeBarrageSettingDialog.setting);
                RxBus.LIZJ().LIZ(new C1603280riN(this.a.setting));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                TextView textView = this.a.tvAlphaNum;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((int) this.a.seekbar2alpha(i));
                sb.append("%");
                textView.setText(StringBuilderCache.release(sb));
                LandscapeBarrageSettingDialog landscapeBarrageSettingDialog = this.a;
                landscapeBarrageSettingDialog.setting.setAlpha(landscapeBarrageSettingDialog.seekbar2alpha(i));
            }
        };
        this.extraParams = map;
    }

    public static InterfaceC1674906aO open(DataCenter dataCenter, Context context, HashMap<String, String> map) {
        InterfaceC1584170rDY.LIZLLL.LIZ().setNeedRollback(InterfaceC1584170rDY.LJI.LIZ().booleanValue());
        sendBarrageSettingClickInfo(map);
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && iRoomContextService.getRoomDataContext(dataCenter, 0L).LLFZ() == Boolean.TRUE) {
            VSLiveLandscapeBarrageSettingDialog.Companion.getClass();
            C1603180riD.LIZ(context, dataCenter, "");
            return null;
        }
        LandscapeBarrageSettingDialog landscapeBarrageSettingDialog = new LandscapeBarrageSettingDialog(context, Boolean.FALSE);
        Window window = landscapeBarrageSettingDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        if (!landscapeBarrageSettingDialog.isDialogShowing()) {
            landscapeBarrageSettingDialog.showDialog(context);
        }
        return landscapeBarrageSettingDialog;
    }
}
