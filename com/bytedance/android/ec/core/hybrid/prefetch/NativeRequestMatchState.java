package com.bytedance.android.ec.core.hybrid.prefetch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class NativeRequestMatchState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NativeRequestMatchState[] $VALUES;
    public final int value;
    public static final NativeRequestMatchState REQUEST_MATCH_SUCCESS = new NativeRequestMatchState("REQUEST_MATCH_SUCCESS", 0, 1);
    public static final NativeRequestMatchState REQUEST_MATCH_APIKEY_FAILED = new NativeRequestMatchState("REQUEST_MATCH_APIKEY_FAILED", 1, 2);
    public static final NativeRequestMatchState REQUEST_MATCH_APIURL_FAILED = new NativeRequestMatchState("REQUEST_MATCH_APIURL_FAILED", 2, 3);
    public static final NativeRequestMatchState REQUEST_MATCH_METHOD_FAILED = new NativeRequestMatchState("REQUEST_MATCH_METHOD_FAILED", 3, 4);
    public static final NativeRequestMatchState REQUEST_MATCH_HEADER_FAILED = new NativeRequestMatchState("REQUEST_MATCH_HEADER_FAILED", 4, 5);
    public static final NativeRequestMatchState REQUEST_MATCH_PARAMS_FAILED = new NativeRequestMatchState("REQUEST_MATCH_PARAMS_FAILED", 5, 6);
    public static final NativeRequestMatchState REQUEST_MATCH_DATA_FAILED = new NativeRequestMatchState("REQUEST_MATCH_DATA_FAILED", 6, 7);
    public static final NativeRequestMatchState REQUEST_MATCH_EXPIRED = new NativeRequestMatchState("REQUEST_MATCH_EXPIRED", 7, 8);

    public static final /* synthetic */ NativeRequestMatchState[] $values() {
        return new NativeRequestMatchState[]{REQUEST_MATCH_SUCCESS, REQUEST_MATCH_APIKEY_FAILED, REQUEST_MATCH_APIURL_FAILED, REQUEST_MATCH_METHOD_FAILED, REQUEST_MATCH_HEADER_FAILED, REQUEST_MATCH_PARAMS_FAILED, REQUEST_MATCH_DATA_FAILED, REQUEST_MATCH_EXPIRED};
    }

    public static EnumEntries<NativeRequestMatchState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NativeRequestMatchState[] values() {
        return (NativeRequestMatchState[]) $VALUES.clone();
    }

    static {
        NativeRequestMatchState[] nativeRequestMatchStateArr$values = $values();
        $VALUES = nativeRequestMatchStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(nativeRequestMatchStateArr$values);
    }

    public static NativeRequestMatchState valueOf(String str) {
        return (NativeRequestMatchState) Enum.valueOf(NativeRequestMatchState.class, str);
    }

    public NativeRequestMatchState(String str, int i, int i2) {
        this.value = i2;
    }
}
