package com.bytedance.android.live.broadcast.xplay;

import X.C1477750oRu;
import X.C1477930oSC;
import X.C1478000oSJ;
import com.bytedance.android.live.broadcast.xplay.cohost.CoHostChangeScreenMessage;
import com.bytedance.android.live.broadcast.xplay.cohost.CoHostGameStatsMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class XplayMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XplayMessageType[] $VALUES;
    public static final XplayMessageType CO_HOST_CHANGE_SCREEN;
    public static final XplayMessageType CO_HOST_GAME_QUIT;
    public static final XplayMessageType CO_HOST_GAME_STATUS;
    public static final Companion Companion;
    public static final XplayMessageType UNKNOWN;
    public static final XplayMessageType XPLAY_INTERACT_CUSTOM;
    public static final XplayMessageType XPLAY_SWITCH_GUIDE_PLAYER;
    public static final Map<String, XplayMessageType> typeMap;
    public final String messageKey;
    public final Class<? extends BaseMessageData> messageType;

    public static EnumEntries<XplayMessageType> getEntries() {
        return $ENTRIES;
    }

    public final String getMessageKey() {
        return this.messageKey;
    }

    public final Class<? extends BaseMessageData> getMessageType() {
        return this.messageType;
    }

    public static XplayMessageType[] values() {
        return (XplayMessageType[]) $VALUES.clone();
    }

    static {
        XplayMessageType xplayMessageType = new XplayMessageType("UNKNOWN", 0, "unknown", BaseMessageData.class);
        UNKNOWN = xplayMessageType;
        XplayMessageType xplayMessageType2 = new XplayMessageType("CO_HOST_GAME_STATUS", 1, "game_status", CoHostGameStatsMessage.class);
        CO_HOST_GAME_STATUS = xplayMessageType2;
        XplayMessageType xplayMessageType3 = new XplayMessageType("CO_HOST_GAME_QUIT", 2, "game_quit", C1478000oSJ.class);
        CO_HOST_GAME_QUIT = xplayMessageType3;
        XplayMessageType xplayMessageType4 = new XplayMessageType("CO_HOST_CHANGE_SCREEN", 3, "screen", CoHostChangeScreenMessage.class);
        CO_HOST_CHANGE_SCREEN = xplayMessageType4;
        XplayMessageType xplayMessageType5 = new XplayMessageType("XPLAY_SWITCH_GUIDE_PLAYER", 4, "anchor_guide", C1477930oSC.class);
        XPLAY_SWITCH_GUIDE_PLAYER = xplayMessageType5;
        XplayMessageType xplayMessageType6 = new XplayMessageType("XPLAY_INTERACT_CUSTOM", 5, "interact_custom", C1477750oRu.class);
        XPLAY_INTERACT_CUSTOM = xplayMessageType6;
        XplayMessageType[] xplayMessageTypeArr = {xplayMessageType, xplayMessageType2, xplayMessageType3, xplayMessageType4, xplayMessageType5, xplayMessageType6};
        $VALUES = xplayMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xplayMessageTypeArr);
        Companion = new Companion();
        XplayMessageType[] xplayMessageTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(xplayMessageTypeArrValues.length), 16));
        for (XplayMessageType xplayMessageType7 : xplayMessageTypeArrValues) {
            linkedHashMap.put(xplayMessageType7.messageKey, xplayMessageType7);
        }
        typeMap = linkedHashMap;
    }

    public static XplayMessageType valueOf(String str) {
        return (XplayMessageType) Enum.valueOf(XplayMessageType.class, str);
    }

    public static final class Companion {
        public final XplayMessageType findType(String messageKey) {
            Intrinsics.checkNotNullParameter(messageKey, "messageKey");
            XplayMessageType xplayMessageType = XplayMessageType.typeMap.get(messageKey);
            if (xplayMessageType == null) {
                return XplayMessageType.UNKNOWN;
            }
            return xplayMessageType;
        }
    }

    public XplayMessageType(String str, int i, String str2, Class cls) {
        this.messageKey = str2;
        this.messageType = cls;
    }
}
