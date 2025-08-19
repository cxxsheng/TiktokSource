package X;

import com.ss.android.ugc.aweme.player.sdk.util.MediaCodecUtil;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.13Vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20062613Vd {
    public static Boolean LIZ;
    public static int LIZIZ;
    public static Boolean LIZJ;

    public static boolean LIZIZ() {
        if (!PlayerSettingCenter.INSTANCE.getEnableOddOpt()) {
            return LIZJ();
        }
        Boolean bool = LIZJ;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zLIZJ = LIZJ();
        LIZJ = Boolean.valueOf(zLIZJ);
        return zLIZJ;
    }

    public static boolean LIZJ() {
        boolean z;
        boolean z2;
        if (SimPlayerConfigCenter.instance().playerConfig().getPlayerType() == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean zEnableForceUseH264CheckPolicy = SimPlayerConfigCenter.instance().playerConfig().enableForceUseH264CheckPolicy();
        boolean zEnableByteVc1FailCheckCountPolicy = SimPlayerConfigCenter.instance().playerConfig().enableByteVc1FailCheckCountPolicy();
        if (!SimPlayerConfigCenter.instance().playerConfig().enableForceUseH264Global()) {
            if (!z || !zEnableForceUseH264CheckPolicy) {
                return false;
            }
            if (LIZ == null) {
                if (MediaCodecUtil.LIZ == null) {
                    if (C20063013Vh.LIZ(new C20062813Vf(), new C20062713Ve("video/hevc")) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    MediaCodecUtil.LIZ = Boolean.valueOf(z2);
                }
                Boolean boolValueOf = Boolean.valueOf(MediaCodecUtil.LIZ.booleanValue());
                LIZ = boolValueOf;
                if (!boolValueOf.booleanValue()) {
                    C20059413Tx.LJII().ensureNotReachHere(new Exception(), "hevc not supported.");
                }
            }
            if (LIZ.booleanValue() && (!zEnableByteVc1FailCheckCountPolicy || LIZIZ <= 3)) {
                return false;
            }
        }
        return true;
    }

    public static SimVideoUrlModel LIZ(SimVideo simVideo, PlayerConfig.Type type) {
        return SimPlayerConfigCenter.instance().playerConfig().getVideoPlayAddr(simVideo, type);
    }
}
