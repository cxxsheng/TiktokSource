package X;

import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.video.RewardAdVideoAgent;

/* renamed from: X.18oC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21437318oC {
    public static RewardAdVideoAgent LIZ(VideoAd videoAd) {
        BDARSettingsModel settings;
        InterfaceC21431518nG interfaceC21431518nG;
        C21479818v3 c21479818v3LIZ;
        if (videoAd == null) {
            return null;
        }
        BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
        if (companion.getService(InterfaceC21431518nG.class, null) == null || (settings = BDARSettingsManager.INSTANCE.getSettings()) == null || !settings.LJJIJIIJIL() || (interfaceC21431518nG = (InterfaceC21431518nG) companion.getService(InterfaceC21431518nG.class, null)) == null || (c21479818v3LIZ = interfaceC21431518nG.LIZ()) == null) {
            return null;
        }
        return new RewardAdVideoAgent(videoAd, c21479818v3LIZ);
    }
}
