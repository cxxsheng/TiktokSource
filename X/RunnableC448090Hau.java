package X;

import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC448090Hau implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C450030He2 a;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        C450030He2 c450030He2 = this.a;
        AudioManager audioManager = (AudioManager) C0HAY.LIZ.getSystemService("audio");
        c450030He2.getClass();
        final JSONObject jSONObject = new JSONObject();
        if (audioManager != null) {
            c450030He2.add(jSONObject, "cur_call_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 0));
            c450030He2.add(jSONObject, "max_call_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 0));
            c450030He2.add(jSONObject, "cur_ring_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 2));
            c450030He2.add(jSONObject, "max_ring_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 2));
            c450030He2.add(jSONObject, "cur_music_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3));
            c450030He2.add(jSONObject, "max_music_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3));
            c450030He2.add(jSONObject, "cur_alarm_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 4));
            c450030He2.add(jSONObject, "max_alarm_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 4));
            c450030He2.add(jSONObject, "cur_notification_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 5));
            c450030He2.add(jSONObject, "max_notification_voice", GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 5));
            c450030He2.add(jSONObject, "ring_mode", audioManager.getRingerMode());
        }
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hdz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                InterfaceC449980Hdx iSignalReporter = C0HZ3.LJIJJLI.LJIILL().getISignalReporter();
                C450030He2 c450030He22 = this.b.a;
                C450090He8 c450090He8 = c450030He22.a;
                c450030He22.getClass();
                ((C449950Hdu) iSignalReporter).LJJ(c450090He8, "ringtones_info", this.b.a.b, jSONObject);
            }
        });
    }

    public RunnableC448090Hau(C450030He2 c450030He2) {
        this.a = c450030He2;
    }
}
