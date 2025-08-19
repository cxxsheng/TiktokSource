package com.bytedance.android.live.liveinteract.voicechat.emoji.icon;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class IconFilterFactory$Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconFilterFactory$Scene[] $VALUES;
    public static final IconFilterFactory$Scene CROSS_ROOM;
    public static final IconFilterFactory$Scene KTV;
    public static final IconFilterFactory$Scene ROOM;

    public static EnumEntries<IconFilterFactory$Scene> getEntries() {
        return $ENTRIES;
    }

    public static IconFilterFactory$Scene[] values() {
        return (IconFilterFactory$Scene[]) $VALUES.clone();
    }

    static {
        IconFilterFactory$Scene iconFilterFactory$Scene = new IconFilterFactory$Scene("ROOM", 0);
        ROOM = iconFilterFactory$Scene;
        IconFilterFactory$Scene iconFilterFactory$Scene2 = new IconFilterFactory$Scene("CROSS_ROOM", 1);
        CROSS_ROOM = iconFilterFactory$Scene2;
        IconFilterFactory$Scene iconFilterFactory$Scene3 = new IconFilterFactory$Scene("KTV", 2);
        KTV = iconFilterFactory$Scene3;
        IconFilterFactory$Scene[] iconFilterFactory$SceneArr = {iconFilterFactory$Scene, iconFilterFactory$Scene2, iconFilterFactory$Scene3};
        $VALUES = iconFilterFactory$SceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconFilterFactory$SceneArr);
    }

    public static IconFilterFactory$Scene valueOf(String str) {
        return (IconFilterFactory$Scene) Enum.valueOf(IconFilterFactory$Scene.class, str);
    }

    public IconFilterFactory$Scene(String str, int i) {
    }
}
