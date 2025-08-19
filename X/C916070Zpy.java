package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Zpy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916070Zpy {
    @JvmStatic
    public static final String LIZ(LiveMode liveMode) {
        String str;
        if (liveMode == null || (str = liveMode.sceneName) == null) {
            return "";
        }
        switch (str.hashCode()) {
            case 3165170:
                if (!str.equals("game")) {
                    return "";
                }
                return "game";
            case 93166550:
                if (!str.equals("audio")) {
                    return "";
                }
                return "voice_live";
            case 103772132:
                if (!str.equals("media")) {
                    return "";
                }
                return "media";
            case 112202875:
                if (!str.equals(UGCMonitor.TYPE_VIDEO)) {
                    return "";
                }
                return "video_live";
            case 439491086:
                if (!str.equals("third_party")) {
                    return "";
                }
                return "third_party";
            default:
                return "";
        }
    }
}
