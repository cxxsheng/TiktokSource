package com.bytedance.android.live.broadcast.api.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class OpenLiveAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenLiveAction[] $VALUES;
    public static final OpenLiveAction CLICK_LIVE_BUTTON;
    public static final OpenLiveAction PERMISSION_DIALOG_HIDE;
    public static final OpenLiveAction PERMISSION_DIALOG_SHOW;
    public static final OpenLiveAction SHELL_FRAGMENT_CREATE;
    public static final OpenLiveAction SHOW_INTERACTION_END;
    public static final OpenLiveAction SHOW_INTERACTION_START;
    public static final OpenLiveAction START_ACTIVITY;
    public static final OpenLiveAction SUB_SHELL_FRAGMENT_CREATE;
    public final String value;

    public static EnumEntries<OpenLiveAction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static OpenLiveAction[] values() {
        return (OpenLiveAction[]) $VALUES.clone();
    }

    static {
        OpenLiveAction openLiveAction = new OpenLiveAction("CLICK_LIVE_BUTTON", 0, "click_live_button");
        CLICK_LIVE_BUTTON = openLiveAction;
        OpenLiveAction openLiveAction2 = new OpenLiveAction("PERMISSION_DIALOG_SHOW", 1, "permission_dialog_show");
        PERMISSION_DIALOG_SHOW = openLiveAction2;
        OpenLiveAction openLiveAction3 = new OpenLiveAction("PERMISSION_DIALOG_HIDE", 2, "permission_dialog_hide");
        PERMISSION_DIALOG_HIDE = openLiveAction3;
        OpenLiveAction openLiveAction4 = new OpenLiveAction("START_ACTIVITY", 3, "start_activity");
        START_ACTIVITY = openLiveAction4;
        OpenLiveAction openLiveAction5 = new OpenLiveAction("SHELL_FRAGMENT_CREATE", 4, "shell_fragment_create");
        SHELL_FRAGMENT_CREATE = openLiveAction5;
        OpenLiveAction openLiveAction6 = new OpenLiveAction("SUB_SHELL_FRAGMENT_CREATE", 5, "sub_shell_fragment_create");
        SUB_SHELL_FRAGMENT_CREATE = openLiveAction6;
        OpenLiveAction openLiveAction7 = new OpenLiveAction("SHOW_INTERACTION_START", 6, "show_interaction_start");
        SHOW_INTERACTION_START = openLiveAction7;
        OpenLiveAction openLiveAction8 = new OpenLiveAction("SHOW_INTERACTION_END", 7, "show_interaction_end");
        SHOW_INTERACTION_END = openLiveAction8;
        OpenLiveAction[] openLiveActionArr = {openLiveAction, openLiveAction2, openLiveAction3, openLiveAction4, openLiveAction5, openLiveAction6, openLiveAction7, openLiveAction8};
        $VALUES = openLiveActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openLiveActionArr);
    }

    public static OpenLiveAction valueOf(String str) {
        return (OpenLiveAction) Enum.valueOf(OpenLiveAction.class, str);
    }

    public OpenLiveAction(String str, int i, String str2) {
        this.value = str2;
    }
}
