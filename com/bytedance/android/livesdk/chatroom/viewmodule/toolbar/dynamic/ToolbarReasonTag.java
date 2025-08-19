package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ToolbarReasonTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToolbarReasonTag[] $VALUES;
    public static final ToolbarReasonTag COMPONENT;
    public static final ToolbarReasonTag CONFIG_ERROR;
    public static final ToolbarReasonTag MUTEX_ERROR;
    public static final ToolbarReasonTag NORMAL;
    public static final ToolbarReasonTag TOOLBAR_MANAGER_ERROR;
    public static final ToolbarReasonTag VIEW_CONTAINER;
    public final String tag;

    public static EnumEntries<ToolbarReasonTag> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static ToolbarReasonTag[] values() {
        return (ToolbarReasonTag[]) $VALUES.clone();
    }

    static {
        ToolbarReasonTag toolbarReasonTag = new ToolbarReasonTag("NORMAL", 0, "NormalProcess");
        NORMAL = toolbarReasonTag;
        ToolbarReasonTag toolbarReasonTag2 = new ToolbarReasonTag("MUTEX_ERROR", 1, "MutexError");
        MUTEX_ERROR = toolbarReasonTag2;
        ToolbarReasonTag toolbarReasonTag3 = new ToolbarReasonTag("TOOLBAR_MANAGER_ERROR", 2, "ToolbarManagerError");
        TOOLBAR_MANAGER_ERROR = toolbarReasonTag3;
        ToolbarReasonTag toolbarReasonTag4 = new ToolbarReasonTag("CONFIG_ERROR", 3, "ConfigError");
        CONFIG_ERROR = toolbarReasonTag4;
        ToolbarReasonTag toolbarReasonTag5 = new ToolbarReasonTag("COMPONENT", 4, "ComponentInnerError");
        COMPONENT = toolbarReasonTag5;
        ToolbarReasonTag toolbarReasonTag6 = new ToolbarReasonTag("VIEW_CONTAINER", 5, "ViewContainerError");
        VIEW_CONTAINER = toolbarReasonTag6;
        ToolbarReasonTag[] toolbarReasonTagArr = {toolbarReasonTag, toolbarReasonTag2, toolbarReasonTag3, toolbarReasonTag4, toolbarReasonTag5, toolbarReasonTag6};
        $VALUES = toolbarReasonTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toolbarReasonTagArr);
    }

    public static ToolbarReasonTag valueOf(String str) {
        return (ToolbarReasonTag) Enum.valueOf(ToolbarReasonTag.class, str);
    }

    public ToolbarReasonTag(String str, int i, String str2) {
        this.tag = str2;
    }
}
