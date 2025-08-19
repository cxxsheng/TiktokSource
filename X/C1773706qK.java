package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* renamed from: X.06qK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1773706qK {
    public static boolean LIZLLL() {
        if (LIZJ() && LIZIZ() && !LivePluginProperties.HAS_SHOW_ANCHOR_BACKTRACK.LIZ().booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        C1773906qM c1773906qM = C1773906qM.LIZ;
        if (c1773906qM.getValue().intValue() != 2 && c1773906qM.getValue().intValue() != 3) {
            if ((LiveMode.VIDEO != null && LiveMode.THIRD_PARTY != null) || C1773806qL.LIZ.getValue().intValue() != 1 || !LivePluginProperties.LIVE_ANCHOR_BACKTRACK_SWITCH.LIZ().booleanValue()) {
                return false;
            }
            return true;
        }
        if (LiveMode.VIDEO != null && LiveMode.THIRD_PARTY != null) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ() {
        C1773906qM c1773906qM = C1773906qM.LIZ;
        if (c1773906qM.getValue().intValue() != 2 && c1773906qM.getValue().intValue() != 3) {
            if (!LiveFlavorUtils.isDouyin) {
                return false;
            }
            if ((LiveMode.VIDEO != null && LiveMode.THIRD_PARTY != null) || C1773806qL.LIZ.getValue().intValue() != 1) {
                return false;
            }
            return true;
        }
        if (!LiveFlavorUtils.isDouyin) {
            return false;
        }
        if (LiveMode.VIDEO != null && LiveMode.THIRD_PARTY != null) {
            return false;
        }
        return true;
    }

    public static String LIZ(LiveMode liveMode) {
        if (liveMode == LiveMode.VIDEO) {
            return "video_live";
        }
        if (liveMode == LiveMode.AUDIO) {
            return "voice_live";
        }
        if (liveMode == LiveMode.SCREEN_RECORD) {
            return "game";
        }
        if (liveMode == LiveMode.THIRD_PARTY) {
            return "third_party";
        }
        if (liveMode == LiveMode.OFFICIAL_ACTIVITY) {
            return "official";
        }
        if (liveMode == LiveMode.MEDIA) {
            return "media";
        }
        return "unknown";
    }
}
