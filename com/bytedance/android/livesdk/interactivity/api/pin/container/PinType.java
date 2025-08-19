package com.bytedance.android.livesdk.interactivity.api.pin.container;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PinType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PinType[] $VALUES;
    public static final PinType All;
    public static final PinType Answer;
    public static final PinType Comment;
    public static final PinType CommonPictureText;
    public static final PinType Im;
    public static final PinType MicroApp;
    public static final PinType Unknown;
    public static final PinType Video;
    public final int dataType;
    public final String desc;

    public static EnumEntries<PinType> getEntries() {
        return $ENTRIES;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final String getDesc() {
        return this.desc;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.desc;
    }

    public static PinType[] values() {
        return (PinType[]) $VALUES.clone();
    }

    static {
        PinType pinType = new PinType("All", 0, -1, "all");
        All = pinType;
        PinType pinType2 = new PinType("Unknown", 1, 0, "unknown");
        Unknown = pinType2;
        PinType pinType3 = new PinType("Answer", 2, 3, "answer");
        Answer = pinType3;
        PinType pinType4 = new PinType("Comment", 3, 4, UGCMonitor.EVENT_COMMENT);
        Comment = pinType4;
        PinType pinType5 = new PinType("Video", 4, 5, UGCMonitor.TYPE_VIDEO);
        Video = pinType5;
        PinType pinType6 = new PinType("MicroApp", 5, 6, "microapp");
        MicroApp = pinType6;
        PinType pinType7 = new PinType("Im", 6, 7, "im");
        Im = pinType7;
        PinType pinType8 = new PinType("CommonPictureText", 7, 8, "common_picture_text");
        CommonPictureText = pinType8;
        PinType[] pinTypeArr = {pinType, pinType2, pinType3, pinType4, pinType5, pinType6, pinType7, pinType8};
        $VALUES = pinTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pinTypeArr);
    }

    public static PinType valueOf(String str) {
        return (PinType) Enum.valueOf(PinType.class, str);
    }

    public PinType(String str, int i, int i2, String str2) {
        this.dataType = i2;
        this.desc = str2;
    }
}
