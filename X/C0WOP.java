package X;

import android.app.Activity;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.layer.gesture.widget.VolumeToastDialog;

/* renamed from: X.0WOP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WOP {
    public AudioManager LIZ;
    public VolumeToastDialog LIZIZ;
    public final Activity LIZJ;

    public final void LIZIZ() {
        Activity activity;
        if (this.LIZ == null && (activity = this.LIZJ) != null) {
            this.LIZ = (AudioManager) activity.getSystemService("audio");
        }
    }

    public final void LIZ() {
        LIZIZ();
        AudioManager audioManager = this.LIZ;
        if (audioManager != null) {
            try {
                audioManager.adjustStreamVolume(3, 0, 8);
                LIZJ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.ges.vol3", "adjustSame", "java/lang/Exception", ProfileManager.VERSION);
                Logger.throwException(e);
            }
        }
    }

    public final void LIZJ() {
        LIZIZ();
        AudioManager audioManager = this.LIZ;
        if (audioManager == null) {
            return;
        }
        try {
            VolumeToastDialog volumeToastDialog = this.LIZIZ;
            if (volumeToastDialog == null) {
                VolumeToastDialog volumeToastDialogBuildVolumeToasDialog = VolumeToastDialog.buildVolumeToasDialog(this.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3), GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.LIZ, 3));
                this.LIZIZ = volumeToastDialogBuildVolumeToasDialog;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(volumeToastDialogBuildVolumeToasDialog);
                return;
            }
            volumeToastDialog.showCurrentVolumeByKeyDown(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.ges.vol3", "refreshCurrentVolume", "java/lang/Exception", ProfileManager.VERSION);
            Logger.throwException(e);
        }
    }

    public C0WOP(Window window, Activity activity) {
        this.LIZJ = activity;
        final Window.Callback callback = window.getCallback();
        window.setCallback(new WindowCallbackC1907230zcc(callback) { // from class: X.0WOQ
            @Override // X.WindowCallbackC1907230zcc, android.view.Window.Callback
            public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                boolean z;
                int keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                Activity activity2 = this.b.LIZJ;
                if (activity2 != null && !activity2.isFinishing()) {
                    C0WOP c0wop = this.b;
                    if (keyCode != 24) {
                        if (keyCode != 25) {
                            VolumeToastDialog volumeToastDialog = c0wop.LIZIZ;
                            if (volumeToastDialog != null && volumeToastDialog.isShowing()) {
                                c0wop.LIZIZ.dismissVolumeToastDialog();
                            }
                        } else {
                            if (z) {
                                c0wop.LIZIZ();
                                AudioManager audioManager = c0wop.LIZ;
                                if (audioManager == null) {
                                    return true;
                                }
                                try {
                                    audioManager.adjustStreamVolume(3, -1, 8);
                                    c0wop.LIZJ();
                                    return true;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.ges.vol3", "subVolume", "java/lang/Exception", ProfileManager.VERSION);
                                    Logger.throwException(e);
                                    return true;
                                }
                            }
                            c0wop.LIZ();
                            return true;
                        }
                    } else {
                        if (z) {
                            c0wop.LIZIZ();
                            AudioManager audioManager2 = c0wop.LIZ;
                            if (audioManager2 == null) {
                                return true;
                            }
                            try {
                                int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager2, 3) + 1;
                                int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(c0wop.LIZ, 3);
                                c0wop.LIZ.adjustStreamVolume(3, 1, 4);
                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(c0wop.LIZ, 3) < iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume && iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume <= iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume) {
                                    VolumeToastDialog volumeToastDialog2 = c0wop.LIZIZ;
                                    if (volumeToastDialog2 != null && volumeToastDialog2.isShowing()) {
                                        c0wop.LIZIZ.dismissVolumeToastDialog();
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(c0wop.LIZ, 3, iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume, 1);
                                    return true;
                                }
                                c0wop.LIZJ();
                                return true;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.videoshop.lay1.ges.vol3", "addVolume", "java/lang/Exception", ProfileManager.VERSION);
                                Logger.throwException(e2);
                                return true;
                            }
                        }
                        c0wop.LIZ();
                        return true;
                    }
                }
                if (super.dispatchKeyEvent(keyEvent)) {
                    return true;
                }
                return false;
            }
        });
    }
}
