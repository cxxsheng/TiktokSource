package com.bytedance.android.live.browser.jsbridge.newmethods;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LoadingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadingType[] $VALUES;
    public static final LoadingType PLAY_LOADING;
    public static final LoadingType PRE_LOADING;
    public final int type;

    public static EnumEntries<LoadingType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LoadingType[] values() {
        return (LoadingType[]) $VALUES.clone();
    }

    static {
        LoadingType loadingType = new LoadingType("PRE_LOADING", 0, 0);
        PRE_LOADING = loadingType;
        LoadingType loadingType2 = new LoadingType("PLAY_LOADING", 1, 1);
        PLAY_LOADING = loadingType2;
        LoadingType[] loadingTypeArr = {loadingType, loadingType2};
        $VALUES = loadingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadingTypeArr);
    }

    public static LoadingType valueOf(String str) {
        return (LoadingType) Enum.valueOf(LoadingType.class, str);
    }

    public LoadingType(String str, int i, int i2) {
        this.type = i2;
    }
}
