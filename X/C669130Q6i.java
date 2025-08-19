package X;

import com.bytedance.android.live.core.setting.LIVE_AUDIO_SUBTITLE_SETTING;

/* renamed from: X.0Q6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669130Q6i {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            if (numLJI.intValue() == 29 || numLJI.intValue() == 25) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 29 || num.intValue() == 25) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ(boolean z) {
        if (z) {
            if (!LIVE_AUDIO_SUBTITLE_SETTING.INSTANCE.getValue().LIZJ()) {
                return true;
            }
            return false;
        }
        if (!LIVE_AUDIO_SUBTITLE_SETTING.INSTANCE.getValue().LIZLLL()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(boolean z) {
        if (z) {
            if (LIVE_AUDIO_SUBTITLE_SETTING.INSTANCE.getValue().LIZJ()) {
                return true;
            }
            return false;
        }
        if (LIVE_AUDIO_SUBTITLE_SETTING.INSTANCE.getValue().LIZLLL()) {
            return true;
        }
        return false;
    }
}
