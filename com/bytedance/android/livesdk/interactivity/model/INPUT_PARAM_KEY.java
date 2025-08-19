package com.bytedance.android.livesdk.interactivity.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class INPUT_PARAM_KEY {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ INPUT_PARAM_KEY[] $VALUES;
    public static final INPUT_PARAM_KEY ReplyMsgId;
    public static final INPUT_PARAM_KEY SecretClickFrom;
    public static final INPUT_PARAM_KEY TargetUser;

    public static EnumEntries<INPUT_PARAM_KEY> getEntries() {
        return $ENTRIES;
    }

    public static INPUT_PARAM_KEY[] values() {
        return (INPUT_PARAM_KEY[]) $VALUES.clone();
    }

    static {
        INPUT_PARAM_KEY input_param_key = new INPUT_PARAM_KEY("TargetUser", 0);
        TargetUser = input_param_key;
        INPUT_PARAM_KEY input_param_key2 = new INPUT_PARAM_KEY("ReplyMsgId", 1);
        ReplyMsgId = input_param_key2;
        INPUT_PARAM_KEY input_param_key3 = new INPUT_PARAM_KEY("SecretClickFrom", 2);
        SecretClickFrom = input_param_key3;
        INPUT_PARAM_KEY[] input_param_keyArr = {input_param_key, input_param_key2, input_param_key3};
        $VALUES = input_param_keyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(input_param_keyArr);
    }

    public static INPUT_PARAM_KEY valueOf(String str) {
        return (INPUT_PARAM_KEY) Enum.valueOf(INPUT_PARAM_KEY.class, str);
    }

    public INPUT_PARAM_KEY(String str, int i) {
    }
}
