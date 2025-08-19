package com.bytedance.android.livesdk.gift.platform.core.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class SendGiftSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SendGiftSource[] $VALUES;
    public static final SendGiftSource Comment;
    public static final SendGiftSource FastGift;
    public static final SendGiftSource Format;
    public static final SendGiftSource GiftDialog;
    public static final SendGiftSource Guide;
    public static final SendGiftSource JsbPage;
    public static final SendGiftSource MessageBoard;
    public static final SendGiftSource RedPacketGiftGuide;
    public static final SendGiftSource Schema;
    public static final SendGiftSource UnKnow;
    public final String sourceName;

    public static EnumEntries<SendGiftSource> getEntries() {
        return $ENTRIES;
    }

    public final String getSourceName() {
        return this.sourceName;
    }

    public static SendGiftSource[] values() {
        return (SendGiftSource[]) $VALUES.clone();
    }

    static {
        SendGiftSource sendGiftSource = new SendGiftSource("FastGift", 0, "convenient");
        FastGift = sendGiftSource;
        SendGiftSource sendGiftSource2 = new SendGiftSource("GiftDialog", 1, "giftDialog");
        GiftDialog = sendGiftSource2;
        SendGiftSource sendGiftSource3 = new SendGiftSource("Guide", 2, "guide");
        Guide = sendGiftSource3;
        SendGiftSource sendGiftSource4 = new SendGiftSource("JsbPage", 3, "jsbPage");
        JsbPage = sendGiftSource4;
        SendGiftSource sendGiftSource5 = new SendGiftSource("RedPacketGiftGuide", 4, "redPacketGiftGuide");
        RedPacketGiftGuide = sendGiftSource5;
        SendGiftSource sendGiftSource6 = new SendGiftSource("Schema", 5, "schema");
        Schema = sendGiftSource6;
        SendGiftSource sendGiftSource7 = new SendGiftSource("Comment", 6, UGCMonitor.EVENT_COMMENT);
        Comment = sendGiftSource7;
        SendGiftSource sendGiftSource8 = new SendGiftSource("MessageBoard", 7, "messageBoard");
        MessageBoard = sendGiftSource8;
        SendGiftSource sendGiftSource9 = new SendGiftSource("Format", 8, "format");
        Format = sendGiftSource9;
        SendGiftSource sendGiftSource10 = new SendGiftSource("UnKnow", 9, "unKnow");
        UnKnow = sendGiftSource10;
        SendGiftSource[] sendGiftSourceArr = {sendGiftSource, sendGiftSource2, sendGiftSource3, sendGiftSource4, sendGiftSource5, sendGiftSource6, sendGiftSource7, sendGiftSource8, sendGiftSource9, sendGiftSource10};
        $VALUES = sendGiftSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sendGiftSourceArr);
    }

    public static SendGiftSource valueOf(String str) {
        return (SendGiftSource) Enum.valueOf(SendGiftSource.class, str);
    }

    public SendGiftSource(String str, int i, String str2) {
        this.sourceName = str2;
    }
}
