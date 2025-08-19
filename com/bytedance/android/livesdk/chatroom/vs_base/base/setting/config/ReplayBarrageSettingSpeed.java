package com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config;

import X.C076Y;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ReplayBarrageSettingSpeed {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplayBarrageSettingSpeed[] $VALUES;
    public static final C076Y Companion;
    public static final ReplayBarrageSettingSpeed FAST;
    public static final ReplayBarrageSettingSpeed NORMAL;
    public static final ReplayBarrageSettingSpeed SLOW;
    public final String des;
    public final float factor;
    public final int level;

    public static EnumEntries<ReplayBarrageSettingSpeed> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public final float getFactor() {
        return this.factor;
    }

    public final int getLevel() {
        return this.level;
    }

    public static ReplayBarrageSettingSpeed[] values() {
        return (ReplayBarrageSettingSpeed[]) $VALUES.clone();
    }

    static {
        ReplayBarrageSettingSpeed replayBarrageSettingSpeed = new ReplayBarrageSettingSpeed("SLOW", 0, 0, 0.5f, "慢速");
        SLOW = replayBarrageSettingSpeed;
        ReplayBarrageSettingSpeed replayBarrageSettingSpeed2 = new ReplayBarrageSettingSpeed("NORMAL", 1, 1, 1.0f, "正常");
        NORMAL = replayBarrageSettingSpeed2;
        ReplayBarrageSettingSpeed replayBarrageSettingSpeed3 = new ReplayBarrageSettingSpeed("FAST", 2, 2, 1.5f, "快速");
        FAST = replayBarrageSettingSpeed3;
        ReplayBarrageSettingSpeed[] replayBarrageSettingSpeedArr = {replayBarrageSettingSpeed, replayBarrageSettingSpeed2, replayBarrageSettingSpeed3};
        $VALUES = replayBarrageSettingSpeedArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replayBarrageSettingSpeedArr);
        Companion = new C076Y();
    }

    public static ReplayBarrageSettingSpeed valueOf(String str) {
        return (ReplayBarrageSettingSpeed) Enum.valueOf(ReplayBarrageSettingSpeed.class, str);
    }

    public ReplayBarrageSettingSpeed(String str, int i, int i2, float f, String str2) {
        this.level = i2;
        this.factor = f;
        this.des = str2;
    }
}
