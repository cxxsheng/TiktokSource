package X;

import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.ss.android.excitingvideo.live.ILiveService;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.RawLive;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.18sF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21462418sF {
    @JvmStatic
    public static final void LIZ(VideoCacheModel videoCacheModel, int i) {
        BDARSettingsModel settings;
        LiveAd liveAd;
        RawLive rawLive;
        C21484718vq liveRoom;
        ILiveService iLiveService;
        if (videoCacheModel != null && (settings = BDARSettingsManager.INSTANCE.getSettings()) != null && i == settings.LJJIII()) {
            VideoAd videoAd = videoCacheModel.getVideoAd();
            if (!(videoAd instanceof LiveAd) || (liveAd = (LiveAd) videoAd) == null || !liveAd.isDirectLive() || (rawLive = liveAd.getRawLive()) == null || (liveRoom = liveAd.getLiveRoom()) == null || (iLiveService = (ILiveService) BDAServiceManager.getService(ILiveService.class, null)) == null) {
                return;
            }
            iLiveService.preloadPreviewStream(liveRoom, rawLive);
        }
    }
}
