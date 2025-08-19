package com.bytedance.android.live.broadcast.bgbroadcast.game.projection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class FuncTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FuncTag[] $VALUES;
    public static final FuncTag FUNC_HIDE_FLOAT_TIPS;
    public static final FuncTag FUNC_PAUSE_LIVE;
    public static final FuncTag FUNC_PUSH_STREAM;
    public static final FuncTag FUNC_REQUEST_PERMISSION;
    public static final FuncTag FUNC_RESUME_LIVE;
    public static final FuncTag FUNC_SHOW_FLOAT_TIPS;
    public static final FuncTag FUNC_STOP_SERVICE;
    public static final FuncTag FUNC_TO_FOREGROUND;

    public static EnumEntries<FuncTag> getEntries() {
        return $ENTRIES;
    }

    public static FuncTag[] values() {
        return (FuncTag[]) $VALUES.clone();
    }

    static {
        FuncTag funcTag = new FuncTag("FUNC_PAUSE_LIVE", 0);
        FUNC_PAUSE_LIVE = funcTag;
        FuncTag funcTag2 = new FuncTag("FUNC_RESUME_LIVE", 1);
        FUNC_RESUME_LIVE = funcTag2;
        FuncTag funcTag3 = new FuncTag("FUNC_REQUEST_PERMISSION", 2);
        FUNC_REQUEST_PERMISSION = funcTag3;
        FuncTag funcTag4 = new FuncTag("FUNC_SHOW_FLOAT_TIPS", 3);
        FUNC_SHOW_FLOAT_TIPS = funcTag4;
        FuncTag funcTag5 = new FuncTag("FUNC_HIDE_FLOAT_TIPS", 4);
        FUNC_HIDE_FLOAT_TIPS = funcTag5;
        FuncTag funcTag6 = new FuncTag("FUNC_STOP_SERVICE", 5);
        FUNC_STOP_SERVICE = funcTag6;
        FuncTag funcTag7 = new FuncTag("FUNC_PUSH_STREAM", 6);
        FUNC_PUSH_STREAM = funcTag7;
        FuncTag funcTag8 = new FuncTag("FUNC_TO_FOREGROUND", 7);
        FUNC_TO_FOREGROUND = funcTag8;
        FuncTag[] funcTagArr = {funcTag, funcTag2, funcTag3, funcTag4, funcTag5, funcTag6, funcTag7, funcTag8};
        $VALUES = funcTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(funcTagArr);
    }

    public static FuncTag valueOf(String str) {
        return (FuncTag) Enum.valueOf(FuncTag.class, str);
    }

    public FuncTag(String str, int i) {
    }
}
