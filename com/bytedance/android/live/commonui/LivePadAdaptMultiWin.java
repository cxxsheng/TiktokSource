package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import kotlin.jvm.JvmStatic;

/* loaded from: classes52.dex */
public final class LivePadAdaptMultiWin extends SettingKey<Boolean> {
    public static final LivePadAdaptMultiWin LIZ = new LivePadAdaptMultiWin();

    /* JADX WARN: Illegal instructions before constructor call */
    public LivePadAdaptMultiWin() {
        Boolean bool = Boolean.TRUE;
        super("live_pad_adapt_multi_win", "pad分栏适配", bool, bool);
    }

    @JvmStatic
    public static final boolean shouldAdapt() {
        if (LIZ.getValue().booleanValue() && PadConfigUtils.LIZJ()) {
            return true;
        }
        return false;
    }
}
