package com.bytedance.android.livesdk.chatroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class PadOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadOrientation[] $VALUES;
    public static final PadOrientation LANDSCAPE;
    public static final PadOrientation PORTRAIT;

    public static EnumEntries<PadOrientation> getEntries() {
        return $ENTRIES;
    }

    public static PadOrientation[] values() {
        return (PadOrientation[]) $VALUES.clone();
    }

    static {
        PadOrientation padOrientation = new PadOrientation("PORTRAIT", 0);
        PORTRAIT = padOrientation;
        PadOrientation padOrientation2 = new PadOrientation("LANDSCAPE", 1);
        LANDSCAPE = padOrientation2;
        PadOrientation[] padOrientationArr = {padOrientation, padOrientation2};
        $VALUES = padOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padOrientationArr);
    }

    public static PadOrientation valueOf(String str) {
        return (PadOrientation) Enum.valueOf(PadOrientation.class, str);
    }

    public PadOrientation(String str, int i) {
    }
}
