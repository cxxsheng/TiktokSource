package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class InputValueNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputValueNode[] $VALUES;
    public static final InputValueNode ClickComment;
    public static final InputValueNode ClickSend;
    public static final InputValueNode DialogPopup;
    public static final InputValueNode LandscapeChatApiSuccessCount;
    public static final InputValueNode LandscapeChatApiTriggerCount;
    public static final InputValueNode LandscapeClickSendCount;
    public static final InputValueNode LandscapeSelfChatShowCount;
    public static final InputValueNode PortraitChatApiSuccessCount;
    public static final InputValueNode PortraitChatApiTriggerCount;
    public static final InputValueNode PortraitClickSendCount;
    public static final InputValueNode PortraitSelfChatShowCount;
    public static final InputValueNode SendAdminDanmaku;
    public static final InputValueNode SendAdminDanmakuSuccess;
    public static final InputValueNode SendAudio;
    public static final InputValueNode SendAudioSuccess;
    public static final InputValueNode SendChat;
    public static final InputValueNode SendChatSuccess;
    public static final InputValueNode SendPrivilegeDanmaku;
    public static final InputValueNode SendPrivilegeDanmakuSuccess;
    public final String valueNodeName;

    public static EnumEntries<InputValueNode> getEntries() {
        return $ENTRIES;
    }

    public final String getValueNodeName() {
        return this.valueNodeName;
    }

    public static InputValueNode[] values() {
        return (InputValueNode[]) $VALUES.clone();
    }

    static {
        InputValueNode inputValueNode = new InputValueNode("ClickComment", 0, "click_comment");
        ClickComment = inputValueNode;
        InputValueNode inputValueNode2 = new InputValueNode("DialogPopup", 1, "dialog_popup");
        DialogPopup = inputValueNode2;
        InputValueNode inputValueNode3 = new InputValueNode("ClickSend", 2, "click_send");
        ClickSend = inputValueNode3;
        InputValueNode inputValueNode4 = new InputValueNode("SendChat", 3, "send_chat");
        SendChat = inputValueNode4;
        InputValueNode inputValueNode5 = new InputValueNode("SendAudio", 4, "send_audio");
        SendAudio = inputValueNode5;
        InputValueNode inputValueNode6 = new InputValueNode("SendPrivilegeDanmaku", 5, "send_privilege_danmaku");
        SendPrivilegeDanmaku = inputValueNode6;
        InputValueNode inputValueNode7 = new InputValueNode("SendAdminDanmaku", 6, "send_admin_danmaku");
        SendAdminDanmaku = inputValueNode7;
        InputValueNode inputValueNode8 = new InputValueNode("SendChatSuccess", 7, "send_chat_success");
        SendChatSuccess = inputValueNode8;
        InputValueNode inputValueNode9 = new InputValueNode("SendAudioSuccess", 8, "send_audio_success");
        SendAudioSuccess = inputValueNode9;
        InputValueNode inputValueNode10 = new InputValueNode("SendAdminDanmakuSuccess", 9, "send_admin_danmaku_success");
        SendAdminDanmakuSuccess = inputValueNode10;
        InputValueNode inputValueNode11 = new InputValueNode("SendPrivilegeDanmakuSuccess", 10, "send_privilege_danmaku_success");
        SendPrivilegeDanmakuSuccess = inputValueNode11;
        InputValueNode inputValueNode12 = new InputValueNode("PortraitClickSendCount", 11, "portrait_click_send_count");
        PortraitClickSendCount = inputValueNode12;
        InputValueNode inputValueNode13 = new InputValueNode("PortraitChatApiTriggerCount", 12, "portrait_chat_api_trigger_count");
        PortraitChatApiTriggerCount = inputValueNode13;
        InputValueNode inputValueNode14 = new InputValueNode("PortraitChatApiSuccessCount", 13, "portrait_chat_api_success_count");
        PortraitChatApiSuccessCount = inputValueNode14;
        InputValueNode inputValueNode15 = new InputValueNode("PortraitSelfChatShowCount", 14, "portrait_self_chat_show_count");
        PortraitSelfChatShowCount = inputValueNode15;
        InputValueNode inputValueNode16 = new InputValueNode("LandscapeClickSendCount", 15, "landscape_click_send_count");
        LandscapeClickSendCount = inputValueNode16;
        InputValueNode inputValueNode17 = new InputValueNode("LandscapeChatApiTriggerCount", 16, "landscape_chat_api_trigger_count");
        LandscapeChatApiTriggerCount = inputValueNode17;
        InputValueNode inputValueNode18 = new InputValueNode("LandscapeChatApiSuccessCount", 17, "landscape_chat_api_success_count");
        LandscapeChatApiSuccessCount = inputValueNode18;
        InputValueNode inputValueNode19 = new InputValueNode("LandscapeSelfChatShowCount", 18, "landscape_self_chat_show_count");
        LandscapeSelfChatShowCount = inputValueNode19;
        InputValueNode[] inputValueNodeArr = {inputValueNode, inputValueNode2, inputValueNode3, inputValueNode4, inputValueNode5, inputValueNode6, inputValueNode7, inputValueNode8, inputValueNode9, inputValueNode10, inputValueNode11, inputValueNode12, inputValueNode13, inputValueNode14, inputValueNode15, inputValueNode16, inputValueNode17, inputValueNode18, inputValueNode19};
        $VALUES = inputValueNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputValueNodeArr);
    }

    public static InputValueNode valueOf(String str) {
        return (InputValueNode) Enum.valueOf(InputValueNode.class, str);
    }

    public InputValueNode(String str, int i, String str2) {
        this.valueNodeName = str2;
    }
}
