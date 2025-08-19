package com.bytedance.android.live.core.activity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ShortTouchDataSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShortTouchDataSource[] $VALUES;
    public static final ShortTouchDataSource API;
    public static final ShortTouchDataSource JSB;
    public static final ShortTouchDataSource MESSAGE;
    public String source;

    public static EnumEntries<ShortTouchDataSource> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static ShortTouchDataSource[] values() {
        return (ShortTouchDataSource[]) $VALUES.clone();
    }

    static {
        ShortTouchDataSource shortTouchDataSource = new ShortTouchDataSource("MESSAGE", 0, "message");
        MESSAGE = shortTouchDataSource;
        ShortTouchDataSource shortTouchDataSource2 = new ShortTouchDataSource("API", 1, "api");
        API = shortTouchDataSource2;
        ShortTouchDataSource shortTouchDataSource3 = new ShortTouchDataSource("JSB", 2, "jsb");
        JSB = shortTouchDataSource3;
        ShortTouchDataSource[] shortTouchDataSourceArr = {shortTouchDataSource, shortTouchDataSource2, shortTouchDataSource3};
        $VALUES = shortTouchDataSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shortTouchDataSourceArr);
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.source = str;
    }

    public static ShortTouchDataSource valueOf(String str) {
        return (ShortTouchDataSource) Enum.valueOf(ShortTouchDataSource.class, str);
    }

    public ShortTouchDataSource(String str, int i, String str2) {
        this.source = str2;
    }
}
