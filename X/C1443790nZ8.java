package X;

import com.bytedance.android.live.broadcast.model.AudioInteractMode;

/* renamed from: X.0nZ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443790nZ8 {
    public static AudioInteractMode LIZ(int i) {
        for (AudioInteractMode audioInteractMode : AudioInteractMode.values()) {
            if (audioInteractMode.getId() == i) {
                return audioInteractMode;
            }
        }
        return null;
    }
}
