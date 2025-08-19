package com.bytedance.android.live.openplatform.impl.miniappcommon.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public interface OnMiniAppLifecycleChangeListener {
    void LIZ();

    void LIZIZ();

    void LIZJ();

    void LIZLLL();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MiniAppLifecycle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MiniAppLifecycle[] $VALUES;
        public static final MiniAppLifecycle OnCreate;
        public static final MiniAppLifecycle OnDestroy;
        public static final MiniAppLifecycle OnResume;
        public static final MiniAppLifecycle OnStop;

        public static EnumEntries<MiniAppLifecycle> getEntries() {
            return $ENTRIES;
        }

        public static MiniAppLifecycle[] values() {
            return (MiniAppLifecycle[]) $VALUES.clone();
        }

        static {
            MiniAppLifecycle miniAppLifecycle = new MiniAppLifecycle("OnCreate", 0);
            OnCreate = miniAppLifecycle;
            MiniAppLifecycle miniAppLifecycle2 = new MiniAppLifecycle("OnResume", 1);
            OnResume = miniAppLifecycle2;
            MiniAppLifecycle miniAppLifecycle3 = new MiniAppLifecycle("OnStop", 2);
            OnStop = miniAppLifecycle3;
            MiniAppLifecycle miniAppLifecycle4 = new MiniAppLifecycle("OnDestroy", 3);
            OnDestroy = miniAppLifecycle4;
            MiniAppLifecycle[] miniAppLifecycleArr = {miniAppLifecycle, miniAppLifecycle2, miniAppLifecycle3, miniAppLifecycle4};
            $VALUES = miniAppLifecycleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(miniAppLifecycleArr);
        }

        public static MiniAppLifecycle valueOf(String str) {
            return (MiniAppLifecycle) Enum.valueOf(MiniAppLifecycle.class, str);
        }

        public MiniAppLifecycle(String str, int i) {
        }
    }
}
