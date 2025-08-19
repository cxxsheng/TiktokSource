package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingSpeed;

/* renamed from: X.076Y, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C076Y {
    public static ReplayBarrageSettingSpeed LIZ(int i) {
        for (ReplayBarrageSettingSpeed replayBarrageSettingSpeed : ReplayBarrageSettingSpeed.values()) {
            if (replayBarrageSettingSpeed.getLevel() == i) {
                return replayBarrageSettingSpeed;
            }
        }
        return ReplayBarrageSettingSpeed.NORMAL;
    }
}
