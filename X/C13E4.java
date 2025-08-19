package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.experiment.MusicComponentStopByVolumePercentExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.13E4, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13E4 {
    public static String LIZ(int i) {
        return i == 22 ? "homepage_familiar" : i == 0 ? "homepage_hot" : i == 2000 ? "others_homepage" : "unconsidered_page";
    }

    public static boolean LJ() {
        return C1690670tzK.LJII().isPlaying();
    }

    public static String LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String lastDeeplinkSchema = DeepLinkServiceImpl.LIZ().getLastDeeplinkSchema();
        List<String> pathSegments = Uri.parse(lastDeeplinkSchema).getPathSegments();
        int i = 0;
        while (true) {
            if (i >= pathSegments.size()) {
                break;
            }
            if (TextUtils.equals(pathSegments.get(i), str)) {
                if (pathSegments.get(i) != null) {
                    return lastDeeplinkSchema.substring(0, Math.min(100, lastDeeplinkSchema.length()));
                }
            } else {
                i++;
            }
        }
        return null;
    }

    public static Boolean LIZLLL(Context context) {
        Lazy lazy = MusicComponentStopByVolumePercentExp.LIZ;
        if (((Number) lazy.getValue()).floatValue() >= 0.0f) {
            int currentMusicVolume = AudioUtils.getCurrentMusicVolume(context);
            int musicMaxVolume = AudioUtils.getMusicMaxVolume(context);
            if (currentMusicVolume >= 0 && musicMaxVolume > 0 && currentMusicVolume / musicMaxVolume < ((Number) lazy.getValue()).floatValue()) {
                return Boolean.TRUE;
            }
        }
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("static");
        if (c19948612ufLJIIL == null) {
            return Boolean.FALSE;
        }
        Object objLJFF = c19948612ufLJIIL.LJFF("is_mute", null);
        if (objLJFF instanceof Integer) {
            boolean z = true;
            if (((Integer) objLJFF).intValue() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    public static boolean LIZJ(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null) {
            return false;
        }
        InterfaceC1669460tR7 speedService = FeedPinchService.INSTANCE.getSpeedService();
        if (speedService != null) {
            return "mandatory_ad".equals(speedService.LJIIJ(aweme, str));
        }
        if (!aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isHardAd()) {
            return false;
        }
        return true;
    }

    public static void LJFF(int i, Long l) {
        if (Long.valueOf(System.currentTimeMillis()).longValue() - l.longValue() < PageSessionHandleDelay.DEFAULT) {
            String strLIZ = LIZ(i);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", strLIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("reply_friend_im_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.FamiliarPageQuickReplyHelperKt", "com.ss.android.ugc.aweme.share.FamiliarPageQuickReplyHelperKt", "logReplyClose", "(Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }
}
