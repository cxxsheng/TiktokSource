package com.bytedance.android.format.live.feedcard.cloudplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class EngineErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EngineErrorCode[] $VALUES;
    public static final EngineErrorCode BGMDownFailed;
    public static final EngineErrorCode LoginError;
    public static final EngineErrorCode NoError;
    public final int code;

    public static EnumEntries<EngineErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static EngineErrorCode[] values() {
        return (EngineErrorCode[]) $VALUES.clone();
    }

    static {
        EngineErrorCode engineErrorCode = new EngineErrorCode("NoError", 0, 0);
        NoError = engineErrorCode;
        EngineErrorCode engineErrorCode2 = new EngineErrorCode("LoginError", 1, 1);
        LoginError = engineErrorCode2;
        EngineErrorCode engineErrorCode3 = new EngineErrorCode("BGMDownFailed", 2, 2);
        BGMDownFailed = engineErrorCode3;
        EngineErrorCode[] engineErrorCodeArr = {engineErrorCode, engineErrorCode2, engineErrorCode3};
        $VALUES = engineErrorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(engineErrorCodeArr);
    }

    public static EngineErrorCode valueOf(String str) {
        return (EngineErrorCode) Enum.valueOf(EngineErrorCode.class, str);
    }

    public EngineErrorCode(String str, int i, int i2) {
        this.code = i2;
    }
}
