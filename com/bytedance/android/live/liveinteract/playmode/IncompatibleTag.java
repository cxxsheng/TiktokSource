package com.bytedance.android.live.liveinteract.playmode;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class IncompatibleTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IncompatibleTag[] $VALUES;
    public static final IncompatibleTag DEFAULT;
    public static final IncompatibleTag PLAY_MODE;
    public static final IncompatibleTag SCENE;
    public static final IncompatibleTag UI_LAYOUT;

    public static EnumEntries<IncompatibleTag> getEntries() {
        return $ENTRIES;
    }

    public static IncompatibleTag[] values() {
        return (IncompatibleTag[]) $VALUES.clone();
    }

    static {
        IncompatibleTag incompatibleTag = new IncompatibleTag("SCENE", 0);
        SCENE = incompatibleTag;
        IncompatibleTag incompatibleTag2 = new IncompatibleTag("UI_LAYOUT", 1);
        UI_LAYOUT = incompatibleTag2;
        IncompatibleTag incompatibleTag3 = new IncompatibleTag("PLAY_MODE", 2);
        PLAY_MODE = incompatibleTag3;
        IncompatibleTag incompatibleTag4 = new IncompatibleTag("DEFAULT", 3);
        DEFAULT = incompatibleTag4;
        IncompatibleTag[] incompatibleTagArr = {incompatibleTag, incompatibleTag2, incompatibleTag3, incompatibleTag4};
        $VALUES = incompatibleTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(incompatibleTagArr);
    }

    public static IncompatibleTag valueOf(String str) {
        return (IncompatibleTag) Enum.valueOf(IncompatibleTag.class, str);
    }

    public IncompatibleTag(String str, int i) {
    }
}
