package com.bytedance.android.live.openplatform.impl.minigamecommon.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public interface OnMiniGameLifecycleChangeListener {
    void LIZ();

    void LIZIZ();

    void LIZJ();

    void LIZLLL();

    void LJ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MiniGameLifecycle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MiniGameLifecycle[] $VALUES;
        public static final MiniGameLifecycle OnCreate;
        public static final MiniGameLifecycle OnDestroy;
        public static final MiniGameLifecycle OnExit;
        public static final MiniGameLifecycle OnResume;
        public static final MiniGameLifecycle OnStop;

        public static EnumEntries<MiniGameLifecycle> getEntries() {
            return $ENTRIES;
        }

        public static MiniGameLifecycle[] values() {
            return (MiniGameLifecycle[]) $VALUES.clone();
        }

        static {
            MiniGameLifecycle miniGameLifecycle = new MiniGameLifecycle("OnCreate", 0);
            OnCreate = miniGameLifecycle;
            MiniGameLifecycle miniGameLifecycle2 = new MiniGameLifecycle("OnResume", 1);
            OnResume = miniGameLifecycle2;
            MiniGameLifecycle miniGameLifecycle3 = new MiniGameLifecycle("OnStop", 2);
            OnStop = miniGameLifecycle3;
            MiniGameLifecycle miniGameLifecycle4 = new MiniGameLifecycle("OnExit", 3);
            OnExit = miniGameLifecycle4;
            MiniGameLifecycle miniGameLifecycle5 = new MiniGameLifecycle("OnDestroy", 4);
            OnDestroy = miniGameLifecycle5;
            MiniGameLifecycle[] miniGameLifecycleArr = {miniGameLifecycle, miniGameLifecycle2, miniGameLifecycle3, miniGameLifecycle4, miniGameLifecycle5};
            $VALUES = miniGameLifecycleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(miniGameLifecycleArr);
        }

        public static MiniGameLifecycle valueOf(String str) {
            return (MiniGameLifecycle) Enum.valueOf(MiniGameLifecycle.class, str);
        }

        public MiniGameLifecycle(String str, int i) {
        }
    }
}
