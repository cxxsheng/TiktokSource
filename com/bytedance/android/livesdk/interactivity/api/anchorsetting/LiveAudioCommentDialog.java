package com.bytedance.android.livesdk.interactivity.api.anchorsetting;

import X.C04YG;
import X.C1254790ieI;
import X.C1637570sbg;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1621510sBm;
import X.InterfaceC1645106Pm;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveAudioCommentDialog extends AppCompatDialog implements InterfaceC1645106Pm, InterfaceC1621510sBm {
    public LiveSwitchButton audioAutoPlaySwitch;
    public View autoPlaySettingArea;
    public LiveSwitchButton canSendAudioSwitch;
    public DataCenter dataCenter;
    public View rootView;

    @Override // X.InterfaceC1645106Pm
    public void showDialog() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.rootView;
        if (view == null) {
            return;
        }
        this.autoPlaySettingArea = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a7m);
        this.canSendAudioSwitch = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1n);
        this.audioAutoPlaySwitch = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.can);
        LiveSwitchButton liveSwitchButton = this.canSendAudioSwitch;
        Intrinsics.checkNotNull(liveSwitchButton);
        LiveSwitchButton liveSwitchButton2 = this.audioAutoPlaySwitch;
        Intrinsics.checkNotNull(liveSwitchButton2);
        initViews(liveSwitchButton, liveSwitchButton2);
    }

    @Override // X.InterfaceC1645106Pm
    public void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAudioCommentDialog(Context context) {
        super(context, R.style.__res_0x7f120bb7);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3934, (ViewGroup) null);
        this.rootView = viewInflate;
        if (viewInflate == null) {
            return;
        }
        setContentView(viewInflate);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_api_anchorsetting_LiveAudioCommentDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    public final void initViews(LiveSwitchButton canSendAudioSwitch, LiveSwitchButton audioAutoPlaySwitch) {
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(canSendAudioSwitch, "canSendAudioSwitch");
        Intrinsics.checkNotNullParameter(audioAutoPlaySwitch, "audioAutoPlaySwitch");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        canSendAudioSwitch.setOnCheckedChangeListener(this);
        Boolean bool = Boolean.TRUE;
        Object obj = dataCenter.get("data_room_audio_comment_enable", (String) bool);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        canSendAudioSwitch.setChecked(((Boolean) obj).booleanValue());
        audioAutoPlaySwitch.setOnCheckedChangeListener(this);
        Object obj2 = dataCenter.get("data_room_audio_comment_auto_play", (String) bool);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        audioAutoPlaySwitch.setChecked(((Boolean) obj2).booleanValue());
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        if ((value != null && value.isThirdParty) || !canSendAudioSwitch.isChecked()) {
            UIUtils.setViewVisibility(this.autoPlaySettingArea, 4);
        } else {
            UIUtils.setViewVisibility(this.autoPlaySettingArea, 0);
        }
    }

    @Override // X.InterfaceC1621510sBm
    public void onCheckedChanged(LiveSwitchButton liveSwitchButton, boolean z) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Integer numValueOf;
        int i;
        int i2;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && liveSwitchButton != null && (numValueOf = Integer.valueOf(liveSwitchButton.getId())) != null) {
            if (numValueOf.intValue() == R.id.c1n) {
                if (z) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_open_vocal_message", new C274780Aj3(), Room.class);
                    ToastUtil.centerToast(R.string.__res_0x7f119051);
                    i2 = 26;
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11904f);
                    i2 = 27;
                }
                Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch = ((AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class)).updateAudioChatSwitch(value.getId(), i2, 0, null);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableUpdateAudioChatSwitch.compose(new C945080aal()).subscribe(new LiveEmptyObserver());
                if (z && !value.isThirdParty) {
                    UIUtils.setViewVisibility(this.autoPlaySettingArea, 0);
                } else {
                    UIUtils.setViewVisibility(this.autoPlaySettingArea, 4);
                }
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_room_audio_comment_enable", Boolean.valueOf(z));
                    return;
                }
                return;
            }
            if (numValueOf.intValue() != R.id.can) {
                return;
            }
            AudioCommentApi audioCommentApi = (AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class);
            long id = value.getId();
            if (z) {
                i = 28;
            } else {
                i = 29;
            }
            Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch2 = audioCommentApi.updateAudioChatSwitch(id, i, 0, null);
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            observableUpdateAudioChatSwitch2.compose(new C945080aal()).subscribe(new LiveEmptyObserver());
            if (z) {
                C2359291HGy.LIZLLL().sendLog("livesdk_open_vocal_message_autoplay", new C274780Aj3(), Room.class);
            }
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 == null) {
                return;
            }
            dataCenter2.lambda$put$1("data_room_audio_comment_auto_play", Boolean.valueOf(z));
        }
    }
}
