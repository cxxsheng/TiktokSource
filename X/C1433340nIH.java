package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* renamed from: X.0nIH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433340nIH {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(LiveMode liveMode) {
        if (C1433410nIO.LIZ.getValue().booleanValue()) {
            if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.MEDIA) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(LiveMode liveMode) {
        if (C1437850nPY.LIZ.getValue().LIZ() && liveMode == LiveMode.SCREEN_RECORD) {
            return true;
        }
        return false;
    }
}
