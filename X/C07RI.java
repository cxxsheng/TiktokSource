package X;

import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* renamed from: X.07RI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07RI {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(LiveMode liveMode) {
        boolean z;
        if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.SCREEN_RECORD && liveMode != LiveMode.MEDIA) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolLIZ = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_SHOW.LIZ();
        if (!z || !boolLIZ.booleanValue()) {
            return false;
        }
        return true;
    }
}
