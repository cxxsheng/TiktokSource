package com.bytedance.android.gamecp.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnimationStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimationStatus[] $VALUES;
    public static final AnimationStatus ANIMATION;
    public static final AnimationStatus END;
    public static final AnimationStatus FAIL;
    public static final AnimationStatus IDLE;
    public static final AnimationStatus START;
    public final int status;

    public static EnumEntries<AnimationStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static AnimationStatus[] values() {
        return (AnimationStatus[]) $VALUES.clone();
    }

    static {
        AnimationStatus animationStatus = new AnimationStatus("IDLE", 0, 0);
        IDLE = animationStatus;
        AnimationStatus animationStatus2 = new AnimationStatus("START", 1, 1);
        START = animationStatus2;
        AnimationStatus animationStatus3 = new AnimationStatus("ANIMATION", 2, 2);
        ANIMATION = animationStatus3;
        AnimationStatus animationStatus4 = new AnimationStatus("FAIL", 3, 3);
        FAIL = animationStatus4;
        AnimationStatus animationStatus5 = new AnimationStatus("END", 4, 4);
        END = animationStatus5;
        AnimationStatus[] animationStatusArr = {animationStatus, animationStatus2, animationStatus3, animationStatus4, animationStatus5};
        $VALUES = animationStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animationStatusArr);
    }

    public static AnimationStatus valueOf(String str) {
        return (AnimationStatus) Enum.valueOf(AnimationStatus.class, str);
    }

    public AnimationStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
