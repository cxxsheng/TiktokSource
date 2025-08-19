package com.bytedance.android.livesdk.chatroom.end.vip.utils;

import X.AbstractC2572609vt;
import X.C1480100oVh;
import X.C1480120oVj;
import com.bytedance.android.livesdk.message.model.SubscribeVipLiveMessage;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class EndRoomMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EndRoomMessageType[] $VALUES;
    public static final C1480120oVj Companion;
    public static final EndRoomMessageType VipEndRoom;
    public static final List<C1480100oVh> injectInfoList;
    public final int messageIntType;
    public final String messageMethod = "WebcastSubscribeVipLiveMessage";
    public final Class<? extends AbstractC2572609vt> messageType;

    public static EnumEntries<EndRoomMessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getMessageIntType() {
        return this.messageIntType;
    }

    public final String getMessageMethod() {
        return this.messageMethod;
    }

    public final Class<? extends AbstractC2572609vt> getMessageType() {
        return this.messageType;
    }

    public static final List<C1480100oVh> getInjectInfoList() {
        Companion.getClass();
        return injectInfoList;
    }

    public static EndRoomMessageType[] values() {
        return (EndRoomMessageType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0oVj] */
    static {
        EndRoomMessageType endRoomMessageType = new EndRoomMessageType(SubscribeVipLiveMessage.class, ExternalMessageType.EXTERNAL_END_ROOM.getMin());
        VipEndRoom = endRoomMessageType;
        EndRoomMessageType[] endRoomMessageTypeArr = {endRoomMessageType};
        $VALUES = endRoomMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(endRoomMessageTypeArr);
        Companion = new Object() { // from class: X.0oVj
        };
        EndRoomMessageType[] endRoomMessageTypeArrValues = values();
        ArrayList arrayList = new ArrayList(endRoomMessageTypeArrValues.length);
        for (EndRoomMessageType endRoomMessageType2 : endRoomMessageTypeArrValues) {
            endRoomMessageType2.getClass();
            arrayList.add(new C1480100oVh(endRoomMessageType2.messageMethod, endRoomMessageType2.messageType));
        }
        injectInfoList = arrayList;
    }

    public static EndRoomMessageType valueOf(String str) {
        return (EndRoomMessageType) Enum.valueOf(EndRoomMessageType.class, str);
    }

    public EndRoomMessageType(Class cls, int i) {
        this.messageIntType = i;
        this.messageType = cls;
    }
}
