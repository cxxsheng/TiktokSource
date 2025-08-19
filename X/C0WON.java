package X;

import android.app.Activity;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.ixigua.commonui.view.volume.VolumeToastDialog;

/* renamed from: X.0WON, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WON {
    public AudioManager LIZ;
    public VolumeToastDialog LIZIZ;
    public final Activity LIZJ;

    public final void LIZ() {
        Activity activity;
        if (this.LIZ == null && (activity = this.LIZJ) != null) {
            this.LIZ = (AudioManager) activity.getSystemService("audio");
        }
    }

    public final void LIZIZ() {
        LIZ();
        AudioManager audioManager = this.LIZ;
        if (audioManager == null) {
            return;
        }
        try {
            if (this.LIZIZ == null) {
                this.LIZIZ = VolumeToastDialog.buildVolumeToasDialog(this.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3), GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.LIZ, 3));
            }
            this.LIZIZ.showCurrentVolumeByKeyDown(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.LIZ, 3));
        } catch (Exception e) {
            Logger.throwException(e);
        }
    }

    public C0WON(Window window, Activity activity) {
        this.LIZJ = activity;
        final Window.Callback callback = window.getCallback();
        window.setCallback(new WindowCallbackC1907220zcb(callback) { // from class: X.0WOO
            @Override // X.WindowCallbackC1907220zcb, android.view.Window.Callback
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
                    C0WON c0won = this.b;
                    if (keyCode != 24) {
                        if (keyCode != 25) {
                            VolumeToastDialog volumeToastDialog = c0won.LIZIZ;
                            if (volumeToastDialog != null && volumeToastDialog.isShowing()) {
                                c0won.LIZIZ.dismissVolumeToastDialog();
                            }
                        } else {
                            if (z) {
                                c0won.LIZ();
                                AudioManager audioManager = c0won.LIZ;
                                if (audioManager == null) {
                                    return true;
                                }
                                try {
                                    audioManager.adjustStreamVolume(3, -1, 8);
                                    c0won.LIZIZ();
                                    return true;
                                } catch (Exception e) {
                                    Logger.throwException(e);
                                    return true;
                                }
                            }
                            c0won.LIZ();
                            AudioManager audioManager2 = c0won.LIZ;
                            if (audioManager2 == null) {
                                return true;
                            }
                            try {
                                audioManager2.adjustStreamVolume(3, 0, 8);
                                c0won.LIZIZ();
                                return true;
                            } catch (Exception e2) {
                                Logger.throwException(e2);
                                return true;
                            }
                        }
                    } else {
                        if (z) {
                            c0won.LIZ();
                            AudioManager audioManager3 = c0won.LIZ;
                            if (audioManager3 == null) {
                                return true;
                            }
                            try {
                                int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager3, 3) + 1;
                                int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(c0won.LIZ, 3);
                                c0won.LIZ.adjustStreamVolume(3, 1, 4);
                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(c0won.LIZ, 3) < iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume && iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume <= iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume) {
                                    VolumeToastDialog volumeToastDialog2 = c0won.LIZIZ;
                                    if (volumeToastDialog2 != null && volumeToastDialog2.isShowing()) {
                                        c0won.LIZIZ.dismissVolumeToastDialog();
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(c0won.LIZ, 3, iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume, 1);
                                    return true;
                                }
                                c0won.LIZIZ();
                                return true;
                            } catch (Exception e3) {
                                Logger.throwException(e3);
                                return true;
                            }
                        }
                        c0won.LIZ();
                        AudioManager audioManager4 = c0won.LIZ;
                        if (audioManager4 == null) {
                            return true;
                        }
                        try {
                            audioManager4.adjustStreamVolume(3, 0, 8);
                            c0won.LIZIZ();
                            return true;
                        } catch (Exception e4) {
                            Logger.throwException(e4);
                            return true;
                        }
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
