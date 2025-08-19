package com.bytedance.android.livesdk.interactivity.interactive.dialog.framework;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class VSInputSectionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VSInputSectionType[] $VALUES;
    public static final VSInputSectionType BOTTOM_TIP;
    public static final VSInputSectionType CONTENT;
    public static final VSInputSectionType CONTROL_PORTRAIT;
    public static final VSInputSectionType EMOJI;
    public static final VSInputSectionType EMPTY;
    public static final VSInputSectionType KEYBOARD;
    public static final VSInputSectionType NONE;
    public static final VSInputSectionType PAID_LIVE_PACKAGE;
    public static final VSInputSectionType SHADOW;
    public final String typeName;

    public static EnumEntries<VSInputSectionType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static VSInputSectionType[] values() {
        return (VSInputSectionType[]) $VALUES.clone();
    }

    static {
        VSInputSectionType vSInputSectionType = new VSInputSectionType("NONE", 0, "none");
        NONE = vSInputSectionType;
        VSInputSectionType vSInputSectionType2 = new VSInputSectionType("EMPTY", 1, "empty");
        EMPTY = vSInputSectionType2;
        VSInputSectionType vSInputSectionType3 = new VSInputSectionType("SHADOW", 2, "shadow");
        SHADOW = vSInputSectionType3;
        VSInputSectionType vSInputSectionType4 = new VSInputSectionType("CONTENT", 3, MiPushMessage.KEY_CONTENT);
        CONTENT = vSInputSectionType4;
        VSInputSectionType vSInputSectionType5 = new VSInputSectionType("CONTROL_PORTRAIT", 4, "control_portrait");
        CONTROL_PORTRAIT = vSInputSectionType5;
        VSInputSectionType vSInputSectionType6 = new VSInputSectionType("KEYBOARD", 5, "keyboard");
        KEYBOARD = vSInputSectionType6;
        VSInputSectionType vSInputSectionType7 = new VSInputSectionType("EMOJI", 6, "emoji");
        EMOJI = vSInputSectionType7;
        VSInputSectionType vSInputSectionType8 = new VSInputSectionType("PAID_LIVE_PACKAGE", 7, "paid_live_package");
        PAID_LIVE_PACKAGE = vSInputSectionType8;
        VSInputSectionType vSInputSectionType9 = new VSInputSectionType("BOTTOM_TIP", 8, "bottom_tip");
        BOTTOM_TIP = vSInputSectionType9;
        VSInputSectionType[] vSInputSectionTypeArr = {vSInputSectionType, vSInputSectionType2, vSInputSectionType3, vSInputSectionType4, vSInputSectionType5, vSInputSectionType6, vSInputSectionType7, vSInputSectionType8, vSInputSectionType9};
        $VALUES = vSInputSectionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vSInputSectionTypeArr);
    }

    public static VSInputSectionType valueOf(String str) {
        return (VSInputSectionType) Enum.valueOf(VSInputSectionType.class, str);
    }

    public VSInputSectionType(String str, int i, String str2) {
        this.typeName = str2;
    }
}
