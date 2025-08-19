package com.bytedance.android.live.browser.jsbridge.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RegisterMessageLatchResultModel$Code implements IResultCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RegisterMessageLatchResultModel$Code[] $VALUES;
    public static final RegisterMessageLatchResultModel$Code Failed;
    public static final RegisterMessageLatchResultModel$Code NOT_REGISTER;
    public static final RegisterMessageLatchResultModel$Code NO_PERMISSION;
    public static final RegisterMessageLatchResultModel$Code Success;
    public final int value;

    public static EnumEntries<RegisterMessageLatchResultModel$Code> getEntries() {
        return $ENTRIES;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IResultCode
    public int getCode() {
        return this.value;
    }

    public final int getValue() {
        return this.value;
    }

    public static RegisterMessageLatchResultModel$Code[] values() {
        return (RegisterMessageLatchResultModel$Code[]) $VALUES.clone();
    }

    static {
        RegisterMessageLatchResultModel$Code registerMessageLatchResultModel$Code = new RegisterMessageLatchResultModel$Code("Success", 0, 1);
        Success = registerMessageLatchResultModel$Code;
        RegisterMessageLatchResultModel$Code registerMessageLatchResultModel$Code2 = new RegisterMessageLatchResultModel$Code("Failed", 1, 0);
        Failed = registerMessageLatchResultModel$Code2;
        RegisterMessageLatchResultModel$Code registerMessageLatchResultModel$Code3 = new RegisterMessageLatchResultModel$Code("NO_PERMISSION", 2, -1);
        NO_PERMISSION = registerMessageLatchResultModel$Code3;
        RegisterMessageLatchResultModel$Code registerMessageLatchResultModel$Code4 = new RegisterMessageLatchResultModel$Code("NOT_REGISTER", 3, -2);
        NOT_REGISTER = registerMessageLatchResultModel$Code4;
        RegisterMessageLatchResultModel$Code[] registerMessageLatchResultModel$CodeArr = {registerMessageLatchResultModel$Code, registerMessageLatchResultModel$Code2, registerMessageLatchResultModel$Code3, registerMessageLatchResultModel$Code4};
        $VALUES = registerMessageLatchResultModel$CodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(registerMessageLatchResultModel$CodeArr);
    }

    public static RegisterMessageLatchResultModel$Code valueOf(String str) {
        return (RegisterMessageLatchResultModel$Code) Enum.valueOf(RegisterMessageLatchResultModel$Code.class, str);
    }

    public RegisterMessageLatchResultModel$Code(String str, int i, int i2) {
        this.value = i2;
    }
}
