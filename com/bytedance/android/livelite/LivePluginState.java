package com.bytedance.android.livelite;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LivePluginState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePluginState[] $VALUES;
    public final int nextProgress;
    public final int progress;
    public static final LivePluginState UNINSTALL = new LivePluginState("UNINSTALL", 0, 0, 59);
    public static final LivePluginState INSTALLED = new LivePluginState("INSTALLED", 1, 60, 89);
    public static final LivePluginState LOADED = new LivePluginState("LOADED", 2, 90, 99);
    public static final LivePluginState INITED = new LivePluginState("INITED", 3, 100, 100);
    public static final LivePluginState ERROR = new LivePluginState("ERROR", 4, -1, -1);

    public static final /* synthetic */ LivePluginState[] $values() {
        return new LivePluginState[]{UNINSTALL, INSTALLED, LOADED, INITED, ERROR};
    }

    public static EnumEntries<LivePluginState> getEntries() {
        return $ENTRIES;
    }

    public final int getNextProgress() {
        return this.nextProgress;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final boolean hasProgress() {
        if (this.progress >= 0) {
            return true;
        }
        return false;
    }

    public static LivePluginState[] values() {
        return (LivePluginState[]) $VALUES.clone();
    }

    public final boolean needFakeAnimation() {
        if (this.nextProgress - this.progress > 0) {
            return true;
        }
        return false;
    }

    static {
        LivePluginState[] livePluginStateArr$values = $values();
        $VALUES = livePluginStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(livePluginStateArr$values);
    }

    public static LivePluginState valueOf(String str) {
        return (LivePluginState) Enum.valueOf(LivePluginState.class, str);
    }

    public LivePluginState(String str, int i, int i2, int i3) {
        this.progress = i2;
        this.nextProgress = i3;
    }
}
