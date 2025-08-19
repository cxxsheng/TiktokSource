package com.bytedance.android.ec.window.base.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowErrorCode[] $VALUES;
    public static final WindowErrorCode ERROR_CODE_LOAD_SCHEMA;
    public static final WindowErrorCode HYBRID_BUNDLE_URL_EMPTY;
    public static final WindowErrorCode HYBRID_DATA_EMPTY;
    public static final WindowErrorCode NATIVE_COMMON;
    public final int code;

    public static EnumEntries<WindowErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static WindowErrorCode[] values() {
        return (WindowErrorCode[]) $VALUES.clone();
    }

    static {
        WindowErrorCode windowErrorCode = new WindowErrorCode("ERROR_CODE_LOAD_SCHEMA", 0, 201);
        ERROR_CODE_LOAD_SCHEMA = windowErrorCode;
        WindowErrorCode windowErrorCode2 = new WindowErrorCode("NATIVE_COMMON", 1, 301);
        NATIVE_COMMON = windowErrorCode2;
        WindowErrorCode windowErrorCode3 = new WindowErrorCode("HYBRID_BUNDLE_URL_EMPTY", 2, 401);
        HYBRID_BUNDLE_URL_EMPTY = windowErrorCode3;
        WindowErrorCode windowErrorCode4 = new WindowErrorCode("HYBRID_DATA_EMPTY", 3, 402);
        HYBRID_DATA_EMPTY = windowErrorCode4;
        WindowErrorCode[] windowErrorCodeArr = {windowErrorCode, windowErrorCode2, windowErrorCode3, windowErrorCode4};
        $VALUES = windowErrorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowErrorCodeArr);
    }

    public static WindowErrorCode valueOf(String str) {
        return (WindowErrorCode) Enum.valueOf(WindowErrorCode.class, str);
    }

    public WindowErrorCode(String str, int i, int i2) {
        this.code = i2;
    }
}
