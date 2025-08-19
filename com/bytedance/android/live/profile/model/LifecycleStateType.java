package com.bytedance.android.live.profile.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LifecycleStateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LifecycleStateType[] $VALUES;
    public static final LifecycleStateType BEFORE_COMPONENT_SHOW;
    public static final LifecycleStateType BEFORE_UPDATE;
    public static final LifecycleStateType COMPONENT_SHOW_FINISHED;
    public static final LifecycleStateType INIT;
    public static final LifecycleStateType UPDATE_FINISHED;

    public static EnumEntries<LifecycleStateType> getEntries() {
        return $ENTRIES;
    }

    public static LifecycleStateType[] values() {
        return (LifecycleStateType[]) $VALUES.clone();
    }

    static {
        LifecycleStateType lifecycleStateType = new LifecycleStateType("INIT", 0);
        INIT = lifecycleStateType;
        LifecycleStateType lifecycleStateType2 = new LifecycleStateType("BEFORE_UPDATE", 1);
        BEFORE_UPDATE = lifecycleStateType2;
        LifecycleStateType lifecycleStateType3 = new LifecycleStateType("UPDATE_FINISHED", 2);
        UPDATE_FINISHED = lifecycleStateType3;
        LifecycleStateType lifecycleStateType4 = new LifecycleStateType("BEFORE_COMPONENT_SHOW", 3);
        BEFORE_COMPONENT_SHOW = lifecycleStateType4;
        LifecycleStateType lifecycleStateType5 = new LifecycleStateType("COMPONENT_SHOW_FINISHED", 4);
        COMPONENT_SHOW_FINISHED = lifecycleStateType5;
        LifecycleStateType[] lifecycleStateTypeArr = {lifecycleStateType, lifecycleStateType2, lifecycleStateType3, lifecycleStateType4, lifecycleStateType5};
        $VALUES = lifecycleStateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lifecycleStateTypeArr);
    }

    public static LifecycleStateType valueOf(String str) {
        return (LifecycleStateType) Enum.valueOf(LifecycleStateType.class, str);
    }

    public LifecycleStateType(String str, int i) {
    }
}
