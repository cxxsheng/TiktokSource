package com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer;

import X.InterfaceC1597740rZR;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class NativePSTopViewType implements InterfaceC1597740rZR {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NativePSTopViewType[] $VALUES;
    public static final NativePSTopViewType BusinessMsg;
    public static final NativePSTopViewType ChatCarnival;
    public static final NativePSTopViewType Confront;
    public static final NativePSTopViewType HotMsgGather;
    public static final NativePSTopViewType LikeEgg;
    public static final NativePSTopViewType MatchDynamicHotMsg;
    public static final NativePSTopViewType NewHotMsg;
    public final int priority;

    public static EnumEntries<NativePSTopViewType> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC1597740rZR
    public int getPriority() {
        return this.priority;
    }

    public String getDesc() {
        return name();
    }

    public static NativePSTopViewType[] values() {
        return (NativePSTopViewType[]) $VALUES.clone();
    }

    static {
        NativePSTopViewType nativePSTopViewType = new NativePSTopViewType("HotMsgGather", 0, 0);
        HotMsgGather = nativePSTopViewType;
        NativePSTopViewType nativePSTopViewType2 = new NativePSTopViewType("NewHotMsg", 1, 1);
        NewHotMsg = nativePSTopViewType2;
        NativePSTopViewType nativePSTopViewType3 = new NativePSTopViewType("BusinessMsg", 2, 40);
        BusinessMsg = nativePSTopViewType3;
        NativePSTopViewType nativePSTopViewType4 = new NativePSTopViewType("LikeEgg", 3, 50);
        LikeEgg = nativePSTopViewType4;
        NativePSTopViewType nativePSTopViewType5 = new NativePSTopViewType("ChatCarnival", 4, 100);
        ChatCarnival = nativePSTopViewType5;
        NativePSTopViewType nativePSTopViewType6 = new NativePSTopViewType("MatchDynamicHotMsg", 5, 75);
        MatchDynamicHotMsg = nativePSTopViewType6;
        NativePSTopViewType nativePSTopViewType7 = new NativePSTopViewType("Confront", 6, 100);
        Confront = nativePSTopViewType7;
        NativePSTopViewType[] nativePSTopViewTypeArr = {nativePSTopViewType, nativePSTopViewType2, nativePSTopViewType3, nativePSTopViewType4, nativePSTopViewType5, nativePSTopViewType6, nativePSTopViewType7};
        $VALUES = nativePSTopViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nativePSTopViewTypeArr);
    }

    public static NativePSTopViewType valueOf(String str) {
        return (NativePSTopViewType) Enum.valueOf(NativePSTopViewType.class, str);
    }

    public NativePSTopViewType(String str, int i, int i2) {
        this.priority = i2;
    }
}
