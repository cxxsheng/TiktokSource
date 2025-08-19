package com.bytedance.android.livesdk.chatroom.model.vr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class VrMediaViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VrMediaViewType[] $VALUES;
    public static final VrMediaViewType BOTTOM;
    public static final VrMediaViewType TOP;

    public static EnumEntries<VrMediaViewType> getEntries() {
        return $ENTRIES;
    }

    public static VrMediaViewType[] values() {
        return (VrMediaViewType[]) $VALUES.clone();
    }

    static {
        VrMediaViewType vrMediaViewType = new VrMediaViewType("TOP", 0);
        TOP = vrMediaViewType;
        VrMediaViewType vrMediaViewType2 = new VrMediaViewType("BOTTOM", 1);
        BOTTOM = vrMediaViewType2;
        VrMediaViewType[] vrMediaViewTypeArr = {vrMediaViewType, vrMediaViewType2};
        $VALUES = vrMediaViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vrMediaViewTypeArr);
    }

    public static VrMediaViewType valueOf(String str) {
        return (VrMediaViewType) Enum.valueOf(VrMediaViewType.class, str);
    }

    public VrMediaViewType(String str, int i) {
    }
}
