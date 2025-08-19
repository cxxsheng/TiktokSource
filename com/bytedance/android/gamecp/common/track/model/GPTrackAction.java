package com.bytedance.android.gamecp.common.track.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GPTrackAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GPTrackAction[] $VALUES;
    public static final GPTrackAction CLICK;
    public static final GPTrackAction DURATION;
    public static final GPTrackAction SHOW;
    public static final GPTrackAction UNKNOWN;
    public final String value;

    public static EnumEntries<GPTrackAction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static GPTrackAction[] values() {
        return (GPTrackAction[]) $VALUES.clone();
    }

    public int getIntValue() {
        if (this == SHOW) {
            return 1;
        }
        if (this == DURATION) {
            return 2;
        }
        if (this == CLICK) {
            return 4;
        }
        return 0;
    }

    static {
        GPTrackAction gPTrackAction = new GPTrackAction("UNKNOWN", 0, "unknown");
        UNKNOWN = gPTrackAction;
        GPTrackAction gPTrackAction2 = new GPTrackAction("SHOW", 1, "show");
        SHOW = gPTrackAction2;
        GPTrackAction gPTrackAction3 = new GPTrackAction("CLICK", 2, "click");
        CLICK = gPTrackAction3;
        GPTrackAction gPTrackAction4 = new GPTrackAction("DURATION", 3, "duration");
        DURATION = gPTrackAction4;
        GPTrackAction[] gPTrackActionArr = {gPTrackAction, gPTrackAction2, gPTrackAction3, gPTrackAction4};
        $VALUES = gPTrackActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gPTrackActionArr);
    }

    public static GPTrackAction valueOf(String str) {
        return (GPTrackAction) Enum.valueOf(GPTrackAction.class, str);
    }

    public GPTrackAction(String str, int i, String str2) {
        this.value = str2;
    }
}
