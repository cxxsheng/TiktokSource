package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ErrorReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorReason[] $VALUES;
    public static final ErrorReason BEHAVIOR_IS_NULL;
    public static final ErrorReason FIND_CONTAINER_IS_NULL;
    public static final ErrorReason GAMECP_EXTERNAL_BUTTON_IS_NULL;
    public static final ErrorReason GAMECP_TOOLBAR_VIEW_PARENT_IS_ALREADY_EXISTS;
    public static final ErrorReason LOCAL_BUTTON_IS_NULL;
    public static final ErrorReason LOW_PRIORITY;
    public static final ErrorReason NOT_FOUND_CONFIG;
    public static final ErrorReason NOT_FOUND_TOOLBAR_BUTTON;
    public static final ErrorReason NOT_FOUND_TOOLBAR_CONFIG;
    public static final ErrorReason ORIENTATION_CHECK;
    public static final ErrorReason REMOVE_GAMECP_TOOLBAR_VIEW_ON_UNLOAD;
    public static final ErrorReason REPLACE_LIST_EMPTY;
    public static final ErrorReason REPLACE_LIST_OVER_SIZE;
    public static final ErrorReason SHOWING_LIST_EMPTY;
    public static final ErrorReason TOOLBAR_BEHAVIOR_IS_NULL;
    public static final ErrorReason TOOLBAR_ITEM_VIEW_ATTACH_FAILED;
    public static final ErrorReason TOOLBAR_ITEM_VIEW_IS_NULL;
    public static final ErrorReason TOOLBAR_VIEW_IS_SHOWING;
    public final String value;

    public static EnumEntries<ErrorReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ErrorReason[] values() {
        return (ErrorReason[]) $VALUES.clone();
    }

    static {
        ErrorReason errorReason = new ErrorReason("ORIENTATION_CHECK", 0, "orientation check");
        ORIENTATION_CHECK = errorReason;
        ErrorReason errorReason2 = new ErrorReason("FIND_CONTAINER_IS_NULL", 1, "find container is null");
        FIND_CONTAINER_IS_NULL = errorReason2;
        ErrorReason errorReason3 = new ErrorReason("NOT_FOUND_CONFIG", 2, "canload: not found config");
        NOT_FOUND_CONFIG = errorReason3;
        ErrorReason errorReason4 = new ErrorReason("LOCAL_BUTTON_IS_NULL", 3, "canload: local button is null");
        LOCAL_BUTTON_IS_NULL = errorReason4;
        ErrorReason errorReason5 = new ErrorReason("BEHAVIOR_IS_NULL", 4, "canload: behavior is null");
        BEHAVIOR_IS_NULL = errorReason5;
        ErrorReason errorReason6 = new ErrorReason("SHOWING_LIST_EMPTY", 5, "showing list empty");
        SHOWING_LIST_EMPTY = errorReason6;
        ErrorReason errorReason7 = new ErrorReason("LOW_PRIORITY", 6, "low priority");
        LOW_PRIORITY = errorReason7;
        ErrorReason errorReason8 = new ErrorReason("REPLACE_LIST_EMPTY", 7, "replace list empty");
        REPLACE_LIST_EMPTY = errorReason8;
        ErrorReason errorReason9 = new ErrorReason("REPLACE_LIST_OVER_SIZE", 8, "replace list over size");
        REPLACE_LIST_OVER_SIZE = errorReason9;
        ErrorReason errorReason10 = new ErrorReason("NOT_FOUND_TOOLBAR_CONFIG", 9, "not found toolbar config");
        NOT_FOUND_TOOLBAR_CONFIG = errorReason10;
        ErrorReason errorReason11 = new ErrorReason("NOT_FOUND_TOOLBAR_BUTTON", 10, "not found toolbar button");
        NOT_FOUND_TOOLBAR_BUTTON = errorReason11;
        ErrorReason errorReason12 = new ErrorReason("TOOLBAR_VIEW_IS_SHOWING", 11, "toolbar view is showing");
        TOOLBAR_VIEW_IS_SHOWING = errorReason12;
        ErrorReason errorReason13 = new ErrorReason("TOOLBAR_BEHAVIOR_IS_NULL", 12, "toolbar behavior is null");
        TOOLBAR_BEHAVIOR_IS_NULL = errorReason13;
        ErrorReason errorReason14 = new ErrorReason("TOOLBAR_ITEM_VIEW_IS_NULL", 13, "create toolbar item view is null");
        TOOLBAR_ITEM_VIEW_IS_NULL = errorReason14;
        ErrorReason errorReason15 = new ErrorReason("TOOLBAR_ITEM_VIEW_ATTACH_FAILED", 14, "toolbar item view attach failed");
        TOOLBAR_ITEM_VIEW_ATTACH_FAILED = errorReason15;
        ErrorReason errorReason16 = new ErrorReason("GAMECP_EXTERNAL_BUTTON_IS_NULL", 15, "gamecp external button is null");
        GAMECP_EXTERNAL_BUTTON_IS_NULL = errorReason16;
        ErrorReason errorReason17 = new ErrorReason("GAMECP_TOOLBAR_VIEW_PARENT_IS_ALREADY_EXISTS", 16, "gamecp toolbar view parent is already exists");
        GAMECP_TOOLBAR_VIEW_PARENT_IS_ALREADY_EXISTS = errorReason17;
        ErrorReason errorReason18 = new ErrorReason("REMOVE_GAMECP_TOOLBAR_VIEW_ON_UNLOAD", 17, "remove gamecp toolbar view on unload");
        REMOVE_GAMECP_TOOLBAR_VIEW_ON_UNLOAD = errorReason18;
        ErrorReason[] errorReasonArr = {errorReason, errorReason2, errorReason3, errorReason4, errorReason5, errorReason6, errorReason7, errorReason8, errorReason9, errorReason10, errorReason11, errorReason12, errorReason13, errorReason14, errorReason15, errorReason16, errorReason17, errorReason18};
        $VALUES = errorReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorReasonArr);
    }

    public static ErrorReason valueOf(String str) {
        return (ErrorReason) Enum.valueOf(ErrorReason.class, str);
    }

    public ErrorReason(String str, int i, String str2) {
        this.value = str2;
    }
}
