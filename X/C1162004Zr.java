package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* renamed from: X.04Zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1162004Zr {
    public static String LIZIZ(int i) {
        return i != 1 ? i != 2 ? i != 4 ? "unknown" : "mgl" : "applet" : "mini_game";
    }

    public static String LIZ(LiveMode liveMode) {
        if (liveMode != null) {
            int i = C04PJ.LIZ[liveMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return "media";
                            }
                            return "";
                        }
                        return "voice_live";
                    }
                    return "third_party";
                }
                return "game";
            }
            return "video_live";
        }
        return "";
    }
}
