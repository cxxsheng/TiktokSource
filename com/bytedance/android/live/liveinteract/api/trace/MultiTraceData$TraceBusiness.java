package com.bytedance.android.live.liveinteract.api.trace;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiTraceData$TraceBusiness {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiTraceData$TraceBusiness[] $VALUES;
    public static final MultiTraceData$TraceBusiness AILyricsRecognize;
    public static final MultiTraceData$TraceBusiness BackupSei;
    public static final MultiTraceData$TraceBusiness CONCERT;
    public static final MultiTraceData$TraceBusiness ChatRoom;
    public static final MultiTraceData$TraceBusiness GameAvatar;
    public static final MultiTraceData$TraceBusiness GuestLink;
    public static final MultiTraceData$TraceBusiness InteractXplay;
    public static final MultiTraceData$TraceBusiness KTV;
    public static final MultiTraceData$TraceBusiness MultiLink;
    public static final MultiTraceData$TraceBusiness MultiRevenue;
    public static final MultiTraceData$TraceBusiness RTChorus;
    public final String busDes;
    public final String busName;

    public static EnumEntries<MultiTraceData$TraceBusiness> getEntries() {
        return $ENTRIES;
    }

    public final String getBusDes() {
        return this.busDes;
    }

    public final String getBusName() {
        return this.busName;
    }

    public static MultiTraceData$TraceBusiness[] values() {
        return (MultiTraceData$TraceBusiness[]) $VALUES.clone();
    }

    static {
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness = new MultiTraceData$TraceBusiness("BackupSei", 0, "backup_sei", "备份SEI通路");
        BackupSei = multiTraceData$TraceBusiness;
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness2 = new MultiTraceData$TraceBusiness("MultiLink", 1, "multi_link", "基础连线");
        MultiLink = multiTraceData$TraceBusiness2;
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness3 = new MultiTraceData$TraceBusiness("ChatRoom", 2, "chat_room", "聊天室");
        ChatRoom = multiTraceData$TraceBusiness3;
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness4 = new MultiTraceData$TraceBusiness("KTV", 3, "ktv", "ktv");
        KTV = multiTraceData$TraceBusiness4;
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness5 = new MultiTraceData$TraceBusiness("MultiRevenue", 4, "multi_revenue", "基础营收");
        MultiRevenue = multiTraceData$TraceBusiness5;
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness6 = new MultiTraceData$TraceBusiness("GameAvatar", 5, "game_avatar", "云游戏HamletAvatar");
        GameAvatar = multiTraceData$TraceBusiness6;
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness7 = new MultiTraceData$TraceBusiness("InteractXplay", 6, "interact_xplay", "云游戏基础组件");
        InteractXplay = multiTraceData$TraceBusiness7;
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness8 = new MultiTraceData$TraceBusiness("RTChorus", 7, "ktv_chorus", "合唱派对");
        RTChorus = multiTraceData$TraceBusiness8;
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness9 = new MultiTraceData$TraceBusiness("AILyricsRecognize", 8, "lyrics_recognize", "AI歌词识别");
        AILyricsRecognize = multiTraceData$TraceBusiness9;
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness10 = new MultiTraceData$TraceBusiness("CONCERT", 9, "ktv_chorus_concert", "演唱会");
        CONCERT = multiTraceData$TraceBusiness10;
        MultiTraceData$TraceBusiness multiTraceData$TraceBusiness11 = new MultiTraceData$TraceBusiness("GuestLink", 10, "guest_link", "嘉宾连线");
        GuestLink = multiTraceData$TraceBusiness11;
        MultiTraceData$TraceBusiness[] multiTraceData$TraceBusinessArr = {multiTraceData$TraceBusiness, multiTraceData$TraceBusiness2, multiTraceData$TraceBusiness3, multiTraceData$TraceBusiness4, multiTraceData$TraceBusiness5, multiTraceData$TraceBusiness6, multiTraceData$TraceBusiness7, multiTraceData$TraceBusiness8, multiTraceData$TraceBusiness9, multiTraceData$TraceBusiness10, multiTraceData$TraceBusiness11};
        $VALUES = multiTraceData$TraceBusinessArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiTraceData$TraceBusinessArr);
    }

    public static MultiTraceData$TraceBusiness valueOf(String str) {
        return (MultiTraceData$TraceBusiness) Enum.valueOf(MultiTraceData$TraceBusiness.class, str);
    }

    public MultiTraceData$TraceBusiness(String str, int i, String str2, String str3) {
        this.busName = str2;
        this.busDes = str3;
    }
}
