package X;

import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.settings.PlayerConfig;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.ttvideoengine.Resolution;
import kotlin.jvm.JvmStatic;

/* renamed from: X.18uM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21475518uM {
    public static final Resolution LIZ = Resolution.SuperHigh;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final Resolution LIZ(VideoAd videoAd) {
        String strLJJIJIIJI;
        PlayerConfig playerConfig;
        String strLJIJI;
        PlayerConfig playerConfig2;
        String strLJIJI2;
        SdkAbTestParams sdkAbTestParams;
        if (C21475418uL.LIZ(videoAd)) {
            return Resolution.Auto;
        }
        if (videoAd == null || (sdkAbTestParams = videoAd.getSdkAbTestParams()) == null || (strLJJIJIIJI = sdkAbTestParams.LJJIJIIJI()) == null || strLJJIJIIJI.length() <= 0) {
            strLJJIJIIJI = null;
        }
        if (strLJJIJIIJI != null) {
            String strLJJIJIIJI2 = videoAd.getSdkAbTestParams().LJJIJIIJI();
            if (strLJJIJIIJI2 != null) {
                switch (strLJJIJIIJI2.hashCode()) {
                    case 1572835:
                        if (strLJJIJIIJI2.equals("360p")) {
                            return Resolution.Standard;
                        }
                        break;
                    case 1604548:
                        if (strLJJIJIIJI2.equals("480p")) {
                            return Resolution.High;
                        }
                        break;
                    case 1630495:
                        if (strLJJIJIIJI2.equals("540p")) {
                            return Resolution.H_High;
                        }
                        break;
                    case 1688155:
                        if (strLJJIJIIJI2.equals("720p")) {
                            return Resolution.SuperHigh;
                        }
                        break;
                    case 46737913:
                        if (strLJJIJIIJI2.equals("1080p")) {
                            return Resolution.ExtremelyHigh;
                        }
                        break;
                }
            }
            return LIZ;
        }
        BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
        BDARSettingsModel settings = bDARSettingsManager.getSettings();
        if (settings != null && (playerConfig = settings.getPlayerConfig()) != null && (strLJIJI = playerConfig.LJIJI()) != null && strLJIJI.length() > 0) {
            BDARSettingsModel settings2 = bDARSettingsManager.getSettings();
            if (settings2 != null && (playerConfig2 = settings2.getPlayerConfig()) != null && (strLJIJI2 = playerConfig2.LJIJI()) != null) {
                switch (strLJIJI2.hashCode()) {
                    case 1572835:
                        if (strLJIJI2.equals("360p")) {
                            return Resolution.Standard;
                        }
                        break;
                    case 1604548:
                        if (strLJIJI2.equals("480p")) {
                            return Resolution.High;
                        }
                        break;
                    case 1630495:
                        if (strLJIJI2.equals("540p")) {
                            return Resolution.H_High;
                        }
                        break;
                    case 1688155:
                        if (strLJIJI2.equals("720p")) {
                            return Resolution.SuperHigh;
                        }
                        break;
                    case 46737913:
                        if (strLJIJI2.equals("1080p")) {
                            return Resolution.ExtremelyHigh;
                        }
                        break;
                }
            }
            return LIZ;
        }
        return LIZ;
    }
}
