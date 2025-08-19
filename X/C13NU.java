package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.13NU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13NU {
    public static String LIZIZ(SimVideo simVideo) {
        SimVideoUrlModel playAddr;
        if (simVideo != null && (playAddr = simVideo.getPlayAddr()) != null) {
            if (playAddr.getSourceId() == null) {
                return "nullid";
            }
            return playAddr.getSourceId();
        }
        return "null";
    }

    public static int LIZ(int i, int i2, int i3, String str) {
        if (i2 > 0 && i3 > 0 && PlayerSettingCenter.INSTANCE.getPlayerkitResolutionParseFix()) {
            int iMin = Math.min(i2, i3);
            if (iMin >= 2160) {
                return 2160;
            }
            if (iMin >= 1440) {
                return 1440;
            }
            if (iMin >= 1080) {
                return 1080;
            }
            if (iMin >= 720) {
                return OpenOptimizeTakePhotoMaxW.OPTION_W;
            }
            if (iMin >= 540) {
                return 540;
            }
            if (iMin >= 480) {
                return 480;
            }
            return 360;
        }
        if (i >= 70) {
            if (i <= 72) {
                return 2160;
            }
        } else {
            if (i >= 6) {
                if (i <= 7) {
                    return 1440;
                }
            } else if (i >= 2) {
                if (i <= 3) {
                    return 1080;
                }
            }
            if (i >= 10) {
                if (i <= 18) {
                    return OpenOptimizeTakePhotoMaxW.OPTION_W;
                }
                if (i >= 20) {
                    if (i <= 28) {
                        return 540;
                    }
                    if (i >= 30) {
                        if (i <= 38) {
                            return 480;
                        }
                        if (i >= 40 && i <= 48) {
                            return 360;
                        }
                    }
                }
            }
            if (0 != 0) {
                return 0;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.contains("2160")) {
            return 2160;
        }
        if (str.contains("1440")) {
            return 1440;
        }
        if (str.contains("1080")) {
            return 1080;
        }
        if (str.contains("720")) {
            return OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        if (str.contains("540")) {
            return 540;
        }
        if (str.contains("480")) {
            return 480;
        }
        if (str.contains("360")) {
            return 360;
        }
        return 0;
    }
}
