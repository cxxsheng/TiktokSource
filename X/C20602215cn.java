package X;

import android.media.AudioManager;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;

/* renamed from: X.15cn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20602215cn {
    public boolean LIZ;
    public AudioManager LIZIZ;
    public C20602315co LIZJ;

    public final void LIZ() {
        if (this.LIZ) {
            if (this.LIZJ == null) {
                this.LIZJ = new C20602315co(this);
            }
            AudioManager audioManager = this.LIZIZ;
            if (audioManager != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, this.LIZJ);
            }
            this.LIZ = false;
        }
    }

    public final void LIZIZ() {
        Integer numValueOf;
        if (this.LIZIZ == null) {
            this.LIZIZ = (AudioManager) ContextCompat.getSystemService(C1740710vI2.LIZJ(), AudioManager.class);
        }
        if (!this.LIZ) {
            if (this.LIZJ == null) {
                this.LIZJ = new C20602315co(this);
            }
            AudioManager audioManager = this.LIZIZ;
            if (audioManager != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, this.LIZJ, 3, 2))) != null && numValueOf.intValue() == 1) {
                this.LIZ = true;
            }
        }
    }
}
