package com.bytedance.android.livesdk.interactivity.api.comment.plugin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CommentEntry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentEntry[] $VALUES;
    public static final CommentEntry ChatChannelWannaEvent;
    public static final CommentEntry Click;
    public static final CommentEntry GuideEvent;
    public static final CommentEntry OpenPanelEvent;
    public static final CommentEntry SecretChat;
    public static final CommentEntry SendException;
    public static final CommentEntry SendFailed;
    public static final CommentEntry WannaSendAtEvent;
    public static final CommentEntry WannaSendEvent;

    public static EnumEntries<CommentEntry> getEntries() {
        return $ENTRIES;
    }

    public static CommentEntry[] values() {
        return (CommentEntry[]) $VALUES.clone();
    }

    static {
        CommentEntry commentEntry = new CommentEntry("Click", 0);
        Click = commentEntry;
        CommentEntry commentEntry2 = new CommentEntry("WannaSendAtEvent", 1);
        WannaSendAtEvent = commentEntry2;
        CommentEntry commentEntry3 = new CommentEntry("WannaSendEvent", 2);
        WannaSendEvent = commentEntry3;
        CommentEntry commentEntry4 = new CommentEntry("OpenPanelEvent", 3);
        OpenPanelEvent = commentEntry4;
        CommentEntry commentEntry5 = new CommentEntry("GuideEvent", 4);
        GuideEvent = commentEntry5;
        CommentEntry commentEntry6 = new CommentEntry("SendFailed", 5);
        SendFailed = commentEntry6;
        CommentEntry commentEntry7 = new CommentEntry("SendException", 6);
        SendException = commentEntry7;
        CommentEntry commentEntry8 = new CommentEntry("ChatChannelWannaEvent", 7);
        ChatChannelWannaEvent = commentEntry8;
        CommentEntry commentEntry9 = new CommentEntry("SecretChat", 8);
        SecretChat = commentEntry9;
        CommentEntry[] commentEntryArr = {commentEntry, commentEntry2, commentEntry3, commentEntry4, commentEntry5, commentEntry6, commentEntry7, commentEntry8, commentEntry9};
        $VALUES = commentEntryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentEntryArr);
    }

    public static CommentEntry valueOf(String str) {
        return (CommentEntry) Enum.valueOf(CommentEntry.class, str);
    }

    public CommentEntry(String str, int i) {
    }
}
