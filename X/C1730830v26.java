package X;

import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.abtest.SystemVolumeToastZeroToastSetting;

/* renamed from: X.0v26, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730830v26 {
    public static void LIZ() {
        AudioManager audioManager;
        Object systemService = C1740710vI2.LIZJ().getSystemService("audio");
        if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3) == 0) {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), (String) SystemVolumeToastZeroToastSetting.LIZ.getValue(), 0, 8);
        }
    }
}
