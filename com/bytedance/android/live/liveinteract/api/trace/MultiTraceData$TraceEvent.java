package com.bytedance.android.live.liveinteract.api.trace;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class MultiTraceData$TraceEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiTraceData$TraceEvent[] $VALUES;
    public static final MultiTraceData$TraceEvent AddSongChain;
    public static final MultiTraceData$TraceEvent AdventureCall;
    public static final MultiTraceData$TraceEvent AnchorCloudGame;
    public static final MultiTraceData$TraceEvent AnimRenderPlatform;
    public static final MultiTraceData$TraceEvent AudienceApplyLink;
    public static final MultiTraceData$TraceEvent BackupSei;
    public static final MultiTraceData$TraceEvent ChorusCDNStream;
    public static final MultiTraceData$TraceEvent ChorusCaptureStream;
    public static final MultiTraceData$TraceEvent ChorusFlow;
    public static final MultiTraceData$TraceEvent ChorusInfoUpdate;
    public static final MultiTraceData$TraceEvent CloseLink;
    public static final MultiTraceData$TraceEvent EnterRoomStatistics;
    public static final MultiTraceData$TraceEvent GameAvatarEnd;
    public static final MultiTraceData$TraceEvent GameAvatarStart;
    public static final MultiTraceData$TraceEvent GuestCloudGame;
    public static final MultiTraceData$TraceEvent GuestLinkerLink;
    public static final MultiTraceData$TraceEvent GuestLinkerMedia;
    public static final MultiTraceData$TraceEvent InteractXplay;
    public static final MultiTraceData$TraceEvent InviteAudienceLink;
    public static final MultiTraceData$TraceEvent JoinChorus;
    public static final MultiTraceData$TraceEvent KtvFeatureSwitch;
    public static final MultiTraceData$TraceEvent LeaveChorus;
    public static final MultiTraceData$TraceEvent LinkMedia;
    public static final MultiTraceData$TraceEvent LinkPipeline;
    public static final MultiTraceData$TraceEvent LinkmicPanelOpen;
    public static final MultiTraceData$TraceEvent LyricsRecognize;
    public static final MultiTraceData$TraceEvent MultiLinkDynamic;
    public static final MultiTraceData$TraceEvent MusicPlayFlow;
    public static final MultiTraceData$TraceEvent OPEN_LINKED_PANEL;
    public static final MultiTraceData$TraceEvent OPEN_ORDER_SONG_PANEL;
    public static final MultiTraceData$TraceEvent OpenChatRoom;
    public static final MultiTraceData$TraceEvent OpenEnlargeGuest;
    public static final MultiTraceData$TraceEvent RtcLinkError;
    public static final MultiTraceData$TraceEvent SingFlow;
    public static final MultiTraceData$TraceEvent SongControl;
    public static final MultiTraceData$TraceEvent SwitchScene;
    public final String eventDes;
    public final String eventName;

    public static EnumEntries<MultiTraceData$TraceEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getEventDes() {
        return this.eventDes;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public static MultiTraceData$TraceEvent[] values() {
        return (MultiTraceData$TraceEvent[]) $VALUES.clone();
    }

    static {
        MultiTraceData$TraceEvent multiTraceData$TraceEvent = new MultiTraceData$TraceEvent("OPEN_LINKED_PANEL", 0, "open_linked_panel", "开启连线面板");
        OPEN_LINKED_PANEL = multiTraceData$TraceEvent;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent2 = new MultiTraceData$TraceEvent("InviteAudienceLink", 1, "InviteAudienceLink", "邀请观众连线");
        InviteAudienceLink = multiTraceData$TraceEvent2;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent3 = new MultiTraceData$TraceEvent("AudienceApplyLink", 2, "AudienceApplyLink", "观众申请连线");
        AudienceApplyLink = multiTraceData$TraceEvent3;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent4 = new MultiTraceData$TraceEvent("CloseLink", 3, "CloseLink", "断开连线");
        CloseLink = multiTraceData$TraceEvent4;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent5 = new MultiTraceData$TraceEvent("RtcLinkError", 4, "RtcLinkError", "Rtc连线异常");
        RtcLinkError = multiTraceData$TraceEvent5;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent6 = new MultiTraceData$TraceEvent("LinkMedia", 5, "LinkMedia", "连线音视频");
        LinkMedia = multiTraceData$TraceEvent6;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent7 = new MultiTraceData$TraceEvent("LinkPipeline", 6, "LinkPipeline", "连线流程");
        LinkPipeline = multiTraceData$TraceEvent7;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent8 = new MultiTraceData$TraceEvent("OpenChatRoom", 7, "OpenChatRoom", "主播开启聊天室");
        OpenChatRoom = multiTraceData$TraceEvent8;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent9 = new MultiTraceData$TraceEvent("SwitchScene", 8, "SwitchScene", "主播切换布局");
        SwitchScene = multiTraceData$TraceEvent9;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent10 = new MultiTraceData$TraceEvent("EnterRoomStatistics", 9, "EnterRoomStatistics", "看播进房耗时");
        EnterRoomStatistics = multiTraceData$TraceEvent10;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent11 = new MultiTraceData$TraceEvent("OpenEnlargeGuest", 10, "OpenEnlargeGuest", "开启主咖");
        OpenEnlargeGuest = multiTraceData$TraceEvent11;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent12 = new MultiTraceData$TraceEvent("OPEN_ORDER_SONG_PANEL", 11, "open_order_song_panel", "开启点歌面板");
        OPEN_ORDER_SONG_PANEL = multiTraceData$TraceEvent12;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent13 = new MultiTraceData$TraceEvent("AddSongChain", 12, "AddSongChain", "点歌链路");
        AddSongChain = multiTraceData$TraceEvent13;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent14 = new MultiTraceData$TraceEvent("SongControl", 13, "SongControl", "歌曲控制");
        SongControl = multiTraceData$TraceEvent14;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent15 = new MultiTraceData$TraceEvent("SingFlow", 14, "SingFlow", "开唱流程");
        SingFlow = multiTraceData$TraceEvent15;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent16 = new MultiTraceData$TraceEvent("MusicPlayFlow", 15, "MusicPlayFlow", "播放流程");
        MusicPlayFlow = multiTraceData$TraceEvent16;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent17 = new MultiTraceData$TraceEvent("KtvFeatureSwitch", 16, "KtvFeatureSwitch", "功能开关");
        KtvFeatureSwitch = multiTraceData$TraceEvent17;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent18 = new MultiTraceData$TraceEvent("MultiLinkDynamic", 17, "MultiLinkDynamic", "动态化框架");
        MultiLinkDynamic = multiTraceData$TraceEvent18;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent19 = new MultiTraceData$TraceEvent("AdventureCall", 18, "AdventureCall", "奇遇连连通话流程");
        AdventureCall = multiTraceData$TraceEvent19;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent20 = new MultiTraceData$TraceEvent("AnimRenderPlatform", 19, "AnimRenderPlatform", "动效渲染框架加载");
        AnimRenderPlatform = multiTraceData$TraceEvent20;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent21 = new MultiTraceData$TraceEvent("AnchorCloudGame", 20, "AnchorXplayLoad", "主播云游戏链路");
        AnchorCloudGame = multiTraceData$TraceEvent21;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent22 = new MultiTraceData$TraceEvent("GuestCloudGame", 21, "GuestXplayLoad", "嘉宾云游戏链路");
        GuestCloudGame = multiTraceData$TraceEvent22;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent23 = new MultiTraceData$TraceEvent("GameAvatarStart", 22, "GameAvatarStart", "云游戏HamletAvatar开启链路");
        GameAvatarStart = multiTraceData$TraceEvent23;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent24 = new MultiTraceData$TraceEvent("GameAvatarEnd", 23, "GameAvatarEnd", "云游戏HamletAvatar关闭链路");
        GameAvatarEnd = multiTraceData$TraceEvent24;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent25 = new MultiTraceData$TraceEvent("InteractXplay", 24, "InteractXplayLoad", "云游戏开启链路");
        InteractXplay = multiTraceData$TraceEvent25;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent26 = new MultiTraceData$TraceEvent("ChorusInfoUpdate", 25, "ChorusInfoUpdate", "合唱状态变更");
        ChorusInfoUpdate = multiTraceData$TraceEvent26;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent27 = new MultiTraceData$TraceEvent("JoinChorus", 26, "JoinChorus", "加入合唱流程");
        JoinChorus = multiTraceData$TraceEvent27;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent28 = new MultiTraceData$TraceEvent("LeaveChorus", 27, "LeaveChorus", "离开合唱流程");
        LeaveChorus = multiTraceData$TraceEvent28;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent29 = new MultiTraceData$TraceEvent("ChorusFlow", 28, "ChorusFlow", "合唱中流程");
        ChorusFlow = multiTraceData$TraceEvent29;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent30 = new MultiTraceData$TraceEvent("ChorusCDNStream", 29, "chorusCdnStreamPush", "合唱推流链路");
        ChorusCDNStream = multiTraceData$TraceEvent30;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent31 = new MultiTraceData$TraceEvent("ChorusCaptureStream", 30, "chorusCapture", "合唱采集链路");
        ChorusCaptureStream = multiTraceData$TraceEvent31;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent32 = new MultiTraceData$TraceEvent("LyricsRecognize", 31, "LyricsRecognize", "歌词识别流程");
        LyricsRecognize = multiTraceData$TraceEvent32;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent33 = new MultiTraceData$TraceEvent("GuestLinkerLink", 32, "GuestLinkerLink", "嘉宾奇遇连线流程");
        GuestLinkerLink = multiTraceData$TraceEvent33;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent34 = new MultiTraceData$TraceEvent("GuestLinkerMedia", 33, "GuestLinkerMedia", "嘉宾奇遇音视频链路");
        GuestLinkerMedia = multiTraceData$TraceEvent34;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent35 = new MultiTraceData$TraceEvent("BackupSei", 34, "BackupSei", "备份SEI");
        BackupSei = multiTraceData$TraceEvent35;
        MultiTraceData$TraceEvent multiTraceData$TraceEvent36 = new MultiTraceData$TraceEvent("LinkmicPanelOpen", 35, "ttlive_linkmic_panel_open", "动态化面板");
        LinkmicPanelOpen = multiTraceData$TraceEvent36;
        MultiTraceData$TraceEvent[] multiTraceData$TraceEventArr = {multiTraceData$TraceEvent, multiTraceData$TraceEvent2, multiTraceData$TraceEvent3, multiTraceData$TraceEvent4, multiTraceData$TraceEvent5, multiTraceData$TraceEvent6, multiTraceData$TraceEvent7, multiTraceData$TraceEvent8, multiTraceData$TraceEvent9, multiTraceData$TraceEvent10, multiTraceData$TraceEvent11, multiTraceData$TraceEvent12, multiTraceData$TraceEvent13, multiTraceData$TraceEvent14, multiTraceData$TraceEvent15, multiTraceData$TraceEvent16, multiTraceData$TraceEvent17, multiTraceData$TraceEvent18, multiTraceData$TraceEvent19, multiTraceData$TraceEvent20, multiTraceData$TraceEvent21, multiTraceData$TraceEvent22, multiTraceData$TraceEvent23, multiTraceData$TraceEvent24, multiTraceData$TraceEvent25, multiTraceData$TraceEvent26, multiTraceData$TraceEvent27, multiTraceData$TraceEvent28, multiTraceData$TraceEvent29, multiTraceData$TraceEvent30, multiTraceData$TraceEvent31, multiTraceData$TraceEvent32, multiTraceData$TraceEvent33, multiTraceData$TraceEvent34, multiTraceData$TraceEvent35, multiTraceData$TraceEvent36};
        $VALUES = multiTraceData$TraceEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiTraceData$TraceEventArr);
    }

    public static MultiTraceData$TraceEvent valueOf(String str) {
        return (MultiTraceData$TraceEvent) Enum.valueOf(MultiTraceData$TraceEvent.class, str);
    }

    public MultiTraceData$TraceEvent(String str, int i, String str2, String str3) {
        this.eventName = str2;
        this.eventDes = str3;
    }
}
