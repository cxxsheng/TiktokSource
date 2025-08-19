package com.bytedance.android.livesdk.interactivity.api.comment.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class OpenInputSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenInputSource[] $VALUES;
    public static final OpenInputSource AnchorInteractivityPanel;
    public static final OpenInputSource AtUserEvent;
    public static final OpenInputSource AudiencePSDialogReply;
    public static final OpenInputSource BindMobilePhone;
    public static final OpenInputSource ChatChannel;
    public static final OpenInputSource ClickCommentBox;
    public static final OpenInputSource EmojiExpose;
    public static final OpenInputSource GuideEvent;
    public static final OpenInputSource InputActivityEmojiEvent;
    public static final OpenInputSource InputFusionEmojiEvent;
    public static final OpenInputSource LongPressMessage;
    public static final OpenInputSource OpenEmojiEvent;
    public static final OpenInputSource OpenLiveEvent;
    public static final OpenInputSource OpenPanelEvent;
    public static final OpenInputSource PSDialogReply;
    public static final OpenInputSource Preview;
    public static final OpenInputSource PreviewEntryChat;
    public static final OpenInputSource ProfileAt;
    public static final OpenInputSource ReplySecretChat;
    public static final OpenInputSource SecretChat;
    public static final OpenInputSource Unknow;
    public final String source;

    public static EnumEntries<OpenInputSource> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static OpenInputSource[] values() {
        return (OpenInputSource[]) $VALUES.clone();
    }

    static {
        OpenInputSource openInputSource = new OpenInputSource("ClickCommentBox", 0, "click_comment_box");
        ClickCommentBox = openInputSource;
        OpenInputSource openInputSource2 = new OpenInputSource("EmojiExpose", 1, "emojiExpose");
        EmojiExpose = openInputSource2;
        OpenInputSource openInputSource3 = new OpenInputSource("LongPressMessage", 2, "long_press_message");
        LongPressMessage = openInputSource3;
        OpenInputSource openInputSource4 = new OpenInputSource("PSDialogReply", 3, "ps_dialog_reply");
        PSDialogReply = openInputSource4;
        OpenInputSource openInputSource5 = new OpenInputSource("AudiencePSDialogReply", 4, "audience_ps_dialog_reply");
        AudiencePSDialogReply = openInputSource5;
        OpenInputSource openInputSource6 = new OpenInputSource("ProfileAt", 5, "profile_at");
        ProfileAt = openInputSource6;
        OpenInputSource openInputSource7 = new OpenInputSource("AnchorInteractivityPanel", 6, "anchor_interactivity_panel");
        AnchorInteractivityPanel = openInputSource7;
        OpenInputSource openInputSource8 = new OpenInputSource("ChatChannel", 7, "chat_channel");
        ChatChannel = openInputSource8;
        OpenInputSource openInputSource9 = new OpenInputSource("SecretChat", 8, "secret_chat");
        SecretChat = openInputSource9;
        OpenInputSource openInputSource10 = new OpenInputSource("ReplySecretChat", 9, "reply_secret_chat");
        ReplySecretChat = openInputSource10;
        OpenInputSource openInputSource11 = new OpenInputSource("AtUserEvent", 10, "jsb_at_user");
        AtUserEvent = openInputSource11;
        OpenInputSource openInputSource12 = new OpenInputSource("OpenPanelEvent", 11, "jsb_open_panel");
        OpenPanelEvent = openInputSource12;
        OpenInputSource openInputSource13 = new OpenInputSource("OpenEmojiEvent", 12, "jsb_open_emoji");
        OpenEmojiEvent = openInputSource13;
        OpenInputSource openInputSource14 = new OpenInputSource("InputActivityEmojiEvent", 13, "jsb_input_activity_emoji");
        InputActivityEmojiEvent = openInputSource14;
        OpenInputSource openInputSource15 = new OpenInputSource("InputFusionEmojiEvent", 14, "jsb_input_fusion_emoji");
        InputFusionEmojiEvent = openInputSource15;
        OpenInputSource openInputSource16 = new OpenInputSource("OpenLiveEvent", 15, "jsb_open_live");
        OpenLiveEvent = openInputSource16;
        OpenInputSource openInputSource17 = new OpenInputSource("Preview", 16, "preview");
        Preview = openInputSource17;
        OpenInputSource openInputSource18 = new OpenInputSource("BindMobilePhone", 17, "bind_phone_number");
        BindMobilePhone = openInputSource18;
        OpenInputSource openInputSource19 = new OpenInputSource("Unknow", 18, "unknow");
        Unknow = openInputSource19;
        OpenInputSource openInputSource20 = new OpenInputSource("GuideEvent", 19, "guide_event");
        GuideEvent = openInputSource20;
        OpenInputSource openInputSource21 = new OpenInputSource("PreviewEntryChat", 20, "preview_entry_chat");
        PreviewEntryChat = openInputSource21;
        OpenInputSource[] openInputSourceArr = {openInputSource, openInputSource2, openInputSource3, openInputSource4, openInputSource5, openInputSource6, openInputSource7, openInputSource8, openInputSource9, openInputSource10, openInputSource11, openInputSource12, openInputSource13, openInputSource14, openInputSource15, openInputSource16, openInputSource17, openInputSource18, openInputSource19, openInputSource20, openInputSource21};
        $VALUES = openInputSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openInputSourceArr);
    }

    public static OpenInputSource valueOf(String str) {
        return (OpenInputSource) Enum.valueOf(OpenInputSource.class, str);
    }

    public OpenInputSource(String str, int i, String str2) {
        this.source = str2;
    }
}
