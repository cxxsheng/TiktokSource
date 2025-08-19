package com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public abstract class ActivityTopBannerViewIntent {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LifeCycle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LifeCycle[] $VALUES;
        public static final LifeCycle ON_PAUSE;
        public static final LifeCycle ON_RESUME;

        public static EnumEntries<LifeCycle> getEntries() {
            return $ENTRIES;
        }

        public static LifeCycle[] values() {
            return (LifeCycle[]) $VALUES.clone();
        }

        static {
            LifeCycle lifeCycle = new LifeCycle("ON_RESUME", 0);
            ON_RESUME = lifeCycle;
            LifeCycle lifeCycle2 = new LifeCycle("ON_PAUSE", 1);
            ON_PAUSE = lifeCycle2;
            LifeCycle[] lifeCycleArr = {lifeCycle, lifeCycle2};
            $VALUES = lifeCycleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lifeCycleArr);
        }

        public static LifeCycle valueOf(String str) {
            return (LifeCycle) Enum.valueOf(LifeCycle.class, str);
        }

        public LifeCycle(String str, int i) {
        }
    }
}
