package X;

import android.media.AudioManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13KB, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13KB implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        int i = C538801wd.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        AudioManager audioManager = (AudioManager) appContextManager.getApplicationContext().getSystemService("audio");
        if (!audioManager.isWiredHeadsetOn() && !audioManager.isBluetoothScoOn() && !audioManager.isBluetoothA2dpOn()) {
            AudioUtils.getCurrentMusicVolume(appContextManager.getApplicationContext());
        }
    }
}
