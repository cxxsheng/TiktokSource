package com.bytedance.android.live.broadcast.bgbroadcast.game.projection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class Source {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Source[] $VALUES;
    public static final Source IN;
    public static final Source OUT;
    public static final Source UNKNOW;
    public final String str;

    public static EnumEntries<Source> getEntries() {
        return $ENTRIES;
    }

    public final String getStr() {
        return this.str;
    }

    public static Source[] values() {
        return (Source[]) $VALUES.clone();
    }

    static {
        Source source = new Source("UNKNOW", 0, "unknow");
        UNKNOW = source;
        Source source2 = new Source("IN", 1, "in_aweme");
        IN = source2;
        Source source3 = new Source("OUT", 2, "out_aweme");
        OUT = source3;
        Source[] sourceArr = {source, source2, source3};
        $VALUES = sourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
    }

    public static Source valueOf(String str) {
        return (Source) Enum.valueOf(Source.class, str);
    }

    public Source(String str, int i, String str2) {
        this.str = str2;
    }
}
