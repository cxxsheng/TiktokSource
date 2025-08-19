package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.JvmStatic;

/* renamed from: X.04Oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1133304Oq {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(LiveMode liveMode) {
        if (liveMode != null) {
            int i = C1133204Op.LIZ[liveMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return "voice_live";
                        }
                        return "";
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
