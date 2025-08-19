package com.bytedance.android.live.liveinteract.plantform.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class TalkRoomOperate {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TalkRoomOperate[] $VALUES;
    public static final TalkRoomOperate DISCONNECT;
    public static final TalkRoomOperate INVITE;
    public static final TalkRoomOperate PERMIT;
    public static final TalkRoomOperate SILENCE;
    public static final TalkRoomOperate UNSILENCE;
    public final String operate;

    public static EnumEntries<TalkRoomOperate> getEntries() {
        return $ENTRIES;
    }

    public final String getOperate() {
        return this.operate;
    }

    public static TalkRoomOperate[] values() {
        return (TalkRoomOperate[]) $VALUES.clone();
    }

    static {
        TalkRoomOperate talkRoomOperate = new TalkRoomOperate("INVITE", 0, "invite");
        INVITE = talkRoomOperate;
        TalkRoomOperate talkRoomOperate2 = new TalkRoomOperate("PERMIT", 1, "permit");
        PERMIT = talkRoomOperate2;
        TalkRoomOperate talkRoomOperate3 = new TalkRoomOperate("SILENCE", 2, "silence");
        SILENCE = talkRoomOperate3;
        TalkRoomOperate talkRoomOperate4 = new TalkRoomOperate("UNSILENCE", 3, "unsilence");
        UNSILENCE = talkRoomOperate4;
        TalkRoomOperate talkRoomOperate5 = new TalkRoomOperate("DISCONNECT", 4, "disconnect");
        DISCONNECT = talkRoomOperate5;
        TalkRoomOperate[] talkRoomOperateArr = {talkRoomOperate, talkRoomOperate2, talkRoomOperate3, talkRoomOperate4, talkRoomOperate5};
        $VALUES = talkRoomOperateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(talkRoomOperateArr);
    }

    public static TalkRoomOperate valueOf(String str) {
        return (TalkRoomOperate) Enum.valueOf(TalkRoomOperate.class, str);
    }

    public TalkRoomOperate(String str, int i, String str2) {
        this.operate = str2;
    }
}
