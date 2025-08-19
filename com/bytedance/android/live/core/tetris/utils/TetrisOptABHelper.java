package com.bytedance.android.live.core.tetris.utils;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class TetrisOptABHelper {
    public static final TetrisOptABHelper INSTANCE = new TetrisOptABHelper();
    public static final int LIZ;
    public static final Boolean LIZIZ;

    public final boolean enablePreload() {
        if ((LIZ & 8) > 0) {
            return true;
        }
        return false;
    }

    public final boolean enablePreloadForTetrisLayoutInRoom() {
        if ((LIZ & 15) > 0) {
            return true;
        }
        return false;
    }

    public final boolean enableRecyclable() {
        if ((LIZ & 2) > 0) {
            return true;
        }
        return false;
    }

    static {
        Integer value = LiveInfraSettingKeys.LIVE_TETRIS_OPT.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.intValue();
        LIZIZ = LiveInfraSettingKeys.LIVE_FIX_ASYNC_INFLATER_LEAK.getValue();
    }
}
