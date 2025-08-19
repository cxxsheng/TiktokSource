package com.bytedance.android.livesdk.config.link;

import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoTalkAudienceUtils {
    public static final VideoTalkAudienceUtils INSTANCE = new VideoTalkAudienceUtils();

    public final boolean audienceShouldShowTeamFightIcon(int i, int i2) {
        return i == 12 && i2 == 4;
    }

    public final boolean checkNeedRestVideoTalkRoomEntrance(int i, int i2, List<Integer> playModes) {
        Intrinsics.checkNotNullParameter(playModes, "playModes");
        if (i == 8 && i2 == 7) {
            return false;
        }
        if (i == 12) {
            if (i2 != 5 && !LinkMicPlayMode.haveDynamicLayoutPlayMode(playModes)) {
                return false;
            }
            return true;
        }
        if (i != 8) {
            return false;
        }
        if (i2 != 1 && i2 != 7 && i2 != 8 && i2 != 102 && i2 != 103) {
            return false;
        }
        return true;
    }
}
