package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.ab.PlayerTypeAbConfig;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.aweme.simkit.model.hwdec.PlayerTypeAbConfigV2;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;

/* renamed from: X.13Pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20048913Pw {
    public static final /* synthetic */ int LIZ = 0;

    static {
        ABManager.getInstance().getBooleanValue(true, "player_refactor", 31744, false);
    }

    public static PlayerTypeAbConfig LIZ() {
        PlayerTypeAbConfigV2 decodeType;
        int i;
        int i2;
        try {
            int i3 = 0;
            PlayerTypeAbConfig playerTypeAbConfig = (PlayerTypeAbConfig) ABManager.getInstance().getValue(false, "player_type_v2", 31744, PlayerTypeAbConfig.class);
            RateSettingsResponse rateSettingsResponse = VideoBitRateABManager.f.a;
            if (rateSettingsResponse != null && (decodeType = rateSettingsResponse.getDecodeType()) != null) {
                PlayerTypeAbConfig playerTypeAbConfig2 = new PlayerTypeAbConfig();
                int i4 = decodeType.LIZ;
                if (i4 != -1) {
                    playerTypeAbConfig2.LIZ = i4;
                } else {
                    if (playerTypeAbConfig == null) {
                        i = 0;
                    } else {
                        i = playerTypeAbConfig.LIZ;
                    }
                    playerTypeAbConfig2.LIZ = i;
                }
                if (decodeType.LIZ() != -1) {
                    playerTypeAbConfig2.LIZJ = decodeType.LIZ();
                } else {
                    if (playerTypeAbConfig == null) {
                        i2 = 0;
                    } else {
                        i2 = playerTypeAbConfig.LIZJ;
                    }
                    playerTypeAbConfig2.LIZJ = i2;
                }
                int i5 = decodeType.LIZIZ;
                if (i5 != -1) {
                    playerTypeAbConfig2.LIZIZ = i5;
                    return playerTypeAbConfig2;
                }
                if (playerTypeAbConfig != null) {
                    i3 = playerTypeAbConfig.LIZIZ;
                }
                playerTypeAbConfig2.LIZIZ = i3;
                return playerTypeAbConfig2;
            }
            return playerTypeAbConfig;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pla94", "gplatyabcon", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
