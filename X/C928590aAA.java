package X;

import com.bytedance.android.livesdkapi.TTLiveService;
import com.ss.android.ugc.aweme.feed.experiment.LivePreviewMultiPlayerOptAB;
import com.ss.android.ugc.aweme.feed.experiment.LivePreviewXtabPlayerOptAB;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.Lazy;

/* renamed from: X.0aAA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928590aAA {
    public static boolean LIZ(String str) {
        if ("homepage_tablive".equals(str)) {
            Lazy lazy = LivePreviewXtabPlayerOptAB.LIZ;
            if (((Boolean) LivePreviewXtabPlayerOptAB.LIZ.getValue()).booleanValue()) {
                return true;
            }
        }
        if ("homepage_hot".equalsIgnoreCase(str) || "homepage_follow".equalsIgnoreCase(str) || "homepage_fresh".equalsIgnoreCase(str) || "homepage_familiar".equals(str)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        if (((Boolean) LivePreviewMultiPlayerOptAB.LIZ.getValue()).booleanValue()) {
            return true;
        }
        if (C927410a8G.LIZ(str)) {
            return ((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_preview_multi_player", Boolean.FALSE)).booleanValue();
        }
        if (TTLiveService.getLiveService() != null) {
            return ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_preview_multi_player", Boolean.FALSE)).booleanValue();
        }
        return false;
    }
}
