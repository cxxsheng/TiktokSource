package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.ml.impl.volume.SmartAudioVolumeAdjusterConfig;

@ABKey("smart_audio_volume_adjuster")
/* renamed from: X.133l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199906133l {
    public static SmartAudioVolumeAdjusterConfig LIZ;
    public static boolean LIZIZ;

    public static SmartAudioVolumeAdjusterConfig LIZ() {
        if (!LIZIZ) {
            LIZ = (SmartAudioVolumeAdjusterConfig) ABManager.getInstance().getValueSafely(true, "smart_audio_volume_adjuster", 31744, SmartAudioVolumeAdjusterConfig.class, null);
            LIZIZ = true;
        }
        return LIZ;
    }
}
